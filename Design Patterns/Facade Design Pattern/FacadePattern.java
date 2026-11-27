class PowerSupply{
    public void providePower(){
        System.out.println("Power Supply: Providing Power...");
    }
}

class CoolingSystem{
    public void startFans(){
        System.out.println("Cooling System: Fans Started...");
    }
}

class CPU{
    public void initialize(){
        System.out.println("CPU: initialization started...");
    }
}

class Memory{
    public void selfTest(){
        System.out.println("Memory: Selt-test passed...");
    }
}

class HardDrive{
    public void spinUp(){
        System.out.println("Hard Drive: Spinning Up...");
    }
}


class BIOS{
    public void boot(CPU cpu, Memory memory){
        System.out.println("BIOS: Booting CPU and Memory checks...");
        cpu.initialize();
        memory.selfTest();
    }
}

class OperatingSystem{
    public void load(){
        System.out.println("Operating System: Loading into memory");
    }
}

// Facade
class ComputerFacade{
    private PowerSupply powerSupply = new PowerSupply();
    private CoolingSystem coolingSystem = new CoolingSystem();
    private CPU cpu = new CPU();
    private Memory memory = new Memory();
    private HardDrive hardDrive = new HardDrive();
    private BIOS bios = new BIOS();
    private OperatingSystem os = new OperatingSystem();

    public void startComputer(){
        System.out.println("---- Starting Computer ----");
        powerSupply.providePower();
        coolingSystem.startFans();
        bios.boot(cpu, memory);
        hardDrive.spinUp();
        os.load();
        System.out.println("Computer Booted Successfully!");
    }
}

//Client
public class FacadePattern{
    public static void main(String[] args){
        ComputerFacade computer = new ComputerFacade();
        computer.startComputer();
    }
}