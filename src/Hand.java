import java.util.ArrayList;
import java.util.List;

public class Hand {
    private final List<Card> hand = new ArrayList<>();

    public void addCard(Card card) {
        if (card != null) {
            hand.add(card);
        }
    }

    public void showHand() {
        if (hand.isEmpty()) {
            System.out.println("Hand is empty.");
            return;
        }
        for (Card card : hand) {
            System.out.print(card + " ");
        }
        System.out.println();
    }

    public int getHandSize() {
        return hand.size();
    }
}
