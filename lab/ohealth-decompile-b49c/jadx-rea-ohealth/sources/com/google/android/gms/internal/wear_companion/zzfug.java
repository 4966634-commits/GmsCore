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
final class zzfug extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    int zze;
    final /* synthetic */ zzfut zzf;
    final /* synthetic */ BluetoothGatt zzg;
    final /* synthetic */ int zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfug(zzfut zzfutVar, BluetoothGatt bluetoothGatt, int i, Continuation continuation) {
        super(2, continuation);
        this.zzf = zzfutVar;
        this.zzg = bluetoothGatt;
        this.zzh = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfug(this.zzf, this.zzg, this.zzh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfug) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzfut zzfutVar;
        BluetoothGatt bluetoothGatt;
        int i;
        Mutex mutex;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zze != 0) {
            i = this.zzd;
            bluetoothGatt = (BluetoothGatt) this.zzc;
            zzfutVar = (zzfut) this.zzb;
            mutex = (Mutex) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzfutVar = this.zzf;
            bluetoothGatt = this.zzg;
            int i2 = this.zzh;
            Mutex mutex2 = zzfutVar.zzg;
            this.zza = mutex2;
            this.zzb = zzfutVar;
            this.zzc = bluetoothGatt;
            this.zzd = i2;
            this.zze = 1;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = i2;
            mutex = mutex2;
        }
        try {
            String[] strArr = zzfut.zzn;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                String address = bluetoothGatt.getDevice().getAddress();
                StringBuilder sb = new StringBuilder(String.valueOf(address).length() + 43 + String.valueOf(i).length());
                sb.append("onServicesDiscovered for device: ");
                sb.append(address);
                sb.append(", status: ");
                sb.append(i);
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    Log.d(strArr[0], zzfsh.zzc(String.valueOf(str3).length(), true, str2, " ", str3));
                }
            }
            zzfutVar.zzv(bluetoothGatt);
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
