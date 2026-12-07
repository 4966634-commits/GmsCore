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
final class zzfue extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    int zzd;
    int zze;
    final /* synthetic */ zzfut zzf;
    final /* synthetic */ int zzg;
    final /* synthetic */ BluetoothGatt zzh;
    final /* synthetic */ int zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfue(zzfut zzfutVar, int i, BluetoothGatt bluetoothGatt, int i2, Continuation continuation) {
        super(2, continuation);
        this.zzf = zzfutVar;
        this.zzg = i;
        this.zzh = bluetoothGatt;
        this.zzi = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfue(this.zzf, this.zzg, this.zzh, this.zzi, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfue) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        BluetoothGatt bluetoothGatt;
        Mutex mutex;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zze != 0) {
            i2 = this.zzd;
            i = this.zzc;
            bluetoothGatt = (BluetoothGatt) this.zzb;
            mutex = (Mutex) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzfut zzfutVar = this.zzf;
            i = this.zzg;
            bluetoothGatt = this.zzh;
            int i3 = this.zzi;
            Mutex mutex2 = zzfutVar.zzg;
            this.zza = mutex2;
            this.zzb = bluetoothGatt;
            this.zzc = i;
            this.zzd = i3;
            this.zze = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            i2 = i3;
        }
        try {
            String[] strArr = zzfut.zzn;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 52 + String.valueOf(i).length());
                sb.append("onConnectionStateChange from status: ");
                sb.append(i2);
                sb.append(", to newState: ");
                sb.append(i);
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    Log.d(strArr[0], zzfsh.zzc(String.valueOf(str3).length(), true, str2, " ", str3));
                }
            }
            if (i == 2) {
                bluetoothGatt.discoverServices();
            }
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
