import java.util.List;

public interface Rule {

    /** Return a list of stones in case the current stone is processed by the rule, otherwise returns an empty list. */
    List<Stone> process(Stone stone);
}

