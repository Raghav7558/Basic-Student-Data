import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

class StudentDemo{
    String name;
    String roll;

    StudentDemo(String name,String roll){
        this.name = name;
        this.roll = roll;
    }
    void display(){
        System.out.println("Name: " + name + " | Roll: " + roll);
    }
}

public class Student {
    public static void main(String[] args){
        ArrayList<StudentDemo> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // LAD DATA FROM FILE
        try {
            File file = new File("students.txt");
            if(file.exists()){
                Scanner fileSc = new Scanner(file);

                while (fileSc.hasNextLine()){
                    String line = fileSc.nextLine();
                    String[] parts = line.split(",");

                    String name = parts[0];
                    String roll = parts[1];

                    list.add(new StudentDemo(name,roll));
                }
                fileSc.close();

            }
        }catch (Exception e){
            System.out.println("Error loading data");
        }
        while (true){
            System.out.println("\n--- Student Managment System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. Update Student");
            System.out.println("6. Exit");

            System.out.print("Enter choice");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                  System.out.print("Enter name; ");
                  String name = sc.nextLine();

                  System.out.print("Enter roll: ");
                  String roll = sc.nextLine();

                  list.add(new StudentDemo(name,roll));

                  // Save to file the entry of Student data
                    try{
                        FileWriter fw = new FileWriter("Students.txt",true);
                        fw.write(name + "," + roll + "\n");
                        fw.close();
                    }catch (Exception e){
                        System.out.println("Error saving data");
                    }
                  System.out.println("Student added!");
                  break;

                case 2:
                    if(list.isEmpty()){
                        System.out.println("NO Student Found");
                    }else{
                        for (StudentDemo s : list) {
                            s.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter roll to delete: ");
                    String r  = sc.nextLine();

                    boolean found = false;
                    for(int i = 0;i < list.size(); i++){
                        if(list.get(i).roll == r){
                            list.remove(i);
                            found = true;
                            System.out.println("Student deleted!");
                            break;
                        }
                    }
                    if (!found){
                        System.out.println("Student not found!");
                    }
                    rewriteFile(list);
                    break;


                case 4:
                    System.out.print("Enter Roll to Search");
                    String searchRoll = sc.nextLine();

                    boolean foundSearch = false;
                    for(StudentDemo s : list){
                        if (s.roll == searchRoll){
                            System.out.println("Student Found:");
                            s.display();
                            foundSearch = true;
                            break;
                        }
                    }

                    if(!foundSearch){
                        System.out.println("Student not found!");
                    }
                    break;
                case 5:
                    System.out.print("Enter roll to update: ");
                    String updateRoll = sc.nextLine();
                    sc.nextLine();

                    boolean foundUpdate = false;

                    for(StudentDemo s : list){
                        if(s.roll == updateRoll){
                            System.out.print("Enter new name: ");
                            String newName = sc.nextLine();

                            s.name = newName;
                            foundUpdate = true;
                            break;
                        }
                    }
                    if(!foundUpdate){
                        System.out.println("Student not found");
                    }
                    rewriteFile(list);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");

            }
        }
    }

    // method banaya (file update ke liye)
    public static void rewriteFile(ArrayList<StudentDemo> list){
        try {
            FileWriter fw = new FileWriter("students.txt");

            for(StudentDemo s : list){
                fw.write(s.name + "," + s.roll + "\n");
            }
            fw.close();
        }catch (Exception e){
            System.out.println("Error updating file");
        }
    }
}
