package model;
import lombok.Data;

import java.util.List;

@Data
public class Customer {

    public String firstName;
    public String lastName;
    public String postCode;
    public List<Integer> accountNumbers;

    public Customer(String firstName, String lastName, String postCode, List<Integer> accountNumbers)
    {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postCode = postCode;
        this.accountNumbers = accountNumbers;
    }

}
