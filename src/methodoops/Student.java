package methodoops;
;public class Student {
            String clname = " s k university" ;

            String address = "chennai";
            public void Display(String name,int id ,int marks){
                System.out.println("Name  =" + name);
                System.out.println("ID = " +  id);
                System.out.println("Marks =" + marks);
                System.out.println("Collage name ="+    clname);

                System.out.println( "Collage Address =" +   address);
                System.out.println("-----------------------------");

            }

            public static void main(String[]args) {
                System.out.println("student details 1");
                Student s1=new Student();
                s1.Display("raja"  , 112, 76 );
                System.out.println("student details 2");
        Student s2= new Student();
        s2.Display("muthu",101,88);

    }



}




