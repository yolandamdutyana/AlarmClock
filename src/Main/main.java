/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.main to edit this template
 */
package Main;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
/**
 *
 * @author yolan
 */
public class main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    
        System.out.print("Enter alarm time (HH:mm:ss): ");
        LocalTime alarmTime = LocalTime.parse(scanner.nextLine(), formatter);
        System.out.println("Alarm set for " + alarmTime);

        while (LocalTime.now().isBefore(alarmTime)) {
            Thread.sleep(1000); // Wait 1 second before checking again
}

        System.out.println("WAKE UP! Alarm ringing!");
        // Add audio playback code here
        scanner.close();
    }
}
