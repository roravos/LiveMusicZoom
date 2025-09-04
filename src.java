import javax.sound.sampled.*;
import javax.sound.sampled.Mixer.Info;
public class src
{
    public static void main (String []args){
        FindDevices FD = new FindDevices();
        FindDevices.displayDevices();
        
    }
}