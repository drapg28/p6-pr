package studikasus1;// Hourly.java
// Author: Lewis/Loftus
// Represents an employee that gets paid by the hour.

public class Hourly extends Employee {
    private int hoursWorked;

    /**
     * Konstruktor untuk karyawan per jam.
     */
    public Hourly(String eName, String eAddress, String ePhone, String socSecNumber, double rate) {
        super(eName, eAddress, ePhone, socSecNumber, rate);
        hoursWorked = 0;
    }

    /**
     * Menambahkan jam kerja.
     */
    public void addHours(int moreHours) {
        hoursWorked += moreHours;
    }

    /**
     * Menghitung dan mengembalikan gaji berdasarkan jam kerja.
     */
    @Override
    public double pay() {
        double payment = payRate * hoursWorked;
        hoursWorked = 0; // Reset jam setelah dibayar
        return payment;
    }

    /**
     * Mengembalikan informasi karyawan, termasuk jam kerja saat ini.
     */
    @Override
    public String toString() {
        String result = super.toString();
        result += "\nCurrent hours: " + hoursWorked;
        return result;
    }
}