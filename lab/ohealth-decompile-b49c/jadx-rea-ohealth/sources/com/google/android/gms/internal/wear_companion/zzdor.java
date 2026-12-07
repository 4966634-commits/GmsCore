package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzdor extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzdot zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdor(String str, zzdot zzdotVar, String str2, Continuation continuation) {
        super(2, continuation);
        this.zzb = str;
        this.zzc = zzdotVar;
        this.zzd = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdor(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdor) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r2, r3, r10) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a8, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r11, r3, r10) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00aa, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String str = this.zzb;
            if (str == null || str.length() == 0) {
                String[] strArr = zzdot.zzf;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str2 : StringsKt.chunked("SM-DP address not provided", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(str2);
                        Log.w(strArr[0], sb.toString());
                    }
                }
                SendChannel sendChannel = this.zzc.zzb;
                com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzn zznVar = new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzn("");
                this.zza = 1;
            } else {
                zzdot zzdotVar = this.zzc;
                String str4 = this.zzd;
                String str5 = str4 != null ? str4 : "";
                SendChannel sendChannel2 = zzdotVar.zzb;
                com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzr zzrVar = new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzr(str, str5);
                this.zza = 2;
            }
        }
        return Unit.INSTANCE;
    }
}
