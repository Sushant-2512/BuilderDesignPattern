public class StudentRegistration {
    private StudentBuilder studentBuilder;

    public StudentRegistration(StudentBuilder studentBuilder) {
       this.studentBuilder=studentBuilder;
    }

    public  Student createStudent()
    {
      return   studentBuilder.setAge(23)
                .setName("sushant")
                .setRollNo(1).setSubject().build();
    }


}
