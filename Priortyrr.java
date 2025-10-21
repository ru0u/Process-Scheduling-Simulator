import java.util.*;
public class Priortyrr {
  
    /**
     * @param processes
     * @param quantum
     */
    public void runPriortyRR(List<Process>processes, int quantum){
       import java.util.*;
public class Priortyrr {
  
    /**
     * @param processes
     * @param quantum
     */
    public void runPriortyRR(List<Process>processes, int quantum){
        
      processes.sort(Comparator.comparingDouble(Process::getArrivalTime));
        double time = 0;
        double totalBusyTime = 0;
        List<String> ganttChart = new ArrayList<>();

        LinkedList<Process> readyQueue = new LinkedList<>();
        int completed = 0;
        int n = processes.size();

        while (completed < n) {
            // إضافة العمليات التي وصلت إلى الوقت الحالي للـ readyQueue
            for (Process p : processes) {
                if (p.getArrivalTime() <= time && !readyQueue.contains(p) && p.getRemainingTime() > 0) {
                    readyQueue.add(p);
                }
            }

            if (readyQueue.isEmpty()) {
                time++; // زيادة الوقت إذا لا يوجد أي عملية جاهزة
                continue;
            }

            // ترتيب القائمة حسب أولوية العملية (صغير = أعلى)
            readyQueue.sort(Comparator.comparingInt(Process::getPriority));

            Process current = readyQueue.poll(); // أخذ العملية الأعلى أولوية
            current.setStartTime(time);

            double execTime = Math.min(quantum, current.getRemainingTime());

            // حساب أقرب وصول لعملية أعلى أولوية بدون lambda
            double nextArrivalTime = time + execTime;
            for (Process p : processes) {
                if (p.getArrivalTime() > time && p.getArrivalTime() <= time + execTime) {
                    nextArrivalTime = Math.min(nextArrivalTime, p.getArrivalTime());
                }
            }

            // تنفيذ العملية حتى انتهاء الـ quantum أو وصول عملية أعلى أولوية
            double actualExecTime = Math.min(execTime, nextArrivalTime - time);
            ganttChart.add(String.format("%.0f-%.0f %s", time, time + actualExecTime, current.getId()));

            time += actualExecTime;
            totalBusyTime += actualExecTime;
            current.setRemainingTime(current.getRemainingTime() - actualExecTime);

            if (current.getRemainingTime() > 0) {
                readyQueue.add(current); // إعادة العملية إلى القائمة إذا لم تكتمل
            } else {
                current.setCompletionTime(time);
                completed++;
            }
        }

        // عرض الـ Gantt chart
        System.out.println("===== Priority Queue with Round Robin =====");
        System.out.println("Time Process");
        for (String entry : ganttChart) {
            System.out.println(entry);
        }

        // حساب المقاييس
        double totalTurnaround = 0;
        double totalWaiting = 0;
        for (Process p : processes) {
            totalTurnaround += p.getTurnaroundTime();
            totalWaiting += p.getWaitingTime();
        }

        System.out.printf("Performance Metrics\n");
        System.out.printf("Average Turnaround Time: %.2f\n", totalTurnaround / n);
        System.out.printf("Average Waiting Time: %.2f\n", totalWaiting / n);
        System.out.printf("CPU Utilization: %.2f%%\n", (totalBusyTime / time) * 100);





        }//run

        
    }//cl
    








