package com.bridge;

import java.io.*;
import java.util.ArrayList;

public class FileIOService
{
    String fileName = "addressbook.txt";

    public void writeData(ArrayList<ContactPerson> contacts)
    {
        try
        {
            BufferedWriter writer =
                    new BufferedWriter(new FileWriter(fileName));

            for(ContactPerson person : contacts)
            {
                writer.write(person.toString());
                writer.newLine();
            }

            writer.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    public void readData()
    {
        try
        {
            BufferedReader reader =
                    new BufferedReader(new FileReader(fileName));

            String line;

            while((line = reader.readLine()) != null)
            {
                System.out.println(line);
            }

            reader.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}