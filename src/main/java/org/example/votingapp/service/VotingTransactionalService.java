package org.example.votingapp.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.votingapp.model.Option;
import org.example.votingapp.model.Vote;
import org.example.votingapp.model.Voter;
import org.example.votingapp.repository.ElectionRepository;
import org.example.votingapp.repository.OptionRepository;
import org.example.votingapp.repository.VoteRepository;
import org.example.votingapp.repository.VoterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VotingTransactionalService {

    private final VoteRepository voteRepository;
    private final VoterRepository voterRepository;
    private final ElectionRepository electionRepository;
    private final OptionRepository optionRepository;

    @Transactional
    public void voteInternal(Long voterId, Long electionId, List<Long> optionIds) {

        Voter voter = voterRepository.findById(voterId)
                .orElseThrow(() -> new EntityNotFoundException("Voter not found"));

        if (voter.isBlocked()) {
            throw new IllegalStateException("Voter is blocked");
        }

        electionRepository.findById(electionId)
                .orElseThrow(() -> new EntityNotFoundException("Election not found"));

        for (Long optionId : optionIds) {
            Option option = optionRepository.findById(optionId)
                    .orElseThrow(() -> new EntityNotFoundException("Option not found: " + optionId));

            if (!option.getElection().getId().equals(electionId)) {
                throw new IllegalArgumentException("Option " + optionId + " does not belong to election");
            }

            if (voteRepository.existsByVoterIdAndElectionIdAndOptionId(voterId, electionId, optionId)) {
                throw new IllegalStateException(
                        "Voter has already voted for option " + optionId + " in this election");
            }

            Vote vote = new Vote();
            vote.setVoterId(voterId);
            vote.setElectionId(electionId);
            vote.setOptionId(optionId);

            voteRepository.save(vote);
        }
    }
}
