/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal.project;

/**
 *
 * @author alexq
 */
public class Student {

    private String id;
    private String name;
    private int[] scores;
    private static final int NUMBER_OF_GAMES = 10;

    public Student() {
        this.id = "";
        this.name = "";
        this.scores = new int[NUMBER_OF_GAMES];
    }

    public Student(String id, String name, int[] scores) {
        this.id = id;
        this.name = name;
        this.scores = new int[NUMBER_OF_GAMES];//create the memory space
        //copy all values
        for (int i = 0; i < this.scores.length; i++) {
            this.scores[i] = scores[i]; //copy the ith value
        }

    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int[] getScores() {
        return this.scores;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setScores(int[] scores) {
        this.scores = scores;
    }

    public int getTotal() {
        int total = 0; // Initialize accumulator
        for (int i = 0; i < this.scores.length; i++) {
            total += this.scores[i];
        }
        return total;
    }

    public double getAverage() {
        double average = 0;
        average = this.getTotal() / (double) this.scores.length;
        return average;
    }

    public String toDataLine() {
        String result = this.getId() + ", " + this.getName();
        for (int i = 0; i < this.scores.length; i++) {
            result = result + ", " + this.scores[i];

        }
        return result;

    }

    public static Student fromDataLine(String line) {
        String[] parts = line.split(",");
        for (int i = 0; i < parts.length; i++) {
            System.out.println("parts[" + i + "]: " + parts[i]);

        }
        String studentId = parts[0];
        String studentName = parts[1];
        int[] studentScores;
        studentScores = new int[Student.NUMBER_OF_GAMES];
        for (int i = 0; i < parts.length; i++) {
            String str = parts[i].trim();

            int s = Integer.parseInt(parts[i]);
            studentScores[i - 2] = s;
        }
        Student newStudent = new Student(studentId, studentName, studentScores);
        return newStudent;
    }

    public boolean equals(Student paramObj) {

        boolean result = this.getId().equalsIgnoreCase(paramObj.getId())
                && this.getName().equalsIgnoreCase(paramObj.getName())
                && this.getScores() == paramObj.getScores();
        return result;

    }

    public String toString() {
        String result = this.getId() + "-" + this.getName();
        return result;
    }
    public String scoresToString() {
        String result =  "[";
        for (int i = 0; i < this.scores.length; i++) {
            result = result + this.scores[i] + ",";
        }
        result = result + "]";
        return result;
    }

}
