package com.assessment.javaapi.controller;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class UserAddressApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void managesUsers() throws Exception {
        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "firstName": "Jamie",
                                  "lastName": "Rivera",
                                  "email": "jamie.rivera@example.com"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string(HttpHeaders.LOCATION, "/api/users/4"))
                .andExpect(jsonPath("$.id").value(4))
                .andExpect(jsonPath("$.email").value("jamie.rivera@example.com"));

        mockMvc.perform(put("/api/users/4")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "firstName": "Jamie",
                                  "lastName": "Chen",
                                  "email": "jamie.chen@example.com"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Chen"))
                .andExpect(jsonPath("$.email").value("jamie.chen@example.com"));
    }

    @Test
    void managesAddressesForAUser() throws Exception {
        mockMvc.perform(get("/api/addresses/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));

        mockMvc.perform(post("/api/addresses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "userId": 1,
                                  "addressLine1": "123 Main Street",
                                  "addressLine2": "Unit 5B",
                                  "zipCode": "10001"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string(HttpHeaders.LOCATION, "/api/addresses/4"))
                .andExpect(jsonPath("$.id").value(4))
                .andExpect(jsonPath("$.userId").value(1));

        mockMvc.perform(put("/api/addresses/4")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "userId": 2,
                                  "addressLine1": "500 Updated Avenue",
                                  "addressLine2": "",
                                  "zipCode": "90210"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(2))
                .andExpect(jsonPath("$.addressLine1").value("500 Updated Avenue"));

        mockMvc.perform(delete("/api/addresses/4"))
                .andExpect(status().isNoContent());
    }

    @Test
    void returnsNotFoundForMissingResources() throws Exception {
        mockMvc.perform(get("/api/addresses/user/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("User with id 999 was not found"));
    }
}
