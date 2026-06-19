package comp1110.exam;

import java.util.*;

/**
 * COMP1110 Exam, Question 3.1
 * <p>
 * This class represents a library of films.
 * Each film has a unique name, a year of production, a single director,
 * and one or more actors.
 * Each person (actor or director) is uniquely identified by their name, and a
 * person may be either an actor, or a director, or both, for one or more films.
 */
public class Q3Hollywood {
    static class Film {
        String name;
        int year;
        String director;
        Set<String> actors;

        Film(String name, int year, String director, Set<String> actors) {
            this.name = name; this.year = year; this.director = director; this.actors = actors;
        }

        Film(String name) {
            this.name = name;
        }

        boolean workedIn(String name) {
            return director.equals(name) || actors.contains(name);
        }

        public boolean equals(Film f) {
            return f.name.equals(this.name);
        }

        public int hashCode() {
            return name.hashCode();
        }

        @Override
        public String toString() {
            return name + " (" + year + ")";
        }
    }

    protected Set<Film> films = new HashSet<>();

    private boolean containsFilm(String filmName) {
        boolean contains = false;
        Film obj = new Film(filmName);
        for (Film f: films){
            contains |= f.equals(obj);
        }
        return contains;
    }

    /**
     * Add a new film to this library. If the given film name exists, do not
     * modify this library.
     *
     * @param filmName the name of the film
     * @param year     the year that the film was produced
     * @param director the name of the director of the film
     * @param actors   the names of the actors of the film
     * @return true if the film was added to this library, or false if the
     * film was not added (because a film with the given name already exists)
     */
    public boolean addFilm(String filmName, int year, String director, Set<String> actors) {
        Film f = new Film(filmName, year, director, actors);
        if (containsFilm(filmName)) {
            return false;
        } else {
            films.add(f);
            return true;
        }
    }


    /**
     * Remove the film with the given name from the library.
     * If no film with the given name exists, do not modify this library.
     *
     * @param filmName the name of the film to be removed
     * @return true if the removal was successful, otherwise false
     */
    public boolean deleteFilm(String filmName) {
        boolean contains = false;
        Film obj = new Film(filmName);
        for (Film f: films){
            if (f.equals(obj)) {
                contains = true;
                obj = f;
            }
        }
        films.remove(obj);
        return contains;
    }

    /**
     * @return the total number of films in this library
     */
    public int getFilmCount() {
        return films.size();
    }

    /**
     * Get the names of all films that were directed by a particular person.
     * If the given person has not directed any film, return an empty set.
     *
     * @param directorName the name of a director
     * @return the names of all films for which the given person was director
     */
    public Set<String> getFilmsDirectedBy(String directorName) {
        Set<String> directed = new HashSet<>();
        for (Film f: films) {
            if (f.director.equals(directorName)) {
                directed.add(f.name);
            }
        }
        return directed;
    }

    /**
     * Get the names of all films in which the given person has been either
     * an actor or a director.
     * If the given person has not acted or directed in any film, return an
     * empty set.
     *
     * @param personName the name of a person
     * @return the names of all films for which the given person was either
     * an actor or a director
     */
    public Set<String> getFilms(String personName) {
        Set<String> present = new HashSet<>();
        for (Film f: films) {
            if (f.workedIn(personName)) {
                present.add(f.name);
            }
        }
        return present;
    }

    /**
     * Gets the total number of unique actors across all films in this library.
     * Each actor is only counted once, even if they have acted in multiple
     * films. Directors are not included in this count unless they have also
     * been actors.
     * For example, if there are four films in the library:
     * "Malcolm X", 1992, director: "Spike Lee", actors: "Denzel Washington", "Angela Bassett", "Spike Lee"
     * "Boyz n da Hood", 1991, director: "John Singleton", actors: "Ice Cube", "Cuba Gooding, Jr.", "Angela Bassett", "Laurence Fishburne"
     * "Higher Learning", 1995, director: "John Singleton", actors: "Jennifer Connolly", "Ice Cube", "Laurence Fishburne"
     * "Waiting to Exhale", 1995, director: "Forest Whitaker", actors: "Whitney Houston", "Angela Bassett"
     * then getNumActors() == 8.
     *
     * @return the number of unique actors across all films
     */
    public int getNumActors() {
        Set<String> actors = new HashSet<>();
        for (Film f: films) {
            actors.addAll(f.actors);
        }
        return actors.size();
    }

