import java.util.ArrayList;
import java.util.List;

public class EvenNumberOfDigitsRule implements Rule {

    @Override
    public List<Stone> process(Stone stone) {

        String stoneValue = String.valueOf(stone.number());
        int digits = stoneValue.length();
        if (digits % 2 == 0) {
            return new ArrayList<>(List.of(new Stone(Integer.parseInt(stoneValue.substring(0, digits / 2))),
                    new Stone(Integer.parseInt(stoneValue.substring(digits / 2)))));
        }
        return new ArrayList<>();
    }
}
