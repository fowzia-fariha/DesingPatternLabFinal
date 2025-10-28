package AdditionalFeature;

public class ConverterAreaToPerimeter {
    double val;
    AreaOfCircle ar=new AreaOfCircle(val);
    double current=ar.area();
    double p=ar.radi();
    public double converted()
    {
        return (2*current)/p;
    }

}
