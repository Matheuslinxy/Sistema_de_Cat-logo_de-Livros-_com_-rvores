package Bibiloteca;

    public class Stats {
        public long comps = 0;
        public long inserts = 0;
        public long deletes = 0;
        public long searches = 0;
        public long rotations = 0;
        public long timeNs = 0; // acumulado em nanos

        public void addTime(long deltaNs) { timeNs += deltaNs; }

        public void print() {
            double ms = timeNs / 1_000_000.0;
            System.out.printf("Comparacoes: %d | Inserts: %d | Deletes: %d | Searches: %d | Rotations: %d | Tempo(ms): %.3f\n",
                    comps, inserts, deletes, searches, rotations, ms);
        }

        public void reset() {
            comps = inserts = deletes = searches = rotations = timeNs = 0;
        }
    }


