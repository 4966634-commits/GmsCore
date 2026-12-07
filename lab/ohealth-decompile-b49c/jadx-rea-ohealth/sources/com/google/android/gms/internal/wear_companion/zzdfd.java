package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdfd extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ Ref.ObjectRef zze;
    final /* synthetic */ zzdft zzf;
    final /* synthetic */ String zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdfd(Ref.ObjectRef objectRef, zzdft zzdftVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zze = objectRef;
        this.zzf = zzdftVar;
        this.zzg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdfd zzdfdVar = new zzdfd(this.zze, this.zzf, this.zzg, continuation);
        zzdfdVar.zzd = obj;
        return zzdfdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdfd) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00de, code lost:
    
        if (((com.google.android.gms.internal.wear_companion.zzbja) r15).zze(r4, r14) != r0) goto L30;
     */
    /* JADX WARN: Type inference failed for: r15v3, types: [T, com.google.android.libraries.wear.companion.esim.EsimDeviceInfo, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzdft zzdftVar;
        EsimDeviceInfo esimDeviceInfo;
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzbjb zzbjbVar = (zzbjb) this.zzd;
            if (zzbjbVar == null) {
                return Unit.INSTANCE;
            }
            Ref.ObjectRef objectRef2 = this.zze;
            zzdftVar = this.zzf;
            ?? ZzE = zzdftVar.zzE(zzbjbVar);
            objectRef2.element = ZzE;
            if (ZzE != 0) {
                String str = this.zzg;
                if (ZzE.getModel().length() == 0 || ZzE.getManufacturer().length() == 0) {
                    String[] strArr = zzdft.zzk;
                    if (Log.isLoggable(strArr[0], 4)) {
                        for (String str2 : StringsKt.chunked("Missing model and manufacturer, fetching from OEM Setup Info instead", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str3 = strArr[1];
                            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                            sb.append(str3);
                            sb.append(" ");
                            sb.append(str2);
                            Log.i(strArr[0], sb.toString());
                        }
                    }
                    zzbjd zzbjdVar = zzdftVar.zzb;
                    this.zzd = zzdftVar;
                    this.zza = objectRef2;
                    this.zzb = ZzE;
                    this.zzc = 1;
                    Object objZzf = zzbjdVar.zzf(str, "/setup/oem_setup_info", this);
                    if (objZzf != coroutine_suspended) {
                        esimDeviceInfo = ZzE;
                        obj = objZzf;
                        objectRef = objectRef2;
                        zzdfc zzdfcVar = new zzdfc(zzdftVar, objectRef, esimDeviceInfo, null);
                        this.zzd = null;
                        this.zza = null;
                        this.zzb = null;
                        this.zzc = 2;
                    }
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        esimDeviceInfo = (EsimDeviceInfo) this.zzb;
        objectRef = (Ref.ObjectRef) this.zza;
        zzdftVar = (zzdft) this.zzd;
        ResultKt.throwOnFailure(obj);
        zzdfc zzdfcVar2 = new zzdfc(zzdftVar, objectRef, esimDeviceInfo, null);
        this.zzd = null;
        this.zza = null;
        this.zzb = null;
        this.zzc = 2;
    }
}
