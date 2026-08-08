import java.io.File;
import java.time.format.DateTimeFormatter;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
//        Variables
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String filePath = "E:\\CSIT\\Projects\\Java\\2026 Practice Projects\\Alarm Clock\\Alarm Clock\\src\\Alarm1.wav";

        System.out.print("Enter the alarm time (HH:MM:SS): ");
        String time = scanner.nextLine();
        LocalTime alarmTime = LocalTime.parse(time, formatter);

        System.out.println("Alarm is set for: " + alarmTime);

//        alarm call
        Alarm alarm = new Alarm(alarmTime,filePath,scanner);
        Thread alarmThread = new Thread(alarm);
        alarmThread.start();

    }
}
