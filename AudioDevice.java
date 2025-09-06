import javax.sound.sampled.Mixer;

public class AudioDevice{
    private Mixer.Info mixerInfo;
    private String deviceName;

    public AudioDevice(Mixer.Info info){
        this.mixerInfo = info;
        this.deviceName = info.getName() + "-" + info.getDescription();
    }

    public Mixer.Info getMixerInfo(){
        return mixerInfo;
    }

    @Override public String toString(){
        return deviceName;
    }
}