public class FBI_Agent implements Runnable, Agent_IF{
    private boolean workingInProgress;
    private String myFootPrint;

    private int taskId;

    public FBI_Agent(String footprint)
    {
        this.myFootPrint = footprint;
        this.workingInProgress = false;
    }

    @Override
    public void setTaskId(int id)
    {
        this.taskId = id;
    }

    @Override
    public void startTask()
    {
        workingInProgress = true;
    }

    @Override
    public void stopTask()
    {
        workingInProgress = false;
        System.out.println("Task done");
    }

    private void processing()
    {
        System.out.println("FBI " + myFootPrint + " Searching");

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
