import java.util.*;

public class Main {

    public static void main(String[] args) {

        
        InputHandler inputHandler = new InputHandler();
        InputHandler.SimulationInput simInput = inputHandler.handleInput();

        List<Process> originalProcesses = simInput.processes;
        int quantum = (int) simInput.quantum;


        // Priority Round Robin
        List<Process> prrProcesses = deepCopyProcesses(originalProcesses);
        Priortyrr priorityRR = new Priortyrr(); 
        priorityRR.runPriortyRR(prrProcesses, quantum); 

        // FCFS
        List<Process> fcfsProcesses = deepCopyProcesses(originalProcesses);
        FCFS fcfs = new FCFS();
        fcfs.runFCFS(fcfsProcesses);
        
     
    }

    
    private static List<Process> deepCopyProcesses(List<Process> original) {
        List<Process> copy = new ArrayList<>();
        for (Process p : original) {
            // This relies on the Process constructor to reset all mutable fields
            Process newP = new Process(p.getId(), p.getArrivalTime(), p.getBurstTime(), p.getPriority());
            copy.add(newP);
        }
        return copy;
    }
}