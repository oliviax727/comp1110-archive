package comp1110.exam;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.*;

/**
 * COMP1110 Exam, Question 3.2
 */
public class Q3GetMaxCoStarsTest {
    @Rule
    public Timeout globalTimeout = Timeout.millis(500);

    String[] names = new String[]{
            "Malcolm X",
            "Boyz n da Hood",
            "Higher Learning"
    };
    int[] years = new int[]{
            1992,
            1991,
            1995
    };
    String[] directors = new String[]{
            "Spike Lee",
            "John Singleton",
            "John Singleton"
    };

    String[][] actors = new String[][]{
            new String[]{"Denzel Washington", "Angela Bassett", "Spike Lee"},
            new String[]{"Ice Cube", "Cuba Gooding, Jr.", "Angela Bassett", "Laurence Fishburne"},
            new String[]{"Jennifer Connolly", "Ice Cube", "Laurence Fishburne"}
    };

    Q3Hollywood.Film[] films = {
            new Q3Hollywood.Film(names[0], years[0], directors[0], new HashSet<>(List.of(actors[0]))),
            new Q3Hollywood.Film(names[1], years[1], directors[1], new HashSet<>(List.of(actors[1]))),
            new Q3Hollywood.Film(names[2], years[2], directors[2], new HashSet<>(List.of(actors[2])))
    };

    @Test
    public void testMaxCoStars() {
        Q3Hollywood h1 = new Q3Hollywood();
        for (Q3Hollywood.Film f: films) {
            h1.addFilm(f.name, f.year, f.director, f.actors);
        }
        assertEquals(6, h1.getMaxCoStars());
    }
}
