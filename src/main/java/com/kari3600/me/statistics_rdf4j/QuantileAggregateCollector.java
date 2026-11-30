package com.kari3600.me.statistics_rdf4j;

import org.apache.datasketches.kll.KllDoublesSketch;
import org.apache.datasketches.quantilescommon.QuantilesDoublesAPI;
import org.eclipse.rdf4j.model.Value;
import org.eclipse.rdf4j.query.algebra.evaluation.ValueExprEvaluationException;

public abstract class QuantileAggregateCollector extends SimpleAggregateCollector {

    protected final QuantilesDoublesAPI quantiles;

    public QuantileAggregateCollector() {
        this.quantiles = KllDoublesSketch.newHeapInstance();
    }

    @Override
    public void addValue(Value val) throws ValueExprEvaluationException {
        quantiles.update(CollectorUtil.asDouble(val));
    }
}
