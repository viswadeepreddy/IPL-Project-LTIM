package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;

public class CricketerServiceImplArraylist implements CricketerService  {

    List<Cricketer> cricketerList = new ArrayList<>();
    

    @Override
    public List<Cricketer> getAllCricketers() {
        return cricketerList;
    }

    @Override
    public Integer addCricketer(Cricketer cricketer) {
       
       cricketerList.add(cricketer);
       return cricketerList.size();
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience() {
        
        Collections.sort(cricketerList);
        return cricketerList;
    }

    @Override
    public void emptyArrayList(){
        cricketerList.clear();
    }

}