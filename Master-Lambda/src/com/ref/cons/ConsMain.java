package com.ref.cons;

public class ConsMain
{
    public static void main(String[] args) {
        System.out.println("Learning Constructor Reference");




            //Constructor reference
           //ClassName::newKeyword
            Provider provider = Students::new;


            Students students = provider.getStudents();

            students.display();

        }
    }

