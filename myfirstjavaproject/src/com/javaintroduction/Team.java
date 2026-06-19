package com.javaintroduction;

public class Team {
 static String teamName;
 int jerseyNO;
 String playerName;
	public static void main(String[] args) {
		Team player1 = new Team();
		player1.jerseyNO = 18;
		player1.playerName ="virat kohli";
		
		Team player2 = new Team();
		player2.jerseyNO = 45;
		player2.playerName ="Rohith";
		
		
		System.out.println(player1.jerseyNO);
		System.out.println(player1.playerName);

	}

}
