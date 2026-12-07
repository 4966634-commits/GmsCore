package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public final class kfi {
    public final SharedPreferences a;
    public final String b;
    public final String c;
    public final Executor e;

    @GuardedBy("internalQueue")
    @VisibleForTesting
    public final ArrayDeque<String> d = new ArrayDeque<>();

    @GuardedBy("internalQueue")
    public boolean f = false;

    public kfi(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.a = sharedPreferences;
        this.b = str;
        this.c = str2;
        this.e = executor;
    }

    @WorkerThread
    public static kfi d(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        kfi kfiVar = new kfi(sharedPreferences, str, str2, executor);
        kfiVar.e();
        return kfiVar;
    }

    public boolean b(@NonNull String str) {
        boolean zC;
        if (TextUtils.isEmpty(str) || str.contains(this.c)) {
            return false;
        }
        synchronized (this.d) {
            zC = c(this.d.add(str));
        }
        return zC;
    }

    @GuardedBy("internalQueue")
    public final boolean c(boolean z) {
        if (z && !this.f) {
            j();
        }
        return z;
    }

    @WorkerThread
    public final void e() {
        synchronized (this.d) {
            try {
                this.d.clear();
                String string = this.a.getString(this.b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.c)) {
                    String[] strArrSplit = string.split(this.c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.d.add(str);
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Nullable
    public String f() {
        String strPeek;
        synchronized (this.d) {
            strPeek = this.d.peek();
        }
        return strPeek;
    }

    public boolean g(@Nullable Object obj) {
        boolean zC;
        synchronized (this.d) {
            zC = c(this.d.remove(obj));
        }
        return zC;
    }

    @NonNull
    @GuardedBy("internalQueue")
    public String h() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.d.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(this.c);
        }
        return sb.toString();
    }

    @WorkerThread
    public final void i() {
        synchronized (this.d) {
            this.a.edit().putString(this.b, h()).commit();
        }
    }

    public final void j() {
        this.e.execute(new Runnable() { // from class: com.oplus.aiunit.vision.jfi
            @Override // java.lang.Runnable
            public final void run() {
                this.i.i();
            }
        });
    }
}
