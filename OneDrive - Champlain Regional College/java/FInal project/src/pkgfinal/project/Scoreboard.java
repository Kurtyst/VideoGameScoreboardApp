/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal.project;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author alexq
 */
public class Scoreboard {

    private int studentCount;
    private Game[] games;
    private Student[] students;
    private final int MAX_STUDENTS = 100;

    public Scoreboard() {
        this.studentCount = 0;
        this.students = new Student[this.MAX_STUDENTS];
        this.games = null;
    }

    public Scoreboard(int studentCount, Game[] games, Student[] s) {

        this.studentCount = studentCount;
        this.students = new Student[this.MAX_STUDENTS];
        for (int i = 0; i < students.length; i++) {
            this.students[i] = students[i];
        }
        this.games = new Game[games.length];
        for (int i = 0; i < games.length; i++) {
            this.games[i] = games[i];
        }

    }
    //setters involving arrays

    public void setGames(Game[] games) {
        this.games = new Game[games.length];
        for (int i = 0; i < games.length; i++) {
            this.games[i] = games[i];
        }
    }

    public void loadGames(String filename) throws FileNotFoundException {
        File fileObj = new File(filename);
        Scanner myScanner = new Scanner(fileObj);
        int i = 0;
        while (myScanner.hasNext()) {
            String line = myScanner.nextLine();

            Game gameObj2 = Game.fromDataLine(line);

            games[i] = gameObj2;

            System.out.println("The line is:" + line);
            System.out.println("game boj:" + gameObj2);
            i++;

        }

        myScanner.close();
    }

    public void loadScores(String filename) throws FileNotFoundException {
        File fileObj = new File(filename);
        Scanner scannerObj = new Scanner(fileObj);
        int i = 0;
        while (scannerObj.hasNext()) {
            String line = scannerObj.nextLine();

            Student studObj2 = Student.fromDataLine(line);

            this.students[i] = studObj2;

            System.out.println("The line is:" + line);
            System.out.println("student boj:" + this.students[i]);
            System.out.println("student ob" + this.students[i].scoresToString());
            i++;
        }
        this.studentCount = i;
        scannerObj.close();

    }

    public void listGames() {
        for (Game g : this.games) {
            System.out.println(g);
        }
    }

    public void listStudents() {
        for (int i = 0; i < this.studentCount; i++) {
            Student g = this.students[i];
            System.out.println(g.toString());
        }
    }

    public Student findStudentById(String id) {
        Student studentObj = null;
        for (int i = 0; i < this.studentCount; i++) {
            Student s = this.students[i];
            if (id.equals(s.getId())) {
                studentObj = s;
                break;
            }
        }
        return studentObj;
    }

    public int findGameIndexById(int id) {
        int foundIndex = -1;
        for (int i = 0; i < this.games.length; i++) {
            Game s = this.games[i];
            if (id == s.getId()) {
                foundIndex = i;
                break;
            }
        }
        return foundIndex;
    }

    public void updateScore(String studentId, int gameId, int newcore) {
        Student foundStudent = this.findStudentById(studentId);
        if(foundStudent == null){
            System.out.println("STudent with id: "+ studentId+ "isn out found");
        
        }
        else{    
            int[] scores=  foundStudent.getScores();
            scores[gameId]=newScore;
               }

    }
    public Stats computeStatsForGame(int gameindex){
    
    }
}
