package com.example.lista_1_1.model;

import org.jetbrains.annotations.NotNull;

import java.io.Serializable;

public class BussinesCard implements Serializable {
    private String firstName;

    private String lastName;
    private String phoneNumber;

    private String email;

    public BussinesCard(String firstName, String lastName, String phoneNumber, String email){
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public BussinesCard(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;

    }


    public String getFirstName(){ return firstName;}
    public String getLastName(){ return lastName;}
    public String getPhoneNumber(){ return phoneNumber;}
    public String getEmail(){ return email;}

    public void setFirstName(String firstName){ this.firstName = firstName;}
    public void setLastName(String lastName){ this.lastName = lastName;}
    public void setPhoneNumber(String phoneNumber){ this.phoneNumber = phoneNumber;}
    public void setEmail(String email){ this.email = email;}

}
