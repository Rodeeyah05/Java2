package Gen;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Students<Integer,String> stRecord = new Students<>(221567,"Average");
        int id = stRecord.getStudentID();
        String grade = stRecord.getResults();
        System.out.println(id + "-"+ grade);

        List<StudentRecord<Integer,String,Integer>> students = new ArrayList<>();
        students.add (new StudentRecord<>(1,"Busayo",75));
        students.add (new StudentRecord<>(2,"Kingsley",60));
        students.add (new StudentRecord<>(3,"Smart",50));
        students.add (new StudentRecord<>(4,"Yemi",40));
        students.add (new StudentRecord<>(5,"King",90));

       // System.out.println(students);
        displayStudents(students);
    }
public static <ID,NM,SC> void displayStudents (List <StudentRecord<ID,NM,SC>> list){
        for(StudentRecord<ID,NM,SC> student : list){
            System.out.println("ID:"+ student.getId()+" "+ "Name:"+ student.getName()+ " "+"Score:"+ student.getScore());
        }
}
}
