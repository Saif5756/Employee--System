package com.Seif.Employee.System.Controllers;

import com.Seif.Employee.System.Services.KeycloakTokenServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeControllerIntegrationTest {

    private static final String AUTHORIZATION_HEADER = "Authorization";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private KeycloakTokenServices keycloakTokenServices;


    private String getAccessToken() {
        return "Bearer " + keycloakTokenServices.getAccessToken();
    }


    @Test
    void shouldGetAllEmployees() throws Exception {

        mockMvc.perform(
                        get("/api/employees")
                                .header(
                                        AUTHORIZATION_HEADER,
                                        getAccessToken()
                                )
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk());
    }


    @Test
    void shouldGetEmployeeById() throws Exception {

        mockMvc.perform(
                        get("/api/employees/1")
                                .header(
                                        AUTHORIZATION_HEADER,
                                        getAccessToken()
                                )
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk());
    }


    @Test
    void shouldCreateEmployee() throws Exception {

        String employeeJson = """
                {
                    "firstName": "Integration",
                    "lastName": "Test",
                    "email": "integration.test@example.com",
                    "gender": "Male",
                    "age": 25,
                    "departmentId": 2,
                    "salary": 10000
                }
                """;

        mockMvc.perform(
                        post("/api/employees")
                                .header(
                                        AUTHORIZATION_HEADER,
                                        getAccessToken()
                                )
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(employeeJson)
                )
                .andExpect(status().is2xxSuccessful());
    }


    @Test
    void shouldUpdateEmployee() throws Exception {

        String employeeJson = """
                {
                    "firstName": "Updated",
                    "lastName": "Employee",
                    "email": "updated.employee@example.com",
                    "gender": "Male",
                    "age": 25,
                    "departmentId": 2,
                    "salary": 12000
                }
                """;

        mockMvc.perform(
                        put("/api/employees/1")
                                .header(
                                        AUTHORIZATION_HEADER,
                                        getAccessToken()
                                )
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(employeeJson)
                )
                .andExpect(status().is2xxSuccessful());
    }


    @Test
    void shouldDeleteEmployee() throws Exception {

        mockMvc.perform(
                        delete("/api/employees/9")
                                .header(
                                        AUTHORIZATION_HEADER,
                                        getAccessToken()
                                )
                )
                .andExpect(status().is2xxSuccessful());
    }
}

