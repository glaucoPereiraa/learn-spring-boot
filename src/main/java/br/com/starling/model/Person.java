package br.com.starling.model;

import java.io.Serializable;
import java.util.Objects;

public class Person implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String lastName;
    private String address;
    private String gender;

    // public static Person New(Long id, String name, String lastName, String address, String gender) {

    //     Person person = new Person();
    //     person.id = id;
    //     person.name = name;
    //     person.lastName = lastName;
    //     person.address = address;
    //     person.gender = gender;

    //     return person;
    // }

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
