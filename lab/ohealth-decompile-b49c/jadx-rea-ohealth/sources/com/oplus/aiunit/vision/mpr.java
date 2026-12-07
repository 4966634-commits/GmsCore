package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;

/* loaded from: classes3.dex */
public final class mpr {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final /* synthetic */ ror e;

    @WorkerThread
    public final Pair<String, Long> a() {
        long jAbs;
        this.e.i();
        this.e.i();
        long jC = c();
        if (jC == 0) {
            d();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jC - this.e.zzb().currentTimeMillis());
        }
        long j = this.d;
        if (jAbs < j) {
            return null;
        }
        if (jAbs > (j << 1)) {
            d();
            return null;
        }
        String string = this.e.E().getString(this.c, null);
        long j2 = this.e.E().getLong(this.b, 0L);
        d();
        return (string == null || j2 <= 0) ? ror.B : new Pair<>(string, Long.valueOf(j2));
    }

    @WorkerThread
    public final void b(String str, long j) {
        this.e.i();
        if (c() == 0) {
            d();
        }
        if (str == null) {
            str = "";
        }
        long j2 = this.e.E().getLong(this.b, 0L);
        if (j2 <= 0) {
            SharedPreferences.Editor editorEdit = this.e.E().edit();
            editorEdit.putString(this.c, str);
            editorEdit.putLong(this.b, 1L);
            editorEdit.apply();
            return;
        }
        long j3 = j2 + 1;
        boolean z = (this.e.f().R0().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j3;
        SharedPreferences.Editor editorEdit2 = this.e.E().edit();
        if (z) {
            editorEdit2.putString(this.c, str);
        }
        editorEdit2.putLong(this.b, j3);
        editorEdit2.apply();
    }

    @WorkerThread
    public final long c() {
        return this.e.E().getLong(this.a, 0L);
    }

    @WorkerThread
    public final void d() {
        this.e.i();
        long jCurrentTimeMillis = this.e.zzb().currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.e.E().edit();
        editorEdit.remove(this.b);
        editorEdit.remove(this.c);
        editorEdit.putLong(this.a, jCurrentTimeMillis);
        editorEdit.apply();
    }

    public mpr(ror rorVar, String str, long j) {
        this.e = rorVar;
        ise.f(str);
        ise.a(j > 0);
        this.a = str + ":start";
        this.b = str + ":count";
        this.c = str + ":value";
        this.d = j;
    }
}
