package org.example.votingapp.service;

import org.example.votingapp.dto.MultiVoteRequest;
import org.example.votingapp.dto.VoteRequest;
import org.example.votingapp.model.Election;
import org.example.votingapp.model.Option;
import org.example.votingapp.model.Vote;
import org.example.votingapp.model.Voter;
import org.example.votingapp.repository.ElectionRepository;
import org.example.votingapp.repository.OptionRepository;
import org.example.votingapp.repository.VoteRepository;
import org.example.votingapp.repository.VoterRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VotingServiceTest {

    @Mock
    private VoteRepository voteRepository;

    @Mock
    private VoterRepository voterRepository;

    @Mock
    private ElectionRepository electionRepository;

    @Mock
    private OptionRepository optionRepository;

    @InjectMocks
    private VotingTransactionalService transactionalService; // transactional logic

    private VotingService votingService;

    @BeforeEach
    void setUp() {
        votingService = new VotingService(transactionalService);
    }

    @Test
    void vote_shouldSaveSingleVote() {
        Voter voter = new Voter();
        voter.setId(1L);
        voter.setBlocked(false);

        Election election = new Election();
        election.setId(1L);

        Option option = new Option();
        option.setId(2L);
        option.setElection(election);

        VoteRequest request = new VoteRequest();
        request.setVoterId(1L);
        request.setElectionId(1L);
        request.setOptionId(2L);

        when(voterRepository.findById(1L)).thenReturn(Optional.of(voter));
        when(electionRepository.findById(1L)).thenReturn(Optional.of(election));
        when(optionRepository.findById(2L)).thenReturn(Optional.of(option));
        when(voteRepository.existsByVoterIdAndElectionIdAndOptionId(1L, 1L, 2L)).thenReturn(false);

        votingService.vote(request);

        verify(voteRepository, times(1)).save(any(Vote.class));
    }

    @Test
    void voteMultiple_shouldSaveMultipleVotes() {
        Voter voter = new Voter();
        voter.setId(1L);
        voter.setBlocked(false);

        Election election = new Election();
        election.setId(1L);

        Option option1 = new Option();
        option1.setId(2L);
        option1.setElection(election);

        Option option2 = new Option();
        option2.setId(3L);
        option2.setElection(election);

        MultiVoteRequest request = new MultiVoteRequest();
        request.setVoterId(1L);
        request.setElectionId(1L);
        request.setOptionIds(List.of(2L, 3L));

        when(voterRepository.findById(1L)).thenReturn(Optional.of(voter));
        when(electionRepository.findById(1L)).thenReturn(Optional.of(election));
        when(optionRepository.findById(2L)).thenReturn(Optional.of(option1));
        when(optionRepository.findById(3L)).thenReturn(Optional.of(option2));
        when(voteRepository.existsByVoterIdAndElectionIdAndOptionId(1L, 1L, 2L)).thenReturn(false);
        when(voteRepository.existsByVoterIdAndElectionIdAndOptionId(1L, 1L, 3L)).thenReturn(false);

        votingService.voteMultiple(request);

        verify(voteRepository, times(2)).save(any(Vote.class));
    }

    @Test
    void vote_shouldThrow_whenVoterBlocked() {
        Voter voter = new Voter();
        voter.setId(1L);
        voter.setBlocked(true);

        VoteRequest request = new VoteRequest();
        request.setVoterId(1L);
        request.setElectionId(1L);
        request.setOptionId(2L);

        when(voterRepository.findById(1L)).thenReturn(Optional.of(voter));

        Exception exception = assertThrows(IllegalStateException.class,
                () -> votingService.vote(request));

        assertEquals("Voter is blocked", exception.getMessage());
    }

    @Test
    void voteMultiple_shouldThrow_whenOptionAlreadyVoted() {
        Voter voter = new Voter();
        voter.setId(1L);
        voter.setBlocked(false);

        Election election = new Election();
        election.setId(1L);

        Option option1 = new Option();
        option1.setId(2L);
        option1.setElection(election);

        MultiVoteRequest request = new MultiVoteRequest();
        request.setVoterId(1L);
        request.setElectionId(1L);
        request.setOptionIds(List.of(2L));

        when(voterRepository.findById(1L)).thenReturn(Optional.of(voter));
        when(electionRepository.findById(1L)).thenReturn(Optional.of(election));
        when(optionRepository.findById(2L)).thenReturn(Optional.of(option1));
        when(voteRepository.existsByVoterIdAndElectionIdAndOptionId(1L, 1L, 2L)).thenReturn(true);

        Exception exception = assertThrows(IllegalStateException.class,
                () -> votingService.voteMultiple(request));

        assertEquals("Voter has already voted for option 2 in this election", exception.getMessage());
    }

}
