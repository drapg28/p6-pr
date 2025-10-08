package studikasus1;// Employee.java
// Author: Lewis/Loftus
// Represents a general paid employee.

public class Employee extends StaffMember {
    protected String socialSecurityNumber;
    protected double payRate;

    /**
     * Konstruktor untuk mengatur karyawan dengan informasi spesifik.
     */
    public Employee(String eName, String eAddress, String ePhone, String socSecNumber, double rate) {
        super(eName, eAddress, ePhone);
        socialSecurityNumber = socSecNumber;
        payRate = rate;
    }

    /**
     * Mengembalikan informasi karyawan, termasuk nomor jaminan sosial.
     */
    @Override
    public String toString() {
        String result = super.toString();
        result += "\nSocial Security Number: " + socialSecurityNumber;
        return result;
    }

    /**
     * Mengembalikan tingkat pembayaran.
     */
    @Override
    public double pay() {
        return payRate;
    }
}