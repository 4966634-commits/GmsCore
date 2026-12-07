package com.google.android.gms.internal.wear_companion;

import android.companion.DeviceNotAssociatedException;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcsu extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcsw zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcsu(zzcsw zzcswVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcswVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcsu(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcsu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws DeviceNotAssociatedException {
        Object objCreateFailure;
        ConnectionConfiguration connectionConfiguration;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        boolean z = false;
        char c = 1;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objCreateFailure = ((Result) obj).getZza();
        } else {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 31) {
                return Unit.INSTANCE;
            }
            if (i2 < 33 && this.zzb.zzf.getBluetoothLeScanner() == null) {
                String[] strArr = zzcsw.zzj;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str : StringsKt.chunked("Skipping since bluetooth scanning is disabled", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.w(strArr[0], sb.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            zzcsw zzcswVar = this.zzb;
            String str3 = this.zzc;
            if (!zzcswVar.zzf().contains(str3)) {
                String[] strArr2 = zzcsw.zzj;
                if (Log.isLoggable(strArr2[0], 5)) {
                    for (String str4 : StringsKt.chunked(str3.concat(" not associated with CDM, skipping"), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str5 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb2.append(str5);
                        sb2.append(" ");
                        sb2.append(str4);
                        Log.w(strArr2[0], sb2.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            nkm<ConnectionConfiguration[]> configs = zzcswVar.zzd.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            this.zza = 1;
            Object objZzc = zzbiy.zzc(configs, this);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            objCreateFailure = objZzc;
        }
        if (objCreateFailure == null) {
            objCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objCreateFailure);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr3 = zzcsw.zzj;
            if (Log.isLoggable(strArr3[0], 6)) {
                for (String str6 : StringsKt.chunked("Unable to retrieve connection configs", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    boolean z2 = z;
                    String str7 = strArr3[c];
                    char c2 = c;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb3.append(str7);
                    sb3.append(" ");
                    sb3.append(str6);
                    Log.e(strArr3[z2 ? 1 : 0], sb3.toString(), exc);
                    objCreateFailure = objCreateFailure;
                    z = z2 ? 1 : 0;
                    c = c2;
                }
            }
        }
        Object obj2 = objCreateFailure;
        boolean z3 = z;
        boolean z4 = c;
        zzcsw zzcswVar2 = this.zzb;
        String str8 = this.zzc;
        if (Result.m4803isSuccessimpl(obj2)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) obj2;
            try {
                int length = connectionConfigurationArr.length;
                int i3 = z3 ? 1 : 0;
                while (true) {
                    if (i3 >= length) {
                        connectionConfiguration = null;
                        break;
                    }
                    connectionConfiguration = connectionConfigurationArr[i3];
                    if (Intrinsics.areEqual(connectionConfiguration.getAddress(), str8)) {
                        break;
                    }
                    i3++;
                }
                Boolean boolBoxBoolean = connectionConfiguration != null ? Boxing.boxBoolean(connectionConfiguration.isEnabled()) : null;
                if (Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(z4))) {
                    if (zzcswVar2.zzf.isEnabled()) {
                        String[] strArr4 = zzcsw.zzj;
                        if (Log.isLoggable(strArr4[z3 ? 1 : 0], 4)) {
                            int length2 = (4063 - strArr4[z4 ? 1 : 0].length()) - strArr4[z3 ? 1 : 0].length();
                            StringBuilder sb4 = new StringBuilder(str8.length() + 42);
                            sb4.append("Observing presence for ");
                            sb4.append(str8);
                            sb4.append(", isBtEnabled: ");
                            sb4.append(z4);
                            for (String str9 : StringsKt.chunked(sb4.toString(), length2)) {
                                String str10 = strArr4[1];
                                StringBuilder sb5 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                                sb5.append(str10);
                                sb5.append(" ");
                                sb5.append(str9);
                                Log.i(strArr4[z3 ? 1 : 0], sb5.toString());
                            }
                        }
                        zzcswVar2.zzb.zzh(str8);
                        if (zzcpw.zza(zzcswVar2.zzg, 222412000L)) {
                            String name = connectionConfiguration.getName();
                            if (name == null) {
                                StringBuilder sb6 = new StringBuilder(String.valueOf(connectionConfiguration).length() + 27);
                                sb6.append("Name should not be null in ");
                                sb6.append(connectionConfiguration);
                                throw new IllegalStateException(sb6.toString());
                            }
                            zzcswVar2.zzd.updateConnectionRetryStrategy(name, z3 ? 1 : 0);
                        }
                    } else {
                        String[] strArr5 = zzcsw.zzj;
                        if (Log.isLoggable(strArr5[0], 4)) {
                            int length3 = (4063 - strArr5[1].length()) - strArr5[0].length();
                            StringBuilder sb7 = new StringBuilder(str8.length() + 68);
                            sb7.append("Stopping observing presence for ");
                            sb7.append(str8);
                            sb7.append(" as bluetooth adapter is not enabled");
                            for (String str11 : StringsKt.chunked(sb7.toString(), length3)) {
                                String str12 = strArr5[1];
                                StringBuilder sb8 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                                sb8.append(str12);
                                sb8.append(" ");
                                sb8.append(str11);
                                Log.i(strArr5[0], sb8.toString());
                            }
                        }
                        zzcswVar2.zzb.zzi(str8);
                    }
                } else if (Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(z3))) {
                    String[] strArr6 = zzcsw.zzj;
                    if (Log.isLoggable(strArr6[z3 ? 1 : 0], 4)) {
                        int length4 = (4063 - strArr6[1].length()) - strArr6[z3 ? 1 : 0].length();
                        StringBuilder sb9 = new StringBuilder(str8.length() + 71);
                        sb9.append("Stopping observing presence for ");
                        sb9.append(str8);
                        sb9.append(" as its connectionConfig is not enabled");
                        for (String str13 : StringsKt.chunked(sb9.toString(), length4)) {
                            String str14 = strArr6[1];
                            StringBuilder sb10 = new StringBuilder(String.valueOf(str14).length() + 1 + String.valueOf(str13).length());
                            sb10.append(str14);
                            sb10.append(" ");
                            sb10.append(str13);
                            Log.i(strArr6[0], sb10.toString());
                        }
                    }
                    zzcswVar2.zzb.zzi(str8);
                } else {
                    if (boolBoxBoolean != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String[] strArr7 = zzcsw.zzj;
                    if (Log.isLoggable(strArr7[0], 5)) {
                        int length5 = (4063 - strArr7[1].length()) - strArr7[0].length();
                        StringBuilder sb11 = new StringBuilder(str8.length() + 73);
                        sb11.append("Could not find a connectionConfig for ");
                        sb11.append(str8);
                        sb11.append(", stopping observingdevice presence");
                        for (String str15 : StringsKt.chunked(sb11.toString(), length5)) {
                            String str16 = strArr7[1];
                            StringBuilder sb12 = new StringBuilder(String.valueOf(str16).length() + 1 + String.valueOf(str15).length());
                            sb12.append(str16);
                            sb12.append(" ");
                            sb12.append(str15);
                            Log.w(strArr7[0], sb12.toString());
                        }
                    }
                    zzcswVar2.zzb.zzi(str8);
                }
            } catch (NullPointerException e) {
                String[] strArr8 = zzcsw.zzj;
                if (Log.isLoggable(strArr8[0], 4)) {
                    for (String str17 : StringsKt.chunked("Safe to ignore NPE from CDM", (4063 - strArr8[1].length()) - strArr8[0].length())) {
                        String str18 = strArr8[1];
                        StringBuilder sb13 = new StringBuilder(String.valueOf(str18).length() + 1 + String.valueOf(str17).length());
                        sb13.append(str18);
                        sb13.append(" ");
                        sb13.append(str17);
                        Log.i(strArr8[0], sb13.toString(), e);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
