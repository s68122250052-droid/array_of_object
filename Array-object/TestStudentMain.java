public class TestStudentMain {
    public static void main(String[] args) {
        // สร้างอาร์เรย์ของนักศึกษา
        Student[] students = new Student[3];

        // สร้างอ็อบเจ็กต์นักศึกษาและเก็บไว้ในอาร์เรย์
        students[0] = new Student("S001", "John Doe", "Computer Science", 3.8);
        students[1] = new Student("S002", "Jane Smith", "Electrical Engineering", 3.9);
        students[2] = new Student("S003", "Robert Brown", "Mathematics", 3.7);

        // ใช้ loop แสดงข้อมูลทุกนักศึกษา
        for (Student student : students) {
            student.displayInfo();
        }
    }
}