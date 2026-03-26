package com.example.gateway;

import com.example.gateway.device.mapper.DeviceMapper;
import com.example.gateway.device.mapper.PointMapper;
import com.example.gateway.runtime.mapper.CollectTaskMapper;
import com.example.gateway.storage.mapper.CollectLogMapper;
import com.example.gateway.storage.mapper.PointValueMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest(properties = {
        "spring.flyway.enabled=false",
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration",
        "spring.main.lazy-initialization=true"
})
class GatewayApplicationSmokeTest {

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
    void contextLoads() {
    }
}
