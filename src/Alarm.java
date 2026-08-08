import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;

public class Alarm implements Runnable{

    private final LocalTime alarmTime;
    private final String filePath;
    Scanner scanner;

    Alarm(LocalTime alarmTime, String filePath, Scanner scanner){
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.scanner = scanner;
    }

    @Override
    public void run(){

        while(LocalTime.now().isBefore(alarmTime)){
            try{
                LocalTime now = LocalTime.now();
                System.out.printf("\r%02d:%02d:%02d",now.getHour(), now.getMinute(),now.getSecond());
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println("Thread was interrupted");
            }
        }
        System.out.println("Alarm is Ringing");
        playAlarm();

        scanner.close();
    }

    private void playAlarm(){
        File file = new File(filePath);
        try( AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);
        Clip clip = AudioSystem.getClip();
        ){
            clip.open(audioInputStream);
            clip.start();
            System.out.print("Press **ENTER** to stop the alarm:");
            scanner.nextLine();
            clip.stop();

        } catch (UnsupportedAudioFileException e) {
            System.out.println("Unsupported Audio File");
        } catch (IOException e) {
            System.out.println("Cannot open file");
        } catch (LineUnavailableException e) {
            System.out.println("Cannot play the audio");
        }
    }
}
