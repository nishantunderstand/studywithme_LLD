package GOF.B_Structural_DP.GOF_10_FacadeDesignPattern.Level1;

// Light
// Fan
// TV
// Door
// Security
// AC

// SmartHomeFacade

/**
 *                  Client
 *                    |
 *                    v
 *             SmartHomeFacade
 *                    |
 *        +-----------+-----------+
 *        |           |           |
 *      Light      Television  DoorLock
 *        |           |           |
 *     turnOff()   turnOff()    lock()
 *
 *        +-----------+-----------+
 *                    |
 *              SecuritySystem
 *              AirConditioner
 */




class Light{
    public void turnOffLight(){
        System.out.println("Turn OFF Light");
    }
}

class Fan{
    public void turnOffFan(){
        System.out.println("Turn OFF FAN");
    }
}

class TV{
    public void turnOffTV(){
        System.out.println("Turn Off TV");
    }
}

class Door{
    public void closeDoor(){
        System.out.println("Closed the Door");
    }
}


class Security{
    public void activate(){
        System.out.println("Security System Activated");
    }
}


class AC{
    public void setTemperature(int temparature){
        System.out.println("Set the Temperature : "+ temparature);
    }
}

class SmartHomeFacade{
    private final Light light;
    private final Fan fan;
    private final TV tv;
    private final Door door;
    private final Security security;
    private final AC ac;

    public SmartHomeFacade(Light light, Fan fan, TV tv, Door door, Security security, AC ac) {
        this.light = light;
        this.fan = fan;
        this.tv = tv;
        this.door = door;
        this.security = security;
        this.ac = ac;
    }


    public void goodNight(){
        System.out.println("GoodNight Steps Started........");
        light.turnOffLight();
        fan.turnOffFan();
        tv.turnOffTV();
        door.closeDoor();
        security.activate();
        ac.setTemperature(28);
        System.out.println("GoodNight Steps Completed .......");
    }
}


public class Main {
    public static void main(String[] args) {
        SmartHomeFacade smartHome = new SmartHomeFacade(
                new Light(),
                new Fan(),
                new TV(),
                new Door(),
                new Security(),
                new AC()
        );
        smartHome.goodNight();
    }
}
