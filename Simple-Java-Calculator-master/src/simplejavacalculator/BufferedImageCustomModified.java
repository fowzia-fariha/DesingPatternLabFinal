package simplejavacalculator;

interface Image{
    void display();
        }


        class RealImage implements Image{
    private String filename;
    public RealImage(String filename)
    {
        this.filename=filename;
        loadFromDisk();
    }

            private void loadFromDisk() {
            }
        }

public class BufferedImageCustomModified {
}
