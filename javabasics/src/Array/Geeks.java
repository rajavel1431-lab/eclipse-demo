package Array;

class Student {
    int rollno;
    String name;

    Student(int rollno, String name) {
        this.rollno = rollno;
        this.name = name;
    }
}

public class Geeks {
    public static void main(String[] args) {
        Student[] arr = new Student[5];  // ✅ initialize array

        arr[0] = new Student(1, "raja");
        arr[1] = new Student(2, "raj");
        arr[2] = new Student(3, "ra");
        arr[3] = new Student(4, "raa");
        arr[4] = new Student(5, "rja");

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Roll No: " + arr[i].rollno + " | Name: " + arr[i].name);
        }
    }
}
