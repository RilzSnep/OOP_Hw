package org.example;

public class Griffendor extends Hogwarts {
    private int nobility;
    private int honor;
    private int courage;


    public Griffendor(String fullName, int magicPower, int transgress, int nobility, int courage, int honor) {
        super(fullName, magicPower, transgress);
        this.nobility = nobility;
        this.courage = courage;
        this.honor = honor;
    }

    public int getNobility() {
        return nobility;
    }

    public int getHonor() {
        return honor;
    }

    public int getCourage() {
        return courage;
    }
    public static void comparisonGriffendorStudentPower(Griffendor firstStudent, Griffendor secondStudent) {
        int totalFirst = firstStudent.nobility + firstStudent.courage + firstStudent.honor;
        int totalSecond = secondStudent.nobility + secondStudent.courage + secondStudent.honor;
        if (totalFirst > totalSecond)
            if (totalSecond > totalFirst) {
                System.out.println(secondStudent.getFullName() + " лучший Грифендорец, чем " + firstStudent.getFullName());
            } else if (totalSecond < totalFirst) {
                System.out.println(firstStudent.getFullName() + " лучший Грифендорец, чем " + secondStudent.getFullName());
            } else {
                System.out.println("Силы Грифендорецев равны");
            }
    }

    public static void describeStudent(Griffendor Student) {
        Griffendor students = (Griffendor) Student;
        System.out.println("У студента " + students.getFullName() + " " + students.getMagicPower()
                + " магической силы и " + students.getTransgress() + " расстояние трансгресии и столько благородства, чести и храбрости " +
                students.getHonor() + ", " + students.getCourage() + ", " + students.getNobility());
    }
}
