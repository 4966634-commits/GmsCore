package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.smartdevice.directtransfer.DirectTransfer;
import com.google.android.gms.smartdevice.directtransfer.SourceDirectTransferClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbst implements zzjsm {
    private final zzjss zza;

    private zzbst(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbst zzc(zzjss zzjssVar) {
        return new zzbst(zzjssVar);
    }

    public static SourceDirectTransferClient zzd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SourceDirectTransferClient sourceDirectTransferClient = DirectTransfer.getSourceDirectTransferClient(context);
        Intrinsics.checkNotNullExpressionValue(sourceDirectTransferClient, "getSourceDirectTransferClient(...)");
        zzjsr.zzb(sourceDirectTransferClient);
        return sourceDirectTransferClient;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final SourceDirectTransferClient zzb() {
        return zzd((Context) this.zza.zzb());
    }
}
