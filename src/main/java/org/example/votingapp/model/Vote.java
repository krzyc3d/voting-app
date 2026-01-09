package org.example.votingapp.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "votes",
        uniqueConstraints = @UniqueConstraint(columnNames = {"voter_id", "election_id", "option_id"}))
public class Vote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long voterId;

    private Long electionId;

    private Long optionId;
}
