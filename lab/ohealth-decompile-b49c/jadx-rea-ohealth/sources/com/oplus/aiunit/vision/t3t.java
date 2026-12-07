package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes3.dex */
public final class t3t {
    public final String a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ t3t(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, byte[] bArr) {
        this.a = str;
        this.b = z;
        this.c = z4;
    }

    public final boolean a() {
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    public final com.google.android.gms.common.zzp b(Context context) {
        return new com.google.android.gms.common.zzp(this.a, this.b, false, ObjectWrapper.wrap(context), false, true, false);
    }
}
