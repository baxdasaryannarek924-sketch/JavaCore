package homeworks.employeecompany;

import java.util.Scanner;

public class EmployeeDemo {
    private static Scanner scanner = new Scanner(System.in);
    private static CompanyStorage companyStorage = new CompanyStorage();
    private static EmployeeStorage employeeStorage = new EmployeeStorage();

    private static final String EXIT = "0";
    private static final String ADD_EMPLOYEE = "1";
    private static final String PRINT_ALL_EMPLOYEES = "2";
    private static final String SEARCH_EMPLOYEE_BY_ID = "3";
    private static final String SEARCH_EMPLOYEES_BY_COMPANY_NAME = "4";
    private static final String ADD_COMPANY = "5";
    private static final String PRINT_ALL_COMPANIES = "6";
    private static final String SEARCH_COMPANY_BY_ID = "7";
    private static final String PRINT_EMPLOYEES_BY_COMPANY_ID = "8";
    private static final String CHANGE_EMPLOYEE_COMPANY = "9";
    private static final String PRINT_EMPLOYEE_COMPANY = "10";

    public static void main(String[] args) {
        boolean isRun = true;
        while (isRun) {
            printCommands();
            String command = scanner.nextLine();
            switch (command) {
                case EXIT:
                    isRun = false;
                    break;
                case ADD_EMPLOYEE:
                    addEmployee();
                    break;
                case PRINT_ALL_EMPLOYEES:
                    employeeStorage.printAll();
                    break;
                case SEARCH_EMPLOYEE_BY_ID:
                    searchEmployeeById();
                    break;
                case SEARCH_EMPLOYEES_BY_COMPANY_NAME:
                    searchEmployeeByCompanyName();
                    break;
                case ADD_COMPANY:
                    addCompany();
                    break;
                case PRINT_ALL_COMPANIES:
                    printAllCompanies();
                    break;
                case SEARCH_COMPANY_BY_ID:
                    searchCompanyById();
                    break;
                case PRINT_EMPLOYEES_BY_COMPANY_ID:
                    printEmployeesByCompanyID();
                    break;
                case CHANGE_EMPLOYEE_COMPANY:
                    changeEmployeeCompany();
                    break;
                case PRINT_EMPLOYEE_COMPANY:
                    printEmployeeCompany();
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
            }
        }
    }

    public static void printCommands() {
        System.out.println(EXIT + " - EXIT");
        System.out.println();
        System.out.println(ADD_EMPLOYEE + " - ADD EMPLOYEE");
        System.out.println(PRINT_ALL_EMPLOYEES + " - PRINT ALL EMPLOYEES");
        System.out.println(SEARCH_EMPLOYEE_BY_ID + " - SEARCH EMPLOYEE BY ID");
        System.out.println(SEARCH_EMPLOYEES_BY_COMPANY_NAME + " - SEARCH EMPLOYEES BY COMPANY NAME");
        System.out.println();
        System.out.println(ADD_COMPANY + " - ADD COMPANY");
        System.out.println(PRINT_ALL_COMPANIES + " - PRINT ALL COMPANIES");
        System.out.println(SEARCH_COMPANY_BY_ID + " - SEARCH COMPANY BY ID");
        System.out.println(PRINT_EMPLOYEES_BY_COMPANY_ID + " - PRINT EMPLOYEES BY COMPANY ID");
        System.out.println(CHANGE_EMPLOYEE_COMPANY + " - CHANGE EMPLOYEE COMPANY");
        System.out.println(PRINT_EMPLOYEE_COMPANY + " - PRINT EMPLOYEE COMPANY");
        System.out.println();
    }

    private static void printEmployeeCompany() {
        System.out.println("Enter Employee ID:");
        String employeeID = scanner.nextLine();
        Employee employee = employeeStorage.getById(employeeID);
        if (employee == null) {
            System.out.println("Employee with ID " + employeeID + " not found.");
            return;
        }
        System.out.println(employee.getName() + " " + employee.getSurname());
        System.out.println("Company information:");
        if (employee.getCompany() != null) {
            System.out.println(employee.getCompany());
        } else {
            System.out.println("Employee is not with the company.");
        }
    }

    private static void changeEmployeeCompany() {
        System.out.println("Enter Employee ID:");
        String employeeID = scanner.nextLine();
        System.out.println("Enter new company ID:");
        String newCompanyID = scanner.nextLine();
        employeeStorage.ChangeCompany(employeeID, newCompanyID, companyStorage);
    }

    private static void printEmployeesByCompanyID() {
        System.out.println("Enter company ID:");
        String companyID = scanner.nextLine();
        employeeStorage.printByCompanyId(companyID);
    }

    private static void searchCompanyById() {
        System.out.println("Enter company ID:");
        String companyID = scanner.nextLine();
        Company company = companyStorage.getById(companyID);
        if (company == null) {
            System.out.println("Company with ID " + companyID + " not found.");
            return;
        }
        System.out.println("Company found:");
        System.out.println(company);
    }

    private static void printAllCompanies() {
        System.out.println("Companies:");
        companyStorage.printAllCompanies();
    }

    private static void searchEmployeeByCompanyName() {
        System.out.println("Enter company name:");
        String companyName = scanner.nextLine();
        employeeStorage.printByCompanyName(companyName);
    }

    private static void addCompany() {
        System.out.println("Enter company ID:");
        String companyID = scanner.nextLine();
        System.out.println();
        System.out.println("Enter company name:");
        String companyName = scanner.nextLine();
        System.out.println();
        System.out.println("Enter industry:");
        String companyIndustry = scanner.nextLine();
        System.out.println();
        System.out.println("Enter country:");
        String companyCountry = scanner.nextLine();

        Company company = new Company(companyName, companyID, companyIndustry, companyCountry);
        companyStorage.add(company);
        System.out.println("Company successfully added!");
        System.out.println();
    }

    private static void searchEmployeeById() {
        System.out.println("Enter Employee ID:");
        String employeeID = scanner.nextLine();
        Employee employee = employeeStorage.getById(employeeID);
        if (employee == null) {
            System.out.println("Employee with ID " + employeeID + " not found.");
            return;
        }
        System.out.println("Employee found:");
        System.out.println(employee.getName() + " " + employee.getSurname());
        System.out.println("Position: " + employee.getPosition());
        if (employee.getCompany() != null) {
            System.out.println("Company: " + employee.getCompany().getName());
        } else {
            System.out.println("Employee is not with the company.");
        }
    }

    private static void addEmployee() {
        System.out.println("Enter Employee name:");
        String name = scanner.nextLine();
        System.out.println();
        System.out.println("Enter Employee surname:");
        String surname = scanner.nextLine();
        System.out.println();
        System.out.println("Enter Employee ID:");
        String employeeID = scanner.nextLine();
        System.out.println();
        System.out.println("Enter Employee salary:");
        double salary = Double.parseDouble(scanner.nextLine());
        System.out.println();
        System.out.println("Enter Employee position:");
        String position = scanner.nextLine();
        System.out.println();
        System.out.println("Enter company ID:");
        String companyID = scanner.nextLine();
        Company company = companyStorage.getById(companyID);
        Employee employee = new Employee(name, surname, employeeID, salary, company, position);
        employeeStorage.add(employee);
        System.out.println("Employee successfully added!");
        System.out.println();
    }
}
