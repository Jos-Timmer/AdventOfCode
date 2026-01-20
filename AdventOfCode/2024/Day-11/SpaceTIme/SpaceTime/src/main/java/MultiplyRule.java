import java.util.List;

public class MultiplyRule implements Rule {

    @Override
    public List<Stone> process(Stone stone) {
        return List.of(new Stone(stone.number() * 2024));
    }
}
