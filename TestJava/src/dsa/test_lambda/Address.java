package dsa.test_lambda;

public class Address {
    int pinCode;
    String country;

    public Address(int pinCode, String country) {
        this.pinCode = pinCode;
        this.country = country;
    }

    public int getPinCode() {
        return pinCode;
    }

    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Address{" +
                "pinCode=" + pinCode +
                ", country='" + country + '\'' +
                '}';
    }
}
