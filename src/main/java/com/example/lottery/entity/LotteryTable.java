package com.example.lottery.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "lottery_table")
public class LotteryTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    private String lottername;
    private String drawdate;
    private String winnumber;

    public LotteryTable(){}

    public LotteryTable(String name, String drawdate, String win) {
        this.lottername = name;
        this.drawdate = drawdate;
        this.winnumber = win;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLottername() {
        return lottername;
    }

    public void setLottername(String lottername) {
        this.lottername = lottername;
    }

    public String getDrawdate() {
        return drawdate;
    }

    public void setDrawdate(String drawdate) {
        this.drawdate = drawdate;
    }

    public String getWinnumber() {
        return winnumber;
    }

    public void setWinnumber(String winnumber) {
        this.winnumber = winnumber;
    }







}