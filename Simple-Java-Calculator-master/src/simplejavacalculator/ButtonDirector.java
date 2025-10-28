package simplejavacalculator;

///This will help building all the button of the calculator
public class ButtonDirector {
    public void constructButton(ButtonBuilder buttonbuilder)

    {
        buttonbuilder.buildButtonFont();
        buttonbuilder.buildButtonLogo();
        buttonbuilder.buildButtonName();
        buttonbuilder.buildButtonValue();
    }
}
