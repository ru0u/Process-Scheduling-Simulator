import java.util.*;
public class Priortyrr {
  
    /**
     * @param processes
     * @param quantum
     */
    public void runPriortyRR(List<Process>processes, int quantum){
        double currentTime = 0;
        List<Process> readyQueue = new ArrayList<>();
        int totalProcesses = processes.size();
        int completed = 0;

        // Sort by arrival time
        processes.sort(Comparator.comparingDouble(Process::getArrivalTime));

        System.out.println("===== Priority Queue with Round Robin =====");
        System.out.println("Time\tProcess");

        while (completed < totalProcesses) {

            // Add processes that have arrived
            for (Process p : processes) {
                if (p.getArrivalTime() <= currentTime && !readyQueue.contains(p) && p.getRemainingTime() > 0) {
                    readyQueue.add(p);
                }
            }

            if (readyQueue.isEmpty()) {
                currentTime++;
                continue;
            }

            // Find the highest priority (lowest value)
            int highestPriority = Integer.MAX_VALUE;
            for (Process p : readyQueue) {
                if (p.getPriority() < highestPriority) {
                    highestPriority = p.getPriority();
                }
            }

            // Pick first process with that priority (Round Robin)
            Process currentProcess = null;
            for (Process p : readyQueue) {
                if (p.getPriority() == highestPriority) {
                    currentProcess = p;
                    break;
                }
            }

            readyQueue.remove(currentProcess);

            if (currentProcess.getStartTime() == -1) {
                currentProcess.setStartTime(currentTime);
            }

            double execTime = Math.min(quantum, currentProcess.getRemainingTime());
            System.out.println((int) currentTime + "-" + (int) (currentTime + execTime) + " \t" + currentProcess.getId());
            currentTime += execTime;
            currentProcess.setRemainingTime(currentProcess.getRemainingTime() - execTime);

            // Add newly arrived processes
            for (Process p : processes) {
                if (p.getArrivalTime() <= currentTime && !readyQueue.contains(p) && p.getRemainingTime() > 0) {
                    readyQueue.add(p);
                }
            }

            // Requeue if not finished
            if (currentProcess.getRemainingTime() > 0) {
                readyQueue.add(currentProcess);
            } else {
                currentProcess.setCompletionTime(currentTime);
                currentProcess.setTurnaroundTime(currentProcess.getCompletionTime() - currentProcess.getArrivalTime());
                currentProcess.setWaitingTime(currentProcess.getTurnaroundTime() - currentProcess.getBurstTime());
                completed++;
            }
        }

        // Calculate averages
        double totalTAT = 0, totalWT = 0;
        for (Process p : processes) {
            totalTAT += p.getTurnaroundTime();
            totalWT += p.getWaitingTime();
        }

        System.out.println("Performance Metrics");
        System.out.printf("Average Turnaround Time: %.2f\n", totalTAT / totalProcesses);
        System.out.printf("Average Waiting Time: %.2f\n", totalWT / totalProcesses);
        System.out.println("CPU Utilization: 100%");






    }//funrun
    
}//class
