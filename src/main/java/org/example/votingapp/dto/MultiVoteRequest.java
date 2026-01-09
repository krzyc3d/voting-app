package org.example.votingapp.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class MultiVoteRequest {

    @NotNull(message = "Voter ID is required")
    private Long voterId;

    @NotNull(message = "Election ID is required")
    private Long electionId;

    @NotEmpty(message = "Options list cannot be empty")
    private List<@NotNull(message = "Option ID cannot be null") Long> optionIds;
}