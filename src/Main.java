//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
     Person person = new Person("Erzhan","Programmer");
    System.out.println(person);
    person.getEat(); person.getLearn(); person.getWalk();

    Programmer programmer = new Programmer("Erzhan","Programmer","PeakSoft");
    System.out.println(programmer);
    programmer.getEat(); programmer.getLearn(); programmer.getWalk(); programmer.getCoding();

    Dancer dancer = new Dancer("Alia","Dancer","Black Pink");
    System.out.println(dancer);
    dancer.getEat(); dancer.getLearn(); dancer.getWalk(); dancer.getDancing();

    Singer singer = new Singer("Mirbek","Singer","KaraKush");
    System.out.println(singer);
    singer.getEat(); singer.getLearn(); singer.getWalk(); singer.getSinging(); singer.getPlayGuitar();
}
