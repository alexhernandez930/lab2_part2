public class CIA_Agent_Creator implements ObjectCreation_IF{
    private String[] footprints ={"^","≈","∂","ø","π"};
    private int index = 0;

    @Override
    public Object create()
    {
        CIA_Agent agent = new CIA_Agent(footprints[index++]);
        new Thread(agent).start();
        return agent;

    }
}
