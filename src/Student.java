public class Student extends Person{
    private double average;


    public Student(double average, String name, String surname) {
        super(name, surname);
        this.average = average;
    }

    public void  infoStudent(){
        System.out.println("Ciao, sono "+ getName()+" "+ getSurname()+ ", sono uno studente  e la mia media è " + getAverage() );
    }

    public double getAverage(){
        return average;
    }
    public void setAverage(double average){
        this.average = average;
    }

}
