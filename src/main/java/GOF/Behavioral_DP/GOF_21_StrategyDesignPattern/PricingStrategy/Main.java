package GOF.Behavioral_DP.GOF_21_StrategyDesignPattern.PricingStrategy;

enum PricingType{
    DISTANCE_BASED,
    TIME_BASED,
    SURGE
}


class RideDetails{
    private double distance;
    private int duration;

    private RideDetails() {
    }

    public RideDetails(double distance, int duration) {
        this.distance = distance;
        this.duration = duration;
    }

    public double getDistance() {
        return distance;
    }

    public int getDuration() {
        return duration;
    }
}

interface PricingStrategy{
    PricingType supportType();
    Double calculatePrice(RideDetails details);
}

class DistanceBasedPricingStrategy implements PricingStrategy{
    @Override
    public PricingType supportType() {
        return PricingType.DISTANCE_BASED;
    }

    @Override
    public Double calculatePrice(RideDetails details) {
        return 100.00;
    }
}


class TimeBasedPricingStrategy implements PricingStrategy{
    @Override
    public PricingType supportType() {
        return PricingType.TIME_BASED;
    }

    @Override
    public Double calculatePrice(RideDetails details) {
        return 200.00;
    }
}


class SurgeBasedPricingStrategy implements PricingStrategy{
    @Override
    public PricingType supportType() {
        return PricingType.SURGE;
    }

    @Override
    public Double calculatePrice(RideDetails details) {
        return 500.00;
    }
}



class PricingManager{
    private final PricingStrategy pricingStrategy;

    public PricingManager(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }


    public PricingManager(PricingType type, PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
        if(pricingStrategy.supportType() != type){
            throw new IllegalArgumentException("UnSupported Type");
        }
    }

    public Double calculatePrice(RideDetails details) {
        return pricingStrategy.calculatePrice(details);
    }

}



public class Main {
    public static void main(String[] args) {
        RideDetails ridedetails = new RideDetails(10.5,20);

        PricingManager manager = new PricingManager(
                PricingType.DISTANCE_BASED,new TimeBasedPricingStrategy()
        );
        System.out.println("Price Calculator : "+ manager.calculatePrice(ridedetails));

    }
}
