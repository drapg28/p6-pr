package studikasus1;

public abstract class StaffMember {
    protected String name;
    protected String address;
    protected String phone;

    /**
     * Konstruktor untuk mengatur informasi dasar anggota staf.
     */
    public StaffMember(String eName, String eAddress, String ePhone) {
        name = eName;
        address = eAddress;
        phone = ePhone;
    }

    /**
     * Mengembalikan informasi dasar sebagai String.
     */
    @Override
    public String toString() {
        String result = "Name: " + name + "\n";
        result += "Address: " + address + "\n";
        result += "Phone: " + phone;
        return result;
    }

    /**
     * Metode abstrak untuk pembayaran. Harus diimplementasikan oleh kelas turunan.
     */
    public abstract double pay();
}