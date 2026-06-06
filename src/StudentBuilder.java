import java.util.ArrayList;
import java.util.List;

public abstract class  StudentBuilder {
    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public List<String> getSubjects() {
        return subjects;
    }

    public int getRollNo() {
        return rollNo;
    }

    private  int age;
    private String name;
    private  int rollNo;
    protected List<String> subjects=new ArrayList<>();
 public  StudentBuilder setAge(int age)
   {
       this.age=age;
       return this;
   }

 public   StudentBuilder setName(String name)
 {
       this.name=name;
       return this;
 }

 public  StudentBuilder setRollNo(int rollNo)
 {
       this.rollNo=rollNo;
       return this;
 }

 public abstract   StudentBuilder setSubject();


 public  Student build()
 {
       return  new Student(this);
 }
}
