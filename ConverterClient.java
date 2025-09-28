public class ConverterClient {
    public static void main(String[] args) {
        // Creating Adaptee objects
        MetricUnitConverter metricUnitConverter = new MetricUnitConverter();
        ImperialUnitConverter imperialUnitConverter = new ImperialUnitConverter();

        // Creating Adapter objects
        UnitConverter metricToImperial = new MetricToImperialAdapter(metricUnitConverter);
        UnitConverter imperialToMetric = new ImperialToMetricAdapter(imperialUnitConverter);

        // Performing conversions
        double meters = 10.0;
        double feet = metricToImperial.convert(meters);
        System.out.println(meters + " meters is equal to " + feet + " feet.");

        double pounds = 150.0;
        double kilograms = imperialToMetric.convert(pounds);
        System.out.println(pounds + " pounds is equal to " + kilograms + " kilograms.");
    }
}
