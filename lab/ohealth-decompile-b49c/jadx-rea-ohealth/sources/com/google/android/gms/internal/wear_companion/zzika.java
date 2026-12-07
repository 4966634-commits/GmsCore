package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzika extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzikf zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzika(zzikf zzikfVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzikfVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzika(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzika) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bd, code lost:
    
        if (r12.zzi(r11, r8) == r0) goto L45;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzika zzikaVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzbib zzbibVar = this.zzb.zzg;
            String strZza = zzavg.zzc.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            this.zza = 1;
            zzikaVar = this;
            obj = zzbibVar.zzc(strZza, false, zzikaVar);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        zzikaVar = this;
        if (i == 1) {
        }
        String str = zzikaVar.zzc;
        String str2 = zzikf.zzj;
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            Iterator<String> it = StringsKt.chunked(zzijf.zza((byte) 54, str, "Photo sync ended for watch ", ", ending in progress state."), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.d(str2, it.next());
            }
        }
        zzikf.zzf(zzikaVar.zzb, str, zzijv.zzc);
        return Unit.INSTANCE;
        String str3 = zzikaVar.zzc;
        if (!((Set) obj).contains(str3)) {
            String str4 = zzikf.zzj;
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Watch does not support photo sync.", 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str4, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        String str5 = zzikf.zzj;
        if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
            Iterator<String> it3 = StringsKt.chunked(zzijf.zza(Base64.padSymbol, str3, "Photo sync starting, setting state to in progress for watch ", "."), 4064 - str5.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str5, it3.next());
            }
        }
        zzikf zzikfVar = zzikaVar.zzb;
        zzikf.zzf(zzikfVar, str3, zzijv.zzb);
        zzikaVar.zza = 2;
    }
}
