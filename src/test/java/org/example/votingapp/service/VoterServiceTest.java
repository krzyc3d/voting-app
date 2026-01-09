package org.example.votingapp.service;

import org.example.votingapp.model.Voter;
import org.example.votingapp.repository.VoterRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VoterServiceTest {

    @Mock
    private VoterRepository voterRepository;

    @InjectMocks
    private VoterService voterService;

    @Test
    void create_shouldReturnSavedVoter() {
        Voter voter = new Voter();
        voter.setName("John");

        when(voterRepository.save(any(Voter.class))).thenAnswer(i -> i.getArgument(0));

        Voter saved = voterService.create("John");

        assertNotNull(saved);
        assertEquals("John", saved.getName());
        assertFalse(saved.isBlocked());
    }

    @Test
    void block_shouldSetBlockedTrue() {
        Voter voter = new Voter();
        voter.setBlocked(false);
        voter.setId(1L);

        when(voterRepository.findById(1L)).thenReturn(Optional.of(voter));

        voterService.block(1L);

        assertTrue(voter.isBlocked());
    }

    @Test
    void unblock_shouldSetBlockedFalse() {
        Voter voter = new Voter();
        voter.setBlocked(true);
        voter.setId(1L);

        when(voterRepository.findById(1L)).thenReturn(Optional.of(voter));

        voterService.unblock(1L);

        assertFalse(voter.isBlocked());
    }
}
