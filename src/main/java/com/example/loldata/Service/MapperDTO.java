package com.example.loldata.Service;

import com.example.loldata.DTO.RankHistoryDTO;
import com.example.loldata.DTO.SummonerDTO;
import com.example.loldata.Model.RankHistory;
import com.example.loldata.Model.TrackedSummoner;

import java.util.List;
import java.util.stream.Collectors;

public class MapperDTO {

    public SummonerDTO mapToDTO(TrackedSummoner entity) {
        SummonerDTO dto = new SummonerDTO();
        dto.setPuuid(entity.getPuuid());
        dto.setGameName(entity.getGameName());
        dto.setTagLine(entity.getTagLine());

        // Trasformiamo la lista di Entity RankHistory in una lista di DTO
        if (entity.getRankHistories() != null) {
            List<RankHistoryDTO> historyDTOs = entity.getRankHistories().stream()
                    .map(this::mapRankToDTO) // Usiamo il metodo sotto per ogni elemento
                    .collect(Collectors.toList());
            dto.setRankHistories(historyDTOs);
        }

        return dto;
    }

    public RankHistoryDTO mapRankToDTO(RankHistory entity) {
        RankHistoryDTO dto = new RankHistoryDTO();
        dto.setTier(entity.getTier());
        dto.setRank(entity.getRank());
        dto.setLeaguePoints(entity.getLeaguePoints());
        dto.setCheckedAt(entity.getCheckedAt());
        return dto;
    }
}
