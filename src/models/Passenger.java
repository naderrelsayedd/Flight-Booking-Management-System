package models;
public class Passenger {
    private String passengerId;
    private String name;
    private String passportNumber;

    public Passenger(String passengerId, String name, String passportNumber) {
        this.passengerId = passengerId;
        this.name = name;
        this.passportNumber = passportNumber;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public String displayPassenger() {
        return "Passenger ID: " + passengerId + " | Name: " + name
                + " | Passport: " + passportNumber;
    }
}
