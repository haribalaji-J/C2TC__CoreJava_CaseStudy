package com.tnsif.onlineshopping.services;
import com.tnsif.onlineshopping.entities.admin;
import java.util.*;

public class adminservice {
    private static List<admin> admins = new ArrayList<>();

    public void addAdmin(admin admin) { admins.add(admin); }
    public List<admin> getAllAdmins() { return admins; }
}