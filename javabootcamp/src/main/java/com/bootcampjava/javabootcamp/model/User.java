package com.bootcampjava.javabootcamp.model;

public class User {

  public String name;
  public int phone;
  public boolean login;

  public void setName(){

  }

  public boolean setLogin( String  nama, String password ){
    boolean taniaLogin = true;
    String username = "Tania";
    String userPassword = "123";

    if (username == nama && userPassword == password){
      System.out.printf("user login : " + taniaLogin);
    }
    else {
      taniaLogin = false;
    }

     return  taniaLogin;
  }

  public Integer penjumlahan (int angka1, int angka2){
    int penjumlahan = angka1 + angka2;
    return  penjumlahan;
  }
  public String getName(){
    name ="George";
    return  name;
  }

  public String setUsername(String name){
   return name;
  }



}
