package com.tap.Module;

public class Menu {
	private int menuid;
	private String menuname;
	private int price;
	private String isAvailable;
	private String decrption;
	private int resturantid;
	private int rating;
	private String imageURl;
	public Menu(int menuid, String menuname, int price, String isAvailable, String decrption, 
			int rating, String imageURl) {
		
		this.menuid = menuid;
		this.menuname = menuname;
		this.price = price;
		this.isAvailable = isAvailable;
		this.decrption = decrption;
		this.rating = rating;
		this.imageURl = imageURl;
	}
	
	public int getMenuid() {
		return menuid;
	}
	public void setMemuid(int memuid) {
		this.menuid = memuid;
	}
	public String getMenuname() {
		return menuname;
	}
	public void setMenuname(String menuname) {
		this.menuname = menuname;
	}
	public Menu(int menuid, String menuname, int price, String isAvailable, String decrption,
			int rating, String imageURl,int resturantid) {
		super();
		this.menuid = menuid;
		this.menuname = menuname;
		this.price = price;
		this.isAvailable = isAvailable;
		this.decrption = decrption;
		this.rating = rating;
		this.imageURl = imageURl;
		this.resturantid = resturantid;
	}

	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getIsAvailable() {
		return isAvailable;
	}
	public void setIsAvailable(String isAvailable) {
		this.isAvailable = isAvailable;
	}
	public String getDecrption() {
		return decrption;
	}
	public void setDecrption(String decrption) {
		this.decrption = decrption;
	}
	public int getResturantid() {
		return resturantid;
	}
	public void setResturantid(int resturantid) {
		this.resturantid = resturantid;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	
	
	public String getImageURl() {
		return imageURl;
	}
	public void setImageURl(String imageURl) {
		this.imageURl = imageURl;
	}
	@Override
	public String toString() {
		return "Memu [menuid=" + menuid + ", menuname=" + menuname + ", price=" + price + ", isAvailable=" + isAvailable
				+ ", decrption=" + decrption + ", resturantid=" + resturantid + ", rating=" + rating + ", imageURl="
				+ imageURl + "]";
	}
	
		

}
