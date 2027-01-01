package com.open.spring.mvc.choices;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class ChoiceApiControllerTest {

    private final ChoiceJpaRepository repository = mock(ChoiceJpaRepository.class);
    private final MockMvc api = MockMvcBuilders.standaloneSetup(new ChoiceApiController(repository)).build();

    @BeforeEach
    void saveReturnsWhatItWasGiven() {
        when(repository.save(any(Choice.class))).thenAnswer(call -> call.getArgument(0));
    }

    @Test
    void countIsTheNumberOfChoices() throws Exception {
        when(repository.count()).thenReturn(5L);

        api.perform(get("/api/choices/count")).andExpect(status().isOk()).andExpect(jsonPath("$.count").value(5));
    }

    @Test
    void listShowsEachChoiceWithItsVotes() throws Exception {
        when(repository.findAll()).thenReturn(List.of(new Choice("Messages"), new Choice("Video calls")));

        api.perform(get("/api/choices")).andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[1].name").value("Video calls"))
                .andExpect(jsonPath("$[1].up").value(0))
                .andExpect(jsonPath("$[1].down").value(0));
    }

    @Test
    void aVoteIsSavedAndSentBack() throws Exception {
        Choice calls = new Choice("Video calls");
        when(repository.findById(7L)).thenReturn(Optional.of(calls));

        api.perform(put("/api/choices/up/7")).andExpect(status().isOk()).andExpect(jsonPath("$.up").value(1));
        api.perform(put("/api/choices/down/7")).andExpect(status().isOk()).andExpect(jsonPath("$.down").value(1));
        api.perform(get("/api/choices/7")).andExpect(status().isOk())
                .andExpect(jsonPath("$.up").value(1)).andExpect(jsonPath("$.down").value(1));

        verify(repository, org.mockito.Mockito.times(2)).save(calls);
    }

    @Test
    void anIdThatIsNotThereIs404AndSavesNothing() throws Exception {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        api.perform(get("/api/choices/99")).andExpect(status().isNotFound());
        api.perform(put("/api/choices/up/99")).andExpect(status().isNotFound());
        api.perform(put("/api/choices/down/99")).andExpect(status().isNotFound());

        verify(repository, never()).save(any(Choice.class));
    }
}
