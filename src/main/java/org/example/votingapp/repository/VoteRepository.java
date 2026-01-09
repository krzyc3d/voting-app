package org.example.votingapp.repository;

import org.example.votingapp.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    boolean existsByVoterIdAndElectionIdAndOptionId(Long voterId, Long electionId, Long optionId);
}