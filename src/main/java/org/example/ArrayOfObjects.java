package org.example;

class Subject {

    String subId;
    String subName;
    int maxMarks = 100;
    int MarksObtained;

    void setMarksObtained(int marks) {
        this.MarksObtained = marks;
    }

    void setMaxMarks(int marks) {
        this.maxMarks = marks;
    }

    void setSubId(String subId) {
        this.subId = subId;
    }

    void setSubName(String subName) {
        this.subName = subName;
    }

    String getSubId() {
        return this.subId;
    }

    String getSubName() {
        return this.subName;
    }

    int getMaxMarks() {
        return this.maxMarks;
    }

    int getMarksObtained() {
        return this.MarksObtained;
    }

    Subject(String subId, String subName, int maxMarks, int marksObtained) {
        setSubId(subId);
        setSubName(subName);
        setMaxMarks(maxMarks);
        setMarksObtained(marksObtained);
    }

    Subject(String subId, String subName) {
        setSubId(subId);
        setSubName(subName);
    }

    boolean isQualified() {
        return this.MarksObtained <= this.maxMarks;
    }

    String printDetails() {
        return "Subject ID: " + this.subId + "\nSubject Name: " + this.subName + "\nMax Marks: " + this.maxMarks
                + "\nMarks Obtained: " + this.MarksObtained;
    }

}

class Student {

    int rollNo;
    String name;
    String dept;
    Subject[] subjects;

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setSubjects(Subject[] subjects) {
        this.subjects = subjects;
    }

    public int getRollNo() {
        return this.rollNo;
    }

    public String getName() {
        return this.name;
    }

    public String getDept() {
        return this.dept;
    }

    public Subject[] getSubjects() {
        return this.subjects;
    }

    Student(int rollNo, String name, String dept, Subject[] subjects) {
        setRollNo(rollNo);
        setName(name);
        setDept(dept);
        setSubjects(subjects);
    }

    String printStudentDetails() {
        StringBuilder details = new StringBuilder();
        details.append("Roll No: ").append(this.rollNo).append("\n");
        details.append("Name: ").append(this.name).append("\n");
        details.append("Department: ").append(this.dept).append("\n");
        details.append("Subjects:\n");
        for (Subject subject : this.subjects) {
            details.append("------------\n");
            details.append(subject.printDetails()).append("\n");
        }
        return details.toString();
    }
}

public class ArrayOfObjects {
    public static void main(String[] args) {

        Subject[] subjects = new Subject[3];
        subjects[0] = new Subject("SUB001", "Mathematics", 100, 85);
        subjects[1] = new Subject("SUB002", "Science", 100, 90);
        subjects[2] = new Subject("SUB003", "English", 100, 75);

        for (Subject subject : subjects) {
            System.out.println(subject.printDetails());
            System.out.println("============x============");
        }

        Student student = new Student(1, "John Doe", "Computer Science", subjects);
        System.out.println(student.printStudentDetails());

    }
}
