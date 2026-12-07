package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdli extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzdlt zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdli(zzdlt zzdltVar, String str, int i, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzdltVar;
        this.zzd = str;
        this.zze = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdli(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdli) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r8 != r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EsimDeviceInfo esimDeviceInfo;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzdlt zzdltVar = this.zzc;
            String str = this.zzd;
            zzdey zzdeyVar = zzdltVar.zze;
            this.zzb = 1;
            obj = zzdeyVar.zze(str, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                zzfdr zzfdrVar = (zzfdr) obj;
                if ((zzfdrVar != null ? zzfdrVar.zzf() : null) == zzfeo.SUCCESS) {
                    return zzdko.zza;
                }
                String strZzb = zzdgx.zzb();
                if (Log.isLoggable(strZzb, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failed to initialize ODSA parameters", 4064 - strZzb.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(strZzb, it.next());
                    }
                }
                return zzdki.zza;
            }
            esimDeviceInfo = (EsimDeviceInfo) this.zza;
            ResultKt.throwOnFailure(obj);
            zzdlt zzdltVar2 = this.zzc;
            zzfee zzfeeVarZzag = zzdltVar2.zzag(esimDeviceInfo, (List) obj);
            String str2 = this.zzd;
            int i2 = this.zze;
            this.zza = null;
            this.zzb = 3;
            obj = zzdltVar2.zzU(str2, zzfeeVarZzag, i2, this);
        }
        esimDeviceInfo = (EsimDeviceInfo) obj;
        if (esimDeviceInfo != null) {
            zzdlt zzdltVar3 = this.zzc;
            if (zzdltVar3.zzaj(esimDeviceInfo)) {
                String str3 = this.zzd;
                this.zza = esimDeviceInfo;
                this.zzb = 2;
                obj = zzdltVar3.zzai(str3, this);
                if (obj != coroutine_suspended) {
                    zzdlt zzdltVar22 = this.zzc;
                    zzfee zzfeeVarZzag2 = zzdltVar22.zzag(esimDeviceInfo, (List) obj);
                    String str22 = this.zzd;
                    int i22 = this.zze;
                    this.zza = null;
                    this.zzb = 3;
                    obj = zzdltVar22.zzU(str22, zzfeeVarZzag2, i22, this);
                }
                return coroutine_suspended;
            }
        }
        String strZzb2 = zzdgx.zzb();
        if (Log.isLoggable(strZzb2, 6)) {
            new StringBuilder(String.valueOf(esimDeviceInfo).length() + 51);
            Objects.toString(esimDeviceInfo);
            Iterator<String> it2 = StringsKt.chunked("Cannot initialize ODSA due to invalid device info: ".concat(String.valueOf(esimDeviceInfo)), 4064 - strZzb2.length()).iterator();
            while (it2.hasNext()) {
                Log.e(strZzb2, it2.next());
            }
        }
        return zzdke.zza;
    }
}
