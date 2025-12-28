
public class Pnt {

    static public int numberofpoints = 0;

    private String name;
    private int x;
    private int y;
    public int point_id = numberofpoints++;// for another big programme

    public Pnt(int X, int Y, String NAME) // insert
    {
        this.name = NAME;
        this.x = X;
        this.y = Y;
    }

    public int getX() {
        return this.x;
    }

    public void setX(int X) {//getter and setter of atributes
        this.x = X;
    }

    public int getY() {
        return this.y;
    }

    public void setY(int Y) {
        this.y = Y;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String NAME) {
        this.name = NAME;
    }

    public void affichPnt() {
        System.out.println("le Point " + getName() + "(" + getX() + "," + getY() + ")");
    }
}
