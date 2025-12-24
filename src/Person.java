public class Person {
    private String name;
    private String designation;

    public Person () {

    }
    public Person (String name, String designation){
        this.name = name;
        this.designation = designation;
    }
    public void getLearn(){
        System.out.println("Учиться");
    }
    public void getWalk(){
        System.out.println("Ходит");
    }
    public void getEat(){
        System.out.println("Ест");
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", designation='" + designation + '\'' +
                '}';
    }
}
