package org.example.votingapp.service;

import lombok.RequiredArgsConstructor;
import org.example.votingapp.model.Voter;
import org.example.votingapp.repository.VoterRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VoterService {

    private final VoterRepository voterRepository;

    public Voter create(String name) {
        Voter voter = new Voter();
        voter.setName(name);
        voter.setBlocked(false);
        return voterRepository.save(voter);
    }

    public void block(Long id) {
        Voter voter = voterRepository.findById(id).orElseThrow();
        voter.setBlocked(true);
    }

    public void unblock(Long id) {
        Voter voter = voterRepository.findById(id).orElseThrow();
        voter.setBlocked(false);
    }
}
