package com.mg.lab1;

/**
 * @author Manjula Guneratne
 * @Class COMP228 Lab1 Section403
 * @Student_ID 300459860
 */

import java.security.SecureRandom;

public class DiceRoll {
	
	private static final SecureRandom randomNumbers = new SecureRandom();
	
	int goalNumber = 0;

	//enum type that represents game status
	private enum Status {CONTINUE, WON, LOST};
	
	public static void main(String[] args) {
		Status gameStatus;		
		int totalDieValue = rollDice(0);					
		
		switch (totalDieValue) {
			case 7:
			case 11:
			case 15:
			case 21:
				gameStatus = Status.WON;
				break;
			case 10:
			case 12:
			case 13:
			case 19:
			case 20:
			case 22:
			case 23:
			case 24:
				gameStatus = Status.LOST;
				break;
			default:			
				//rerolling to check if you match the same number
				if(totalDieValue == rollDice(0)) {
					gameStatus = Status.WON;
				} else {
					gameStatus = Status.LOST;
				}			
			}			
		
			//Display Lost or Won
			if(gameStatus == Status.WON) {
				System.out.println("Player wins");
				System.out.println("Winning number is "+totalDieValue);
			}else {
				System.out.println("Player loses");
				System.out.println("Losing number is "+totalDieValue);
			}
	}
	
	public static int rollDice(int total)
	{
		int face;  //die face rolled
		for(int i=0; i<4; i++) {
			face = 1 + randomNumbers.nextInt(6);
			total = total + face;
		}
		
		return total;
	}
	
}
