package com.example.loldata.Repository;

import com.example.loldata.Model.TrackedSummoner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TrackedSummonerRepository extends JpaRepository<TrackedSummoner, Integer> {
    Optional<TrackedSummoner> findByPuuid(String puuid);
}
