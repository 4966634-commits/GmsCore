package net.zetetic.database;

/* loaded from: classes12.dex */
public interface LogTarget {
    boolean isLoggable(String str, int i);

    void log(int i, String str, String str2, Throwable th);
}
