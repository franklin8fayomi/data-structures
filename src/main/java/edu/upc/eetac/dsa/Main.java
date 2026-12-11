package edu.upc.eetac.dsa;

import java.util.Date;

public class Main {
    public static void main(String[] args) throws MyException {
        CompanyManager cm = new CompanyManagerImpl();
        cm.addCompany("UPC", "Universitat");
        cm.addCompany("Seat", "Cotxes");

        cm.addEmployee("Pere", "Garcia", new Date(), 2000, "UPC");
        cm.addEmployee("Anna", "Lopez", new Date(), 3000, "UPC");
        cm.addEmployee("Marc", "Puig", new Date(), 1500, "Seat");

        System.out.println("Companies: " + cm.findAllCompanies());
        System.out.println("By name: " + cm.findAllEmployeesOrderedByName());
        System.out.println("By salary: " + cm.findAllEmployeesOrderedBySalary());
        System.out.println("UPC: " + cm.employees("UPC"));

        try {
            cm.addEmployee("Joan", "Mas", new Date(), 1000, "NoExisteix");
        } catch (MyException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
