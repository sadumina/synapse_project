package com.example.lottery;

import com.example.lottery.services.LotteryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LotteryApplication implements CommandLineRunner {

	@Autowired
	private LotteryService service;

    public LotteryApplication(LotteryService service) {
        this.service = service;
    }

    public static void main(String[] args) {
		SpringApplication.run(LotteryApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		service.lotterselect();
	}
}
