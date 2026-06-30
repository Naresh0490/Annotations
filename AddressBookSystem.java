package com.bridge;

import java.util.HashMap;

public class AddressBookSystem
{
    HashMap<String, AddressBook> books = new HashMap<>();

    public void addAddressBook(String name, AddressBook book)
    {
        books.put(name, book);
    }

    public void displayAddressBooks()
    {
        for(String name : books.keySet())
        {
            System.out.println(name);
        }
    }

    public AddressBook getAddressBook(String name)
    {
        return books.get(name);
    }
}