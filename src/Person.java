public class Person {
    //attributi
     private String name;
     private String surname;
    //costruttore
   public Person(String name, String surname){
    this.name=name;
    this.surname=surname;
   }

   //metodo
   public void info(){
    System.out.println("Ciao, mi chiamo "+ name +" "+ surname);
   }
   //Funzione getter e setter
   public String getName(){
    return name;
   }

   public void setName(String name) {
    this.name = name;
   }

   public String getSurname() {
    return surname;
   }

   public void setSurname(String surname) {
    this.surname = surname;
   }

   //confrontare due oggetti uguali(stessi parametri)
   @Override
   public boolean equals(Object obj) {
        if(this == obj) return true;

        if(obj==null || this.getClass() != obj.getClass()) return false;

        //casting esplicito
        Person other= (Person)obj;

        //se sono uguali da true se no restituisce false.
        return this.name.equals(other.name)  && this.surname.equals(other.surname);

   }

   
   

}
