/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkgfinal.project;

import java.util.Scanner;

/**
 *
 * @author alexq
 */
public class VideoGameScoreboardApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scoreboard myScoreboard = new Scoreboard();

        myScoreboard.loadGames("C:\\Users\\alexq\\OneDrive - Champlain Regional College\\java\\FInal project\\src\\pkgfinal\\project\\games.text");
        
        myScoreboard.loadScores("C:\\Users\\alexq\\OneDrive - Champlain Regional College\\java\\FInal project\\src\\pkgfinal\\project\\scores.txt");
        
        
        Student studentObj = new Student();
        System.out.println("student object1:" + studentObj);
        Student studentObj2 = studentObj.fromDataLine("S003 , Brisson Justin , 98 , 110 , 105 , 99 , 87 , 120 , 115 , 92 , 101 , 108\n");
        System.out.println("student object2:" + studentObj2.toDataLine());
        //  Load data files on start, we will call two methods here to read data from files
        // Show menu loop and collect user’s choice with Scanner 
        int choice = -1;
        do {
            printMenu();
            choice = getUserChoice("Please, enter choice: ");
        } while ((choice < 0) || (choice > 8));
        switch (choice) {
            case 0:
                System.exit(0);
                break;
            case 1:
                handleListGames(myScoreboard);
            case 2:
                handleListStudents(myScoreboard);
                break;
            case 3:
                hanleShowStudentReport();
                break;
            case 4:
                handleTopNforGame();
                break;
            case 5:
                handleUpdateStudentScore();
                break;
            case 6:
                handleGameStats();
                break;
            case 7:
                handleAddNewStudent();
                break;
            case 8:
                handleSaveData();
                break;
        }

// Validate inputs (IDs exist, scores >= 0) 
// Save on command or exit
    }

    private static void printMenu() {
        System.out.println("""
                           1.List games
                           2.List students
                           3.Show a student's report
                           4.Show top N for a game
                           5.Update a student's score
                           6.Game stats
                           7.Add a new student
                           8.Save data""");

    }

    private static int getUserChoice(String prompt) {
        int choice = 0;
        System.out.println(prompt);
        Scanner myScanner = new Scanner(System.in);
        choice = myScanner.nextInt();
        return choice;
    }

    public static void handleListGames() {
        System.out.println("handling list game choice");
        this.
    }

    public static void handleListStudents() {
        System.out.println("handling list ListStudents");
    }

    public static void hanleShowStudentReport() {
        System.out.println("handling list Show a student's report");
    }

    public static void handleTopNforGame() {
        System.out.println("handling list TopNforGame");
    }

    public static void handleUpdateStudentScore() {
        System.out.println("handling list Update a student's score");
    }

    public static void handleGameStats() {
        System.out.println("handling list Game stats");
    }

    public static void handleAddNewStudent() {
        System.out.println("handling list AddNewStudent");
    }

    public static void handleSaveData() {
        System.out.println("handling list SaveData ");
    }
}