    /**
     * Checks whether two people are both actors in the same film.
     *
     * @return true if person1 and person2 have both been actors in the same film
     */
    public boolean areCoStars(String person1, String person2) {
        boolean coStars = false;
        for (Film f: films) {
            if (f.actors.contains(person1) && f.actors.contains(person2)) {
                coStars = true;
                break;
            }
        }
        return coStars;
    }

    /**
     * @return the first year in which the given person was either
     * an actor or director in any film, or -1 if they were not an actor
     * or director for any film
     */
    public int getFirstFilmYear(String personName) {
        int min = -1;
        for (Film f: films) {
            if (f.workedIn(personName) && (min > f.year || min == -1)) {
                min = f.year;
            }
        }
        return min;
    }

    /**
     * Gets the greatest number of films that any person has been either an
     * actor or director in.
     * If a person is both an actor and director in the same film, that film
     * only counts once.
     * <p>
     * For example, if there are four films in the library:
     * "Malcolm X", 1992, director: "Spike Lee", actors: "Denzel Washington", "Angela Bassett", "Spike Lee"
     * "Boyz n da Hood", 1991, director: "John Singleton", actors: "Ice Cube", "Cuba Gooding, Jr.", "Angela Bassett", "Laurence Fishburne"
     * "Higher Learning", 1995, director: "John Singleton", actors: "Jennifer Connolly", "Ice Cube", "Laurence Fishburne"
     * "Waiting to Exhale", 1995, director: "Forest Whitaker", actors: "Whitney Houston", "Angela Bassett"
     * then getMaxFilms() == 3 (for the actor Angela Bassett)
     *
     * @return the maximum number of films for any person
     */
    public int getMaxFilms() {
        int max = 0;
        for (String p: getPeople()) {
            int val = getFilms(p).size();
            if (val > max) {
                max = val;
            }
        }
        return max;
    }

    private Set<String> getPeople() {
        Set<String> people = new HashSet<>();
        for (Film f: films) {
            people.add(f.director);
            people.addAll(f.actors);
        }
        return people;
    }

    /**
     * Gets the maximum number of unique co-stars of any actor.
     * Two actors are co-stars if they are both actors in the same film.
     * Only unique co-stars are counted i.e. if two actors appear together
     * in multiple films, this only adds one towards the total number
     * of co-stars.
     * <p>
     * For example, if there are three films in the library:
     * "Malcolm X", 1992, director: "Spike Lee", actors: "Denzel Washington", "Angela Bassett", "Spike Lee"
     * "Boyz n da Hood", 1991, director: "John Singleton", actors: "Ice Cube", "Cuba Gooding, Jr.", "Angela Bassett", "Laurence Fishburne"
     * "Higher Learning", 1995, director: "John Singleton", actors: "Jennifer Connolly", "Ice Cube", "Laurence Fishburne"
     * then getMaxCoStars() == 5 for the actor Angela Bassett. Note that
     * although Ice Cube and Laurence Fishburne are co-stars in two films,
     * this only counts once for both and so they only have four co-stars each.
     *
     * @return the maximum number of co-stars for any actor
     */
    public int getMaxCoStars() {
        int max = 0;
        for (String p: getPeople()) {
            int val = getCoStars(p).size();
            if (val > max) {
                max = val;
            }
        }
        return max;
    }

    private Set<String> getCoStars(String person) {
        Set<String> coStars = new HashSet<>();
        for (String s: getPeople()) {
            if (areCoStars(person, s)) { coStars.add(s); }
        }
        return coStars;
    }
}
