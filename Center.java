/**Subclass for a center, who is measured by blocks.*/
public class Center extends BasketballPlayer {
    private double blocksPerGame;

    public Center(String name, int age, double height, double blocksPerGame) {
        super(name, age, height);//superclass sets the shared fields
        this.blocksPerGame = blocksPerGame;
    }

    //Accessor and mutators
    public double getBlocksPerGame() { return blocksPerGame; }
    public void setBlocksPerGame(double blocksPerGame) { this.blocksPerGame = blocksPerGame; }

    @Override
    public void playStyle() {
        System.out.println(getName() + " dominates the paint and protects the rim.");
    }

    @Override
    public String toString() {
        return super.toString() + ", Role: Center, Blocks/Game: " + String.format("%.1f", blocksPerGame);
    }
}
