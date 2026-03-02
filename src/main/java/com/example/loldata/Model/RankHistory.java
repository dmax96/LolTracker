package com.example.loldata.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class RankHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String tier;
    private String rank;
    private int leaguePoints;

    private LocalDate checkedAt;
    @ManyToOne
    @JoinColumn(name = "trackedSummoner_id")
    private TrackedSummoner summoner;
}
