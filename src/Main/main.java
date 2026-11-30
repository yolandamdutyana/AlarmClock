/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.main to edit this template
 */
package Main;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
//import java.util.Scanner;
import java.awt.*;
import java.io.File;
import java.time.format.DateTimeParseException;
import javax.sound.sampled.*;
import javax.swing.*;

/**
 *
 * @author yolan
 */
public class main extends JFrame{
    
    
    //final only prevents reassignment!!!
    //declared at class level so that every methods can access them 
    //will get assigned once in the constructor & they won't be accisedntally overwritten (final)
    //Encapsulation hides them from outside classes so they can't be changed (private)
    private final JLabel clockLabel;
    private final JTextField alarmInput;
    private final JLabel statusLabel;
    private final JButton setButton;
    private final JButton stopButton;
    
    private LocalTime alarmTime = null;
    private boolean isRinging = false;
    private Clip audioClip;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    
    public main () {
    
        //1. Window Setup
        setTitle("AlarmClock");
        setSize(380,260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));
        
        //2. Real - Time clock display
        clockLabel = new JLabel(LocalTime.now().format(formatter), SwingConstants.CENTER);
        clockLabel.setFont(new Font("SansSerif", Font.BOLD, 42));
        clockLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(clockLabel, BorderLayout.NORTH);
        
       //3.Alarm Input Panel
       JPanel centerPanel = new JPanel(new FlowLayout());
       centerPanel.add(new JLabel("Set Alarm (HH:mm:ss)"));
       alarmInput = new JTextField ("07:00:00", 8);
       alarmInput.setFont(new Font("SansSerif", Font.PLAIN,16));
       centerPanel.add(alarmInput);
       
       statusLabel = new JLabel("No alarm set", SwingConstants.CENTER);
       statusLabel.setForeground(Color.DARK_GRAY);
       
       JPanel middleContainer = new JPanel(new GridLayout(2, 1));
       middleContainer.add(centerPanel);
       middleContainer.add(statusLabel);
       add(middleContainer, BorderLayout.CENTER);
       
       //4. COntrol buttons
       JPanel buttonPanel = new JPanel(new FlowLayout());
       setButton = new JButton("Set Alarm");
       stopButton = new JButton("Stop Alarm");
       stopButton.setEnabled(false);
       
       buttonPanel.add(setButton);
       buttonPanel.add(stopButton);
       buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 15, 10));
       add(buttonPanel, BorderLayout.SOUTH);
       
       //5. Button Actions
       setButton.addActionListener(e -> setAlarm());
       stopButton.addActionListener(e -> stopAlarm());
       
       //6. Live Timer (Runs every 1000ms)
       Timer timer = new Timer(1000, e -> updateClock());
       timer.start();
    }
    private void setAlarm() {
    
        try {
            alarmTime = LocalTime.parse(alarmInput.getText().trim(), formatter);
            statusLabel.setText("Alarm set for " + alarmTime.format(formatter));
            statusLabel.setForeground(new Color(0, 128, 0));
            setButton.setEnabled(false);
            stopButton.setEnabled(true);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid 24-hour time in HH:mm:ss format (e.g 14:30:00).",
                    "Invalid Time Format",
                    JOptionPane.ERROR_MESSAGE);
        
        }
    }
    
    private void updateClock(){
    
        LocalTime now = LocalTime.now();
        clockLabel.setText(now.format(formatter));
        
        if(alarmTime != null && !isRinging){ 
            //Trigger if current time matches or passes the alarm second
        if(!now.isBefore(alarmTime) && now.isBefore(alarmTime.plusSeconds(2))){
        
            triggerAlarm();
        }
      }
    }
    
    private void triggerAlarm(){
    
        isRinging = true;
        statusLabel.setText("WAKE UP! ALARM RINGING!");
        statusLabel.setForeground(Color.red);
        playSound("alarm.wav");
        
    }
    
    private void stopAlarm() {
    
        alarmTime = null;
        isRinging = false;
        if (audioClip != null && audioClip.isRunning()){
        
            audioClip.stop();
            audioClip.close();
        }
        statusLabel.setText("Alarm stopped");
        statusLabel.setForeground(Color.DARK_GRAY);
        setButton.setEnabled(true);
        stopButton.setEnabled(false);
    }
    
    private void playSound(String filePath){
    
        try{
        
            File soundFile = new File(filePath);
            if (soundFile.exists()){
            
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);
                audioClip = AudioSystem.getClip();
                audioClip.open(audioIn);
                audioClip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
            
                //Fallback system if alarm.wav isnt found
                Toolkit.getDefaultToolkit().beep();;
                System.out.println("Alarm sound not found. Playing system beep, ");
            }
        } catch (Exception ex ){
        
            Toolkit.getDefaultToolkit().beep();
            ex.printStackTrace();
        }
    }
     public static void main (String[] args) {
     
         SwingUtilities.invokeLater(() -> {
         
              new main().setVisible(true);
         });
       
     }
     
}
