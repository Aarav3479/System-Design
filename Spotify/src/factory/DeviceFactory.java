package factory;

import device.BluetoothAdapter;
import device.HeadphonesAdapter;
import device.IAudioOutputDevice;
import device.WiredAdapter;
import enums.DeviceType;

public class DeviceFactory {
    public static IAudioOutputDevice createDevice(DeviceType deviceType){
        switch (deviceType){
            case BLUETOOTH -> {
                return new BluetoothAdapter();
            }
            case WIRED -> {
                return new WiredAdapter();
            }
            case HEADPHONES -> {
                return new HeadphonesAdapter();
            }
            default -> {
                throw new RuntimeException("Device type not valid");
            }
        }
    }
}
