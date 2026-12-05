public class Postomat{
    private Box[] allBoxes = new Box[100];

    public void addBox(int index, Box box){
        allBoxes[index] = box;
        System.out.println("box added");
    }

    public void show(){

        for (int i = 0; i < allBoxes.length; i++){
            System.out.println(allBoxes[i].wha);
        }

    }

}
