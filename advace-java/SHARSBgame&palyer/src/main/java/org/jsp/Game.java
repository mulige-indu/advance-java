package org.jsp;

public class Game {
	private int id;
	private String name;
	private Player player;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Player getPlayer() {
		return player;
	}
	public void setPlayer(Player player) {
		this.player = player;
	}
	@Override
	public String toString() {
		return "Game [id=" + id + ", name=" + name + ", player=" + player + "]";
	}
	
}
