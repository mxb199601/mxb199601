package com.example.gateway.integration;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.gateway.common.enums.CollectQuality;
import com.example.gateway.common.model.CollectedPoint;
import com.example.gateway.device.domain.Point;
import com.example.gateway.device.mapper.PointMapper;
import com.example.gateway.runtime.service.CollectBufferService;
import com.example.gateway.storage.domain.PointValue;
import com.example.gateway.storage.mapper.PointValueMapper;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
@SpringBootTest
class GatewayPersistenceIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @DynamicPropertySource
    static void register(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private DataSource dataSource;

    @Autowired
    private PointMapper pointMapper;

    @Autowired
    private PointValueMapper pointValueMapper;

    @Autowired
    private CollectBufferService collectBufferService;

    @Test
    void flywayCreatesCoreTables() throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            ResultSet resultSet = connection.getMetaData().getTables(null, null, "%", new String[]{"TABLE"});
            List<String> tables = new ArrayList<>();
            while (resultSet.next()) {
                tables.add(resultSet.getString("TABLE_NAME"));
            }
            assertThat(tables).contains("device", "point", "collect_task", "point_value", "collect_log");
        }
    }

    @Test
    void storesNormalizedPointValues() throws SQLException {
        long deviceId;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     """
                     insert into device (name, protocol_type, status, connection_config, enabled, created_at, updated_at)
                     values (?, ?, ?, ?::jsonb, ?, ?, ?)
                     """,
                     Statement.RETURN_GENERATED_KEYS
             )) {
            LocalDateTime now = LocalDateTime.now();
            statement.setString(1, "Boiler-1");
            statement.setString(2, "MODBUS");
            statement.setString(3, "ONLINE");
            statement.setString(4, "{\"host\":\"127.0.0.1\"}");
            statement.setBoolean(5, true);
            statement.setObject(6, now);
            statement.setObject(7, now);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                keys.next();
                deviceId = keys.getLong(1);
            }
        }

        Point point = new Point();
        point.setDeviceId(deviceId);
        point.setPointCode("temperature");
        point.setPointName("Temperature");
        point.setAddress("40001");
        point.setDataType("DECIMAL");
        point.setUnit("℃");
        point.setScanRate(1000);
        point.setEnabled(true);
        point.setCreatedAt(LocalDateTime.now());
        point.setUpdatedAt(LocalDateTime.now());
        pointMapper.insert(point);

        collectBufferService.enqueue(new CollectedPoint(
                deviceId,
                point.getId(),
                point.getPointCode(),
                36.5,
                "DECIMAL",
                LocalDateTime.now(),
                CollectQuality.GOOD,
                "MODBUS",
                point.getAddress()
        ));

        List<CollectedPoint> drained = collectBufferService.drainBatch();

        PointValue stored = pointValueMapper.selectById(1L);
        assertThat(drained).hasSize(1);
        assertThat(stored).isNotNull();
        assertThat(stored.getDeviceId()).isEqualTo(deviceId);
        assertThat(stored.getPointId()).isEqualTo(point.getId());
        assertThat(stored.getSourceProtocol()).isEqualTo("MODBUS");
        assertThat(stored.getSourcePath()).isEqualTo("40001");
        assertThat(stored.getValueNum()).isEqualByComparingTo("36.5");
    }
}
