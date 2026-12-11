package edu.upc.eetac.dsa;

import java.util.*;

public class CompanyManagerImpl implements CompanyManager {

    private HashMap<String, Company> companies;

    public CompanyManagerImpl() {
        this.companies = new HashMap<>();
    }

    @Override
    public void addCompany(String companyName, String description) {
        companies.put(companyName, new Company(companyName, description));
    }

    @Override
    public void addEmployee(String name, String surname, Date birthday, double salary, String companyName) throws MyException {
        Company c = companies.get(companyName);
        if (c == null) {
            throw new MyException("Company not found: " + companyName);
        }
        c.addEmployee(new Employee(name, surname, birthday, salary));
    }

    private List<Employee> allEmployees() {
        List<Employee> all = new ArrayList<>();
        for (Company c : companies.values()) {
            all.addAll(c.getEmployees());
        }
        return all;
    }

    @Override
    public List<Employee> findAllEmployeesOrderedByName() {
        List<Employee> all = allEmployees();
        all.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return e1.getName().compareTo(e2.getName());
            }
        });
        return all;
    }

    @Override
    public List<Employee> findAllEmployeesOrderedBySalary() {
        List<Employee> all = allEmployees();
        all.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e1.getSalary(), e2.getSalary());
            }
        });
        return all;
    }

    @Override
    public List<Employee> employees(String company) {
        Company c = companies.get(company);
        if (c == null) {
            return new ArrayList<>();
        }
        return c.getEmployees();
    }

    @Override
    public List<Company> findAllCompanies() {
        return new ArrayList<>(companies.values());
    }
}
