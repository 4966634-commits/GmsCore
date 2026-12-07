package com.google.android.libraries.wear.companion.watch.impl;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.companion.DeviceNotAssociatedException;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbgz;
import com.google.android.gms.internal.wear_companion.zzbiy;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzbyy;
import com.google.android.gms.internal.wear_companion.zzcta;
import com.google.android.gms.internal.wear_companion.zzhxg;
import com.google.android.gms.internal.wear_companion.zzhxh;
import com.google.android.gms.internal.wear_companion.zzhxj;
import com.google.android.gms.internal.wear_companion.zzhxk;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.watch.UnpairError;
import com.google.android.libraries.wear.companion.watch.UnpairResult;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes4.dex */
public final class zzw implements zzhxh {
    public static final zzr zza = new zzr(null);
    private static final String zzg;
    private static final long zzh;
    private final ConnectionClient zzb;
    private final BluetoothAdapter zzc;
    private final zzbyy zzd;
    private final zzcta zze;
    private final zzhxg zzf;

    static {
        String strZzb = zzbne.zzb("UnpairWatchController");
        zzbni.zzb(strZzb);
        zzg = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzh = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    public zzw(ConnectionClient connectionClient, BluetoothAdapter bluetoothAdapter, zzbyy btBondHelper, zzcta companionDeviceManagerWrapper, zzhxg unpairRpcController) {
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(btBondHelper, "btBondHelper");
        Intrinsics.checkNotNullParameter(companionDeviceManagerWrapper, "companionDeviceManagerWrapper");
        Intrinsics.checkNotNullParameter(unpairRpcController, "unpairRpcController");
        this.zzb = connectionClient;
        this.zzc = bluetoothAdapter;
        this.zzd = btBondHelper;
        this.zze = companionDeviceManagerWrapper;
        this.zzf = unpairRpcController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, Continuation continuation) {
        zzs zzsVar;
        Object objZzb;
        if (continuation instanceof zzs) {
            zzsVar = (zzs) continuation;
            int i = zzsVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzsVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzsVar = new zzs(this, continuation);
            }
        }
        Object obj = zzsVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzsVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<Void> nkmVarRemoveConfig = this.zzb.removeConfig(str);
            Intrinsics.checkNotNullExpressionValue(nkmVarRemoveConfig, "removeConfig(...)");
            zzsVar.zzd = str;
            zzsVar.zzc = 1;
            objZzb = zzbiy.zzb(nkmVarRemoveConfig, zzsVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzsVar.zzd;
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
        }
        SuccessOrFailure successOrFailure = Result.m4803isSuccessimpl(objZzb) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
        String str2 = zzg;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(successOrFailure).length());
            sb.append("ConnectionConfiguration removed for ");
            sb.append(str);
            sb.append(": ");
            sb.append(successOrFailure);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        return Unit.INSTANCE;
    }

    private final void zzf(String str) throws DeviceNotAssociatedException {
        zzcta zzctaVar = this.zze;
        if (zzctaVar.zzf().contains(str)) {
            zzctaVar.zzi(str);
            return;
        }
        String str2 = zzg;
        if (Log.isLoggable(str2, 5)) {
            Iterator<String> it = StringsKt.chunked(String.valueOf(str).concat(" not associated"), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.w(str2, it.next());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final SuccessOrFailure zzg(String str) {
        BluetoothDevice remoteDevice = this.zzc.getRemoteDevice(str);
        if (remoteDevice == null) {
            String str2 = zzg;
            if (Log.isLoggable(str2, 5)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
                sb.append("Unable to find corresponding Bluetooth device for ");
                sb.append(str);
                sb.append(".");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str2, it.next());
                }
            }
            return SuccessOrFailure.FAILURE;
        }
        boolean z = false;
        try {
            String str3 = zzg;
            if (Log.isLoggable(str3, 3)) {
                int bondState = remoteDevice.getBondState();
                StringBuilder sb2 = new StringBuilder(remoteDevice.toString().length() + 22 + String.valueOf(bondState).length());
                sb2.append("device ");
                sb2.append(remoteDevice);
                sb2.append(", bondState is ");
                sb2.append(bondState);
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str3, it2.next());
                }
            }
            if (remoteDevice.getBondState() == 11) {
                if (Log.isLoggable(str3, 3)) {
                    StringBuilder sb3 = new StringBuilder(remoteDevice.toString().length() + 51);
                    sb3.append("Attempting to cancel bluetooth bonding process for ");
                    sb3.append(remoteDevice);
                    Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str3.length()).iterator();
                    while (it3.hasNext()) {
                        Log.d(str3, it3.next());
                    }
                }
                zzbyy zzbyyVar = this.zzd;
                zzbgz zzbgzVarZze = zzbgz.zze(remoteDevice);
                Intrinsics.checkNotNullExpressionValue(zzbgzVarZze, "wrap(...)");
                zzbyyVar.zzb(zzbgzVarZze);
            }
            if (Log.isLoggable(str3, 3)) {
                StringBuilder sb4 = new StringBuilder(remoteDevice.toString().length() + 40);
                sb4.append("Attempting to remove bluetooth bond for ");
                sb4.append(remoteDevice);
                Iterator<String> it4 = StringsKt.chunked(sb4.toString(), 4064 - str3.length()).iterator();
                while (it4.hasNext()) {
                    Log.d(str3, it4.next());
                }
            }
            if (remoteDevice.getBondState() != 10) {
                zzbyy zzbyyVar2 = this.zzd;
                zzbgz zzbgzVarZze2 = zzbgz.zze(remoteDevice);
                Intrinsics.checkNotNullExpressionValue(zzbgzVarZze2, "wrap(...)");
                if (zzbyyVar2.zze(zzbgzVarZze2)) {
                    z = true;
                }
            }
        } catch (SecurityException e) {
            String str4 = zzg;
            if (Log.isLoggable(str4, 5)) {
                StringBuilder sb5 = new StringBuilder(remoteDevice.toString().length() + 58);
                sb5.append("Could not remove bond for device ");
                sb5.append(remoteDevice);
                sb5.append(" due to SecurityException");
                Iterator<String> it5 = StringsKt.chunked(sb5.toString(), 4064 - str4.length()).iterator();
                while (it5.hasNext()) {
                    Log.w(str4, it5.next(), e);
                }
            }
        }
        String str5 = zzg;
        if (Log.isLoggable(str5, 4)) {
            StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 29 + String.valueOf(z).length());
            sb6.append("Bluetooth bond removed for ");
            sb6.append(str);
            sb6.append(": ");
            sb6.append(z);
            Iterator<String> it6 = StringsKt.chunked(sb6.toString(), 4064 - str5.length()).iterator();
            while (it6.hasNext()) {
                Log.i(str5, it6.next());
            }
        }
        return z ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.google.android.gms.internal.wear_companion.zzhxh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, String str2, Continuation continuation) {
        zzt zztVar;
        UnpairResult unpairResult;
        String str3;
        Object objZza;
        String str4;
        if (continuation instanceof zzt) {
            zztVar = (zzt) continuation;
            int i = zztVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zztVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zztVar = new zzt(this, continuation);
            }
        }
        zzt zztVar2 = zztVar;
        Object obj = zztVar2.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zztVar2.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            unpairResult = new UnpairResult(false, false, null, 7, null);
            zzhxg zzhxgVar = this.zzf;
            str3 = str;
            zztVar2.zza = str3;
            zztVar2.zze = str2;
            zztVar2.zzf = unpairResult;
            zztVar2.zzd = 1;
            objZza = zzhxgVar.zza(str2, false, false, false, zztVar2);
            if (objZza != coroutine_suspended) {
                str4 = str2;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            UnpairResult unpairResult2 = (UnpairResult) zztVar2.zza;
            ResultKt.throwOnFailure(obj);
            return unpairResult2;
        }
        UnpairResult unpairResult3 = zztVar2.zzf;
        str4 = zztVar2.zze;
        String str5 = (String) zztVar2.zza;
        ResultKt.throwOnFailure(obj);
        unpairResult = unpairResult3;
        objZza = ((Result) obj).getZza();
        str3 = str5;
        String str6 = zzg;
        if (Log.isLoggable(str6, 4)) {
            String strM4810toStringimpl = Result.m4810toStringimpl(objZza);
            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 16 + strM4810toStringimpl.length());
            sb.append("Factory reset ");
            sb.append(str4);
            sb.append(": ");
            sb.append(strM4810toStringimpl);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str6.length()).iterator();
            while (it.hasNext()) {
                Log.i(str6, it.next());
            }
        }
        unpairResult.setWasWatchFactoryReset(Result.m4803isSuccessimpl(objZza));
        unpairResult.setWasBluetoothBondRemoved(true);
        zztVar2.zza = unpairResult;
        zztVar2.zze = null;
        zztVar2.zzf = null;
        zztVar2.zzd = 2;
        return zze(str3, zztVar2) == coroutine_suspended ? coroutine_suspended : unpairResult;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0249, code lost:
    
        if (kotlinx.coroutines.DelayKt.m6353delayVtjQ1oo(r4, r6) == r7) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // com.google.android.gms.internal.wear_companion.zzhxh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(zzhxk zzhxkVar, boolean z, boolean z2, boolean z3, boolean z4, Continuation continuation) throws DeviceNotAssociatedException {
        zzu zzuVar;
        UnpairResult unpairResult;
        zzhxk zzhxkVar2;
        boolean z5;
        Object objZza;
        boolean z6;
        String str;
        boolean z7;
        String strZza;
        zzhxk zzhxkVar3;
        boolean z8;
        UnpairResult unpairResult2;
        String str2;
        if (continuation instanceof zzu) {
            zzuVar = (zzu) continuation;
            int i = zzuVar.zzh;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzuVar.zzh = i - Integer.MIN_VALUE;
            } else {
                zzuVar = new zzu(this, continuation);
            }
        }
        zzu zzuVar2 = zzuVar;
        Object obj = zzuVar2.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzuVar2.zzh;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            unpairResult = new UnpairResult(false, false, null, 7, null);
            String peerId = zzhxkVar.getPeerId();
            if (zzhxj.zza(zzhxkVar).getZza()) {
                zzhxg zzhxgVar = this.zzf;
                zzhxkVar2 = zzhxkVar;
                zzuVar2.zza = zzhxkVar2;
                zzuVar2.zzb = unpairResult;
                zzuVar2.zzi = peerId;
                zzuVar2.zzc = z2;
                z5 = z3;
                zzuVar2.zzd = z5;
                zzuVar2.zze = z4;
                zzuVar2.zzh = 1;
                objZza = zzhxgVar.zza(peerId, z, z2, z4, zzuVar2);
                if (objZza != coroutine_suspended) {
                    z6 = z2;
                    str = peerId;
                    z7 = z4;
                }
                return coroutine_suspended;
            }
            zzhxkVar2 = zzhxkVar;
            z5 = z3;
            if (z2) {
                String str3 = zzg;
                if (Log.isLoggable(str3, 6)) {
                    Iterator<String> it = StringsKt.chunked(String.valueOf(peerId).concat(" is not connected and cannot be unpaired"), 4064 - str3.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str3, it.next());
                    }
                }
                return unpairResult;
            }
            if (z4) {
                String str4 = zzg;
                if (Log.isLoggable(str4, 6)) {
                    Iterator<String> it2 = StringsKt.chunked(String.valueOf(peerId).concat(" is not connected and cannot be unpaired with secure"), 4064 - str4.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str4, it2.next());
                    }
                }
                unpairResult.setError(UnpairError.UNKNOWN);
                return unpairResult;
            }
            String str5 = zzg;
            if (Log.isLoggable(str5, 4)) {
                Iterator<String> it3 = StringsKt.chunked(String.valueOf(peerId).concat(" is not connected and cannot be factory reset, proceeding to unpair"), 4064 - str5.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str5, it3.next());
                }
            }
            strZza = zzhxkVar2.zza();
            zzuVar2.zza = zzhxkVar2;
            zzuVar2.zzb = unpairResult;
            zzuVar2.zzi = null;
            zzuVar2.zzc = z5;
            zzuVar2.zzh = 2;
            if (zze(strZza, zzuVar2) != coroutine_suspended) {
                zzhxkVar3 = zzhxkVar2;
                z8 = z5;
                unpairResult2 = unpairResult;
                String str6 = zzhxkVar3.getMacAddress().get();
                Intrinsics.checkNotNullExpressionValue(str6, "get(...)");
                String str7 = str6;
                zzf(str7);
                if (z8) {
                }
                str2 = str7;
                unpairResult2.setWasBluetoothBondRemoved(zzg(str2).isSuccess());
                return unpairResult2;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) zzuVar2.zzb;
                unpairResult2 = (UnpairResult) zzuVar2.zza;
                ResultKt.throwOnFailure(obj);
                unpairResult2.setWasBluetoothBondRemoved(zzg(str2).isSuccess());
                return unpairResult2;
            }
            z8 = zzuVar2.zzc;
            unpairResult2 = (UnpairResult) zzuVar2.zzb;
            zzhxkVar3 = (zzhxk) zzuVar2.zza;
            ResultKt.throwOnFailure(obj);
            String str62 = zzhxkVar3.getMacAddress().get();
            Intrinsics.checkNotNullExpressionValue(str62, "get(...)");
            String str72 = str62;
            zzf(str72);
            if (z8) {
                long j = zzh;
                zzuVar2.zza = unpairResult2;
                zzuVar2.zzb = str72;
                zzuVar2.zzh = 3;
            }
            str2 = str72;
            unpairResult2.setWasBluetoothBondRemoved(zzg(str2).isSuccess());
            return unpairResult2;
        }
        z7 = zzuVar2.zze;
        boolean z9 = zzuVar2.zzd;
        z6 = zzuVar2.zzc;
        str = zzuVar2.zzi;
        UnpairResult unpairResult3 = (UnpairResult) zzuVar2.zzb;
        zzhxk zzhxkVar4 = (zzhxk) zzuVar2.zza;
        ResultKt.throwOnFailure(obj);
        objZza = ((Result) obj).getZza();
        unpairResult = unpairResult3;
        zzhxkVar2 = zzhxkVar4;
        z5 = z9;
        String str8 = zzg;
        if (Log.isLoggable(str8, 4)) {
            String strM4810toStringimpl = Result.m4810toStringimpl(objZza);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 16 + strM4810toStringimpl.length());
            sb.append("Factory reset ");
            sb.append(str);
            sb.append(": ");
            sb.append(strM4810toStringimpl);
            Iterator<String> it4 = StringsKt.chunked(sb.toString(), 4064 - str8.length()).iterator();
            while (it4.hasNext()) {
                Log.i(str8, it4.next());
            }
        }
        unpairResult.setWasWatchFactoryReset(Result.m4803isSuccessimpl(objZza) && !z6);
        if (z7 && !Result.m4803isSuccessimpl(objZza)) {
            if (Log.isLoggable(str8, 6)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 29);
                sb2.append("Failed to unpair ");
                sb2.append(str);
                sb2.append(" with secure");
                Iterator<String> it5 = StringsKt.chunked(sb2.toString(), 4064 - str8.length()).iterator();
                while (it5.hasNext()) {
                    Log.e(str8, it5.next());
                }
            }
            unpairResult.setError((UnpairError) Result.m4798errorOrNullimpl(objZza));
            return unpairResult;
        }
        strZza = zzhxkVar2.zza();
        zzuVar2.zza = zzhxkVar2;
        zzuVar2.zzb = unpairResult;
        zzuVar2.zzi = null;
        zzuVar2.zzc = z5;
        zzuVar2.zzh = 2;
        if (zze(strZza, zzuVar2) != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00cb, code lost:
    
        if (kotlinx.coroutines.DelayKt.m6353delayVtjQ1oo(r4, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzhxh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(String str, String str2, Continuation continuation) throws DeviceNotAssociatedException {
        zzv zzvVar;
        UnpairResult unpairResult;
        if (continuation instanceof zzv) {
            zzvVar = (zzv) continuation;
            int i = zzvVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzvVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzvVar = new zzv(this, continuation);
            }
        }
        Object obj = zzvVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzvVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str3 = zzg;
            if (Log.isLoggable(str3, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36 + String.valueOf(str2).length() + 18);
                sb.append("unpairWatch(configName=");
                sb.append(str);
                sb.append(", macAddress=");
                sb.append(str2);
                sb.append(") (by config name)");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str3, it.next());
                }
            }
            UnpairResult unpairResult2 = new UnpairResult(false, false, null, 7, null);
            zzvVar.zzd = str2;
            zzvVar.zze = unpairResult2;
            zzvVar.zzc = 1;
            if (zze(str, zzvVar) != coroutine_suspended) {
                unpairResult = unpairResult2;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            unpairResult = zzvVar.zze;
            str2 = zzvVar.zzd;
            ResultKt.throwOnFailure(obj);
            unpairResult.setWasBluetoothBondRemoved(zzg(str2).isSuccess());
            return unpairResult;
        }
        unpairResult = zzvVar.zze;
        str2 = zzvVar.zzd;
        ResultKt.throwOnFailure(obj);
        if (str2 == null) {
            unpairResult.setWasBluetoothBondRemoved(false);
            return unpairResult;
        }
        zzf(str2);
        long j = zzh;
        zzvVar.zzd = str2;
        zzvVar.zze = unpairResult;
        zzvVar.zzc = 2;
    }
}
