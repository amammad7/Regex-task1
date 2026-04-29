import org.junit.jupiter.api.Test;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import static org.junit.jupiter.api.Assertions.*;

public class EmailTest {

    @Test
    public void testEmailValidation() {
        Pattern pattern = Pattern.compile("[\\w.+]+@([\\w]+\\.)+[a-zA-Z]{2,}");

        assertTrue(pattern.matcher("test@example.com").matches());
        assertTrue(pattern.matcher("test@stu.vistula.edu.pl").matches());

        assertFalse(pattern.matcher("test@examplecom").matches());
        assertFalse(pattern.matcher("test@vistula..pl").matches());
    }
}