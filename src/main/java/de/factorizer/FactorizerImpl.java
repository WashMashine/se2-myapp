package de.factorizer;

import java.util.ArrayList;
import java.util.List;

final class FactorizerImpl implements Factorizer {
    private static FactorizerImpl instance;

    private FactorizerImpl() {
    }

    static synchronized Factorizer getInstance() {
        if (instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

    @Override
    public void run(String[] args) {
        for (String arg : args) {
            Long n;
            try {
                n = Long.parseLong(arg);
            } catch (NumberFormatException ex) {
                System.out.printf(" - n=%s -> invalid argument%n", arg);
                continue;
            }

            List<Long> factors = factorize(n);
            boolean isPrime = factors.size() == 1 && factors.get(0).equals(n) && n > 1;
            System.out.printf(" - n=%d -> %s%s%n", n, factors, isPrime ? " (prime number)" : "");
        }
    }

    @Override
    public List<Long> factorize(Long n) {
        if (n == null) {
            throw new IllegalArgumentException("null argument");
        }
        if (n < 0) {
            throw new IllegalArgumentException("negative argument");
        }
        if (n < 2) {
            return List.of();
        }

        List<Long> factors = new ArrayList<>();
        long value = n;

        while (value % 2 == 0) {
            factors.add(2L);
            value /= 2;
        }

        for (long candidate = 3; candidate * candidate <= value; candidate += 2) {
            while (value % candidate == 0) {
                factors.add(candidate);
                value /= candidate;
            }
        }

        if (value > 1) {
            factors.add(value);
        }

        return factors;
    }
}
