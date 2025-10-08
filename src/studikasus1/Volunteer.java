package studikasus1;

public class Volunteer extends StaffMember {
    /**
     * Konstruktor untuk sukarelawan.
     */
    public Volunteer(String eName, String eAddress, String ePhone) {
        super(eName, eAddress, ePhone);
    }

    /**
     * Sukarelawan tidak menerima bayaran.
     */
    @Override
    public double pay() {
        return 0.0;
    }
}