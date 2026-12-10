package com.kari3600.me.statistics_rdf4j.correlation.pearson;

import com.kari3600.me.statistics_rdf4j.MultivariateStatisticCollector;
import org.eclipse.rdf4j.model.Literal;
import org.eclipse.rdf4j.model.impl.SimpleValueFactory;

public class PearsonCollector extends MultivariateStatisticCollector {
    public PearsonCollector(boolean population, int k) {
        super(population, k);
    }

    @Override
    protected Literal computeValue() {
        if (statistics.getN() < 2) {
            return null;
        }
        double[] std = statistics.getStandardDeviation();
        if (std[0] == 0 || std[1] == 0) {
            return null;
        }
        return SimpleValueFactory.getInstance().createLiteral(
                statistics.getCovariance().getEntry(0, 1) / (std[0] * std[1])
        );
    }
}
