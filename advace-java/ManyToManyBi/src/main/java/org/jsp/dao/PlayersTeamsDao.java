package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Players;
import org.jsp.dto.Teams;

public class PlayersTeamsDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_bi");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void savePlayers(Players players) {
		entityTransaction.begin();
		entityManager.persist(players);
		entityTransaction.commit();
	}
	public void saveTeam(Teams teams) {
		entityTransaction.begin();
		entityManager.persist(teams);
		entityTransaction.commit();
	}
}
