package dsa.test_lambda;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestEmployee {
    public static void main(String args[]){
        Address adr1 = new Address(123, "India");
        Address adr2 = new Address(124, "Japan");
        Address adr3 = new Address(125, "Canada");

        Employee employee1 = new Employee(2, "Saurabh", adr1);
        Employee employee2 = new Employee(3, "Gaurav", adr2);
        Employee employee3 = new Employee(1, "Kamal", adr2);

        List<Employee> list = List.of(employee1, employee2, employee3);
        Map<Integer, List<Employee>> map =
                list.stream().collect(Collectors.groupingBy(e -> e.getAddress().getPinCode()));
        map.forEach((key, e) -> System.out.println(key + "  =  " + e));
    }
}
