package com.res.model;

public class ContactPojo {

	private int customer_id;
	private String name;
	private String email;
	private String subject;
	private String message;
	private String created_at;
	public ContactPojo(int customer_id, String name, String email, String subject, String message, String created_at) {
		super();
		this.customer_id = customer_id;
		this.name = name;
		this.email = email;
		this.subject = subject;
		this.message = message;
		this.created_at = created_at;
	}
	public int getCustomer_id() {
		return customer_id;
	}
	public void setCustomer_id(int customer_id) {
		this.customer_id = customer_id;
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
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}
	@Override
	public String toString() {
		return "ContactPojo [customer_id=" + customer_id + ", name=" + name + ", email=" + email + ", subject="
				+ subject + ", message=" + message + ", created_at=" + created_at + "]";
	}
  }
