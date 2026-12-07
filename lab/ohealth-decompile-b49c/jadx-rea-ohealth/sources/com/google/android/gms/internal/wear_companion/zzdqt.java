package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import android.bluetooth.BluetoothAdapter;
import android.util.Log;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdqt implements zzdqr {
    private final ConnectionClient zza;

    public zzdqt(ConnectionClient connectionClient) {
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        this.zza = connectionClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x017d, code lost:
    
        if (r9 != r1) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzdqr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, Account account, String str2, Continuation continuation) {
        zzdqs zzdqsVar;
        Object objCreateFailure;
        Object objZzb;
        ConnectionConfiguration connectionConfiguration;
        if (continuation instanceof zzdqs) {
            zzdqsVar = (zzdqs) continuation;
            int i = zzdqsVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdqsVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdqsVar = new zzdqs(this, continuation);
            }
        }
        Object obj = zzdqsVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdqsVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str3 = zzdqu.zza;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it = StringsKt.chunked("associateAccountWithFastPair: nodeId: ".concat(String.valueOf(str)), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str3, it.next());
                }
            }
            nkm<ConnectionConfiguration[]> configs = this.zza.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            zzdqsVar.zze = str;
            zzdqsVar.zza = account;
            zzdqsVar.zzf = str2;
            zzdqsVar.zzd = 1;
            Object objZzc = zzbiy.zzc(configs, zzdqsVar);
            objCreateFailure = objZzc;
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
            if (Result.m4803isSuccessimpl(objZzb)) {
                objZzb = Unit.INSTANCE;
            }
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
            if (objM4798errorOrNullimpl == null) {
                return objZzb;
            }
            Result.Companion companion = Result.INSTANCE;
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str4 = zzdqu.zza;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it2 = StringsKt.chunked("associateAccountWithFastPair: association failed", 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str4, it2.next(), exc);
                }
            }
            return companion.createFailure(zzdqq.zzd);
        }
        str2 = zzdqsVar.zzf;
        account = (Account) zzdqsVar.zza;
        str = zzdqsVar.zze;
        ResultKt.throwOnFailure(obj);
        objCreateFailure = ((Result) obj).getZza();
        if (objCreateFailure == null) {
            objCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objCreateFailure);
        Object objCreateFailure2 = objCreateFailure;
        if (objM4798errorOrNullimpl2 != null) {
            Result.Companion companion2 = Result.INSTANCE;
            Exception exc2 = (Exception) objM4798errorOrNullimpl2;
            String str5 = zzdqu.zza;
            if (Log.isLoggable(str5, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Could not find configs", 4064 - str5.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str5, it3.next(), exc2);
                }
            }
            objCreateFailure2 = companion2.createFailure(zzdqq.zza);
        }
        boolean zM4803isSuccessimpl = Result.m4803isSuccessimpl(objCreateFailure2);
        Object objCreateFailure3 = objCreateFailure2;
        if (zM4803isSuccessimpl) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objCreateFailure2;
            int length = connectionConfigurationArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    connectionConfiguration = null;
                    break;
                }
                connectionConfiguration = connectionConfigurationArr[i3];
                if (Intrinsics.areEqual(connectionConfiguration.getNodeId(), str)) {
                    break;
                }
                i3++;
            }
            if (connectionConfiguration == null) {
                objCreateFailure3 = Result.INSTANCE.createFailure(zzdqq.zzb);
            } else {
                String address = connectionConfiguration.getAddress();
                if (address == null) {
                    objCreateFailure3 = Result.INSTANCE.createFailure(zzdqq.zzc);
                } else {
                    boolean zCheckBluetoothAddress = BluetoothAdapter.checkBluetoothAddress(address);
                    objCreateFailure3 = address;
                    if (!zCheckBluetoothAddress) {
                        String str6 = zzdqu.zza;
                        if (Log.isLoggable(str6, 5)) {
                            Iterator<String> it4 = StringsKt.chunked("Invalid bluetooth address: ".concat(address), 4064 - str6.length()).iterator();
                            while (it4.hasNext()) {
                                Log.w(str6, it4.next());
                            }
                        }
                        objCreateFailure3 = Result.INSTANCE.createFailure(zzdqq.zze);
                    }
                }
            }
        }
        if (!Result.m4803isSuccessimpl(objCreateFailure3)) {
            return objCreateFailure3;
        }
        nkm<Void> nkmVarAssociateDeviceAndAccountWithFastPair = this.zza.associateDeviceAndAccountWithFastPair(str, account, (String) objCreateFailure3, str2);
        Intrinsics.checkNotNullExpressionValue(nkmVarAssociateDeviceAndAccountWithFastPair, "associateDeviceAndAccountWithFastPair(...)");
        zzdqsVar.zze = null;
        zzdqsVar.zza = null;
        zzdqsVar.zzf = null;
        zzdqsVar.zzd = 2;
        objZzb = zzbiy.zzb(nkmVarAssociateDeviceAndAccountWithFastPair, zzdqsVar);
    }
}
