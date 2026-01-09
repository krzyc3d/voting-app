package org.example.votingapp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OptionRequest {

    @NotBlank(message = "Option name cannot be blank")
    private String name;
}
