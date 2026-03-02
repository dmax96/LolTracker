package com.example.loldata.DTO;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RankHistoryDTO {
    private String tier;
    private String rank;
    private int leaguePoints;
    private LocalDate checkedAt;
}
