package com.bridge;

import java.util.ArrayList;

public class AddressBook
{
    ArrayList<ContactPerson> contacts = new ArrayList<>();

    public void addContact(ContactPerson person)
    {
        contacts.add(person);
    }

    public void displayContacts()
    {
        for(ContactPerson person : contacts)
        {
            System.out.println(person);
        }
    }

    public void deleteContact(String firstName)
    {
        contacts.removeIf(person ->
                person.firstName.equals(firstName));
    }

    public void editContact(String firstName, String newCity)
    {
        for(ContactPerson person : contacts)
        {
            if(person.firstName.equals(firstName))
            {
                person.city = newCity;
            }
        }
    }
}