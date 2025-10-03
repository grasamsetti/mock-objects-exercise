package camera;

import org.jmock.Expectations;
import org.jmock.integration.junit4.JUnitRuleMockery;
import org.junit.Rule;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CameraTest {

    @Rule
    public JUnitRuleMockery context = new JUnitRuleMockery();

    Sensor sensor = context.mock(Sensor.class);
    MemoryCard memoryCard = context.mock(MemoryCard.class);
    Camera camera = new Camera(sensor, memoryCard);

    @Test
    public void switchingTheCameraOnPowersUpTheSensor() {


        context.checking(new Expectations() {{
            exactly(1).of(sensor).powerUp();
        }});

        camera.powerOn();
        assertTrue (camera.isPowerOn());
    }

    @Test
    public void switchingTheCameraOffPowersDownTheSensor() {


        context.checking(new Expectations() {{
            exactly(1).of(sensor).powerDown();
        }});

        camera.powerOff();
        assertFalse (camera.isPowerOn());
    }


    @Test
    public void pressingTheShutterWhenPowerIsOffDoesNothing() {


        context.checking(new Expectations() {{
            exactly(1).of(sensor).powerDown();
        }});
        context.checking(new Expectations() {{
            exactly(0).of(memoryCard).write(exactly(0).of(sensor).readData());
        }});


        camera.powerOff();
        camera.pressShutter();
    }

    @Test
    public void pressingTheShutterWhenPowerIsOnCopiesDataFromSensorToMemoryCard() {


        context.checking(new Expectations() {{
            exactly(1).of(sensor).powerUp();
        }});
        context.checking(new Expectations() {{
            exactly(1).of(memoryCard).write(exactly(1).of(sensor).readData());
        }});

        camera.powerOn();
        camera.pressShutter();
    }

    @Test
    public void whileDataIsWrittenWillNotPowerDown() {
        context.checking(new Expectations() {{
            exactly(1).of(sensor).powerUp();
        }});
        context.checking(new Expectations() {{
            exactly(1).of(memoryCard).write(exactly(1).of(sensor).readData());
        }});
        context.checking(new Expectations() {{
                exactly(0).of(sensor).powerDown();
            }});

        camera.powerOn();
        camera.pressShutter();
        camera.powerOff();
    }

    @Test
    public void afterDataIsWrittenWillPowerDown() {
        context.checking(new Expectations() {{
            exactly(1).of(sensor).powerUp();
        }});
        context.checking(new Expectations() {{
            exactly(1).of(memoryCard).write(exactly(1).of(sensor).readData());
        }});
        context.checking(new Expectations() {{
            exactly(1).of(sensor).powerDown();
        }});

        camera.powerOn();
        camera.pressShutter();
        camera.writeComplete();

    }

}
