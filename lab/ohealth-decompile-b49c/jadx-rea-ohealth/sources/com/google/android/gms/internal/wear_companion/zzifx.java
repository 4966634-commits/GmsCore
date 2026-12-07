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

/* loaded from: classes3.dex */
final class zzifx extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzifx(zziic zziicVar, String str, int i, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziicVar;
        this.zzc = str;
        this.zzd = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzifx(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzifx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00c4, code lost:
    
        if (r12.zzg(r3, r11) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zziic zziicVar = this.zzb;
        String str = this.zzc;
        com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar = zziicVar.zzo;
        this.zza = 1;
        obj = zzaVar.zzd(str, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        if (((Boolean) obj).booleanValue()) {
            zziic zziicVar2 = this.zzb;
            int i2 = this.zzd;
            String str2 = this.zzc;
            String[] strArr = zziicVar2.zzs;
            if (Log.isLoggable(strArr[0], 3)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 34 + String.valueOf(str2).length());
                sb.append("f:");
                sb.append(i2);
                sb.append(" cleanupCachedStyleForFavorite: ");
                sb.append(str2);
                for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.d(strArr[0], sb2.toString());
                }
            }
            com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar2 = zziicVar2.zzo;
            this.zza = 2;
        }
        return Unit.INSTANCE;
    }
}
