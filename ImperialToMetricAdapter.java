// Adapter for Imperial to Metric conversion
public class ImperialToMetricAdapter implements UnitConverter {
    private ImperialUnitConverter imperialUnitConverter;

    public ImperialToMetricAdapter(ImperialUnitConverter imperialUnitConverter) {
        this.imperialUnitConverter = imperialUnitConverter;
    }

    @Override
    public double convert(double value) {
        return imperialUnitConverter.convertFeetToMeters(value);  // Conversion from Imperial to Metric
    }
}
