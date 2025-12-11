package com.tap.Module;

public class Restaurant {
private int restaurantid;
private String restaurantname;
private String restaurantaddress;
private String restaurantrating;
private String ciliine;
private String restaurantdeliverytime;
private String isActive;
private String restaurantImageURL;
private int admin_userid;
private String description;

public Restaurant(int restaurantid, String restaurantname, String restaurantaddress, String restaurantrating,
		String ciliine, String restaurantdeliverytime, String isActive, String restaurantImageURL, String description) {
	super();
	this.restaurantid = restaurantid;
	this.restaurantname = restaurantname;
	this.restaurantaddress = restaurantaddress;
	this.restaurantrating = restaurantrating;
	this.ciliine = ciliine;
	this.restaurantdeliverytime = restaurantdeliverytime;
	this.isActive = isActive;
	this.restaurantImageURL = restaurantImageURL;
	this.description = description;
}


public Restaurant(int restaurantid, String restaurantname, String restaurantaddress, String restaurantrating,
		String ciliine, String restaurantdeliverytime, String isActive, String restaurantImageURL, int admin_userid) {
	super();
	this.restaurantid = restaurantid;
	this.restaurantname = restaurantname;
	this.restaurantaddress = restaurantaddress;
	this.restaurantrating = restaurantrating;
	this.ciliine = ciliine;
	this.restaurantdeliverytime = restaurantdeliverytime;
	this.isActive = isActive;
	this.restaurantImageURL = restaurantImageURL;
	this.admin_userid = admin_userid;
}
public Restaurant(int restaurantid, String restaurantname, String restaurantaddress, String restaurantrating,
		String ciliine, String restaurantdeliverytime, String isActive, String restaurantImageURL) {
	super();
	this.restaurantid = restaurantid;
	this.restaurantname = restaurantname;
	this.restaurantaddress = restaurantaddress;
	this.restaurantrating = restaurantrating;
	this.ciliine = ciliine;
	this.restaurantdeliverytime = restaurantdeliverytime;
	this.isActive = isActive;
	this.restaurantImageURL = restaurantImageURL;
	
}

public Restaurant(String restaurantname, String restaurantaddress, String restaurantrating, String ciliine,
		String restaurantdeliverytime, String isActive, String restaurantImageURL, int admin_userid,
		String description) {
	super();
	this.restaurantname = restaurantname;
	this.restaurantaddress = restaurantaddress;
	this.restaurantrating = restaurantrating;
	this.ciliine = ciliine;
	this.restaurantdeliverytime = restaurantdeliverytime;
	this.isActive = isActive;
	this.restaurantImageURL = restaurantImageURL;
	this.admin_userid = admin_userid;
	this.description = description;
}

public Restaurant(int restaurantid, String restaurantname, String restaurantaddress, String restaurantrating,
		String ciliine, String restaurantdeliverytime, String isActive, String restaurantImageURL, int admin_userid,
		String description) {
	
	this.restaurantid = restaurantid;
	this.restaurantname = restaurantname;
	this.restaurantaddress = restaurantaddress;
	this.restaurantrating = restaurantrating;
	this.ciliine = ciliine;
	this.restaurantdeliverytime = restaurantdeliverytime;
	this.isActive = isActive;
	this.restaurantImageURL = restaurantImageURL;
	this.admin_userid = admin_userid;
	this.description = description;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public Restaurant() {
	super();
}
public int getRestaurantid() {
	return restaurantid;
}
public void setRestaurantid(int restaurantid) {
	this.restaurantid = restaurantid;
}
public String getRestaurantname() {
	return restaurantname;
}
public void setRestaurantname(String restaurantname) {
	this.restaurantname = restaurantname;
}
public String getRestaurantaddress() {
	return restaurantaddress;
}
public void setRestaurantaddress(String restaurantaddress) {
	this.restaurantaddress = restaurantaddress;
}
public String getRestaurantrating() {
	return restaurantrating;
}
public void setRestaurantrating(String restaurantrating) {
	this.restaurantrating = restaurantrating;
}
public String getCiliine() {
	return ciliine;
}
public void setCiliine(String ciliine) {
	this.ciliine = ciliine;
}
public String getRestaurantdeliverytime() {
	return restaurantdeliverytime;
}
public void setRestaurantdeliverytime(String restaurantdeliverytime) {
	this.restaurantdeliverytime = restaurantdeliverytime;
}
public String getIsActive() {
	return isActive;
}
public void setIsActive(String isActive) {
	this.isActive = isActive;
}
public String getRestaurantImageURL() {
	return restaurantImageURL;
}
public void setRestaurantImageURL(String restaurantImageURL) {
	this.restaurantImageURL = restaurantImageURL;
}
public int getAdmin_userid() {
	return admin_userid;
}
public void setAdmin_userid(int admin_userid) {
	this.admin_userid = admin_userid;
}
@Override
public String toString() {
    return "Restaurant [restaurantid=" + restaurantid + ", restaurantname=" + restaurantname + 
           ", restaurantaddress=" + restaurantaddress + ", restaurantrating=" + restaurantrating + 
           ", ciliine=" + ciliine + ", restaurantdeliverytime=" + restaurantdeliverytime + 
           ", isActive=" + isActive + ", restaurantImageURL=" + restaurantImageURL +
           ", description=" + description + ", admin_userid=" + admin_userid + "]";
}


 
}