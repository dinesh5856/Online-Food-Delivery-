package com.tap.Dao;



import java.util.List;

import com.tap.Module.Menu;

public interface Memudao {
		Menu getMemu(int menuid);
		 void addMemu(Menu menu);
		 void updateMemu(Menu menu);
		 void deleteMemu(int menuid);
		  List<Menu> getAllMemu();
		  List<Menu> getMemubyrestaurant(int resturantid);
	

}
