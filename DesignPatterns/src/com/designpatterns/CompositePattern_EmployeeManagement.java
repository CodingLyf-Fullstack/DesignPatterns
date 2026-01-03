package com.designpatterns;

import java.util.ArrayList;
import java.util.List;

/** Component */
interface Employee {
    void showDetails();
}


/** Leaf class */
class Developer implements Employee {
    private final String name;

    public Developer(String name) {
        this.name = name;
    }

    public void showDetails() {
        System.out.println("Developer: " + name);
    }
}


/** Composite class */
class Manager implements Employee {
    private final String name;
    private final List<Employee> team = new ArrayList<>();

    public Manager(String name) {
        this.name = name;
    }

    public void add(Employee e) {
        team.add(e);
    }

    public void showDetails() {
        System.out.println("Manager: " + name);
        for(Employee e : team) {
            e.showDetails();
        }
    }
}

public class CompositePattern_EmployeeManagement {
    public static void main(String[] args) {

        Employee dev1 = new Developer("Rahul");
        Employee dev2 = new Developer("Priya");

        Manager lead = new Manager("Arjun");
        lead.add(dev1);
        lead.add(dev2);

        Manager manager = new Manager("Srinivas");
        manager.add(lead);

        manager.showDetails();
    }
}

