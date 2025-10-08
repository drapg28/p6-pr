package studikasus1;// Executive.java
// Author: Lewis/Loftus
// Represents an executive staff member, who can earn a bonus.

public class Executive extends Employee {
    private double bonus;

    /**
     * Konstruktor untuk eksekutif.
     */
    public Executive(String eName, String eAddress, String ePhone, String socSecNumber, double rate) {
        super(eName, eAddress, ePhone, socSecNumber, rate);
        bonus = 0;
    }

    /**
     * Memberikan bonus kepada eksekutif ini.
     */
    public void awardBonus(double execBonus) {
        bonus = execBonus;
    }

    /**
     * Menghitung gaji, yaitu pembayaran reguler ditambah bonus.
     */
    @Override
    public double pay() {
        double payment = super.pay() + bonus;
        bonus = 0; // Reset bonus setelah dibayar
        return payment;
    }
}