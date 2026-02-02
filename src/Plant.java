public class Plant {

    int numWeeksOld;
    String color;
    boolean isEdible;

    public Plant(int pnumweeksold, String pcolor, boolean pisedible){
        numWeeksOld = pnumweeksold;
        color = pcolor;
        isEdible = pisedible;
    }

    public void printInfo(){
        System.out.println("Number of weeks old: " + numWeeksOld);
        System.out.println("Color: " + color);
        System.out.println("Is edible: " + isEdible);
    }

}
