package DesignPattern;
//Strategy interface....
interface TravelStrategy{
    void travel();
}


// Concrete Strategy.....
class CarTravel implements TravelStrategy{
    @Override
    public void travel() {
        System.out.println("Car travel");
    }
}

class BusTravel implements TravelStrategy{
    @Override
    public void travel() {
        System.out.println("Bus travel");
    }
}

class BikeTravel implements TravelStrategy{
    @Override
    public void travel() {
        System.out.println("Bike travel");
    }
}

class WalkTravel implements TravelStrategy{
    @Override
    public void travel() {
        System.out.println("Walk travel");
    }
}

//Context Strategy
class TravelContext{
    TravelStrategy strategy;
    public void setStrategy(TravelStrategy strategy){
        this.strategy = strategy;
    }
    public void startTravel(){
        strategy.travel();
    }
}


public class StrategyPattern {
    public static void main(String[] args) {
        TravelContext context = new TravelContext();
        context.setStrategy(new CarTravel());
        context.startTravel();
        context.setStrategy(new BusTravel());
        context.startTravel();
        context.setStrategy(new BikeTravel());
        context.startTravel();
        context.setStrategy(new WalkTravel());
        context.startTravel();
    }
}