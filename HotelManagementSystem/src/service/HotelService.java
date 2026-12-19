// Student ID: <YOUR_STUDENT_ID>
package service;

import java.util.ArrayList;
import model.Guest;

public class HotelService {
    private ArrayList<Guest> guests = new ArrayList<>();

    public boolean addGuest(Guest guest) {
        if (searchGuest(guest.getGuestId()) != null) {
            return false;
        }
        if (isRoomOccupied(guest.getRoomNumber(), null)) {
            return false;
        }
        guests.add(guest);
        return true;
    }

    public ArrayList<Guest> getAllGuests() {
        return guests;
    }

    public Guest searchGuest(String guestId) {
        for (Guest g : guests) {
            if (g.getGuestId().equalsIgnoreCase(guestId)) {
                return g;
            }
        }
        return null;
    }

    public boolean isRoomOccupied(String roomNumber, String excludeGuestId) {
        for (Guest g : guests) {
            if (g.getRoomNumber().equalsIgnoreCase(roomNumber)) {
                if (excludeGuestId == null || !g.getGuestId().equalsIgnoreCase(excludeGuestId)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean updateGuest(String guestId, String name, String email, String phone,
                               String roomNumber, String roomType, int nights, double pricePerNight) {
        Guest g = searchGuest(guestId);
        if (g == null || isRoomOccupied(roomNumber, guestId)) {
            return false;
        }
        g.setName(name);
        g.setEmail(email);
        g.setPhone(phone);
        g.setRoomNumber(roomNumber);
        g.setRoomType(roomType);
        g.setNights(nights);
        g.setPricePerNight(pricePerNight);
        return true;
    }

    public boolean deleteGuest(String guestId) {
        Guest g = searchGuest(guestId);
        if (g != null) {
            guests.remove(g);
            return true;
        }
        return false;
    }

    public double getTotalRevenue() {
        double total = 0.0;
        for (Guest g : guests) {
            total += g.getTotalBill();
        }
        return total;
    }
}
