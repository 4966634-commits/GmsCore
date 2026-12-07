package com.google.android.gms.wearable;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.internal.zzpx;
import com.oplus.aiunit.vision.m93;

/* loaded from: classes3.dex */
final class zzx extends a.AbstractC0197a {
    @Override // com.google.android.gms.common.api.a.AbstractC0197a
    public final /* synthetic */ a.f buildClient(Context context, Looper looper, m93 m93Var, Object obj, c.a aVar, c.b bVar) {
        return new zzpx(context, looper, aVar, bVar, m93Var);
    }
}
