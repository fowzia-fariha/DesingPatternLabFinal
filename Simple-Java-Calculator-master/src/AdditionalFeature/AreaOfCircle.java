package AdditionalFeature;

public class AreaOfCircle {
    private double rad;
    public AreaOfCircle(double rad)
    {
        this.rad=rad;
    }
    public double area()
    {
        return Math.PI*rad*rad;
    }
    public  double radi()
    {
        return rad;
    }
}
