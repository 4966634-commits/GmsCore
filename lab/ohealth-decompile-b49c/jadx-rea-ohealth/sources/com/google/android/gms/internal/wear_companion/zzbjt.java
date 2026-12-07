package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemBuffer;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.gha;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzbjt implements zzbja {
    final /* synthetic */ zzbkc zza;
    private final DataItemBuffer zzb;
    private final boolean zzc;

    public zzbjt(zzbkc zzbkcVar, DataItemBuffer dataItemBuffer, boolean z) {
        this.zza = zzbkcVar;
        this.zzb = dataItemBuffer;
        this.zzc = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbja
    public final boolean zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbja
    public final /* synthetic */ List zzb() {
        DataItemBuffer dataItemBuffer = this.zzb;
        if (dataItemBuffer == null) {
            return null;
        }
        final zzbkc zzbkcVar = this.zza;
        try {
            final Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzbjo
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    DataItem dataItem = (DataItem) obj;
                    Intrinsics.checkNotNull(dataItem);
                    return zzbkcVar.zza(dataItem);
                }
            };
            return ImmutableList.copyOf(gha.s(dataItemBuffer, new f98() { // from class: com.google.android.gms.internal.wear_companion.zzbjn
                @Override // com.oplus.aiunit.vision.f98
                public final /* synthetic */ Object apply(Object obj) {
                    return (zzbjb) function1.invoke(obj);
                }
            }));
        } finally {
            dataItemBuffer.release();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbja
    public final Object zzc(Function2 function2, Continuation continuation) {
        Object objZza;
        DataItemBuffer dataItemBuffer = this.zzb;
        return (dataItemBuffer == null || (objZza = zzbjl.zza(dataItemBuffer, new zzbjs(this, function2, null), continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbja
    public final Object zzd(Function2 function2, Continuation continuation) {
        Object objZza;
        DataItemBuffer dataItemBuffer = this.zzb;
        return (dataItemBuffer == null || (objZza = zzbjl.zza(dataItemBuffer, new zzbjr(this, function2, this.zza, null), continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbja
    public final Object zze(Function2 function2, Continuation continuation) {
        DataItemBuffer dataItemBuffer;
        if (!this.zzc && (dataItemBuffer = this.zzb) != null) {
            return zzbjl.zza(dataItemBuffer, new zzbjq(this, function2, null), continuation);
        }
        String str = zzbkc.zzd;
        if (Log.isLoggable(str, 6)) {
            Iterator<String> it = StringsKt.chunked("DataItem query result is missing", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
        return function2.invoke(null, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbja
    public final Object zzf(Function2 function2, Continuation continuation) {
        DataItemBuffer dataItemBuffer;
        if (!this.zzc && (dataItemBuffer = this.zzb) != null) {
            return zzbjl.zza(dataItemBuffer, new zzbjp(this, function2, this.zza, null), continuation);
        }
        String str = zzbkc.zzd;
        if (Log.isLoggable(str, 6)) {
            Iterator<String> it = StringsKt.chunked("DataItem query result is missing", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
        return function2.invoke(null, continuation);
    }
}
