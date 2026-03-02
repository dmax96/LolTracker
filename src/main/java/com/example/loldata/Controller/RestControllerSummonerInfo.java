package com.example.loldata.Controller;

import com.example.loldata.DTO.LeagueEntryDTO;
import com.example.loldata.DTO.SummonerDTO;
import com.example.loldata.Model.TrackedSummoner;
import com.example.loldata.Service.RiotApiService;
import com.example.loldata.Service.SummonerService;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/summoner")
public class RestControllerSummonerInfo {

    private final RiotApiService riotApiService;

    private final SummonerService summonerService;

    public RestControllerSummonerInfo(RiotApiService riotApiService,  SummonerService summonerService) {
        this.riotApiService = riotApiService;
        this.summonerService = summonerService;
    }

    @PostMapping("/getPuiid")
    public SummonerDTO testRiot(@RequestParam String name, @RequestParam String tag) {

        System.out.println(name);
        System.out.println(tag);
        String puiid = riotApiService.getPuiid(name, tag);
        return riotApiService.getSummoner(puiid);
    }

    @PostMapping("/add")
    public ResponseEntity<SummonerDTO> addSummoner(@RequestParam String name, @RequestParam String tag){
        SummonerDTO saved = summonerService.saveSummonerByRiotId(name, tag);
        return ResponseEntity.ok(saved);
    }



    @DeleteMapping("/delete")
    public String deleteSummoner(@RequestParam String name, @RequestParam String tag){
        String puuid = riotApiService.getPuiid(name, tag);
        boolean result = summonerService.deleteSummoner(puuid);
        if (result) {
            return "deleted";
        }else  {
            return "error";
        }

    }

}
