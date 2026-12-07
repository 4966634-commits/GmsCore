package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WaitProfileDownloadSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdmw extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdmx zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdmw(zzdmx zzdmxVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdmxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdmw(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdmw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b5, code lost:
    
        if (r13.zzc(r12) == r0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            this.zzb.zzl.zzb(WaitProfileDownloadSetupStep.Status.FINISHED);
            String[] strArr = zzdmx.zzp;
            str = strArr[0];
            if (!zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("Exit blocking coroutine", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            return Unit.INSTANCE;
        }
        String[] strArr2 = zzdmx.zzp;
        String str4 = strArr2[0];
        if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
            for (String str5 : StringsKt.chunked("Enter blocking coroutine", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str6 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb2.append(str6);
                sb2.append(" ");
                sb2.append(str5);
                Log.d(strArr2[0], sb2.toString());
            }
        }
        zzdmx zzdmxVar = this.zzb;
        zzdmxVar.zzl.zzb(WaitProfileDownloadSetupStep.Status.NOT_STARTED);
        zzdnn zzdnnVar = zzdmxVar.zzf;
        this.zza = 1;
        if (zzdnnVar.zza(this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzdmx zzdmxVar2 = this.zzb;
        if (zzdmxVar2.zzf.zzc()) {
            zzdks zzdksVar = zzdmxVar2.zzc;
            this.zza = 2;
        } else {
            zzdmxVar2.zzd.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzl.zza);
        }
        this.zzb.zzl.zzb(WaitProfileDownloadSetupStep.Status.FINISHED);
        String[] strArr3 = zzdmx.zzp;
        str = strArr3[0];
        if (!zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
        }
        return Unit.INSTANCE;
    }
}
