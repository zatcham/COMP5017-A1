package comp5017.cw1.pkg2023;

public class Employee implements IEmployee {

    String name;
    String affiliation;

    public Employee(String n, String a) {
        name = n;
        affiliation = a;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getAffiliation() {
        return affiliation;
    }
}
