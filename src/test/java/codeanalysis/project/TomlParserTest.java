package codeanalysis.project;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TomlParserTest {
    private final TomlParser config = TomlParser.parse("""
            [project]
            name = "demo"

            # version = "old"
            version = '1.2.3'

            [dependencies]
            "org.example:demo" = "1.0"
            """);

    @Test
    void projectTableSkipsCommentsAndBlankLinesAndUnquotesValues() {
        assertTrue(config.hasTable("project"));
        assertEquals(Map.of("name", "demo", "version", "1.2.3"), config.getTable("project"));
    }

    @Test
    void dependencyCanBeLookedUpByItsUnquotedKey() {
        assertEquals("1.0", config.getString("dependencies", "org.example:demo"));
    }

    @Test
    void missingTableIsEmptyAndRemainsAbsentAfterLookup() {
        assertTrue(config.getTable("build").isEmpty());
        assertFalse(config.hasTable("build"));
    }

    @Test
    void missingKeyReturnsNullOrTheSuppliedDefault() {
        assertNull(config.getString("project", "description"));
        assertEquals("untitled", config.getString("project", "description", "untitled"));
        assertEquals("demo", config.getString("project", "name", "untitled"));
    }
}
