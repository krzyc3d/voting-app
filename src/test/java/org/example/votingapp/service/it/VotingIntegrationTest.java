package org.example.votingapp.service.it;

import jakarta.transaction.Transactional;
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
import org.example.votingapp.service.VotingService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
@ActiveProfiles("e2e")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class VotingIntegrationTest {

    @Autowired
    private VoterRepository voterRepository;

    @Autowired
    private ElectionRepository electionRepository;

    @Autowired
    private OptionRepository optionRepository;

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private VotingService votingService;

    private Voter voter;
    private Election election;
    private Option option1;
    private Option option2;

    @BeforeAll
    void setUp() {
        voter = new Voter();
        voter.setName("Jan Kowalski");
        voter.setBlocked(false);
        voter = voterRepository.save(voter);

        election = new Election();
        election.setName("Wybory 2026");
        election = electionRepository.save(election);

        option1 = new Option();
        option1.setName("Kandydat A");
        option1.setElection(election);
        option1 = optionRepository.save(option1);

        option2 = new Option();
        option2.setName("Kandydat B");
        option2.setElection(election);
        option2 = optionRepository.save(option2);
    }

    @Test
    void singleVoteShouldWork() {
        VoteRequest request = new VoteRequest();
        request.setVoterId(voter.getId());
        request.setElectionId(election.getId());
        request.setOptionId(option1.getId());

        votingService.vote(request);

        List<Vote> votes = voteRepository.findAll();
        assertEquals(1, votes.size());
        assertEquals(option1.getId(), votes.getFirst().getOptionId());
    }

    @Test
    void multiVoteShouldWork() {
        MultiVoteRequest request = new MultiVoteRequest();
        request.setVoterId(voter.getId());
        request.setElectionId(election.getId());
        request.setOptionIds(List.of(option1.getId(), option2.getId()));

        votingService.voteMultiple(request);

        List<Vote> votes = voteRepository.findAll();
        assertEquals(2, votes.size());
        List<Long> optionIds = votes.stream().map(Vote::getOptionId).toList();
        assertTrue(optionIds.contains(option1.getId()));
        assertTrue(optionIds.contains(option2.getId()));
    }

    @Test
    void cannotVoteTwiceOnSameOption() {
        MultiVoteRequest request = new MultiVoteRequest();
        request.setVoterId(voter.getId());
        request.setElectionId(election.getId());
        request.setOptionIds(List.of(option1.getId()));

        votingService.voteMultiple(request);

        Exception exception = assertThrows(IllegalStateException.class,
                () -> votingService.voteMultiple(request));

        assertTrue(exception.getMessage().contains("Voter has already voted for option"));
    }

    @Test
    void blockedVoterCannotVote() {
        voter.setBlocked(true);
        voterRepository.save(voter);

        VoteRequest request = new VoteRequest();
        request.setVoterId(voter.getId());
        request.setElectionId(election.getId());
        request.setOptionId(option1.getId());

        Exception exception = assertThrows(IllegalStateException.class,
                () -> votingService.vote(request));

        assertEquals("Voter is blocked", exception.getMessage());
    }
}
