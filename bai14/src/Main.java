import java.util.Scanner;
import java.util.Locale;

public class Main{
    public static void main (String[] args){

    Person person = new Person("Dung", "sieu cap dep trai");
    Student student = new Student("Dung", "sieu cap dep trai", 3.60);
    Employee salary = new Employee("Dung", "sieu cap dep trai",5000000);
    person.ShowPerson();
    student.ShowGpa();
    salary.ShowSalary();
    }
}

