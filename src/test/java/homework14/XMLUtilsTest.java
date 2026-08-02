package homework14;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static homework14.XMLUtils.createEmptyElement;

public class XMLUtilsTest {
    @Test
    public void XMLUtilsTestWithCorrectString() {
        String result = createEmptyElement("login");
        Assertions.assertEquals("<login></login>", result, "XML element was created incorrectly for tag 'login'");
    }

    @Test
    public void XMLUtilsTestWithNullString() {
        String result = createEmptyElement(null);
        Assertions.assertEquals("<invalid/>", result, "Expected '<invalid/>' when tag name is null.");
    }

    @Test
    public void XMLUtilsTestWithEmptyString() {
        String result = createEmptyElement("");
        Assertions.assertEquals("<invalid/>", result, "Expected '<invalid/>' when tag name is empty.");

    }

}
