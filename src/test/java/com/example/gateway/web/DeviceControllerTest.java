package com.example.gateway.web;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import com.example.gateway.device.domain.Device;
import com.example.gateway.device.dto.DeviceCreateRequest;
import com.example.gateway.device.mapper.DeviceMapper;
import com.example.gateway.device.mapper.PointMapper;
import com.example.gateway.device.service.DeviceService;
import com.example.gateway.runtime.mapper.CollectTaskMapper;
import com.example.gateway.storage.mapper.CollectLogMapper;
import com.example.gateway.storage.mapper.PointValueMapper;
import com.example.gateway.web.controller.AdminPageController;
import com.example.gateway.web.controller.DeviceController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest({DeviceController.class, AdminPageController.class})
class DeviceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DeviceService deviceService;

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
    void createsDevice() throws Exception {
        Device device = new Device();
        device.setId(1L);
        device.setName("boiler-1");
        given(deviceService.createDevice(any(DeviceCreateRequest.class))).willReturn(device);

        mockMvc.perform(post("/api/devices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  \"name\": \"boiler-1\",
                                  \"protocolType\": \"MODBUS\",
                                  \"connectionConfig\": \"{\\\"host\\\":\\\"192.168.1.10\\\"}\"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("boiler-1"));
    }

    @Test
    void rendersDashboardPage() throws Exception {
        mockMvc.perform(get("/admin"))
                .andExpect(status().isOk())
                .andExpect(view().name("dashboard"));
    }
}
