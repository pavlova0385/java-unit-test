import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class task_1 {
    
    @Test
    public void checkIsAdultWhenAgeIsMoreThan18True() {
        Program program = new Program();
        boolean isAdult = program.checkIsAdult(19);
        assertEquals("Ожидается, что пользователь совершеннолетний", true, isAdult);
    }
}
