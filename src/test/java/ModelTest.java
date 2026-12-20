package dev.jen.offlinefirst;
import org.junit.Test;
import static org.junit.Assert.*;
public class ModelTest {
    @Test public void replay() {
        Model sample = new Model(0,0).record().record().ack(1).ack(1);
        assertEquals(1,new Model(sample.created,sample.sent).pending());
    }
    @Test public void noGaps() {
        assertThrows(IllegalArgumentException.class,()->new Model(2,0).ack(2));
    }
}
