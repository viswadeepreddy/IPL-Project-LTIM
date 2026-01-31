package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.edutech.progressive.dao.CricketerDAO;
import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;

public class CricketerServiceImplJdbc implements CricketerService  {

    private CricketerDAO cricketerDAO;
    

    public CricketerServiceImplJdbc(CricketerDAO cricketerDAO) {
        this.cricketerDAO = cricketerDAO;
    }

    private List<Cricketer> cricketerlist = new ArrayList<>();

    @Override
    public List<Cricketer> getAllCricketers() {
        return cricketerlist;
    }

    @Override
    public Integer addCricketer(Cricketer cricketer) {
        return -1;
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience() {
        return cricketerlist;
    }

    @Override
    public void updateCricketer(Cricketer cricketer){

    }

    @Override
    public void deleteCricketer(int cricketerId){

    }

    public Cricketer getCricketerById(int cricketerId){
        return null;
    }

}