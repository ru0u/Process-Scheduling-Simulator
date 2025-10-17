import java.util.*;

public class FCFS{

    public void runFCFS(List<Process> processes) {

        processes.sort(Comparator.comparingDouble(Process::getArrivalTime));

        double currentTime= 0;
        double totalWaitingTime= 0;
        double totalTurnaroundTime= 0;

    
        System.out.println("\n===== First-Come-First-Served (FCFS) =====");
        System.out.println("Time\t\t Process");

        for (Process p: processes){
            if (currentTime < p.getArrivalTime()) {
                currentTime= p.getArrivalTime();}
                
            p.setStartTime(currentTime);
            double startTime= currentTime;
            double finishTime= startTime + p.getBurstTime();

            p.setCompletionTime(finishTime);

            currentTime= finishTime;
            System.out.printf("%d-%d\t    %s\n", (int)startTime, (int)finishTime,p.getId());

            totalWaitingTime += p.getWaitingTime();
            totalTurnaroundTime += p.getTurnaroundTime();}

        double avgWaitingTime= totalWaitingTime/processes.size();
        double avgTurnaroundTime= totalTurnaroundTime/processes.size();
        double cpuUtilization= 100.0; 

        System.out.println("\nPerformance Matrics");
        System.out.printf("Average Turnaround Time: %.2f\n", avgTurnaroundTime);
        System.out.printf("Average Waiting Time: %.2f\n", avgWaitingTime);
        System.out.printf("CPU Utilization: %d%%\n", (int)cpuUtilization);
    }}
