package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzbyw {
    public static final zzbyd zza = new zzbyd(null);
    private static final String zzh;
    private static final long zzi;
    private static final long zzj;
    private static final long zzk;
    private final zzbyy zzb;
    private final BluetoothAdapter zzc;
    private final Context zzd;
    private final CoroutineDispatcher zze;
    private Job zzf;
    private final CoroutineScope zzg;

    static {
        String strZzb = zzbne.zzb("BtBondCreator");
        zzbni.zzb(strZzb);
        zzh = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        zzi = DurationKt.toDuration(500, durationUnit);
        zzj = DurationKt.toDuration(100, durationUnit);
        zzk = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    public zzbyw(zzbyy bluetoothBondHelper, BluetoothAdapter bluetoothAdapter, Context context, CoroutineDispatcher backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(bluetoothBondHelper, "bluetoothBondHelper");
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.zzb = bluetoothBondHelper;
        this.zzc = bluetoothAdapter;
        this.zzd = context;
        this.zze = backgroundDispatcher;
        this.zzg = CoroutineScopeKt.CoroutineScope(backgroundDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzk(int i, Continuation continuation) {
        if (i <= 0) {
            return Unit.INSTANCE;
        }
        Random.Companion companion = Random.INSTANCE;
        long j = zzj;
        int iNextInt = companion.nextInt(-((int) Duration.m6224getInWholeMillisecondsimpl(j)), (int) Duration.m6224getInWholeMillisecondsimpl(j));
        long jM6224getInWholeMillisecondsimpl = i * Duration.m6224getInWholeMillisecondsimpl(zzi);
        long j2 = iNextInt;
        String str = zzh;
        long j3 = jM6224getInWholeMillisecondsimpl + j2;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(j3).length() + 60 + String.valueOf(i).length());
            sb.append("Waiting ");
            sb.append(j3);
            sb.append(" before re-attempting bond, previous bond attempts: ");
            sb.append(i);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        Object objDelay = DelayKt.delay(j3, continuation);
        return objDelay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelay : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"UnprotectedReceiver"})
    public final Object zzl(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        zzbyh zzbyhVar = new zzbyh(cancellableContinuationImpl);
        this.zzd.registerReceiver(zzbyhVar, new IntentFilter("android.bluetooth.device.action.PAIRING_REQUEST"));
        String str = zzh;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("ACTION_PAIRING_REQUEST receiver was registered. ", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        cancellableContinuationImpl.invokeOnCancellation(new zzbyg(this, zzbyhVar));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"UnprotectedReceiver"})
    public final Object zzm(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        zzbyf zzbyfVar = new zzbyf(cancellableContinuationImpl);
        this.zzd.registerReceiver(zzbyfVar, new IntentFilter("android.bluetooth.adapter.action.DISCOVERY_FINISHED"));
        String str = zzh;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("ACTION_DISCOVERY_FINISHED receiver was registered. ", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        cancellableContinuationImpl.invokeOnCancellation(new zzbye(this, zzbyfVar));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final ValueStream zza(zzbgz device, long j) {
        Intrinsics.checkNotNullParameter(device, "device");
        Job job = this.zzf;
        if (job != null && job.isActive()) {
            throw new IllegalStateException("already bonding");
        }
        String str = zzh;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(device).length() + 13 + String.valueOf(j).length() + 1);
            sb.append("createBond(");
            sb.append(device);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(j);
            sb.append(")");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(this.zzg, null, null, new zzbys(this, device, j, null), 3, null);
        this.zzf = deferredAsync$default;
        return zzcjo.zza(deferredAsync$default, this.zze);
    }

    public final boolean zzb() {
        String str = zzh;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Job job = this.zzf;
            boolean zIsActive = job != null ? job.isActive() : false;
            StringBuilder sb = new StringBuilder(String.valueOf(zIsActive).length() + 40);
            sb.append("Attempting to cancel bond, isBonding = ");
            sb.append(zIsActive);
            sb.append(".");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Job job2 = this.zzf;
        if (job2 == null || !job2.isActive()) {
            return false;
        }
        Job job3 = this.zzf;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        return true;
    }
}
