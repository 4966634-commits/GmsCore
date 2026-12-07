package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
final class zzftk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzftm zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzftk(zzftm zzftmVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzftmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzftk zzftkVar = new zzftk(this.zzb, continuation);
        zzftkVar.zzc = obj;
        return zzftkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzftk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b A[Catch: IOException -> 0x0013, TRY_ENTER, TryCatch #0 {IOException -> 0x0013, blocks: (B:6:0x000f, B:21:0x0049, B:16:0x002b, B:18:0x003b, B:11:0x0019), top: B:41:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011a  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0046 -> B:21:0x0049). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        zzftm zzftmVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.zza;
        try {
        } catch (IOException e) {
            String[] strArr = zzftm.zzl;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("IOException in select loop; cleaning up channels and restarting.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString(), e);
                }
            }
            try {
                this.zzb.zze.zzc();
            } catch (IOException e2) {
                String[] strArr2 = zzftm.zzl;
                if (Log.isLoggable(strArr2[0], 6)) {
                    for (String str3 : StringsKt.chunked("Error while closing selector channels.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str4 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.e(strArr2[0], sb2.toString(), e2);
                    }
                }
            }
        }
        if (r1 == 0) {
            ResultKt.throwOnFailure(obj);
            r1 = (CoroutineScope) this.zzc;
            if (!CoroutineScopeKt.isActive(r1)) {
            }
        } else if (r1 != 1) {
            CoroutineScope coroutineScope2 = (CoroutineScope) this.zzc;
            ResultKt.throwOnFailure(obj);
            r1 = coroutineScope2;
            this.zzb.zzl();
            if (!CoroutineScopeKt.isActive(r1)) {
                zzfwd zzfwdVar = this.zzb.zze;
                this.zzc = r1;
                this.zza = 1;
                coroutineScope = r1;
                if (zzfwdVar.zza(this) != coroutine_suspended) {
                    zzftmVar = this.zzb;
                    this.zzc = coroutineScope;
                    this.zza = 2;
                    r1 = coroutineScope;
                    if (zzftmVar.zzd(this) == coroutine_suspended) {
                    }
                    this.zzb.zzl();
                    if (!CoroutineScopeKt.isActive(r1)) {
                        this.zzb.zzb(zzent.zza);
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
        } else {
            CoroutineScope coroutineScope3 = (CoroutineScope) this.zzc;
            ResultKt.throwOnFailure(obj);
            coroutineScope = coroutineScope3;
            zzftmVar = this.zzb;
            this.zzc = coroutineScope;
            this.zza = 2;
            r1 = coroutineScope;
            if (zzftmVar.zzd(this) == coroutine_suspended) {
            }
            this.zzb.zzl();
            if (!CoroutineScopeKt.isActive(r1)) {
            }
        }
    }
}
