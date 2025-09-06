import javax.sound.sampled.*;
import javax.sound.sampled.Mixer.Info;
import javax.swing.JOptionPane;

import java.util.ArrayList;
import java.util.List;
public class FindDevices {
    public static void displayDevices(){
        Mixer.Info[] mixerInfos = AudioSystem.getMixerInfo();

        for (int i = 0; i < mixerInfos.length; i++){
            System.out.println(mixerInfos[i].toString());
        }
    }

    public static List<AudioDevice> findRecordingDevices(){
        List<AudioDevice> recordingDevices = new ArrayList<>();
        Mixer.Info[] recordingInfos = AudioSystem.getMixerInfo();

        for (Mixer.Info info : recordingInfos){
            try{
                Mixer mixer = AudioSystem.getMixer(info);

                //Checks if device can record
                Line.Info[] targetLines = mixer.getTargetLineInfo();

                //Check if recording line is obtainable
                AudioFormat testFormat = new AudioFormat(44199, 16, 2, true, false);
                DataLine.Info testInfo = new DataLine.Info(TargetDataLine.class, testFormat);
                if (mixer.isLineSupported(testInfo)){
                    recordingDevices.add(new AudioDevice(info));
                }
            }
            catch (Exception e){
                continue;
            }
        
        }

        return recordingDevices;
    }

    public static AudioDevice selectRecordingDevice(){
        List<AudioDevice> devices = findRecordingDevices();

        if (devices.isEmpty()){
            JOptionPane.showMessageDialog(null, "No devices found");
            return null;
        }

        AudioDevice[] deviceArray = devices.toArray(new AudioDevice[0]);

        AudioDevice slectedDevice = (AudioDevice) JOptionPane.showInputDialog(
            null,
            "Select a device:",
            "Devices:",
            JOptionPane.QUESTION_MESSAGE,
            null,
            deviceArray,
            deviceArray[0]        
        );

        return slectedDevice;
    }
    
}
