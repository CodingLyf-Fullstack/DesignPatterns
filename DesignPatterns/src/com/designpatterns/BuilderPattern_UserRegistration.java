package com.designpatterns;

/** Problematic code */

/*
 * // telescoping constructors
class User {
    User(String name) { }
    User(String name, String email) { }
    User(String name, String email, String phone) { }
    User(String name, String email, String phone, int age) { }
    User(String name, String email, String phone, int age, String address) { }
    // and the list keeps growing
}

}*/


class User {
    private final String name;     // required
    private final String email;    // required
    private final String phone;    // optional
    private final int age;         // optional
    private final String address;  // optional

    private User(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.phone = builder.phone;
        this.age = builder.age;
        this.address = builder.address;
    }

    public static class Builder {
        private final String name;
        private final String email;

        private String phone;
        private int age;
        private String address;

        public Builder(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}



public class BuilderPattern_UserRegistration {

	public static void main(String[] args) {
	User user = new User.Builder("Rahul", "rahul@example.com")
            .phone("9876543210")
            .age(25)
            .address("Hyderabad")
            .build();
	}
}
