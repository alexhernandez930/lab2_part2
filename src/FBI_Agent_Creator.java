public class FBI_Agent_Creator implements ObjectCreation_IF{
    private String[] footprints = {"˜","å","¬","¥","œ"};
    private int index;

    @Override
    public Object create()
    {
        FBI_Agent agent = new FBI_Agent(footprints[index++]);
        new Thread(agent).start();
        return agent;
    }
}
