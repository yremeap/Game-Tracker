// Erinn Aemery A. Pineda
// 10 - Electron
// CS 4 Q4 FA3
// April 1, 2026

import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;
public class Pineda_GameTracker {
    public static void main(String[]args) {
        try {
            Scanner input = new Scanner(System.in);
            PrintWriter writer = new PrintWriter("games.txt");
            
            // INPUT OF 5 GAME SESSIONS
            System.out.println("Input at least 5 game sessions.");
            for (int i=1; i<=5; i++) {
                System.out.println("[GAME SESSION #" + i +"]");
                
                // DATE
                System.out.print("Date (YYYY-MM-DD): ");
                String date = input.nextLine();
                
                // GAME TITLE
                System.out.print("Game Title: ");
                String gameTitle = input.nextLine();
                
                // HOURS PLAYED
                System.out.print("Hours Played: ");
                int hoursPlayed = Integer.parseInt(input.nextLine());
                
                System.out.print("\n");
                writer.println(date + " | " + gameTitle + " | " + hoursPlayed); // FORMATTING
            }
            writer.close();
            
            File file = new File("games.txt");
            Scanner sc = new Scanner(file);
            
            // DISPLAY OF GAME HISTORY
            System.out.println("[GAME SESSIONS SUMMARY]");
            while (sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println(line);
            }
            sc.close();
            System.out.println("\n");
            
            // WRITES SUMMARY TO ANOTHER FILE
            PrintWriter summaryWriter = new PrintWriter("summary.txt");
            
            // CALCULATING FOR TOTAL PLAYTIME PER DAY
            Scanner sc1 = new Scanner(file);
            System.out.println("--- Total Playtime Per Day ---");
            summaryWriter.println("--- Total Playtime Per Day ---");
            
            ArrayList<String> printedDates = new ArrayList<>();
            
            while (sc1.hasNextLine()) {
                // OUTER LOOP 
                String line1 = sc1.nextLine();
                String[] parts1 = line1.split(" \\| ");
                String date1 = parts1[0];
                
                if(!printedDates.contains(date1)) {
                    int totalHours = 0;
                
                    // INNER LOOP
                    Scanner sc2 = new Scanner(file);
                    while(sc2.hasNextLine()) {
                        String line2 = sc2.nextLine();
                        String[] parts2 = line2.split(" \\| ");
                        String date2 = parts2[0];
                        int hoursPlayed = Integer.parseInt(parts2[2]);

                        if (date1.equals(date2)) { // CHECKS IF IT'S STILL THE SAME DATE
                            totalHours += hoursPlayed;
                        }
                    }
                sc2.close();
                
                // DISPLAY OF TOTAL HOURS
                if (totalHours == 1) { // IF ONE HOUR
                        System.out.print(date1 + ": " + totalHours + " hour\n");
                        summaryWriter.println(date1 + ": " + totalHours + " hour");
                    }
                    
                else { // IF NOT ONE HOUR
                    System.out.print(date1 + ": " + totalHours + " hours\n");
                    summaryWriter.println(date1 + ": " + totalHours + " hours");
                }
                printedDates.add(date1);
                }
            }
            sc1.close();
            summaryWriter.close(); 
            
            // ADDITIONAL GAME SESSION AND APPEND 
            System.out.println("\nInput one additional game session.");
            
            System.out.print("Date (YYYY-MM-DD): "); // DATE
            String date = input.nextLine();
                
            
            System.out.print("Game Title: "); // GAME TITLE
            String gameTitle = input.nextLine();
                
            
            System.out.print("Hours Played: "); // HOURS PLAYED
            int hoursPlayed = Integer.parseInt(input.nextLine());
                
            PrintWriter appendWriter = new PrintWriter(new FileWriter("games.txt", true));
            appendWriter.println(date + " | " + gameTitle + " | " + hoursPlayed);
            appendWriter.close();
            
            input.close();
            
        } catch (Exception e) { // EXCEPTION
            System.out.println("Error found");
        }
    }
}