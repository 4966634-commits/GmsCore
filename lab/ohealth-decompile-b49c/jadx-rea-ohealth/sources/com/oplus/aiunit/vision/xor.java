package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;

/* loaded from: classes3.dex */
public final class xor {
    public final String a;
    public final long b;
    public boolean c;
    public long d;
    public final /* synthetic */ ror e;

    public xor(ror rorVar, String str, long j) {
        this.e = rorVar;
        ise.f(str);
        this.a = str;
        this.b = j;
    }

    @WorkerThread
    public final long a() {
        if (!this.c) {
            this.c = true;
            this.d = this.e.E().getLong(this.a, this.b);
        }
        return this.d;
    }

    @WorkerThread
    public final void b(long j) {
        SharedPreferences.Editor editorEdit = this.e.E().edit();
        editorEdit.putLong(this.a, j);
        editorEdit.apply();
        this.d = j;
    }
}
