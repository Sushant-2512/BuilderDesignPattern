public class MBAStudentsBuilder  extends  StudentBuilder{
    @Override
    public StudentBuilder setSubject() {
        super.subjects.add("Commerce");
        subjects.add("Management");
        return this;
    }
}
