package AdditionalFeature;

public class PerimeterOfCircle {
    private double rad;
    public PerimeterOfCircle(double rad)
    {
        this.rad=rad;
    }
    public double perimeter()
    {
        return 2*rad*Math.PI;
    }
    public double radi()
    {
        return rad;
    }
}
