//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
   StudentRegistration studentRegistration=new StudentRegistration(new EngineerStudentBuilder());
  IO.println( studentRegistration.createStudent().toString());
  StudentRegistration mbaStudentRegistration=new StudentRegistration(new MBAStudentsBuilder());
  IO.println(mbaStudentRegistration.createStudent().toString());

}
