package Designs.MusicPlayerSystem.MusicPlayerApplication.managers;

import Designs.MusicPlayerSystem.MusicPlayerApplication.device.IAudioOutputDevice;
import Designs.MusicPlayerSystem.MusicPlayerApplication.enums.DeviceType;
import Designs.MusicPlayerSystem.MusicPlayerApplication.factories.DeviceFactory;


public class DeviceManager {
    private static DeviceManager instance = null;
    private IAudioOutputDevice currentOutputDevice;

    private DeviceManager(){
        currentOutputDevice = null;
    }

    public static synchronized DeviceManager getInstance(){
        if(instance == null){
            instance = new DeviceManager();
        }
        return instance;
    }

    public void connect(DeviceType deviceType){
        if(currentOutputDevice != null){
            // in java, garbage collector handles it, so no explicit code
        }

        currentOutputDevice = DeviceFactory.createDevice(deviceType);

        switch(deviceType){
            case BLUETOOTH:
                System.out.println("Bluetooth device connected ");
                break;
            case WIRED:
                System.out.println("Wired device connected ");
                break;
            case HEADPHONES:
                System.out.println("Headphones connected ");;
                break;
        }
    }

    public IAudioOutputDevice getOutputDevice(){
        if(currentOutputDevice == null){
            throw new RuntimeException("No output device is connected ");
        }
        return currentOutputDevice;
    }

    public boolean hasOutputDevice(){
        return currentOutputDevice != null;
    }
}
