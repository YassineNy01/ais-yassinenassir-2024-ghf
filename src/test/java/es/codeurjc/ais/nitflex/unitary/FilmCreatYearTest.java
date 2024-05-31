package es.codeurjc.ais.nitflex.unitary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.web.server.ResponseStatusException;

import es.codeurjc.ais.nitflex.film.Film;
import es.codeurjc.ais.nitflex.film.FilmRepository;
import es.codeurjc.ais.nitflex.film.FilmService;
import es.codeurjc.ais.nitflex.notification.NotificationService;
import es.codeurjc.ais.nitflex.utils.UrlUtils;

public class FilmCreatYearTest {
   private Film film;
   private UrlUtils url;
   private NotificationService ntserv;
   private FilmRepository filmRep;
   private FilmService filmService;


    @BeforeEach
    public void setUp(){
        film=mock(Film.class);
        ntserv=mock(NotificationService.class);
        url=mock(UrlUtils.class);
        filmRep=mock(FilmRepository.class);
        filmService=new FilmService(filmRep,ntserv,url);

    }

 @Test
    public void unitaryReleaseYear(){
        when(film.getTitle()).thenReturn("Spiderman");
        when(film.getReleaseYear()).thenReturn(1800);
        Exception ex=assertThrows(ResponseStatusException.class, () ->{
            filmService.save(film);
        });
        assertEquals("400 BAD_REQUEST \"Year must be after 1895\"", ex.getMessage());
        verify(filmRep,never()).save(film);
        verify(ntserv,never()).notify("Film Event: Film with title=Spiderman was created");
}

}
