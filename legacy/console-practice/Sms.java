public class Sms {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Rahul", 85);
        Student s2 = new Student(102, "Shrawan", 92);
        Student s3 = new Student(103, "Aman", 78);


        System.out.println("===== Student Details =====");
        s1.display();
        s2.display();
        s3.display();


        double highestMarks = s1.marks;
        String topper = s1.studentName;

        if (s2.marks > highestMarks) {
            highestMarks = s2.marks;
            topper = s2.studentName;
        }

        if (s3.marks > highestMarks) {
            highestMarks = s3.marks;
            topper = s3.studentName;
        }


        double averageMarks = (s1.marks + s2.marks + s3.marks) / 3;


        System.out.println("===== Result =====");
        System.out.println("Highest Marks : " + highestMarks);
        System.out.println("Topper        : " + topper);
        System.out.println("Average Marks : " + averageMarks);

    }

}
class Student {
    int studentId;
    String studentName;
    double marks;


    Student(int studentId, String studentName, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }


    void display() {
        System.out.println("Student ID   : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.println("Marks        : " + marks);
        System.out.println("---------------------------");
    }
}







