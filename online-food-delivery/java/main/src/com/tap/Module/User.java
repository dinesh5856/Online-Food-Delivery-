package com.tap.Module;
import java.sql.Timestamp;
public class User {
 private int userid;
 private String username;
 private String useremail;
 private String number;
 private String password;
 private String address;
 private String role;
 private Timestamp cretedDate; 
 private Timestamp lastDate;
 public User(){
	 
 }
 public User(int userid, String username, String useremail, String number, String password, String address, String role) {
	super();
	this.userid = userid;
	this.username = username;
	this.useremail = useremail;
	this.number = number;
	this.password = password;
	this.address = address;
	this.role = role;
	
 }
 public User( String username, String useremail, String number, String password, String address, String role) {
		super();
		
		this.username = username;
		this.useremail = useremail;
		this.number = number;
		this.password = password;
		this.address = address;
		this.role = role;
		
	 }
 public int getUserid() {
	return userid;
 }
 public void setUserid(int userid) {
	this.userid = userid;
 }
 public String getUsername() {
	return username;
 }
 public void setUsername(String username) {
	this.username = username;
 }
 public String getUseremail() {
	return useremail;
 }
 public void setUseremail(String useremail) {
	this.useremail = useremail;
 }
 public String getNumber() {
	return number;
 }
 public void setNumber(String number) {
	this.number = number;
 }
 public String getPassword() {
	return password;
 }
 public void setPassword(String password) {
	this.password = password;
 }
 public String getAddress() {
	return address;
 }
 public void setAddress(String address) {
	this.address = address;
 }
 public String getRole() {
	return role;
 }
 public void setRole(String role) {
	this.role = role;
 }
 public Timestamp getCretedDate() {
	return cretedDate;
 }
 public void setCretedDate(Timestamp cretedDate) {
	this.cretedDate = cretedDate;
 }
 public Timestamp getLastDate() {
	return lastDate;
 }
 public void setLastDate(Timestamp lastDate) {
	this.lastDate = lastDate;
 }
 @Override
 public String toString() {
	return "User [userid=" + userid + ", username=" + username + ", useremail=" + useremail + ", number=" + number
			+ ", password=" + password + ", address=" + address + ", role=" + role + ", cretedDate=" + cretedDate
			+ ", lastDate=" + lastDate + "]";
 }
 
 
 
}
