package com.example.loldata.Service;

import com.example.loldata.DTO.LeagueEntryDTO;
import com.example.loldata.DTO.SummonerDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import java.util.List;


@Service
public class RiotApiService {


    private final RestClient restClient;
    private final String apiKey;
    private final String accountUrl;



    public RiotApiService(@Value("${riot.api.base-url}") String accountUrl, @Value("${riot.api.key}") String apiKey) {
        this.accountUrl = accountUrl;
        this.apiKey = apiKey;

        this.restClient = RestClient.builder()
                .defaultHeader("X-Riot-Token", apiKey)
                .build();
    }

    public String getPuiid(String name, String tag){

        SummonerDTO summonerDTO =  restClient.get().uri(accountUrl+"/riot/account/v1/accounts/by-riot-id/{name}/{tag}", name, tag)
                .retrieve()
                .body(SummonerDTO.class);
        return summonerDTO.getPuuid();
    }

    public SummonerDTO getSummoner(String puuid){
        return   restClient.get().uri(accountUrl+"/riot/account/v1/accounts/by-puuid/{puuid}", puuid)
                .retrieve()
                .body(SummonerDTO.class);
    }

    public List<LeagueEntryDTO> getPlayerRank(String puuid) {
        String url = "https://euw1.api.riotgames.com/lol/league/v4/entries/by-puuid/" + puuid;

        return restClient.get()
                .uri(url)
                .retrieve()
                .body(new ParameterizedTypeReference<List<LeagueEntryDTO>>() {});
    }

}