package com.example.formvalidation.entity;

import com.example.formvalidation.PhoneNumber;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Entity
public class User
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Name Cannot Be Blank")//Not Blank does not accept "", " ",null,also it work only with String
    private String name;
    @NotNull             //Not null accept "",[], but null is invalid
    private String surname;
    @NotEmpty(message = "UserName cannot be Empty")//NotEmpty accept " "
    private String username;
    @NotBlank(message = "Password Cannot Be Blank")
    @Size(min = 8 ,max = 20,message = "Password Must Be Of 8-20 Character!")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).*$",message = "Password must contain uppercase, lowercase, number and special character")
    private String password;
    @Min(value = 18,message = "Age Must BE Greater Than 18")
    @Max(value = 200)
    private int age;
    @Positive(message = "Salary Must Be Greater Than 0")
    private Double salary;
    @Digits(integer = 20,fraction = 2,message = "Account Balance Cannot Be Greater Than 100 Figures")//account balance cannot be greater than 100 figures
    @Column(precision = 22,scale = 2)
    private BigDecimal accountBalance;
    @Email(message = "Invalid Email Format")
    private String email;
    private String companyEmail;
    @Past(message = "It Should Be A Past Date")//there is @Future also for future dates
    private LocalDate dateOfBirth;
    @Size(min = 1,message = "There Should Be At least One Technology")
    @NotEmpty(message = "Technologies Must Not Be Null")
    private List<String> technologies;
    @PhoneNumber
    private String phoneNumber;

    public  Long getId() {
        return id;
    }

    public void setId( Long id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public BigDecimal getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(BigDecimal accountBalance) {
        this.accountBalance = accountBalance;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCompanyEmail() {
        return companyEmail;
    }

    public void setCompanyEmail(String companyEmail) {
        this.companyEmail = companyEmail;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public List<String> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<String> technologies) {this.technologies = technologies;}

    public String getPhoneNumber() { return phoneNumber; }

    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}
