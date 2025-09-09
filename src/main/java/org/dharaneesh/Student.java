package org.dharaneesh;

import jakarta.persistence.*;

import java.util.List;

@Entity(name = "Students")
public class Student {

    @Id()
    @Column(name = "RollNo")
    private int sRollNo;

    @Column(name = "Name")
    private String sName;

    @Column(name = "Age")
    private int sAge;

    @Transient
    private String Gender;

    @OneToMany(mappedBy = "student")
    private List<Laptop> laptops;

    public int getsRollNo() {
        return sRollNo;
    }

    public void setsRollNo(int sRollNo) {
        this.sRollNo = sRollNo;
    }

    public String getsName() {
        return sName;
    }

    public void setsName(String sName) {
        this.sName = sName;
    }

    public int getsAge() {
        return sAge;
    }

    public void setsAge(int sAge) {
        this.sAge = sAge;
    }

    public String getGender() {
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    public List<Laptop> getLaptops() {
        return laptops;
    }

    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    @Override
    public String toString() {
        return "Student{" +
                "sRollNo=" + sRollNo +
                ", sName='" + sName + '\'' +
                ", sAge=" + sAge +
                ", Gender='" + Gender + '\'' +
                ", laptop=" + laptops +
                '}';
    }
}
