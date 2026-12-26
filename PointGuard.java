/** Subclass for a point guard, who is measured by assists. **/
public class PointGuard extends BasketballPlayer {
    private double assistsPerGame;

    public PointGuard(String name, int age, double height, double assistsPerGame) {
        super(name, age, height);// superclass sets the shared fields
        this.assistsPerGame = assistsPerGame;
    }

    //Accessor and mutator
    public double getAssistsPerGame() { return assistsPerGame; }
    public void setAssistsPerGame(double assistsPerGame) { this.assistsPerGame = assistsPerGame; }

    @Override
    public void playStyle() {
        System.out.println(getName() + " controls the game's tempo and makes plays.");
    }

    //Reuses the superclass text and adds the role details
    @Override
    public String toString() {
        return super.toString() + ", Role: Point Guard, Assists/Game: " + String.format("%.1f", assistsPerGame);
    }
}
