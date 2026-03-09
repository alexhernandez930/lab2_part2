public class ObjectPool implements ObjectPool_IF{
    private static ObjectPool poolInstance;

    private int size;
    private int instanceCount;
    private int maxInstances;
    private Object[] pool;
    private ObjectCreation_IF creator;

    private ObjectPool(ObjectCreation_IF c,int max)
    {
        instanceCount =0;
        creator = c;
        maxInstances = max;
        pool = new Object[maxInstances];

    }

    public synchronized static ObjectPool getPoolInstance(ObjectCreation_IF c, int max)
    {
        if(poolInstance == null)
        {
            poolInstance = new ObjectPool(c,max);

        }
        return poolInstance;
    }

    public int getSize()
    {
        return size;
    }

    public int getCapacity()
    {
        return maxInstances;
    }

    public void setCapacity(int c)
    {
        maxInstances = c;
    }

    public synchronized Object getObject()
    {
        if(size > 0)
        {
            Object temp = pool[--size];
            pool[size] = null;
            return temp;
        }

        if(instanceCount < maxInstances)
        {
            instanceCount++;
            return creator.create();
        }

        return null;

    }

    public synchronized Object waitForObject()
    {
        Object temp = getObject();

        while (temp == null)
        {
            try
            {
                wait();
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
            temp = getObject();
        }
        return temp;
    }

    public synchronized void release(Object o)
    {
        if(size < maxInstances)
        {
            pool[size++] = o;
            notifyAll();
        }
    }




}
