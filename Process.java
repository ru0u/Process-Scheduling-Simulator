public class Process{
//final???
    private  String id;
    private  double arrivalTime;
    private  double burstTime;
    private  int priority;

    private double remainingTime;
    private double startTime = -1;
    private double completionTime;
    
    private double waitingTime;
    private double turnaroundTime;

    //Constructor
     public Process(String id, double arrivalTime, double burstTime, int priority) {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
        this.remainingTime = burstTime; 
    }

    //Getters
     public String getId(){
        return id; 
    }
    public double getArrivalTime(){
        return arrivalTime; 
    }
    public double getBurstTime(){
        return burstTime; 
    }
    public int getPriority(){
        return priority; 
    }
    public double getRemainingTime(){ 
        return remainingTime; 
    }
    public double getCompletionTime(){ 
        return completionTime; 
    }
    public double getWaitingTime(){
        return waitingTime; 
    }
    public double getTurnaroundTime(){
        return turnaroundTime; 
    }
    public double getStartTime(){
        return startTime; 
    }
    
    //Setters 

    //Updates the remaining cpu time needed by the process
    public void setRemainingTime(double remainingTime) { 
        this.remainingTime = remainingTime; 
    }

    /*Sets the time when the process first starts execution
     Ensures that the startTime is recorded only (once)*/
    public void setStartTime(double startTime) { 
        if (this.startTime == -1) {
            this.startTime = startTime;
        }
    }
    public void setCompletionTime(double completionTime) { 

        this.completionTime = completionTime;

        //Calculate turnaround time= time from arrival to completion
        this.turnaroundTime = this.completionTime - this.arrivalTime;

        //Calculate waiting time= turnaround time minus the required cpu time
        this.waitingTime = this.turnaroundTime - this.burstTime;
    }
    
    public String toString() {
    return String.format("%-5s | %-8.1f | %-8.1f | %-8d", id, arrivalTime, burstTime, priority);
}
}