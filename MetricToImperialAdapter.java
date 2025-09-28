// Adapter for Metric to Imperial conversion
public class MetricToImperialAdapter implements UnitConverter {
    private MetricUnitConverter metricUnitConverter;

    public MetricToImperialAdapter(MetricUnitConverter metricUnitConverter) {
        this.metricUnitConverter = metricUnitConverter;
    }

    @Override
    public double convert(double value) {
        return metricUnitConverter.convertMetersToFeet(value);  // Conversion from Metric to Imperial
    }
}
