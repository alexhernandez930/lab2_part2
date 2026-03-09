public class CIA_Agent implements Runnable, Agent_IF{
    private boolean workingInProgress;
    private String myFootPrint;

    private int taskID;

    public CIA_Agent(String footprint)
    {
        this.myFootPrint = footprint;
        this.workingInProgress = false;
    }

    @Override
    public void setTaskId(int id)
    {
        this.taskID =  id;
    }

    @Override
    public void startTask()
    {
        workingInProgress = true;
    }
    @Override
    public  void stopTask()
    {
        workingInProgress = false;
        System.out.println("task done");
    }

    private void processing()
    {
        System.out.println("CIA " + myFootPrint + " Searching");
    }

    @Override
    public void run() {
        while(true) {
            try {
                if(workingInProgress)
                {
                    processing();
                    Thread.sleep(100);
                }
                else
                {
                    Thread.sleep(500);
                }


            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }

}
