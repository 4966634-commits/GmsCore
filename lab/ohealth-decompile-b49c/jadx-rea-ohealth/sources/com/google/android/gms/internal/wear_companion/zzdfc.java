package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
final class zzdfc extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdft zzb;
    final /* synthetic */ Ref.ObjectRef zzc;
    final /* synthetic */ EsimDeviceInfo zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdfc(zzdft zzdftVar, Ref.ObjectRef objectRef, EsimDeviceInfo esimDeviceInfo, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdftVar;
        this.zzc = objectRef;
        this.zzd = esimDeviceInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdfc zzdfcVar = new zzdfc(this.zzb, this.zzc, this.zzd, continuation);
        zzdfcVar.zza = obj;
        return zzdfcVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdfc) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.google.android.libraries.wear.companion.esim.EsimDeviceInfo] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DataItem dataItem = (DataItem) this.zza;
        if (dataItem == null) {
            return Unit.INSTANCE;
        }
        DataMap dataMapZzh = this.zzb.zzb.zzh(dataItem);
        zzail zzailVarZza = zzaim.zza();
        zzailVarZza.zzb(dataMapZzh);
        zzaim zzaimVarZza = zzailVarZza.zza();
        Ref.ObjectRef objectRef = this.zzc;
        EsimDeviceInfo esimDeviceInfo = this.zzd;
        String eid = esimDeviceInfo.getEid();
        String imei = esimDeviceInfo.getImei();
        String strZzb = zzaimVarZza.zzb();
        Intrinsics.checkNotNullExpressionValue(strZzb, "getProductName(...)");
        String strZzc = zzaimVarZza.zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc, "getManufacturerName(...)");
        objectRef.element = new EsimDeviceInfo(eid, imei, strZzb, strZzc, null, 16, null);
        return Unit.INSTANCE;
    }
}
