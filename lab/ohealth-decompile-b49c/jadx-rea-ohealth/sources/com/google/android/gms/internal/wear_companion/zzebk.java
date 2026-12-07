package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzebk implements zzdbl {
    private static final zzebe zza = new zzebe(null);
    private static final String zze;
    private final MutableStateFlow zzb;
    private final zzeke zzc;
    private StateFlow zzd;
    private final zzedo zzf;

    static {
        String strZzb = zzbne.zzb("AdaptiveBridging");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzebk(zzedo singleDeviceAdaptiveBridgingFactory, zzbhg clock) {
        Intrinsics.checkNotNullParameter(singleDeviceAdaptiveBridgingFactory, "singleDeviceAdaptiveBridgingFactory");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zzf = singleDeviceAdaptiveBridgingFactory;
        this.zzb = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.zzc = new zzeke(20, clock);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh(String str) {
        String str2 = zze;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked(str, 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        this.zzc.zza(str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("AdaptiveBridging");
        writer.zzb(writer.zza() + 1);
        try {
            StateFlow stateFlow = this.zzd;
            if (stateFlow == null || (listEmptyList = (List) stateFlow.getValue()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                ((zzebd) it.next()).zza().zza(writer);
            }
            writer.println("History:");
            writer.zzb(writer.zza() + 1);
            try {
                this.zzc.zzb(writer);
                writer.zzb(writer.zza() - 1);
            } finally {
                writer.zzb(writer.zza() - 1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Object zzb(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new zzebj(this, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void zzc(Set nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.zzb.setValue(nodes);
    }
}
