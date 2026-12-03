References:
- https://developer.android.com/reference/java/util/Calendar
- https://developer.android.com/guide/fragments 

## Local entry storage demo

Daily mood, diary text, and photo URI entries are stored in the on-device SQLite database `dailyanchor.db`, in the `daily_entries` table. The database starts with sample mood rows for October 2026.

To demo persistence, open a day, choose a mood and write a short note, tap **Save**, then force-stop and reopen the app. Revisit that day to show the entry is still present. To inspect the rows, run the app from Android Studio and open **View > Tool Windows > App Inspection > Database Inspector**. Select `dailyanchor.db` and inspect `daily_entries`.

Registration and profile details still use in-memory demo values; they are not stored in this database. Photo entries store the selected content URI rather than a copy of the image file.
