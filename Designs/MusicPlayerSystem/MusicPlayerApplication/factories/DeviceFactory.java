package Designs.MusicPlayerSystem.MusicPlayerApplication.factories;

import Designs.MusicPlayerSystem.MusicPlayerApplication.device.*;
import Designs.MusicPlayerSystem.MusicPlayerApplication.external.*;
import Designs.MusicPlayerSystem.MusicPlayerApplication.enums.*;

public class DeviceFactory {
    public static IAudioOutputDevice createDevice(DeviceType deviceType){
        switch(deviceType){
            case BLUETOOTH:
                return new BluetoothSpeakerAdapter(new BluetoothSpeakerAPI());
            case WIRED:
                return new WiredSpeakerAdapter(new WiredSpeakerAPI());
            case HEADPHONES:
            default:
                return new HeadphonesAdapter(new HeadphonesAPI());
        }
    }
}
