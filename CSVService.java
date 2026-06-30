package com.bridge;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

public class CSVService
{
    String fileName = "contacts.csv";

    public void writeCSV(ArrayList<ContactPerson> contacts)
    {
        try
        {
            CSVWriter writer =
                    new CSVWriter(new FileWriter(fileName));

            for(ContactPerson person : contacts)
            {
                String[] data = {
                        person.firstName,
                        person.lastName,
                        person.city,
                        person.state,
                        person.zip,
                        person.phone,
                        person.email
                };

                writer.writeNext(data);
            }

            writer.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public void readCSV()
    {
        try
        {
            CSVReader reader =
                    new CSVReader(new FileReader(fileName));

            String[] line;

            while((line = reader.readNext()) != null)
            {
                for(String value : line)
                {
                    System.out.print(value + " ");
                }
                System.out.println();
            }

            reader.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}