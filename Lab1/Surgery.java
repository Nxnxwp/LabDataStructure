
import java.util.Vector;

public class Surgery {

    String bodyPart;
    double bloodNeeded;
    Vector<String> tools;
    double charge;

    public Surgery(String bodyPart, double bloodNeeded, double charge) {
        this.bodyPart = bodyPart;
        this.bloodNeeded = bloodNeeded;
        this.charge = charge;
        tools = new Vector<>(5);
    }

    public int addTool(String newTool) {
        tools.addElement(newTool);
        return tools.size();
    }
}
