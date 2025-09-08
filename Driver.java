import java.util.Scanner;  //may be necessary for input

import javax.swing.JOptionPane;  //may be necessary for input

import kareltherobot.*;

public class Driver implements Directions {
// declared here so it is visible in all the methods!! 
// It will be assigned a value in the getInfo method
	private static Robot r; 
	private static int roomArea = 0;
	private static int numberOfPiles = 0;
	private static int totalBeepers = 0;
	private static int largestPile = 0;

	// You will add very many variables!!

	
	public static void main(String[] args) {
		// LEAVE THIS ALONE!!!!!!
		Driver d = new Driver();

  /**
	 * This section of code gets info from the user in the following order: 1. Ask the user
	 * which world file they wish to process. Right now, that world file name is
	 * hardcoded in. 2. Ask the user for the starting location and direction of the
	 * Robot. A new Robot should be constructed and assigned to the global
	 * (instance) variable named r that is declared on line 10.
	 * 
	 * An inelegant way to interact with the user is via the console, using
	 * System.out.println and a Scanner that scans System.in (input from the
	 * console). A more elegant way to get user input might include using a
	 * JOptionPane.
	 */

    String wrldName = "basicRoom.wld";
		World.readWorld(wrldName);
    World.setVisible(true);
	World.setDelay(5);
		Robot r = new Robot(11, 13, West, 0);

// snake pattern: go row by row
boolean going = true;
while (going) {
// --- clean current square ---
roomArea++;
int pileSize = 0;
while (r.nextToABeeper()) {
r.pickBeeper();
pileSize++;
totalBeepers++;
}
if (pileSize > 0) numberOfPiles++;
if (pileSize > largestPile) largestPile = pileSize;

// --- move logic ---
if (r.frontIsClear()) {
r.move(); // keep moving in this row
} else {
// end of row: try to move down
if (r.facingEast()) {
turnRight(r);
if (r.frontIsClear()) {
r.move();
turnRight(r);
} else {
going = false; // can’t move further
}
} else if (r.facingWest()) {
r.turnLeft();;
if (r.frontIsClear()) {
r.move();
r.turnLeft();;
} else {
going = false; // can’t move further
}
}
}
}

// final report
double averagePileSize = (numberOfPiles > 0) ?
(double) totalBeepers / numberOfPiles : 0;
double percentDirty = (roomArea > 0) ?
(100.0 * numberOfPiles / roomArea) : 0;

System.out.println("Room Area: " + roomArea);
System.out.println("Number of piles: " + numberOfPiles);
System.out.println("Total beepers: " + totalBeepers);
System.out.println("Largest pile: " + largestPile);
System.out.println("Average pile size: " + averagePileSize);
System.out.println("Percent dirty: " + percentDirty + "%");
}

// helper for turning right
private static void turnRight(Robot r) {
r.turnLeft();
r.turnLeft();
r.turnLeft();
}
}
