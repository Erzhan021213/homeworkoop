public class Programmer extends Person {
    private String companyName;

    public Programmer(){

    }
    public Programmer(String name,String designation,String companyName){
        super(name,designation);
        this.companyName = companyName;
    }
    public void getCoding(){
        System.out.println("Пишет код");
    }

    @Override
    public String toString() {
        return "Programmer{" +
                "companyName='" + companyName + '\'' +
                "} " + super.toString();
    }
}
