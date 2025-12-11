package com.tap.Module;

import java.util.Collection;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {

    // key = product id, value = Cartitems object
    private Map<Integer, Cartitem> items = new LinkedHashMap<>();

    // ADD: if item with same id exists, increase its qty
    public void add(Cartitem cartItem) {
        // use the passed parameter cartItem, not "cartitems"
        Cartitem existing = items.get(cartItem.getId());
        if (existing == null) {
            // put new item
            items.put(cartItem.getId(), cartItem);
        } else {
            // update quantity
            int newQty = existing.getQty() + cartItem.getQty();
            existing.setQty(newQty);
        }
    }

    // UPDATE: set new quantity for given id
    public void update(int id, int newQty) {
    	if(items.containsKey(id))
    	{
    		if(newQty<=0)
    		{
    			items.remove(id);
    		}
    		else
    		{
    			items.get(id).setQty(newQty);
    		}
    	}
    }

    // REMOVE: remove item with given id
    public void remove(int id) {
        items.remove(id);
    }

    // get all items (useful for JSP/view)
    public Collection<Cartitem> getItems() {
        return items.values();
    }
    public double getTotalPrice() {
        return items.values().stream()
                .mapToDouble(item -> item.getPrice() * item.getQty())
                .sum();
    }
}