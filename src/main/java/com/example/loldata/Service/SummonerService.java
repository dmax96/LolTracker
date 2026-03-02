package com.example.loldata.Service;

import com.example.loldata.DTO.LeagueEntryDTO;
import com.example.loldata.DTO.RankHistoryDTO;
import com.example.loldata.DTO.SummonerDTO;
import com.example.loldata.Model.RankHistory;
import com.example.loldata.Model.TrackedSummoner;
import com.example.loldata.Repository.RankHistoryRepository;
import com.example.loldata.Repository.TrackedSummonerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SummonerService {
    @Autowired
    private RiotApiService riotApiService;
    private MapperDTO mapper = new MapperDTO();

    @Autowired
    private TrackedSummonerRepository summonerRepository;
    @Autowired
    private RankHistoryRepository rankHistoryRepository;

    public SummonerDTO saveSummonerByRiotId(String name, String tag){
        String puuid = riotApiService.getPuiid(name, tag);
        SummonerDTO dto = riotApiService.getSummoner(puuid);

        // 2. Cerco nel DB
        Optional<TrackedSummoner> existingSummoner = summonerRepository.findByPuuid(dto.getPuuid());

        // 3. Logica condizionale
        if (existingSummoner.isPresent()) {
            System.out.println("Giocatore già presente nel DB.");
            return saveRank(existingSummoner.get());
            // Ritorno quello che ho trovato
        } else {
            // Se non c'è, lo creo
            TrackedSummoner newSummoner = new TrackedSummoner();
            newSummoner.setPuuid(dto.getPuuid());
            newSummoner.setGameName(dto.getGameName());
            newSummoner.setTagLine(dto.getTagLine());

            System.out.println("Salvataggio nuovo summoner...");
            summonerRepository.save(newSummoner);
            return saveRank(newSummoner);
            // Salvo e ritorno il nuovo
        }
    }

    public SummonerDTO saveRank(TrackedSummoner summoner){
        List<LeagueEntryDTO> summonerRank = riotApiService.getPlayerRank(summoner.getPuuid());
        for (LeagueEntryDTO leagueEntryDTO : summonerRank){
            if(leagueEntryDTO.getQueueType().equals("RANKED_SOLO_5x5")){
                RankHistory rank = new RankHistory();
                rank.setRank(leagueEntryDTO.getRank());
                rank.setLeaguePoints(leagueEntryDTO.getLeaguePoints());
                rank.setTier(leagueEntryDTO.getTier());

                rank.setSummoner(summoner);

                rankHistoryRepository.save(rank);
                RankHistoryDTO rankHistoryDto = mapper.mapRankToDTO(rank);
                SummonerDTO summonerDTO = mapper.mapToDTO(summoner);
                summonerDTO.getRankHistories().add(rankHistoryDto);
                System.out.println("Rank salvato per " + summoner.getGameName() + ": " + leagueEntryDTO.getTier() + " " + leagueEntryDTO.getRank());
                return summonerDTO;
            }
        }
        return null;
    }

    public boolean deleteSummoner(String puuid){
        Optional<TrackedSummoner> existingSummoner = summonerRepository.findByPuuid(puuid);
        if (existingSummoner.isPresent()) {
            summonerRepository.delete(existingSummoner.get());
            return true;
        }
        else
            return false;
    }

}

