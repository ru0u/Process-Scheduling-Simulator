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

    System.out.println("************** Scheduling Simulator **************");
    //1- Request the number of processes
    System.out.print("\n1- Enter the number of processes to simulate: ");
    int numProcesses = scanner.nextInt();
    //2- Loop to read data for each process
        for (int i = 1; i <= numProcesses; i++) {
            System.out.print("\nData for Process P" + i );
            
            System.out.print("Arrival Time (AT): ");
            double at = scanner.nextDouble();
            
            System.out.print("CPU Burst Time (BT): ");
            double bt = scanner.nextDouble();
            
            System.out.print("Priority (PR - Lower number is higher priority): ");
            int pr = scanner.nextInt();

            //Create the process object and store it **relies on the constructor defined by Person A**
            Process p = new Process("P" + i, at, bt, pr);
            processes.add(p);
        }

        //3- Read the time quantum
        System.out.print("\n2- Enter the Time Quantum (q) for Round Robin: ");
        double quantum = scanner.nextDouble();
   
        //4- Print a summary
        printInputSummary(processes);

        

        //Return the collected data 
        return new SimulationInput(processes, quantum);
    }
    


    private void printInputSummary(List<Process> processes) {
    System.out.println("\n************** Input Process Summary **************");
    
    for (int i = 0; i < 51; i++) {
        System.out.print("*");
    }
    
    System.out.println();

    System.out.printf("%-5s | %-8s | %-8s | %-8s%n", "ID", "AT", "BT", "Priority");

    for (int i = 0; i < 51; i++) {
        System.out.print("*");
    }
    System.out.println();


    // Print each process
    for (Process p : processes) {
        System.out.println(p.toString());
    }

    for (int i = 0; i < 51; i++) {
        System.out.print("*");
    }
    System.out.println();
    }


    


}

