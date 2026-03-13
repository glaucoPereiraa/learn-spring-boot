package br.com.starling.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Person implements Serializable {

    @Id @GeneratedValue
    private Long id;
    private String name;
    private String lastName;
    private String address;
    private String gender;
    private Date birthDay;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Date getBirthDay() {
        return birthDay;
    }

    public void setBirthDay(Date birthDay) {
        this.birthDay = birthDay;
    }

    public boolean equals(Person person) {
        if (!(person instanceof Person)) return false;
        return person.getId().equals(this.id) && person.getName().equals(this.name)
            && person.getLastName().equals(this.lastName) && person.getAddress().equals(this.address)
            && person.getGender().equals(this.gender);
    }

     public int hashCode() {
        return Objects.hash(id, name, lastName, address, gender);
    }
}
