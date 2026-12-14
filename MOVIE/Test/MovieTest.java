import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MovieTest {

    @Test
    public void testCreateMovie() {
        Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

        assertNotNull(movie);
    }

    @Test
    public void testGetMovieName() {
        Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

        assertEquals("Space Explorers", movie.getMovieName());
    }

    @Test
    public void testSetMovieName() {
        Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

        movie.setMovieName("Ocean World");

        assertEquals("Ocean World", movie.getMovieName());
    }

    @Test
    public void testGetTotalSeats() {
        Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

        assertEquals(30, movie.getTotalSeats());
    }

    @Test
    public void testDisplaySeats() {
        Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

        assertEquals(30, movie.getAvailableSeats());
    }

    @Test
    public void testIsSeatAvailable() {
        Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

        assertTrue(movie.isSeatAvailable(3, 4));
    }

    @Test
    public void testReserveAvailableSeat() {
        Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

        movie.reserveSeat(3, 4);

        assertFalse(movie.isSeatAvailable(3, 4));
    }

    @Test
    public void testReserveAlreadyReservedSeat() {
        Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

        movie.reserveSeat(3, 4);

        assertThrows(IllegalStateException.class,
                () -> movie.reserveSeat(3, 4));
    }

    @Test
    public void testCheckReservedSeat() {
        Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

        movie.reserveSeat(2, 3);

        assertFalse(movie.isSeatAvailable(2, 3));
    }

    @Test
    public void testGetAvailableSeats() {
        Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

        movie.reserveSeat(1, 2);
        movie.reserveSeat(2, 3);

        assertEquals(28, movie.getAvailableSeats());
    }

    @Test
    public void testInvalidNumberOfRows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Movie(1, "Space Explorers", 2, 0, 6));
    }

    @Test
    public void testInvalidSeatsPerRow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Movie(1, "Space Explorers", 2, 5, 0));
    }
}
    import org.junit.jupiter.api.Test;
    import static org.junit.jupiter.api.Assertions.*;

    class MovieTest {

        @Test
        public void testCreateMovie() {
            Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

            assertNotNull(movie);
        }

        @Test
        public void testGetMovieName() {
            Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

            assertEquals("Space Explorers", movie.getMovieName());
        }

        @Test
        public void testSetMovieName() {
            Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

            movie.setMovieName("Ocean World");

            assertEquals("Ocean World", movie.getMovieName());
        }

        @Test
        public void testGetTotalSeats() {
            Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

            assertEquals(30, movie.getTotalSeats());
        }

        @Test
        public void testDisplaySeats() {
            Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

            assertEquals(30, movie.getAvailableSeats());
        }

        @Test
        public void testIsSeatAvailable() {
            Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

            assertTrue(movie.isSeatAvailable(3, 4));
        }

        @Test
        public void testReserveAvailableSeat() {
            Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

            movie.reserveSeat(3, 4);

            assertFalse(movie.isSeatAvailable(3, 4));
        }

        @Test
        public void testReserveAlreadyReservedSeat() {
            Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

            movie.reserveSeat(3, 4);

            assertThrows(IllegalStateException.class,
                    () -> movie.reserveSeat(3, 4));
        }

        @Test
        public void testCheckReservedSeat() {
            Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

            movie.reserveSeat(2, 3);

            assertFalse(movie.isSeatAvailable(2, 3));
        }

        @Test
        public void testGetAvailableSeats() {
            Movie movie = new Movie(1, "Space Explorers", 2, 5, 6);

            movie.reserveSeat(1, 2);
            movie.reserveSeat(2, 3);

            assertEquals(28, movie.getAvailableSeats());
        }

        @Test
        public void testInvalidNumberOfRows() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Movie(1, "Space Explorers", 2, 0, 6));
        }

        @Test
        public void testInvalidSeatsPerRow() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Movie(1, "Space Explorers", 2, 5, 0));
        }
    }
}
