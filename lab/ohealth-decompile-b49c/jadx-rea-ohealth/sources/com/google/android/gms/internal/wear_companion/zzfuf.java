package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothGatt;
import android.util.Log;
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
final class zzfuf extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzfut zzd;
    final /* synthetic */ BluetoothGatt zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfuf(zzfut zzfutVar, BluetoothGatt bluetoothGatt, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzfutVar;
        this.zze = bluetoothGatt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfuf(this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfuf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        BluetoothGatt bluetoothGatt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzc != 0) {
            bluetoothGatt = (BluetoothGatt) this.zzb;
            mutex = (Mutex) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzfut zzfutVar = this.zzd;
            BluetoothGatt bluetoothGatt2 = this.zze;
            Mutex mutex2 = zzfutVar.zzg;
            this.zza = mutex2;
            this.zzb = bluetoothGatt2;
            this.zzc = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            bluetoothGatt = bluetoothGatt2;
        }
        try {
            String[] strArr = zzfut.zzn;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("onServiceChanged", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    Log.d(strArr[0], zzfsh.zzc(String.valueOf(str3).length(), true, str2, " ", str3));
                }
            }
            bluetoothGatt.discoverServices();
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
