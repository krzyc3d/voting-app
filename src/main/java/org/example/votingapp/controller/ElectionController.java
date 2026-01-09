package org.example.votingapp.controller;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.votingapp.dto.OptionRequest;
import org.example.votingapp.dto.OptionsRequest;
import org.example.votingapp.model.Election;
import org.example.votingapp.model.Option;
import org.example.votingapp.repository.ElectionRepository;
import org.example.votingapp.repository.OptionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/elections")
@RequiredArgsConstructor
public class ElectionController {

    private final ElectionRepository electionRepository;
    private final OptionRepository optionRepository;

    @PostMapping("/{id}/option")
    public Option addOption(
            @PathVariable Long id,
            @Valid @RequestBody OptionRequest request) {

        Election election = electionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Election not found"));

        Option option = new Option();
        option.setName(request.getName());
        option.setElection(election);

        return optionRepository.save(option);
    }

    @PostMapping("/options")
    public List<Option> addOptions(@Valid @RequestBody OptionsRequest request) {

        Election election = electionRepository.findById(request.getElectionId())
                .orElseThrow(() -> new EntityNotFoundException("Election not found"));

        List<Option> options = request.getNames().stream().map(name -> {
            Option option = new Option();
            option.setName(name);
            option.setElection(election);
            return option;
        }).toList();

        return optionRepository.saveAll(options);
    }
}

