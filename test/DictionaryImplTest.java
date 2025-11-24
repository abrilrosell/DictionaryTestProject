import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DictionaryImplTest {

    @Test
    void getDefinitionsThrowsWhenWordNotExists() {
        Dictionary dict = new DictionaryImpl();

        assertThrows(NotDefinedException.class,
                () -> dict.getDefinitions("gat"));
    }

    @Test
    void defineWordNewWordOneDefinition() throws NotDefinedException {
        Dictionary dict = new DictionaryImpl();

        dict.defineWord("gat", "animal mamífer");

        var defs = dict.getDefinitions("gat");

        assertEquals(1, defs.size());
        assertEquals("animal mamífer", defs.get(0));
    }

    @Test
    void defineWordAddsDefinition() throws NotDefinedException {
        Dictionary dict = new DictionaryImpl();

        dict.defineWord("gat", "animal mamífer");
        dict.defineWord("gat", "carnívor domèstic");

        var defs = dict.getDefinitions("gat");

        assertEquals(2, defs.size());
        assertTrue(defs.contains("animal mamífer"));
        assertTrue(defs.contains("carnívor domèstic"));
    }


}
