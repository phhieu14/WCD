package model;

public class Employee {
    private String employeeId;
    private String employeeName;
    private String birthday;
    private String phoneNumber;
    private String email;

    public Employee() {}

    public Employee(String employeeId, String employeeName, String birthday,
                    String phoneNumber, String email) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.birthday = birthday;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // getter – setter đầy đủ
}
