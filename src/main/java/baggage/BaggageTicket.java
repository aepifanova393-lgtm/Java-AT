package baggage;

public class BaggageTicket {
    private String namePassenger;
    private String flightNumber;
    private int weightBaggage;

    public BaggageTicket (String namePassenger, String flightNumber, int weightBaggage) {
        this.namePassenger = namePassenger;
        this.flightNumber = flightNumber;
        this.weightBaggage = weightBaggage;
    }


    public String getNamePassenger() {
        return namePassenger;
    }


    public String getFlightNumber() {
        return flightNumber;
    }


    public int getWeightBaggage() {
        return weightBaggage;
    }

    @Override
    public String toString() {
        return "Имя пассажира: " + namePassenger + " " +
                "\nНомер рейса: " + flightNumber + " " +
                "\nВес багажа: " + weightBaggage;
    }
}
