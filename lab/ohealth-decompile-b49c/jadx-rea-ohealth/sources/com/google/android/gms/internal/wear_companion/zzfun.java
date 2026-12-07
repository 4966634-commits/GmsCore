package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothGatt;
import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes3.dex */
final class zzfun extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    int zzd;
    final /* synthetic */ zzfut zze;
    final /* synthetic */ int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfun(zzfut zzfutVar, int i, Continuation continuation) {
        super(2, continuation);
        this.zze = zzfutVar;
        this.zzf = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfun(this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfun) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzfut zzfutVar;
        int i;
        Mutex mutex;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzd != 0) {
            i = this.zzc;
            zzfutVar = (zzfut) this.zzb;
            mutex = (Mutex) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzfutVar = this.zze;
            int i2 = this.zzf;
            Mutex mutex2 = zzfutVar.zzg;
            this.zza = mutex2;
            this.zzb = zzfutVar;
            this.zzc = i2;
            this.zzd = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = i2;
            mutex = mutex2;
        }
        try {
            if (i == zzfutVar.zzk) {
                return Unit.INSTANCE;
            }
            String[] strArr = zzfut.zzn;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 11);
                sb.append("set PSM to ");
                sb.append(i);
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    Log.d(strArr[0], zzfsh.zzc(String.valueOf(str3).length(), true, str2, " ", str3));
                }
            }
            zzfutVar.zzk = i;
            zzfutVar.zzl++;
            Iterator it = zzfutVar.zzd().values().iterator();
            while (it.hasNext()) {
                zzfutVar.zzv((BluetoothGatt) it.next());
            }
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }
}
