package lab2;
import java.util.Scanner;
import java.util.*;

public class hw4 {
    static class Time implements Comparable<Time> {
        int h, m, s;

        Time(int h, int m, int s) {
            this.h = h;
            this.m = m;
            this.s = s;
        }

        int toSeconds() {
            return h * 3600 + m * 60 + s;
        }

        @Override
        public int compareTo(Time other) {
            return Integer.compare(this.toSeconds(), other.toSeconds());
        }

        @Override
        public String toString() {
            return h + " " + m + " " + s;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Time> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int h = sc.nextInt();
            int m = sc.nextInt();
            int s = sc.nextInt();
            list.add(new Time(h, m, s));
        }

        Collections.sort(list);

        for (Time t : list) {
            System.out.println(t);
        }
    }
}
