package es.codeurjc.ais.yassinenymartaga;



import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import es.codeurjc.ais.nitflex.film.Film;
import es.codeurjc.ais.nitflex.film.FilmRepository;
import es.codeurjc.ais.nitflex.film.FilmService;
import es.codeurjc.ais.nitflex.notification.NotificationService;
import es.codeurjc.ais.nitflex.utils.UrlUtils;

public class AppTest {

    @Test
    public void testSaveFilmWithCorrectUrl() {
        
        FilmRepository mockFilmRepository = mock(FilmRepository.class);
        NotificationService mockNotificationService = mock(NotificationService.class);
        UrlUtils mockUrlUtils = mock(UrlUtils.class);

        FilmService filmService = new FilmService(mockFilmRepository, mockNotificationService, mockUrlUtils);

        Film film = new Film("Title", "Synopsis", 2024, "https://example.com/image.jpg");

        when(mockFilmRepository.save(any(Film.class))).thenReturn(film);
        
        Film savedFilm = filmService.save(film);

        // Assert
        assertNotNull(savedFilm);
        verify(mockUrlUtils).checkValidImageURL(film.getUrl());
        verify(mockFilmRepository).save(film);
        verify(mockNotificationService).notify("Film Event: Film with title=Title was created");
    }

    
    
    @Test
    public void testSaveFilmWithIncorrectUrl() {
        
        FilmRepository mockFilmRepository = mock(FilmRepository.class);
        NotificationService mockNotificationService = mock(NotificationService.class);
        UrlUtils mockUrlUtils = mock(UrlUtils.class);

        FilmService filmService = new FilmService(mockFilmRepository, mockNotificationService, mockUrlUtils);

        Film film = new Film("Title", "Synopsis", 2024, "hola");

        // Configurar mockUrlUtils para lanzar una excepción con el código de estado adecuado
        doThrow(new ResponseStatusException(HttpStatus.BAD_REQUEST, "The url format is not valid")).when(mockUrlUtils).checkValidImageURL(film.getUrl());

      
        assertThrows(ResponseStatusException.class, () -> filmService.save(film));

        // Verificar que no se llamó al método save en mockFilmRepository
        verify(mockFilmRepository, never()).save(film);
        // Verificar que no se llamó al método notify en mockNotificationService
        verify(mockNotificationService, never()).notify(anyString());
    }


}
