package com.oplus.aiunit.vision;

import android.net.Uri;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class n9s implements Runnable {
    public final /* synthetic */ boolean i;
    public final /* synthetic */ Uri j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ c9s m;

    public n9s(c9s c9sVar, boolean z, Uri uri, String str, String str2) {
        this.i = z;
        this.j = uri;
        this.k = str;
        this.l = str2;
        this.m = c9sVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        c9s.a(this.m, this.i, this.j, this.k, this.l);
    }
}
