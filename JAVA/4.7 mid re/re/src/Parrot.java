public class Parrot extends Pet {
    public Parrot(String name) {
        super(name);
    }
    @Override
    public String getBreed(){
        return "Parrot";
    }
    @Override
    public double getPrice(){
        if (getAge() ==0){
            return 1000.0;
        }
        else if (getAge() >= 10){
            return 0.0;
        }
        else{
            return 1000.0-getAge()*100.0;
        }
    }
    public void testParrot(){
        Parrot p = new Parrot("John");
        System.out.println(p.getPrice());
        p.incAge(2);
        System.out.println(p.getPrice());
        p.incAge(12);
        System.out.println(p.getPrice());
    }
    public static void main(String[] args) {
        Parrot p = new Parrot("John");
        p.testParrot();
    }
}
