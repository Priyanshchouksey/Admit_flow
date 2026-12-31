package com.admit_flow.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "institution")

public class Institution {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
     
     private String name;
     
     private String code;
     
     public Institution(){
    	 
     }
     
     public Long getId() {return id;}
     public String getName() {return name;}
     public void setName(String name) {this.name = name;}
     public String getCode() {return code;}
     public void setCode(String code ) {this.code = code;}
}
