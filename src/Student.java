import java.util.ArrayList;
import java.util.List;

public class Student {
    private  int age;
    private String name;
    private  int rollNo;
    private List<String> subjects;

    // Constructor - package private, only builder can create
    Student(StudentBuilder builder) {
       this.rollNo=builder.getRollNo();
       this.name=builder.getName();
       this.age=builder.getAge();
       this.subjects= builder.subjects;
    }

    public String toString() {
        return " roll number: " + this.rollNo +
                " age: " + this.age +
                " name: " + this.name +
                " subjects: " + subjects.get(0) + "," + subjects.get(1);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

}
