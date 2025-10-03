package camera;

public class Camera implements WriteListener{

    private final Sensor sensor;
    private final MemoryCard memoryCard;

    private boolean powerOn;


    private boolean writeComplete;

    public Camera(Sensor sensor, MemoryCard memoryCard) {
        this.sensor = sensor;
        this.memoryCard = memoryCard;
        this.writeComplete = true;
    }

    public void pressShutter() {
        if (isPowerOn()) {
            this.writeComplete = false;
            this.memoryCard.write(this.sensor.readData());
        }
    }

    public void powerOn() {
        this.sensor.powerUp();
        this.powerOn = true;
    }

    public void powerOff() {
       if (this.writeComplete) {
           this.sensor.powerDown();
           this.powerOn = false;
       }
    }

    public boolean isPowerOn() {
        return this.powerOn;
    }

    @Override
    public void writeComplete() {
       this.writeComplete = true;
       this.sensor.powerDown();
    }
}

