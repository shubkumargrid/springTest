package com.example.demo123.controller;

import com.example.demo123.exception.GlobalExceptionHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class EmployeeControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        GlobalExceptionHandler exceptionHandler = new GlobalExceptionHandler();
        EmployeeController controller = new EmployeeController(exceptionHandler);

        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(exceptionHandler)
                .build();
    }

    @Test
    void getEmployee_returnsDefaultEmployeeList() throws Exception {
        mockMvc.perform(get("/api/employee"))
                .andExpect(status().isOk())
                .andExpect(content().json("[\"emp1\"]"));
    }

    @Test
    void addEmployee_withValidPayload_returnsEmployeeList() throws Exception {
        String requestBody = """
                {
                  "name": "employee1",
                  "id": 101
                }
                """;

        mockMvc.perform(post("/api/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("employee1"))
                .andExpect(jsonPath("$[0].id").value(101));
    }

    @Test
    void addEmployee_withInvalidName_returnsBadRequest() throws Exception {
        String invalidRequestBody = """
                {
                  "name": "emp",
                  "id": 101
                }
                """;

        mockMvc.perform(post("/api/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").value("Size should be less than 12 and more than 6 char"));
    }
}
