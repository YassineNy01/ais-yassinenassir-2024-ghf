package es.codeurjc.ais.yassinenymartaga;
import org.junit.jupiter.api.Test;

import org.springframework.web.server.ResponseStatusException;
import es.codeurjc.ais.nitflex.utils.UrlUtils;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class UrlUtilsIntegrationTest {

    private final UrlUtils urlUtils = new UrlUtils();

    @Test
    public void testInvalidUrlFormat() {
        // Arrange
        String invalidUrl = "esto-no-es-una-url";

        // Act & Assert
        assertThrows(ResponseStatusException.class, () -> urlUtils.checkValidImageURL(invalidUrl));
    }

    @Test
    public void testInvalidImageResource() {
        // Arrange
        String invalidImageUrl = "https://www.themoviedb.org/image.png";

        // Act & Assert
        assertThrows(ResponseStatusException.class, () -> urlUtils.checkValidImageURL(invalidImageUrl));
    }
}