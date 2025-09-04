import javax.sound.sampled.*;
import javax.sound.sampled.Mixer.Info;
public class FindDevices {
    public static void displayDevices(){
        Mixer.Info[] mixerInfos = AudioSystem.getMixerInfo();

        for (int i = 0; i < mixerInfos.length; i++){
            System.out.println(mixerInfos[i].toString());
        }
    }
    
}
