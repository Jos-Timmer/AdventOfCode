import java.util.ArrayList;
import java.util.List;

public class EqualsRule implements Rule {

    @Override
    public List<Stone> process(Stone stone) {

        if (stone.number() == 0) {
            return new ArrayList<>(List.of(new Stone(1)));
        }

        return new ArrayList<>();
    }
}
