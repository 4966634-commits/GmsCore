package com.google.android.gms.smartdevice.postsetup;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.internal.smartdevice.zzaz;
import com.oplus.aiunit.vision.m93;

/* loaded from: classes3.dex */
final class zzn extends a.AbstractC0197a {
    @Override // com.google.android.gms.common.api.a.AbstractC0197a
    public final /* synthetic */ a.f buildClient(Context context, Looper looper, m93 m93Var, Object obj, c.a aVar, c.b bVar) {
        return new zzaz(context, looper, m93Var, aVar, bVar);
    }
}
