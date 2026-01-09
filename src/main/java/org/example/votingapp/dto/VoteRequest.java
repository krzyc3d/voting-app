package org.example.votingapp.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VoteRequest {

    @NotNull(message = "Voter ID is required")
    private Long voterId;

    @NotNull(message = "Election ID is required")
    private Long electionId;

    @NotNull(message = "Option ID is required")
    private Long optionId;
}
