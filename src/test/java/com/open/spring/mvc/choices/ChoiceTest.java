package com.open.spring.mvc.choices;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ChoiceTest {

    @Test
    void aNewChoiceHasNoVotes() {
        Choice choice = new Choice("Video calls");

        assertEquals("Video calls", choice.getName());
        assertEquals(0, choice.getUp());
        assertEquals(0, choice.getDown());
    }

    @Test
    void aVoteChangesOnlyTheChoiceItWasCalledOn() {
        Choice calls = new Choice("Video calls");
        Choice messages = new Choice("Messages");

        calls.voteUp();
        calls.voteUp();
        calls.voteDown();

        assertEquals(2, calls.getUp());
        assertEquals(1, calls.getDown());
        assertEquals(0, messages.getUp());
        assertEquals(0, messages.getDown());
    }
}
