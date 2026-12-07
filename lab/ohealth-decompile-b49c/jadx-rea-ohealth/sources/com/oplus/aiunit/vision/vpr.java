package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;

/* loaded from: classes3.dex */
public final class vpr {
    public final String a;
    public boolean b;
    public String c;
    public final /* synthetic */ ror d;

    public vpr(ror rorVar, String str, String str2) {
        this.d = rorVar;
        ise.f(str);
        this.a = str;
    }

    @WorkerThread
    public final String a() {
        if (!this.b) {
            this.b = true;
            this.c = this.d.E().getString(this.a, null);
        }
        return this.c;
    }

    @WorkerThread
    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.d.E().edit();
        editorEdit.putString(this.a, str);
        editorEdit.apply();
        this.c = str;
    }
}
