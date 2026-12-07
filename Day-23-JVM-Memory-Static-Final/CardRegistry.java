import java.util.*;

public class CardRegistry {
    private static final CardRegistry INSTANCE = new CardRegistry();   // eager singleton

    private final Map<String, IdCard> cards = new LinkedHashMap<>();

    private CardRegistry() {
        System.out.println("[CardRegistry] singleton created");
    }

    public static CardRegistry getInstance() {
        return INSTANCE;
    }

    public IdCard issue(String name, String branch) {
        if (cards.size() >= CollegeConfig.MAX_CARDS) {
            throw new IllegalStateException("Card limit reached (" + CollegeConfig.MAX_CARDS + ")");
        }
        IdCard card = new IdCard(name, branch);
        cards.put(card.getId(), card);
        return card;
    }

    public Optional<IdCard> find(String id) {
        return Optional.ofNullable(cards.get(id));
    }

    public Collection<IdCard> all() {
        return Collections.unmodifiableCollection(cards.values());
    }
}
