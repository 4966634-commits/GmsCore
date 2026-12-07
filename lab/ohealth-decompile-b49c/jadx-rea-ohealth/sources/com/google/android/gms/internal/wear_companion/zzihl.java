package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.util.Log;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzihl extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ zzhys zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzihl(zziic zziicVar, zzhys zzhysVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziicVar;
        this.zzc = zzhysVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzihl(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzihl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00fb, code lost:
    
        if (r12.zzat(r1, r11) == r0) goto L29;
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
            this.zzb.zzaq();
            return Unit.INSTANCE;
        }
        zziic zziicVar = this.zzb;
        String[] strArr = zziicVar.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Flavor added", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        Map map = zziicVar.zzB;
        zzhys zzhysVar = this.zzc;
        if (map.get(zzhysVar.zzb()) != null) {
            this.zza = 1;
            if (zziicVar.zzay(zzhysVar, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        String[] strArr2 = zziicVar.zzs;
        if (Log.isLoggable(strArr2[0], 5)) {
            for (String str3 : StringsKt.chunked("Ignoring added flavor", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr2[0], sb2.toString());
            }
        }
        return Unit.INSTANCE;
        zziic zziicVar2 = this.zzb;
        ComponentName componentNameZzb = this.zzc.zzb();
        this.zza = 2;
    }
}
