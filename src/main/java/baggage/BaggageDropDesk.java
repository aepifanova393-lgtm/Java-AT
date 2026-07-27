package baggage;

public class BaggageDropDesk {
    public String[] availableFlights;

    public BaggageDropDesk(String[] availableFlights) {
        this.availableFlights = availableFlights;
    }

    public BaggageTicket baggageDropOff(String namePassenger, String flightNumber, int weightBaggage) throws AirportServiceException {
        //проверка имени пассажира
        if (namePassenger == null || namePassenger.equals("")) {
            throw new InvalidPassengerNameException("The passenger's name must not be empty.");
        }
        //проверка веса багажа (ниже минимального)
        if (weightBaggage < 0) {
            throw new InvalidBaggageWeightException("Baggage weight is negative.");
        }
        //проверка наличия рейса
        boolean flightAvailability = false;
        for (int i = 0; i < availableFlights.length; i++) {
            if (availableFlights[i].equals(flightNumber)) {
                flightAvailability = true;
                break;
            }
        }
        if (!flightAvailability) {
            throw new FlightNotFoundException("Flight not found.");
        }
        //проверка веса багажа (выше максимального)
        if (weightBaggage > 23) {
            throw new OverweightBaggageException("Maximum baggage weight reached.");
        }
        //проверка возможности печати бирки
        if (flightNumber.equals("AE-404")) {
            throw new BaggageTagPrintException("Printing is not possible.");
        }

        System.out.println("Pay a tax for being a star.");
        return new BaggageTicket(namePassenger, flightNumber, weightBaggage);
    }
}
