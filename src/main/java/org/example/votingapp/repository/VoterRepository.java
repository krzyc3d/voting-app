package org.example.votingapp.repository;

import org.example.votingapp.model.Voter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoterRepository extends JpaRepository<Voter, Long> {}