package com.sentura.news;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class NewsApiTest {

    @Autowired
    MockMvc mvc;

    @Test
    void crudFlow() throws Exception {
        mvc.perform(post("/api/news").contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"T\",\"content\":\"C\"}")).andExpect(status().isCreated());
        mvc.perform(post("/api/news").contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"\",\"content\":\"C\"}")).andExpect(status().isBadRequest());
        mvc.perform(get("/api/news")).andExpect(status().isOk());
        mvc.perform(get("/api/news/1")).andExpect(status().isOk());
        mvc.perform(put("/api/news/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"New\",\"content\":\"C\",\"author\":\"A\"}")).andExpect(status().isOk());
        mvc.perform(delete("/api/news/1")).andExpect(status().isNoContent());
        mvc.perform(get("/api/news/1")).andExpect(status().isNotFound());
        mvc.perform(delete("/api/news/999")).andExpect(status().isNotFound());
    }
}
