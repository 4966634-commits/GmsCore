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
final class zzdlp extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzdlt zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdlp(zzdlt zzdltVar, String str, zzdly zzdlyVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzdltVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdlp(this.zzc, this.zzd, null, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdlp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b2, code lost:
    
        if (r8 == r0) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076 A[PHI: r1 r8
  0x0076: PHI (r1v6 com.google.android.gms.internal.wear_companion.zzfee) = 
  (r1v5 com.google.android.gms.internal.wear_companion.zzfee)
  (r1v10 com.google.android.gms.internal.wear_companion.zzfee)
 binds: [B:21:0x0074, B:8:0x0018] A[DONT_GENERATE, DONT_INLINE]
  0x0076: PHI (r8v20 java.lang.Object) = (r8v19 java.lang.Object), (r8v0 java.lang.Object) binds: [B:21:0x0074, B:8:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EsimDeviceInfo esimDeviceInfo;
        zzfee zzfeeVarZzag;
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
            if (i == 2) {
                esimDeviceInfo = (EsimDeviceInfo) this.zza;
                ResultKt.throwOnFailure(obj);
                zzdlt zzdltVar2 = this.zzc;
                zzfeeVarZzag = zzdltVar2.zzag(esimDeviceInfo, (List) obj);
                zzdlx zzdlxVarZzV = zzdltVar2.zzV(this.zzd, zzfeeVarZzag);
                zzdme zzdmeVar = zzdltVar2.zzr;
                this.zza = zzfeeVarZzag;
                this.zzb = 3;
                obj = zzdmeVar.zzh(zzdlxVarZzV, null, this);
                if (obj != coroutine_suspended) {
                    if (!(obj instanceof zzdki)) {
                    }
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                ResultKt.throwOnFailure(obj);
                zzfdu zzfduVar = (zzfdu) obj;
                if (zzfduVar == null || zzfduVar.zzg() != 1000) {
                    String str2 = this.zzd;
                    String strZzb = zzdgx.zzb();
                    if (Log.isLoggable(strZzb, 6)) {
                        Iterator<String> it = StringsKt.chunked("Failed to refresh push token: ".concat(String.valueOf(str2)), 4064 - strZzb.length()).iterator();
                        while (it.hasNext()) {
                            Log.e(strZzb, it.next());
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            zzfeeVarZzag = (zzfee) this.zza;
            ResultKt.throwOnFailure(obj);
            if (!(obj instanceof zzdki)) {
                String strZzb2 = zzdgx.zzb();
                if (Log.isLoggable(strZzb2, 6)) {
                    Iterator<String> it2 = StringsKt.chunked("refreshPushTokens aborted due to ODSA failure.", 4064 - strZzb2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(strZzb2, it2.next());
                    }
                }
                return Unit.INSTANCE;
            }
            zzdlt zzdltVar3 = this.zzc;
            this.zza = null;
            this.zzb = 4;
            obj = zzdltVar3.zzae(zzfeeVarZzag, this);
        }
        esimDeviceInfo = (EsimDeviceInfo) obj;
        if (esimDeviceInfo != null) {
            zzdlt zzdltVar4 = this.zzc;
            if (zzdltVar4.zzaj(esimDeviceInfo)) {
                String str3 = this.zzd;
                this.zza = esimDeviceInfo;
                this.zzb = 2;
                obj = zzdltVar4.zzai(str3, this);
                if (obj != coroutine_suspended) {
                    zzdlt zzdltVar22 = this.zzc;
                    zzfeeVarZzag = zzdltVar22.zzag(esimDeviceInfo, (List) obj);
                    zzdlx zzdlxVarZzV2 = zzdltVar22.zzV(this.zzd, zzfeeVarZzag);
                    zzdme zzdmeVar2 = zzdltVar22.zzr;
                    this.zza = zzfeeVarZzag;
                    this.zzb = 3;
                    obj = zzdmeVar2.zzh(zzdlxVarZzV2, null, this);
                    if (obj != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
        }
        String strZzb3 = zzdgx.zzb();
        if (Log.isLoggable(strZzb3, 6)) {
            new StringBuilder(String.valueOf(esimDeviceInfo).length() + 55);
            Objects.toString(esimDeviceInfo);
            Iterator<String> it3 = StringsKt.chunked("Cannot refresh push tokens due to missing device info: ".concat(String.valueOf(esimDeviceInfo)), 4064 - strZzb3.length()).iterator();
            while (it3.hasNext()) {
                Log.e(strZzb3, it3.next());
            }
        }
        return Unit.INSTANCE;
    }
}
