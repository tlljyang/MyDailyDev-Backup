public abstract class Pet {
    private String name;
    private int age;
    public Pet(String name){
    this.name = name;
    this.age = 0;
}
public int getAge(){
    return age;
}
public String getName(){
    return name;
}
public abstract String getBreed();
public abstract double getPrice();
public void incAge(int i){
    age += i;
}
}
