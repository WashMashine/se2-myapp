package de.factorizer;

import java.util.List;

public interface Factorizer {

    void run(String[] args);

    List<Long> factorize(Long n);

    static Factorizer getInstance() {
        return FactorizerImpl.getInstance();
    }
}
