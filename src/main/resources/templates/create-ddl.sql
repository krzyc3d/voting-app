CREATE TABLE IF NOT EXISTS voters (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    blocked BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS elections (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS options (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    election_id INT NOT NULL,
    CONSTRAINT fk_election
    FOREIGN KEY (election_id)
    REFERENCES elections(id)
    ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS votes (
    id SERIAL PRIMARY KEY,
    voter_id INT NOT NULL,
    election_id INT NOT NULL,
    option_id INT NOT NULL,
    CONSTRAINT fk_voter
    FOREIGN KEY (voter_id)
    REFERENCES voters(id)
    ON DELETE CASCADE,
    CONSTRAINT fk_vote_election
    FOREIGN KEY (election_id)
    REFERENCES elections(id)
    ON DELETE CASCADE,
    CONSTRAINT fk_option
    FOREIGN KEY (option_id)
    REFERENCES options(id)
    ON DELETE CASCADE,
    CONSTRAINT unique_vote
    UNIQUE(voter_id, election_id, option_id)
);