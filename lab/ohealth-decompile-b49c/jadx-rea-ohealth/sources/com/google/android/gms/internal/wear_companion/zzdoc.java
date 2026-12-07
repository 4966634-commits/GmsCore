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
final class zzdoc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzdog zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdoc(String str, zzdog zzdogVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = str;
        this.zzc = zzdogVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdoc(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdoc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r1, r2, r9) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a2, code lost:
    
        if (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzj.zza(r10, r1, r9) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a4, code lost:
    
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
                String[] strArr = zzdog.zzf;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str2 : StringsKt.chunked("Activation code not provided", (4063 - strArr[1].length()) - strArr[0].length())) {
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
                SendChannel sendChannel2 = this.zzc.zzb;
                com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzq zzqVar = new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzq(str);
                this.zza = 2;
            }
        }
        return Unit.INSTANCE;
    }
}
