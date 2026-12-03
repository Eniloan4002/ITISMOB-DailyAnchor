package com.example.dailyanchor;

import java.util.Calendar;

public final class DemoSession {

    public static String name = "John Doe";
    public static String email = "johndoe@mail.com";
    public static String birthday = "January 1, 2004";
    public static String password = "password";

    private DemoSession() {
    }

    public static final class Entry {
        public final Mood mood;
        public final String text;
        public final String photo;

        public Entry(Mood mood, String text, String photo) {
            this.mood = mood;
            this.text = text;
            this.photo = photo;
        }
    }

    public static Mood getMood(String day, MoodStore store) {
        return store.getMood(day);
    }

    public static int[] moodCounts(Calendar first, int days, MoodStore store) {
        Calendar date = (Calendar) first.clone();
        int[] counts = new int[Mood.values().length];
        for (int i = 0; i < days; i++) {
            Mood mood = getMood(MoodStore.key(date), store);
            if (mood != null) counts[mood.ordinal()]++;
            date.add(Calendar.DAY_OF_MONTH, 1);
        }
        return counts;
    }

    public static int[] weekPercentages(MoodStore store) {
        Calendar start = Calendar.getInstance();
        start.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
        int[] counts = moodCounts(start, 7, store);
        int total = 0;
        for (int count : counts) total += count;
        int[] percentages = new int[counts.length];
        if (total > 0) {
            for (int i = 0; i < counts.length; i++) {
                percentages[i] = Math.round(counts[i] * 100f / total);
            }
        }
        return percentages;
    }

}
