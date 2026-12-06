package com.movi.controller;

import com.movi.client.ollama.OllamaClient;
import com.movi.service.AiService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AiControllerTest {
    private final OllamaClient client = mock(OllamaClient.class);
    private final MockMvc mvc = MockMvcBuilders
            .standaloneSetup(new AiController(new AiService(client)))
            .build();

    @Test
    void returnsModelAnswer() throws Exception {
        when(client.chat("안녕")).thenReturn("반가워요");
        mvc.perform(post("/api/ai/ask").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"question":"안녕"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.answer").value("반가워요"));
    }

    @Test
    void rejectsBlankQuestionBeforeCallingModel() throws Exception {
        mvc.perform(post("/api/ai/ask").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"question":" "}
                                """))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(client);
    }
}
