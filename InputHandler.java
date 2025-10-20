import java.util.*;

public class InputHandler {

    private Scanner scanner = new Scanner(System.in);

    public static class SimulationInput {
        public List<Process> processes;
        public double quantum;
        
        public SimulationInput(List<Process> p, double q) {
            this.processes = p;
            this.quantum = q;
        }
    }
    

    public SimulationInput handleInput() {

    List<Process> processes = new ArrayList<>();

    
    //1- Request the number of processes
    System.out.print("\n Number of processes: ");
    int numProcesses = scanner.nextInt();

    System.out.println("Arrival times, burst times, and priorities are as follows:");
    //2- Loop to read data for each process
        for (int i = 1; i <= numProcesses; i++) {
             System.out.print("P" + i + ": Arrival time = ");
            double at = scanner.nextDouble();

             System.out.print(", Burst time = ");
            double bt = scanner.nextDouble();

             System.out.print(", Priority = ");   
            int pr = scanner.nextInt();

            //Create the process object and store it **relies on the constructor defined by Person A**
            Process p = new Process("P" + i, at, bt, pr);
            processes.add(p);
        }

        //3- Read the time quantum
         System.out.print("Time Quantum (RR): ");
        double quantum = scanner.nextDouble();
   
        

        

        //Return the collected data 
        return new SimulationInput(processes, quantum);
    }
    


    }


    




