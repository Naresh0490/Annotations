package com.bridge;

import java.util.Scanner;

public class AddressBookMain
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Address Book");

        AddressBook book = new AddressBook();

        System.out.println("Enter First Name:");
        String firstName = scanner.nextLine();

        System.out.println("Enter Last Name:");
        String lastName = scanner.nextLine();

        System.out.println("Enter Address:");
        String address = scanner.nextLine();

        System.out.println("Enter City:");
        String city = scanner.nextLine();

        System.out.println("Enter State:");
        String state = scanner.nextLine();

        System.out.println("Enter Zip:");
        String zip = scanner.nextLine();

        System.out.println("Enter Phone:");
        String phone = scanner.nextLine();

        System.out.println("Enter Email:");
        String email = scanner.nextLine();

        ContactPerson person =
                new ContactPerson(firstName, lastName,
                        address, city, state,
                        zip, phone, email);

        book.addContact(person);

        System.out.println("Contacts:");
        book.displayContacts();

        FileIOService fileService = new FileIOService();
        fileService.writeData(book.contacts);

        System.out.println("Reading From File:");
        fileService.readData();
    }
}