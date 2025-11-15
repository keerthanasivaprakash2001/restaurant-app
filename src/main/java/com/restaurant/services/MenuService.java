package main.java.com.restaurant.services;




import main.java.com.restaurant.exceptions.DuplicateEntryException;
import main.java.com.restaurant.exceptions.ResourceNotFoundException;
import main.java.com.restaurant.models.MenuItem;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;


public class MenuService {
    private final List<MenuItem> menuList = new ArrayList<>();
    private final HashSet<String> categories = new HashSet<>();


    public void addMenuItem(MenuItem item) throws DuplicateEntryException {
        for (MenuItem m : menuList) if (m.getId() == item.getId())
            throw new DuplicateEntryException("Menu ID already exists: " + item.getId());
        menuList.add(item);
        categories.add(item.getCategory());
    }


    public List<MenuItem> viewAll() { return new ArrayList<>(menuList); }


    public MenuItem findById(int id) {
        return menuList.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }


    public void updateMenuItem(int id, String name, double price, String category) throws ResourceNotFoundException {
        MenuItem m = findById(id);
        if (m == null) throw new ResourceNotFoundException("Menu item not found: " + id);
        m.setName(name); m.setPrice(price); m.setCategory(category);
        categories.add(category);
    }


    public void deleteMenuItem(int id) throws ResourceNotFoundException {
        Iterator<MenuItem> it = menuList.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) { it.remove(); return; }
        }
        throw new ResourceNotFoundException("Menu item not found: " + id);
    }


    public List<String> getCategories() { return new ArrayList<>(categories); }
}
