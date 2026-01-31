package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.dao.TeamDAO;
import com.edutech.progressive.entity.Team;
import com.edutech.progressive.service.TeamService;

public class TeamServiceImplJdbc implements TeamService  {

    private TeamDAO teamDAO;
    @Override
    public List<Team> getAllTeams() {
        List<Team> list = new ArrayList<>();
        return list;
    }

    @Override
    public int addTeam(Team team) {
        return -1;
    }

    @Override
    public List<Team> getAllTeamsSortedByName() {
        List<Team> list = new ArrayList<>();
        return list;
    }

    @Override
    public Team getTeamById(int teamId){
        return null;
    }

    @Override
    public void updateTeam(Team team){
        
    }

    @Override
    public void deleteTeam(int teamId){
        
    }

}