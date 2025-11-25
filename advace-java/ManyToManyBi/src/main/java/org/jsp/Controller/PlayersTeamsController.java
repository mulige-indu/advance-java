package org.jsp.Controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.PlayersTeamsDao;
import org.jsp.dto.Players;
import org.jsp.dto.Teams;

public class PlayersTeamsController {
	public static void main(String[] args) {
		PlayersTeamsDao dao=new PlayersTeamsDao();
		
		Players player1=new Players();
		player1.setName("indu");
		Players player2=new Players();
		player2.setName("sachin");
		
		List<Players> players=new ArrayList<Players>();
		players.add(player1);
		players.add(player2);
		
		Teams team1=new Teams();
		team1.setName("a");
		team1.setPlayers(players);
		Teams team2=new Teams();
		team2.setName("b");
		team2.setPlayers(players);
		
		List<Teams> teams=new ArrayList<Teams>();
		teams.add(team1);
		teams.add(team2);
		
//		case 1
//		player1.setTeams(teams);
//		player2.setTeams(teams);
//		dao.savePlayers(player1);
//		dao.savePlayers(player2);
		
//		case 2
//		team1.setPlayers(players);
//		team2.setPlayers(players);
//		dao.saveTeam(team1);
//		dao.saveTeam(team2);
		
//		case 3
//		player1.setTeams(teams);
//		player2.setTeams(teams);
//		team1.setPlayers(players);
//		team2.setPlayers(players);
//		
//		dao.savePlayers(player1);
//		dao.savePlayers(player2);
		
//		case 4
		team1.setPlayers(players);
		team2.setPlayers(players);
		player1.setTeams(teams);
		player2.setTeams(teams);
		dao.saveTeam(team1);
		dao.saveTeam(team2);
	}
}
