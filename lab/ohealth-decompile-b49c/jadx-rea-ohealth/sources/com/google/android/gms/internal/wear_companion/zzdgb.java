package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzdgb implements FlowCollector {
    final /* synthetic */ zzdgc zza;
    final /* synthetic */ Watch zzb;

    public zzdgb(zzdgc zzdgcVar, Watch watch) {
        this.zza = zzdgcVar;
        this.zzb = watch;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Object emit(Pair pair, Continuation continuation) {
        String[] strArr = zzdgc.zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("New installed profiles received, check profile status should be called.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        Object objZzi = this.zza.zzi((List) pair.getFirst(), (CarrierConfigurations) pair.getSecond(), this.zzb.getPeerId(), continuation);
        return objZzi == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzi : Unit.INSTANCE;
    }
}
