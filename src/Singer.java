public class Singer extends Person{
    private String bandName;

    public Singer(){

    }
    public Singer(String name,String designation,String bandName){
        super(name, designation);
        this.bandName = bandName;
    }
    public void getSinging(){
        System.out.println("Поет");
    }
    public void getPlayGuitar(){
        System.out.println("Играет на гитаре");
    }

    @Override
    public String toString() {
        return "Singer{" +
                "bandName='" + bandName + '\'' +
                "} " + super.toString();
    }
}
