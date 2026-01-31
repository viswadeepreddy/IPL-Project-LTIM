package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.edutech.progressive.entity.Team;
import com.edutech.progressive.service.TeamService;

public class TeamServiceImplArraylist implements TeamService  {

    List<Team> teamList = new ArrayList<>();
    

    @Override
    public List<Team> getAllTeams() {
       return teamList;
    }

    @Override
    public int addTeam(Team team) {
       // team.setTeamId(idCounter++);
        teamList.add(team);
        return teamList.size();
    }

    @Override
    public List<Team> getAllTeamsSortedByName() {
        Collections.sort(teamList);
        return teamList;
    }

    @Override
    public void emptyArrayList(){
        teamList.clear();
    }

}