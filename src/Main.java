public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();

        Hand playerHand = new Hand();
        Hand dealerHand = new Hand();

        // Deal 5 cards to player and dealer
        for (int i = 0; i < 5; i++) {
            playerHand.addCard(deck.dealCard());
            dealerHand.addCard(deck.dealCard());
        }

        System.out.println("Player's hand:");
        playerHand.showHand();

        System.out.println("\nDealer's hand:");
        dealerHand.showHand();

        System.out.println("\nCards remaining in deck: " + deck.cardsRemaining());
    }
}