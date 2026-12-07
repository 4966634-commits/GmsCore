package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

@SuppressLint({"MissingPermission"})
/* loaded from: classes3.dex */
public final class zzfut implements zzfsg {
    public static final zzfuc zza = new zzfuc(null);
    private static final String[] zzn = zzbni.zza(zzfwj.zza(), "[BTConnMgr::Psm]");
    private static final UUID zzo;
    private static final UUID zzp;
    private final CoroutineDispatcher zzb;
    private final WatchApi zzc;
    private final BluetoothAdapter zzd;
    private final zzcpx zze;
    private final Context zzf;
    private final Mutex zzg;
    private final CoroutineScope zzh;
    private final CompletableJob zzi;
    private final Map zzj;
    private int zzk;
    private int zzl;
    private final BluetoothGattCallback zzm;

    static {
        UUID uuidFromString = UUID.fromString("3675c0ff-21a6-4f96-9984-09d4f10c64f9");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        zzo = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("c8625a0b-28c8-4460-874d-0cf9a7538b46");
        Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(...)");
        zzp = uuidFromString2;
    }

    public zzfut(CoroutineDispatcher dispatcher, WatchApi watchApi, BluetoothAdapter bluetoothAdapter, zzcpx connectionManager, Context context) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = dispatcher;
        this.zzc = watchApi;
        this.zzd = bluetoothAdapter;
        this.zze = connectionManager;
        this.zzf = context;
        this.zzg = MutexKt.Mutex$default(false, 1, null);
        this.zzh = CoroutineScopeKt.CoroutineScope(dispatcher);
        this.zzi = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.zzj = new LinkedHashMap();
        this.zzm = new zzfuh(this);
    }

    public static final /* synthetic */ void zzg(zzfut zzfutVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfutVar.zzt((Watch) it.next());
        }
    }

    private final void zzt(Watch watch) {
        String strOrNull = watch.getMacAddress().orNull();
        if (strOrNull != null) {
            BuildersKt__Builders_commonKt.launch$default(this.zzh, this.zzi, null, new zzfuk(watch, this, strOrNull, null), 2, null);
            return;
        }
        String[] strArr = zzn;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("Watch has no mac address", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzu(Iterable iterable, Continuation continuation) {
        zzful zzfulVar;
        Iterable iterable2;
        Mutex mutex;
        if (continuation instanceof zzful) {
            zzfulVar = (zzful) continuation;
            int i = zzfulVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfulVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzfulVar = new zzful(this, continuation);
            }
        }
        Object obj = zzfulVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfulVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.zzg;
            zzfulVar.zza = iterable;
            zzfulVar.zzb = mutex2;
            zzfulVar.zze = 1;
            if (mutex2.lock(null, zzfulVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            iterable2 = iterable;
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) zzfulVar.zzb;
            iterable2 = (Iterable) zzfulVar.zza;
            ResultKt.throwOnFailure(obj);
        }
        try {
            Iterator it = this.zzj.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (CollectionsKt.contains(iterable2, entry.getKey())) {
                    ((BluetoothGatt) entry.getValue()).close();
                    it.remove();
                }
            }
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final boolean zzv(BluetoothGatt bluetoothGatt) {
        char c;
        int i = this.zzk;
        boolean z = false;
        if (i == 0) {
            String[] strArr = zzn;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("Psm is not yet set to a valid value. Stop setting it to device: ".concat(String.valueOf(bluetoothGatt.getDevice().getAddress())), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(zzo);
        if (service == null) {
            String[] strArr2 = zzn;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                for (String str5 : StringsKt.chunked("PSM service not found for device: ".concat(String.valueOf(bluetoothGatt.getDevice().getAddress())), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str6 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb2.append(str6);
                    sb2.append(" ");
                    sb2.append(str5);
                    Log.d(strArr2[0], sb2.toString());
                }
            }
            return true;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(zzp);
        if (characteristic == null) {
            String[] strArr3 = zzn;
            String str7 = strArr3[0];
            if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                for (String str8 : StringsKt.chunked("PSM characteristic not found for device: ".concat(String.valueOf(bluetoothGatt.getDevice().getAddress())), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str9 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb3.append(str9);
                    sb3.append(" ");
                    sb3.append(str8);
                    Log.d(strArr3[0], sb3.toString());
                }
            }
            return true;
        }
        zzb zzbVarZza = zzc.zza();
        zzbVarZza.zza(i);
        zzbVarZza.zzb(this.zzl);
        zzbVarZza.zzc(99999);
        zzjjo zzjjoVarZzR = zzbVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        byte[] bArrZzah = ((zzc) zzjjoVarZzR).zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        boolean value = characteristic.setValue(bArrZzah);
        String[] strArr4 = zzn;
        String str10 = strArr4[0];
        if (zzbne.zza() ? Log.isLoggable(str10, 3) : Log.isLoggable(str10, 4)) {
            int length = (4063 - strArr4[1].length()) - strArr4[0].length();
            String address = bluetoothGatt.getDevice().getAddress();
            c = 1;
            StringBuilder sb4 = new StringBuilder(String.valueOf(i).length() + 24 + String.valueOf(value).length() + 13 + String.valueOf(address).length());
            sb4.append("Setting psm: ");
            sb4.append(i);
            sb4.append(", success: ");
            sb4.append(value);
            sb4.append(" for device: ");
            sb4.append(address);
            for (String str11 : StringsKt.chunked(sb4.toString(), length)) {
                String str12 = strArr4[1];
                boolean z2 = z;
                StringBuilder sb5 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                sb5.append(str12);
                sb5.append(" ");
                sb5.append(str11);
                Log.d(strArr4[z2 ? 1 : 0], sb5.toString());
                z = z2 ? 1 : 0;
            }
        } else {
            c = 1;
        }
        boolean z3 = z;
        if (value) {
            boolean zWriteCharacteristic = bluetoothGatt.writeCharacteristic(characteristic);
            String str13 = strArr4[z3 ? 1 : 0];
            if (zzbne.zza() ? Log.isLoggable(str13, 3) : Log.isLoggable(str13, 4)) {
                int length2 = (4063 - strArr4[c].length()) - strArr4[z3 ? 1 : 0].length();
                String address2 = bluetoothGatt.getDevice().getAddress();
                StringBuilder sb6 = new StringBuilder(String.valueOf(i).length() + 48 + String.valueOf(zWriteCharacteristic).length() + 13 + String.valueOf(address2).length());
                sb6.append("Write characteristic on setting psm: ");
                sb6.append(i);
                sb6.append(", success: ");
                sb6.append(zWriteCharacteristic);
                sb6.append(" for device: ");
                sb6.append(address2);
                for (String str14 : StringsKt.chunked(sb6.toString(), length2)) {
                    String str15 = strArr4[c];
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                    sb7.append(str15);
                    sb7.append(" ");
                    sb7.append(str14);
                    Log.d(strArr4[z3 ? 1 : 0], sb7.toString());
                }
            }
        }
        return z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    @SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzw(String str, Continuation continuation) {
        zzfus zzfusVar;
        Mutex mutex;
        String str2;
        ?? r19;
        BluetoothGatt bluetoothGattConnectGatt;
        if (continuation instanceof zzfus) {
            zzfusVar = (zzfus) continuation;
            int i = zzfusVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfusVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzfusVar = new zzfus(this, continuation);
            }
        }
        Object obj = zzfusVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfusVar.zzd;
        boolean z = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!BluetoothAdapter.checkBluetoothAddress(str)) {
                String[] strArr = zzn;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str3 : StringsKt.chunked("Invalid address: ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str4 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb.append(str4);
                        sb.append(" ");
                        sb.append(str3);
                        Log.w(strArr[0], sb.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            Mutex mutex2 = this.zzg;
            zzfusVar.zze = str;
            zzfusVar.zza = mutex2;
            zzfusVar.zzd = 1;
            if (mutex2.lock(null, zzfusVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) zzfusVar.zza;
            str2 = zzfusVar.zze;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (this.zzj.containsKey(str2)) {
                String[] strArr2 = zzn;
                String str5 = strArr2[0];
                if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                    int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 40);
                    sb2.append("Psm gatt server has already started for ");
                    sb2.append(str2);
                    for (String str6 : StringsKt.chunked(sb2.toString(), length)) {
                        String str7 = strArr2[1];
                        Log.d(strArr2[0], zzfsh.zzc(String.valueOf(str7).length(), true, str6, " ", str7));
                    }
                }
            } else {
                try {
                    bluetoothGattConnectGatt = this.zzd.getRemoteDevice(str2).connectGatt(this.zzf, true, this.zzm, 2);
                    r19 = 0;
                } catch (SecurityException e) {
                    String[] strArr3 = zzn;
                    if (Log.isLoggable(strArr3[0], 5)) {
                        for (String str8 : StringsKt.chunked("connectGatt failed", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                            String str9 = strArr3[1];
                            boolean z2 = z;
                            Log.w(strArr3[z2 ? 1 : 0], zzfsh.zzc(String.valueOf(str9).length(), true, str8, " ", str9), e);
                            z = z2 ? 1 : 0;
                        }
                    }
                    r19 = z;
                    bluetoothGattConnectGatt = null;
                }
                if (bluetoothGattConnectGatt == null) {
                    String[] strArr4 = zzn;
                    if (Log.isLoggable(strArr4[r19], 5)) {
                        for (String str10 : StringsKt.chunked("gatt is null.", (4063 - strArr4[1].length()) - strArr4[r19].length())) {
                            String str11 = strArr4[1];
                            Log.w(strArr4[r19], zzfsh.zzc(String.valueOf(str11).length(), true, str10, " ", str11));
                        }
                    }
                } else {
                    this.zzj.put(str2, bluetoothGattConnectGatt);
                    String[] strArr5 = zzn;
                    String str12 = strArr5[r19];
                    if (zzbne.zza() ? Log.isLoggable(str12, 3) : Log.isLoggable(str12, 4)) {
                        int length2 = (4063 - strArr5[1].length()) - strArr5[r19].length();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 48);
                        sb3.append("start - Requested GATT connection with address: ");
                        sb3.append(str2);
                        for (String str13 : StringsKt.chunked(sb3.toString(), length2)) {
                            String str14 = strArr5[1];
                            Log.d(strArr5[r19], zzfsh.zzc(String.valueOf(str14).length(), true, str13, " ", str14));
                        }
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzx(Watch watch, Continuation continuation) {
        zzfud zzfudVar;
        String str;
        Mutex mutex;
        if (continuation instanceof zzfud) {
            zzfudVar = (zzfud) continuation;
            int i = zzfudVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfudVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzfudVar = new zzfud(this, continuation);
            }
        }
        Object obj = zzfudVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfudVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String strOrNull = watch.getMacAddress().orNull();
            if (strOrNull == null) {
                return Unit.INSTANCE;
            }
            Mutex mutex2 = this.zzg;
            zzfudVar.zze = strOrNull;
            zzfudVar.zza = mutex2;
            zzfudVar.zzd = 1;
            if (mutex2.lock(null, zzfudVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strOrNull;
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) zzfudVar.zza;
            str = zzfudVar.zze;
            ResultKt.throwOnFailure(obj);
        }
        try {
            BluetoothGatt bluetoothGatt = (BluetoothGatt) this.zzj.remove(str);
            if (bluetoothGatt != null) {
                bluetoothGatt.close();
                Unit unit = Unit.INSTANCE;
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzy(Watch watch, Continuation continuation) {
        zzfum zzfumVar;
        Object objZza;
        ConnectionConfiguration connectionConfiguration;
        if (continuation instanceof zzfum) {
            zzfumVar = (zzfum) continuation;
            int i = zzfumVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfumVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzfumVar = new zzfum(this, continuation);
            }
        }
        Object obj = zzfumVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfumVar.zzd;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzcpx zzcpxVar = this.zze;
            zzfumVar.zza = watch;
            zzfumVar.zzd = 1;
            objZza = zzcpxVar.zza(zzfumVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            watch = (Watch) zzfumVar.zza;
            ResultKt.throwOnFailure(obj);
            objZza = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr = zzn;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Failed to fetch configs", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString(), exc);
                }
            }
            return Boxing.boxBoolean(false);
        }
        ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZza;
        int length = connectionConfigurationArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                connectionConfiguration = null;
                break;
            }
            connectionConfiguration = connectionConfigurationArr[i3];
            if (Intrinsics.areEqual(connectionConfiguration.getNodeId(), watch.getPeerId())) {
                break;
            }
            i3++;
        }
        if (connectionConfiguration != null) {
            String[] strArr2 = zzn;
            String str3 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                int runtimeType = connectionConfiguration.getRuntimeType();
                StringBuilder sb2 = new StringBuilder(String.valueOf(runtimeType).length() + 13);
                sb2.append("runtimeType: ");
                sb2.append(runtimeType);
                for (String str4 : StringsKt.chunked(sb2.toString(), length2)) {
                    String str5 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb3.append(str5);
                    sb3.append(" ");
                    sb3.append(str4);
                    Log.d(strArr2[0], sb3.toString());
                }
            }
            if (connectionConfiguration.getRuntimeType() != 3) {
            }
            return Boxing.boxBoolean(z);
        }
        String[] strArr3 = zzn;
        if (Log.isLoggable(strArr3[0], 5)) {
            for (String str6 : StringsKt.chunked("No connection config found for watch: ".concat(String.valueOf(watch.getPeerId())), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                String str7 = strArr3[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb4.append(str7);
                sb4.append(" ");
                sb4.append(str6);
                Log.w(strArr3[0], sb4.toString());
            }
        }
        z = false;
        return Boxing.boxBoolean(z);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfsg
    @SuppressLint({"MissingPermission"})
    public final void zza() {
        String[] strArr = zzn;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked(TtmlNode.START, (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzh, this.zzi, null, new zzfuq(this, null), 2, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfsg
    @SuppressLint({"MissingPermission"})
    public final void zzb() {
        String[] strArr = zzn;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("stop", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzh, null, null, new zzfur(this, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfsg
    public final void zzc(int i) {
        BuildersKt__Builders_commonKt.launch$default(this.zzh, null, null, new zzfun(this, i, null), 3, null);
    }

    public final Map zzd() {
        return this.zzj;
    }
}
