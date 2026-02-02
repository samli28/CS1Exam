public class Greenhouse {

    String name;
    boolean sprinklersOn;
    int numberOfFlowers;

    public Greenhouse(){
        System.out.println("Hello World! Good luck on your exams!");
        name = "Planting Parameters at the CSG";
        sprinklersOn = true;
        numberOfFlowers = 31;
        System.out.println("Welcome to " + name + "! It is " + sprinklersOn + " that we are watering plants right now. We have " + numberOfFlowers + " flowers!");
        numberOfFlowers = 41;
        System.out.println("Welcome to " + name + "! It is " + sprinklersOn + " that we are watering plants right now. We have " + numberOfFlowers + " flowers!");
        randomReplant();
        veggieOfTheDay("carrots");
        countFlowers();
        changeTemperature();
        starTriangle(3);
    }

    public static void main(String[] args) {
        Greenhouse greenhouse = new Greenhouse();
        System.out.println();
        Plant kimPlant = new Plant(3,"orange", true);
        kimPlant.printInfo();
        System.out.println();
        Plant myPlant = new Plant(7, "white",false);
        myPlant.printInfo();
    }

    public void randomReplant(){
        int randomInt = (int)(Math.random()*16);
        System.out.println("We are replanting " + randomInt + " vegetables today!");
    }

    public void veggieOfTheDay(String pveggie){
        String veggie = pveggie;
        System.out.println("Today's chosen veggie is " + veggie);
    }

    public void countFlowers(){
        for (int x = 2; x<7; x++){
            System.out.println(x);
        }
        System.out.println();
        for (int x = 20; x<111; x=x+30){
            System.out.println(x);
        }
        System.out.println();
        for (int x = 8; x>=0; x--){
            System.out.print(x + ", ");
        }
    }

    public void changeTemperature(){
        double randomNum = Math.random();
        System.out.println();
        if (randomNum < 0.25){
            System.out.println("The temperature has decreased by 2 degrees");
        }
        else if (randomNum >= 0.25 && randomNum < 0.5){
            System.out.println("The temperature has decreased by 1 degree");
        }
        else if (randomNum >= 0.5 && randomNum < 0.75){
            System.out.println("The temperature has increased by 1 degree");
        }
        else {
            System.out.println("The temperature has increased by 2 degrees");
        }
    }

    public void starTriangle(int psize){
        int size = psize;
        System.out.println();
        for (int x = 3; x <= size; x++) {
            System.out.println("*");
            for (int y = 2; y < x; y=x+1) {
                System.out.println("**");
                System.out.println("***");
            }
        }
    }

}
