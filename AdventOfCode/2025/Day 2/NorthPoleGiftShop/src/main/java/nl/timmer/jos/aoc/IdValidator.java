package nl.timmer.jos.aoc;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class IdValidator {

    public long validateTwice(final String idEntry) {

        String[] ids = idEntry.split("-");
        long idFirst = Long.parseLong(ids[0].strip());
        long idLast = Long.parseLong(ids[1].strip());

        long invalidIdsTotal = 0;
        for (long id = idFirst; id <= idLast; id++) {
            String idCheck = String.valueOf(id);
            if ((idCheck.length() % 2) == 0) {
                boolean invalid = idCheck.substring(0, idCheck.length() / 2).equals(idCheck.substring(idCheck.length() / 2));
                if (invalid) {
                    invalidIdsTotal += id;
                }
            }
        }
        return invalidIdsTotal;
    }

    public long validateMultiple(final String idEntry) {

        String[] ids = idEntry.split("-");
        long idFirst = Long.parseLong(ids[0].strip());
        long idLast = Long.parseLong(ids[1].strip());

        long invalidIdsTotal = 0;
        for (long id = idFirst; id <= idLast; id++) {
            String idCheck = String.valueOf(id);
            for(int i = 1; i <= idCheck.length() / 2; i++) {
                String searchId = idCheck.substring(0, i);
                long count = idCheck.replace(searchId, "").length();
                if (count == 0) {
                    invalidIdsTotal += id;
                    break;
                }
            }
        }

        return invalidIdsTotal;
    }

    public static void main(String[] args) {

        try {
            URL resource = IdValidator.class.getClassLoader().getResource("input.txt");
            assert resource != null;
            List<String> idLines = Files.readAllLines(Paths.get(resource.toURI()));

            IdValidator idValidator = new IdValidator();
            long invalidIdsSum = Arrays.stream(idLines.get(0).split(","))
                    .mapToLong(idValidator::validateMultiple)
                    .sum();

            System.out.println("Sum of invalid id's = " + invalidIdsSum);

        } catch (IOException | URISyntaxException e) {
            throw new IllegalArgumentException("Input file not found.", e);
        }

    }
}
