package com.google.android.gms.internal.wear_companion;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzelv implements FlowCollector {
    final /* synthetic */ zzelx zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzaay zzc;

    public zzelv(zzelx zzelxVar, String str, zzaay zzaayVar) {
        this.zza = zzelxVar;
        this.zzb = str;
        this.zzc = zzaayVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String strZza = this.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
        zzaba zzabaVarZzb = zzabb.zzb();
        zzabaVarZzb.zza(strZza);
        zzabaVarZzb.zzb(zBooleanValue);
        zzjjo zzjjoVarZzR = zzabaVarZzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzelx zzelxVar = this.zza;
        BuildersKt__Builders_commonKt.launch$default(zzelxVar.zze, null, null, new zzelu(zzelxVar, this.zzb, (zzabb) zzjjoVarZzR, null), 3, null);
        return Unit.INSTANCE;
    }
}
