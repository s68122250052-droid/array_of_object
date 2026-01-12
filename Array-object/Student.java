class Student {
    // คุณสมบัติ
    String studentId;
    String name;
    String major;
    double gpa;

    // Constructor
    public Student(String studentId, String name, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
    }

    // เมธอด displayInfo() เพื่อแสดงข้อมูลนักศึกษา
    public void displayInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Major: " + major);
        System.out.println("GPA: " + gpa);
        System.out.println();
    }
}