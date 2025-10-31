package com.estn.presentation.model;

public class ClientModel {

	    private int id;
	    private String nom;
	    private String prenom;
	    private int age;

	    public ClientModel() {}

	    public int getId() { 
	    	return id; 
	    	}
	    public void setId(int id) { 
	    	this.id = id; 
	    	}

	    public String getNom() {
	    	return nom;
	    	}
	    public void setNom(String nom) {
	    	this.nom = nom; 
	    	}

	    public String getPrenom() {
	    	return prenom;
	    	}
	    public void setPrenom(String prenom) { 
	    	this.prenom = prenom; 
	    	}

	    public int getAge() { 
	    	return age;
	    	}
	    public void setAge(int age) {
	    	this.age = age;
	    	}
	}


