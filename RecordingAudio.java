import java.io.File;
import java.io.IOException;

import javax.sound.sampled.*;
import javax.swing.JOptionPane;
public class RecordingAudio {
    public static void record(){
        try{
            AudioFormat format = new AudioFormat(44100, 16, 2, true, false);
            DataLine.Info dataLine = new DataLine.Info(TargetDataLine.class, format);
            TargetDataLine recordingLine = (TargetDataLine)AudioSystem.getLine(dataLine);
            recordingLine.open();
            //Begin Recording
            JOptionPane.showMessageDialog(null, "Press OK to begin Recording");
            recordingLine.start();

            Thread recordingThread = new Thread()
            {
                @Override public void run()
                {
                    AudioInputStream recordingStream = new AudioInputStream(recordingLine);
                    File outputFile = new File("output.wav");
                    try
                    {
                        AudioSystem.write(recordingStream, AudioFileFormat.Type.WAVE, outputFile);
                    }
                    catch(IOException ex){
                        System.out.println(ex);
                    }

                    System.out.println("Recording Stopped");
                }
            };

            recordingThread.start();
            JOptionPane.showMessageDialog(null, "Press OK to end recording");
            recordingLine.stop();
            recordingLine.close();
        }
        catch (Exception e){
            System.out.println(e);
        }

    }
    
}
