import java.util.*;
public class Priortyrr {
  
    /**
     * @param processes
     * @param quantum
     */
    public void runPriortyRR(List<Process>processes, int quantum){
        processes.sort(Comparator.comparingDouble(Process::getArrivalTime));
        double currentTime=0;
         List<Process> readyQueue = new ArrayList<>();
         List<String> ganttChart = new ArrayList<>();

        int totalProcesses = processes.size();
        int completed = 0;
        while (completed < totalProcesses) {
            
            for (Process p : processes) {
                if (p.getArrivalTime() <= currentTime && !readyQueue.contains(p) && p.getRemainingTime() > 0) {
                    readyQueue.add(p);
                }
            }

              if (readyQueue.isEmpty()) {
                currentTime++;
                continue;
            }
            readyQueue.sort(Comparator.comparingInt(Process::getPriority));

            Process currentProcess = readyQueue.get(0);
            currentProcess.setStartTime(currentTime);

            double executionTime = Math.min(quantum, currentProcess.getRemainingTime());
            currentProcess.setRemainingTime(currentProcess.getRemainingTime() - executionTime);
            ganttChart.add(currentProcess.getId() + " (" + currentTime + " -> " + (currentTime + executionTime) + ")");
            currentTime += executionTime;

                if (currentProcess.getRemainingTime() <= 0) {
                currentProcess.setCompletionTime(currentTime);
                completed++;
                readyQueue.remove(currentProcess);
            } else {
                
                readyQueue.remove(currentProcess);
                
                int lastIndex = -1;
                for (int i = readyQueue.size() - 1; i >= 0; i--) {
                    if (readyQueue.get(i).getPriority() == currentProcess.getPriority()) {
                        lastIndex = i;
                        break;
                    }
                }
                if (lastIndex == -1) readyQueue.add(currentProcess);
                else readyQueue.add(lastIndex + 1, currentProcess);
            }




        }//while

          double totalWT = 0;
        double totalTAT = 0;
        for (Process p : processes) {
            totalWT += p.getWaitingTime();
            totalTAT += p.getTurnaroundTime();
        }

        double avgWT = totalWT / totalProcesses;
        double avgTAT = totalTAT / totalProcesses;
        double cpuUtilization = 100.0; 
        







    }//funrun
    
}//class
