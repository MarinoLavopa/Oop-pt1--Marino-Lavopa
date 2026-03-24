public class App {
    public static void main(String[] args) throws Exception {
       
        Person p1= new Person("Mario", "Rossi");
        Person p2= new Person("Mario", "Rossi");
   
        p1.info();
        System.out.println(p1.equals(p2));

        Student alunno= new Student(8, "Marco", "Aurelio");

        alunno.infoStudent();

        Teacher professore= new Teacher("Nikola", "Tesla", "Fisica");

        professore.infoTeacher();
    }

    
}
