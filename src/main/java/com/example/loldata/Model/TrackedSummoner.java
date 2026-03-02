package com.example.loldata.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
public class TrackedSummoner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    //id_summoner univoco preso dalle API;
    @Column(unique = true)
    private String puuid;

    private String gameName;
    private String tagLine;
    private String region;

    @OneToMany(mappedBy = "summoner", cascade = CascadeType.ALL)
    private List<RankHistory> rankHistories = new ArrayList<>();

    public TrackedSummoner() {

    }
}
