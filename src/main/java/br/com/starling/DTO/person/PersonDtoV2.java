package br.com.starling.DTO.person;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public record PersonDtoV2(
    @JsonIgnore
    Long id,
    @JsonProperty("name")
    String name,
    @JsonProperty("last_name")
    String lastName,
    @JsonProperty("address")
    String address,
    @JsonProperty("gender")
    String gender,
    @JsonProperty("birth_day")
    Date birthDay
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

    public Date getBirthDay() {
        return birthDay;
    }
}

