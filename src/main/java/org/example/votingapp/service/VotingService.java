package org.example.votingapp.service;

import lombok.RequiredArgsConstructor;
import org.example.votingapp.dto.MultiVoteRequest;
import org.example.votingapp.dto.VoteRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VotingService {

    private final VotingTransactionalService transactionalService;

    public void vote(VoteRequest request) {
        transactionalService.voteInternal(
                request.getVoterId(),
                request.getElectionId(),
                List.of(request.getOptionId())
        );
    }

    public void voteMultiple(MultiVoteRequest request) {
        transactionalService.voteInternal(
                request.getVoterId(),
                request.getElectionId(),
                request.getOptionIds()
        );
    }
}
