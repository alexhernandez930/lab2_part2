public class TaskRequester implements Runnable{
    private ObjectPool server;

    public TaskRequester(ObjectPool p)
    {
        server = p;
    }

    @Override
    public void run()
    {
        Agent_IF agent = (Agent_IF) server.waitForObject();
        agent.startTask();

        try
        {
            Thread.sleep(100);
        }
        catch (InterruptedException e)
        {
            e.printStackTrace();
        }
        agent.stopTask();
        server.release(agent);

    }
}
