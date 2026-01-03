package com.designpatterns;

import java.util.HashMap;
import java.util.Map;


/** Flyweight Interface */
interface RoomFlyweight {
    void book(String guest, String date); // extrinsic
}

/** Concrete Flyweight */

class Room implements RoomFlyweight {
    private final String type; // intrinsic
    private final String bed;  // intrinsic
    private final String view; // intrinsic

    public Room(String type, String bed, String view) {
        this.type = type;
        this.bed = bed;
        this.view = view;
    }

    public void book(String guest, String date) { // extrinsic
        System.out.println(type + " booked by " + guest + " on " + date);
    }
}

/** Flyweight factory */
class RoomFactory {
	private static final Map<String, Room> rooms = new HashMap<>();

	public static Room getRoom(String type) {
		if (!rooms.containsKey(type)) {
			rooms.put(type, new Room("Deluxe", "King Bed", "City View"));
		}
		return rooms.get(type);
	}
}

public class Flyweight_HotelBooking {
    public static void main(String[] args) {
        RoomFlyweight r1 = RoomFactory.getRoom("Deluxe");
        r1.book("Ravi", "12-June");

        RoomFlyweight r2 = RoomFactory.getRoom("Deluxe");
        r2.book("Sneha", "13-June");
    }
}







