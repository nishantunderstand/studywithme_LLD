package GOF.A_Creational_DP.GOF_1_SingletonDesignPattern;

class Singleton {
    private static volatile Singleton INSTANCE;
    // 1. Private Constructor
    private Singleton(){}

    // 2. Public Getter
    public static Singleton getInstance(){
        if(INSTANCE==null){
            synchronized(Singleton.class){
                if(INSTANCE==null){
                    INSTANCE = new Singleton();
                }
            }
        }
        return INSTANCE;
    }
}


public class Main{
    public static void main(String[] args) {
        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();
        System.out.println(obj1.toString());
        System.out.println(obj2.toString());
        System.out.println(obj1==obj2);
    }
}