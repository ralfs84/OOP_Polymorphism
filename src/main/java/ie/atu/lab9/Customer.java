package ie.atu.lab9;

public class Customer implements Printable {
    private String name , email;

    public Customer(String email, String name) {
        this.name = name;
        this.email = email;


    }

    @Override
    public String getDisplayText() {
        return "Customer: " + name + " | Email: " + email;
    }


}
