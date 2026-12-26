/**
 * Abstract superclass holding what all players share.
 * Comparable lets Arrays.sort() order players by age.
 */
public abstract class BasketballPlayer implements Comparable<BasketballPlayer> {
    //Private for encapsulation subclasses use for accessors
    private String name;
    private int age;
    private double height;//in metres

    public BasketballPlayer(String name, int age, double height) {
        this.name = name;
        this.age = age;
        this.height = height;
    }

    //Accessors
    public String getName() { return name;}
    public int getAge() { return age;}
    public double getHeight() { return height; }

    //Mutators
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setHeight(double height) { this.height = height; }

    //Each subclass must describe its own style of play
    public abstract void playStyle();
    
    
    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Height: " + height + "m";
    }
    
    //Negetive if this player is yoounger, zero if same age, positive if older
    @Override
    public int compareTo(BasketballPlayer other) {
        return Integer.compare(this.age, other.age); // Sorting by age
    }
}
