public class EngineerStudentBuilder  extends StudentBuilder{

    @Override
    public StudentBuilder setSubject() {
        super.subjects.add("Math");
        subjects.add("Science");
        return this;
    }
}
