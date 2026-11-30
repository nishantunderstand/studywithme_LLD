package GOF;
// Strategy Design Pattern
// Alternative of if-Ladder
// Price Calulation

class RiderDetails{
    private int distance;
    private int hours;
    public RiderDetails(int distance, int hours) {
        this.distance = distance;
        this.hours = hours;
    }

    public int getDistance() {
        return distance;
    }

    public int getHours() {
        return hours;
    }
}

interface PriceCalulation{
    void calculatePrice(RiderDetails details);
}


class DistanceBasedCalculation implements PriceCalulation{
    @Override
    public void calculatePrice(RiderDetails details) {
        System.out.println("Distance : "+ details.getDistance() * details.getHours());
    }
}

class TimeBasedCalculation implements PriceCalulation{
    @Override
    public void calculatePrice(RiderDetails details) {
        System.out.println("Time : "+ 10 * details.getDistance() * details.getHours());
    }
}


class PriceManagerStrategy{
    private PriceCalulation priceCalulation;

    public PriceManagerStrategy(PriceCalulation priceCalulation) {
        this.priceCalulation = priceCalulation;
    }

    public void CalculateDymanicPrice(RiderDetails details){
        priceCalulation.calculatePrice(details);
    }
}



public class Main {
    public static void main(String[] args) {
        RiderDetails ride = new RiderDetails(200,20);

        PriceManagerStrategy pm = new PriceManagerStrategy(new TimeBasedCalculation());

        pm.CalculateDymanicPrice(ride);
    }
}
