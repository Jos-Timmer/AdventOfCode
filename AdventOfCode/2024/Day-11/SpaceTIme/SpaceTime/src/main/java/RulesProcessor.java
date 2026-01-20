import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class RulesProcessor {

    private final List<Rule> rules;

    public RulesProcessor(List<Rule> rules) {
        this.rules = rules;
    }

    public List<Stone> run(List<Stone> stones) {

        List<Stone> result = new ArrayList<>();

        for (Stone stone: stones) {
            result.addAll(processRules(stone));
        }

        return result;
    }

    private List<Stone> processRules(final Stone stone) {

        for (Rule rule : rules) {
            List<Stone> result = rule.process(stone);
            if (!result.isEmpty()) {
                return result;
            }
        }

        return new ArrayList<>();
    }
}
