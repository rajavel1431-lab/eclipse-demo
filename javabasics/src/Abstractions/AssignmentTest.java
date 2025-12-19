package Abstractions;
// Main class to test
public class AssignmentTest {
    public static void main(String[] args) {
        Assignment java = new JavaAssignment("Rajavel", "OOP Concepts");
        Assignment sql = new SQLAssignment("Rajavel", "Joins");
        Assignment web = new WebtechAssignment("Rajavel", "HTML & CSS");

        java.submit();
        sql.submit();
        web.submit();
    }
}