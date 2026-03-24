public class Teacher extends Person{
    private String subject;

    public Teacher(String name, String surname, String subject){
        super(name, surname);
        this.subject=subject;

    }

    public void infoTeacher(){
        System.out.println("Buongiorno, sono il docente "+ getName()+" "+ getSurname()+ " ed insegno "+ getSubject());
    }

    public String getSubject(){
        return subject;
        
    }
    public void setSubject(String subject){
        this.subject = subject;
    }
}
