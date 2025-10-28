package simplejavacalculator;

import java.awt.*;

public class Button {
    private String buttonName;
    private Font font;
    private int buttonValue;
    private String buttonlogo;

    public void setButtonName(String buttonName) {
        this.buttonName = buttonName;
    }

    public void setFont(Font font) {
        this.font = font;
    }

    public void setButtonValue(int buttonValue) {
        this.buttonValue = buttonValue;
    }

    public void setButtonlogo(String buttonlogo) {
        this.buttonlogo = buttonlogo;
    }
    @Override
    public String toString()
    {
        System.out.println(this.buttonName);
        return "";
    }
}
