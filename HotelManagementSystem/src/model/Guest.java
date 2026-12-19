// Student ID: <YOUR_STUDENT_ID>
package model;

public class Guest extends Person {
    private String guestId;
    private String roomNumber;
    private String roomType;
    private int nights;
    private double pricePerNight;

    public Guest(String guestId, String name, String email, String phone,
                 String roomNumber, String roomType, int nights, double pricePerNight) {
        super(name, email, phone);
        this.guestId = guestId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.nights = nights;
        this.pricePerNight = pricePerNight;
    }

    public String getGuestId() {
        return guestId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNights() {
        return nights;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public double getTotalBill() {
        return nights * pricePerNight;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setNights(int nights) {
        this.nights = nights;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    @Override
    public void displayDetails() {
        System.out.println("Guest ID      : " + guestId);
        System.out.println("Name          : " + getName());
        System.out.println("Email         : " + getEmail());
        System.out.println("Phone         : " + getPhone());
        System.out.println("Room Number   : " + roomNumber);
        System.out.println("Room Type     : " + roomType);
        System.out.println("Nights        : " + nights);
        System.out.println("Price/Night   : " + pricePerNight);
        System.out.println("Total Bill    : " + getTotalBill());
    }
}
