package Assignment;

import java.util.*;

public class P060_ShuffleArrayList {
	public static void main(String[] args) {
		ArrayList<String> playingCards = new ArrayList<>();
		playingCards.add("Ace of Spades");
        playingCards.add("King of Hearts");
        playingCards.add("Queen of Diamonds");
        playingCards.add("Jack of Clubs");
        playingCards.add("Ten of Spades");
        
        System.out.println("--- Original List");
        System.out.println(playingCards);
        
        Collections.shuffle(playingCards);
        
        System.out.println("\n--- Shuffled List (1st time) ---");
        System.out.println(playingCards);
        
        Collections.shuffle(playingCards);
        
        System.out.println("\n--- Shuffled List (2nd time) ---");
        System.out.println(playingCards);
        
	}

}
