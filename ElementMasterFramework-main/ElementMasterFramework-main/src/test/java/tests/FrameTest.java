package tests;

import base.BaseTest;
import listeners.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.FramePage;
@Listeners(TestListener.class)
public class FrameTest extends BaseTest {

    @Test
    public void verifyFrame() {

        FramePage frame =
                new FramePage(driver);

        frame.openFrames();

        frame.switchToFrame();
    }
}