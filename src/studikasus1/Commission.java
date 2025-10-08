package studikasus1;// Commission.java
// Represents an hourly employee who also earns commission on sales.

public class Commission extends Hourly {
    private double totalSales;
    private final double commissionRate;

    /**
     * Konstruktor untuk karyawan komisi.
     */
    public Commission(String eName, String eAddress, String ePhone, String socSecNumber, double rate, double commissionRate) {
        super(eName, eAddress, ePhone, socSecNumber, rate);
        this.commissionRate = commissionRate;
        this.totalSales = 0;
    }

    /**
     * Menambahkan total penjualan yang dibuat.
     */
    public void addSales(double sales) {
        this.totalSales += sales;
    }

    /**
     * Menghitung gaji dari upah per jam ditambah komisi penjualan.
     */
    @Override
    public double pay() {
        double hourlyPayment = super.pay(); // Memanggil pay() dari kelas Hourly
        double commissionPayment = totalSales * commissionRate;
        double totalPayment = hourlyPayment + commissionPayment;
        totalSales = 0; // Reset penjualan setelah dibayar
        return totalPayment;
    }

    /**
     * Mengembalikan informasi karyawan, termasuk total penjualan.
     */
    @Override
    public String toString() {
        String result = super.toString();
        result += "\nTotal Sales: " + totalSales;
        return result;
    }
}