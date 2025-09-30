package com.miguel.datatable;
public class Contacts{
    private String name;
    private String sex;
    private String city;

    public Contacts(){

    }
    public Contacts(String name, String sex, String city){
        this.name= name;
        this.sex=sex;
        this.city=city;
    }

    public String getName(){
        return name;
    }
    public String getSex(){
        return sex;
    }
    public String getCity(){
        return city;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setSex(String sex){
        this.sex=sex;
    }
    public void setCity(String city){
        this.city=city;
    }
}