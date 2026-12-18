public class Teacher extends Person {

    public Teacher(String name, String id) {
        super(name, id);
    }

    @Override
    public String getRole() {
        return "Teacher";
    }
}
