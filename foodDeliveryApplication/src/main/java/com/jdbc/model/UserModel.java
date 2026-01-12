package com.jdbc.model;

public class UserModel {
    private int id;
    private String name;
    private String email;
    private String password;
    private long phone;
    private String city;
    
    public UserModel() {
    }

    
	public UserModel(String name, String email, String password, long phone, String city) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.phone = phone;
		this.city = city;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return "UserModel [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + ", phone="
				+ phone + ", city=" + city + "]";
	}
	
	
    
    
    
    
    
    
    
  	

}
