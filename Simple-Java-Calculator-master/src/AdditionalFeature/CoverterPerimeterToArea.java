package AdditionalFeature;

public class CoverterPerimeterToArea {
    double val;


    public CoverterPerimeterToArea(CoverterPerimeterToArea cpa)
    {

    }
    PerimeterOfCircle ar=new PerimeterOfCircle(val);
    double current=ar.perimeter();
    double p=ar.radi();
    public double converted()
    {
        return (current*p)/2;
    }
}
