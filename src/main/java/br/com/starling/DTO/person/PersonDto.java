package br.com.starling.DTO.person;

public record PersonDto(
    Long id,
    String name,
    String lastName,
    String address,
    String gender
) {

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public String getGender() {
        return gender;
    }
}

