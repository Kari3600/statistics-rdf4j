package com.kari3600.me.statistics_rdf4j.percentile;

import com.kari3600.me.statistics_rdf4j.CollectorUtil;
import com.kari3600.me.statistics_rdf4j.SimpleAggregateNAryCollector;
import com.kari3600.me.statistics_rdf4j.QuantileAggregateCollector;
import org.eclipse.rdf4j.model.Value;
import org.eclipse.rdf4j.model.impl.SimpleValueFactory;
import org.eclipse.rdf4j.query.algebra.evaluation.ValueExprEvaluationException;

public class ApproximatePercentileCollector extends SimpleAggregateNAryCollector {
    private final QuantileAggregateCollector delegate = new QuantileAggregateCollector() {
        @Override
        protected Value computeValue() {
            if (percentile == null) {
                return null;
            }
            if (percentile < 0 || percentile > 1) {
                throw new ValueExprEvaluationException("percentile must be between 0 and 1");
            }
            return SimpleValueFactory.getInstance().createLiteral(
                    quantiles.getQuantile(percentile)
            );
        }
    };

    private Double percentile;

    @Override
    protected Value computeValue() {
        return delegate.getFinalValue();
    }

    @Override
    public void addValue(Value[] vals) throws ValueExprEvaluationException {
        Value val = vals[0];
        double newPercentile = CollectorUtil.asDouble(vals[1]);
        if (percentile == null) {
            percentile = newPercentile;
        } else if (percentile != newPercentile) {
            throw new ValueExprEvaluationException("percentile changed during aggregation");
        }
        delegate.addValue(val);
    }
}
