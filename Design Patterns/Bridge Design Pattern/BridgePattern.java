// Implementation Heirarchy : Engine Interface (LLL)

interface Engine{
    void start();
}

// Concrete Implementers (LLL)
class PetrolEngine implements Engine{
    @Override
    public void start(){
        System.out.println("Petrol engine starting with ignition!");
    }
}

class DieselEngine implements Engine{
    @Override
    public void start(){
        System.out.println("Diesel Engine roaring ro life!");
    }
}

class ElectricEngine implements Engine{
    @Override
    public void start(){
        System.out.println("Electric engine is powering up silently");
    }
}

// Abstraction Heirarchy: Car (HLL)
abstract class Car{
    protected Engine engine;
    public Car(Engine e){
        this.engine = e;
    }
    public abstract void drive();
}

// Refined Abstraction: Sedan
class Sedan extends Car{
    public Sedan(Engine e){
        super(e);
    }

    @Override
    public void drive(){
        engine.start();
        System.out.println("Driving a Sedan on the highway.");
    }
}

// Refined Abstraction : SUV
class SUV extends Car{
    public SUV(Engine e){
        super(e);
    }

    @Override
    public void drive(){
        engine.start();
        System.out.println("Driving an SUV off-road.");
    }
}

public class BridgePattern{
    public static void main(String[] args){
        Engine petrolEng = new PetrolEngine();
        Engine dieselEng = new DieselEngine();
        Engine electricEng = new ElectricEngine();

        // Creating car abstractions, injecting Engine implementations
        Car mySedan = new Sedan(petrolEng);
        Car mySUV = new SUV(electricEng);
        Car yourSUV = new SUV(dieselEng);

        // using the cars:

        mySedan.drive();
        mySUV.drive();
        yourSUV.drive();
    }
}