package org.example.votingapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OptionsRequest {

    @NotNull(message = "Election ID is required")
    private Long electionId;

    @NotEmpty(message = "Options list cannot be empty")
    private List<@NotBlank(message = "Option name cannot be blank") String> names;
}
