package cache;

import functionalPrograming.Employee;

public class LRUCacheTest {

    public static void main(String[] args) {
        Employee[] empArray = new Employee[]{
                new Employee("Jeff Bezos","Amazon", 100000.0),
                new Employee("Bill Gates", "Microsoft",200000.0),
                new Employee("Mark Zuckerberg", "Facebook",300000.0),
                new Employee("Sunder pichai", "Google",400000.0)
        };

        Cache<String, Employee> employeeCache = new LRUCache<String, Employee>(3);
        employeeCache.put("emp1",empArray[0]);
        employeeCache.put("emp2",empArray[1]);
        employeeCache.put("emp3",empArray[2]);
        System.out.println(employeeCache.get("emp1"));
        System.out.println(employeeCache.get("emp3"));
        employeeCache.put("emp4",empArray[3]);
        System.out.println(employeeCache);
    }
}
