package com.example.lottery.services;

import com.example.lottery.entity.LotteryTable;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import com.example.lottery.repo.LotteryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.io.IOException;

@Service
public class LotteryService {

    @Autowired
    private LotteryRepo lotterrposi;

    public LotteryService(LotteryRepo lotterrposi) {
        this.lotterrposi = lotterrposi;
    }

    public void lotterselect() throws IOException {
        String url = "https://www.dlb.lk/";
        Document doc = Jsoup.connect(url).get();

        Elements rows = doc.select(".lottery_n_d");

        for (Element row : rows) {

            String lotteryName = row.select(".lottery_name").text();
            String drawDate = row.select(".draw_date").text();
            String winNumber = row.select(".win_number").text();

            if (!lotteryName.isEmpty()) {
                LotteryTable result = new LotteryTable(lotteryName, drawDate, winNumber);
                lotterrposi.save(result);
                System.out.println("Lottery saved in database: " + lotteryName);
            } else {
                System.out.println("Lottery not found!!");
            }


        }
    }
}
