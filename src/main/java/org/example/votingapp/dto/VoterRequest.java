package org.example.votingapp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VoterRequest {

    @NotBlank(message = "Voter name cannot be blank")
    private String name;
}
