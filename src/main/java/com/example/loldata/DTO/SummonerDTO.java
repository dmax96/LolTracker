package com.example.loldata.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class SummonerDTO {
    private String puuid;
    private String gameName;
    private String tagLine;

    private List<RankHistoryDTO> rankHistories;

    public SummonerDTO() {

    }

}
