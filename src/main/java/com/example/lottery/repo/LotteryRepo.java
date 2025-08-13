package com.example.lottery.repo;

import com.example.lottery.entity.LotteryTable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LotteryRepo extends JpaRepository<LotteryTable,Integer> {


}
