package codeanalysis.syntax;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class SyntaxTokenTest {
    static Stream<Arguments> tokenSpans() {
        return Stream.of(
                Arguments.of(SyntaxType.IdentifierToken, "name", 4, 8),
                Arguments.of(SyntaxType.IdentifierToken, null, 0, 4),
                Arguments.of(SyntaxType.IdentifierToken, "", 0, 4),
                Arguments.of(SyntaxType.EOFToken, "\0", 0, 4));
    }

    @ParameterizedTest
    @MethodSource("tokenSpans")
    void tokenIsALeafWhoseSpanStartsAtItsPosition(SyntaxType type, String text, int length, int end) {
        SyntaxToken token = new SyntaxToken(type, 4, text, null);

        assertEquals(4, token.getPosition());
        assertEquals(4, token.getSpan().getStart());
        assertEquals(length, token.getSpan().getLength());
        assertEquals(end, token.getSpan().getEnd());
        assertFalse(token.getChildren().hasNext());
    }
}
