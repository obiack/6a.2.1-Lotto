package obiack;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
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
    public int[] toArray() {
        List<Integer> helperList = new ArrayList<>(this.lottozahlen);
        int[] sortedArray = new int[helperList.size()];

        Collections.sort(helperList);

        Iterator<Integer> it = helperList.iterator();

        int i = 0;

        while(it.hasNext()) {
            sortedArray[i] = it.next();
            i++;
        }
        return sortedArray;
    }
    @Override
    public String toString() {
        String ret = "Die Lottozahlen sind: \n";
        List<Integer> helperList = new ArrayList<>(this.lottozahlen);
        Collections.sort(helperList);
        Iterator<Integer> it = helperList.iterator();

        while(it.hasNext()) {
            ret += it.next();
            if (it.hasNext()) {
                ret += ", ";
            }
        }
        ret += "\nZusatzzahl: " + this.zusatzzahl;
        return ret;
    }
}