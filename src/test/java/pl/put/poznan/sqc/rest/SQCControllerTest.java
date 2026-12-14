package pl.put.poznan.sqc.rest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class SQCControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new SQCController())
                .build();
    }

    @Test
    void zwracaPustaListeDlaPoprawnychKrokow() throws Exception {
        String json = "{"
                + "\"aktorzy\":[\"Bibliotekarz\"],"
                + "\"aktorSystemowy\":\"System\","
                + "\"kroki\":["
                + "{\"tekst\":\"Bibliotekarz dodaje ksiazke.\"},"
                + "{\"tekst\":\"System wyswietla formularz.\"}"
                + "]}";

        mockMvc.perform(post("/api/kroki/bez-aktora")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void zwracaKrokiBezAktora() throws Exception {
        String json = "{"
                + "\"aktorzy\":[\"Bibliotekarz\"],"
                + "\"aktorSystemowy\":\"System\","
                + "\"kroki\":["
                + "{\"tekst\":\"Wyswietla sie formularz.\"},"
                + "{\"tekst\":\"System zapisuje dane.\"}"
                + "]}";

        mockMvc.perform(post("/api/kroki/bez-aktora")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(content().json(
                        "[\"Wyswietla sie formularz.\"]"));
    }

    @Test
    void zwracaZagniezdzoneKrokiBezAktora() throws Exception {
        String json = "{"
                + "\"aktorzy\":[\"Bibliotekarz\"],"
                + "\"aktorSystemowy\":\"System\","
                + "\"kroki\":["
                + "{\"tekst\":\"IF: Bibliotekarz podaje dane.\","
                + "\"podkroki\":["
                + "{\"tekst\":\"Zapisano dane.\"}"
                + "]}"
                + "]}";

        mockMvc.perform(post("/api/kroki/bez-aktora")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(content().json(
                        "[\"Zapisano dane.\"]"));
    }

    @Test
    void zwracaLiczbeKrokowZeSlowamiKluczowymi() throws Exception {
        String json = "{"
                + "\"aktorzy\":[\"Bibliotekarz\"],"
                + "\"aktorSystemowy\":\"System\","
                + "\"kroki\":["
                + "{\"tekst\":\"IF: Bibliotekarz podaje dane.\","
                + "\"podkroki\":["
                + "{\"tekst\":\"FOR EACH egzemplarz:\"}"
                + "]},"
                + "{\"tekst\":\"System zapisuje dane.\"}"
                + "]}";

        mockMvc.perform(post("/api/kroki/slowa-kluczowe")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(content().json(
                        "{\"liczbaKrokowZeSlowamiKluczowymi\":2}"));
    }

    @Test
    void zwracaZeroDlaScenariuszaBezSlowKluczowych() throws Exception {
        String json = "{"
                + "\"aktorzy\":[\"Bibliotekarz\"],"
                + "\"aktorSystemowy\":\"System\","
                + "\"kroki\":["
                + "{\"tekst\":\"Bibliotekarz dodaje ksiazke.\"},"
                + "{\"tekst\":\"System wyswietla formularz.\"}"
                + "]}";

        mockMvc.perform(post("/api/kroki/slowa-kluczowe")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(content().json(
                        "{\"liczbaKrokowZeSlowamiKluczowymi\":0}"));
    }
    
    @Test
    void zwracaLiczbeWszystkichKrokow() throws Exception {
        String json = "{"
                + "\"aktorzy\":[\"Bibliotekarz\"],"
                + "\"aktorSystemowy\":\"System\","
                + "\"kroki\":["
                + "{\"tekst\":\"Bibliotekarz dodaje ksiazke.\"},"
                + "{\"tekst\":\"IF: Bibliotekarz dodaje egzemplarze.\","
                + "\"podkroki\":["
                + "{\"tekst\":\"System zapisuje dane.\"}"
                + "]}"
                + "]}";

        mockMvc.perform(post("/api/kroki/liczba")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"liczbaKrokow\":3}"));
    }
}
