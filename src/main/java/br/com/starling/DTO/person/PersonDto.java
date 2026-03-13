package br.com.starling.DTO.person;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"name", "last_name", "address", "gender"})
public record PersonDto(

    @JsonIgnore
    Long id,
    @JsonProperty("name")
    String name,
    @JsonProperty("last_name")
    String lastName,
    @JsonProperty("address")
    String address,
    @JsonProperty("gender")
    String gender
) {

    @JsonIgnore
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

