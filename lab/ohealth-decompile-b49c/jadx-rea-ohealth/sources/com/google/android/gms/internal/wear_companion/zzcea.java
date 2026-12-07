package com.google.android.gms.internal.wear_companion;

import android.content.ContentResolver;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcea implements zzjsm {
    private final zzjss zza;

    private zzcea(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcea zza(zzjss zzjssVar) {
        return new zzcea(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        zzjsr.zzb(contentResolver);
        return contentResolver;
    }
}
