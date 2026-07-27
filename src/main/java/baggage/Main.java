package baggage;

public class Main {
    public static void main(String[] args) {
        String[] availableFlights = { "SU-123", "TK-777", "KC-909", "AE-404" };

        BaggageDropDesk baggageDropDesk = new BaggageDropDesk(availableFlights);

        BaggageTicket ticket = null;

        try {
            ticket = baggageDropDesk.baggageDropOff("Corben Dallas", "TK-777", 20);
        } catch (InvalidPassengerNameException e) {
            System.out.println(e.getMessage());
        } catch (InvalidBaggageWeightException e) {
            System.out.println(e.getMessage());
        } catch (OverweightBaggageException e) {
            System.out.println(e.getMessage());
        } catch (FlightNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (BaggageTagPrintException e) {
            System.out.println(e.getMessage());
        } catch (AirportServiceException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(ticket);
    }
}
