import java.util.ArrayList;
import java.util.List;
public class Machine {

    private MachineState state;
    private List<MachineState> states;
    public Machine() {

        states = new ArrayList<>();

        states.add(MachineState.OFF);
        states.add(MachineState.OFF_AUTO);
        states.add(MachineState.ON);
        states.add(MachineState.ON_AUTO);
        state = MachineState.OFF;
    }

    public MachineState getState() {
        return state;
    }

    public void pressButton() {
        int currentIndex = states.indexOf(state);

        int nextIndex = (currentIndex + 1) % states.size();

        state = states.get(nextIndex);
    }
}