package obiack;

import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;

public class Lotto {
    private Set<Integer> lottozahlen;
    private int zusatzzahl;

    public Lotto() {
        setLottozahlen();
        setZusatzzahl();
    }
    private void setLottozahlen() {
        lottozahlen = new HashSet<>();
        int random;

        while (lottozahlen.size() < 6) {
            random =  (int) ((Math.random() * 45)+1);
            if (!lottozahlen.contains(random)) {
                lottozahlen.add(random);
            }
        }
    }
    private void setZusatzzahl() {
        int random;
        do {
            random =  (int) ((Math.random() * 45)+1);
        } while (this.lottozahlen.contains(random));
        this.zusatzzahl = random;
    }
    public int check(Set<Integer> tip) {
        Set<Integer> intersection = new HashSet<>(lottozahlen);
        intersection.retainAll(tip);

        return intersection.size();
    }
    public boolean checkZusatz(Set<Integer> tip) {
        return tip.contains(this.zusatzzahl);
    }
    public int getZusatzzahl() {
        return this.zusatzzahl;
    }
    public void ziehung() {
        setLottozahlen();
        setZusatzzahl();
    }
    @Override
    public String toString() {
        String ret = "";
        for (Integer zahl : lottozahlen) {
            ret += zahl;
            ret += "; ";
        }
        ret += "\n";
        ret += "Zusatz: " + zusatzzahl;
        return ret;
    }
}