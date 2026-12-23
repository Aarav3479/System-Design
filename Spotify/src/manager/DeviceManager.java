package manager;

import device.IAudioOutputDevice;
import enums.DeviceType;
import factory.DeviceFactory;

public class DeviceManager {

    private IAudioOutputDevice currentAudioDevice;
    private static volatile DeviceManager instance = null;

    private DeviceManager(){
        currentAudioDevice = null;
    }

    public static DeviceManager getInstance(){
        if(instance == null){
            synchronized (DeviceManager.class){
                if(instance == null){
                    instance = new DeviceManager();
                }
            }
        }
        return instance;
    }

    public IAudioOutputDevice getOutputDevice(){
        if(currentAudioDevice!= null){
            return currentAudioDevice;
        }
        throw  new RuntimeException("No device connected");
    }

    public void connect(DeviceType deviceType){

        currentAudioDevice = DeviceFactory.createDevice(deviceType);
        if(currentAudioDevice!=null){
            System.out.println("Connection to " + deviceType + " established");
        }
        else {
            throw new RuntimeException("Connection not established");
        }
    }

    public boolean hasOutputDevice() {
        return currentAudioDevice != null;
    }
}
