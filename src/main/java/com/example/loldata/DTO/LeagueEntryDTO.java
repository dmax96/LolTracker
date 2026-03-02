package com.example.loldata.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class LeagueEntryDTO {
    String queueType;       // Ci serve per filtraque solo la "RANKED_SOLO_5x5"
    String tier;
    String rank;
    int leaguePoints;
}


