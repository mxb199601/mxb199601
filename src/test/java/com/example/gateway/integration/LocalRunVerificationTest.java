package com.example.gateway.integration;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.gateway.device.mapper.DeviceMapper;
import com.example.gateway.device.mapper.PointMapper;
import com.example.gateway.runtime.mapper.CollectTaskMapper;
import com.example.gateway.storage.mapper.CollectLogMapper;
import com.example.gateway.storage.mapper.PointValueMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles("local")
@SpringBootTest(properties = {
        "spring.flyway.enabled=false",
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration",
        "spring.main.lazy-initialization=true"
})
class LocalRunVerificationTest {

    @MockBean
    private DeviceMapper deviceMapper;

    @MockBean
    private PointMapper pointMapper;

    @MockBean
    private CollectTaskMapper collectTaskMapper;

    @MockBean
    private PointValueMapper pointValueMapper;

    @MockBean
    private CollectLogMapper collectLogMapper;

    @Test
    void localProfileLoads() {
        assertThat(true).isTrue();
    }
}
