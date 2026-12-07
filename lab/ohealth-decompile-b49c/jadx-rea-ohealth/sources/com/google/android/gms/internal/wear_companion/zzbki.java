package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.AnyThread;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataClient;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.PutDataMapRequest;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbki implements zzbji {
    public static final zzbke zza = new zzbke(null);
    private static final String zzc;
    private final DataClient zzb;

    static {
        String strZzb = zzbne.zzb("DataClientWriter");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzbki(DataClient dataClient) {
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        this.zzb = dataClient;
    }

    private final nkm zze(zzbjh zzbjhVar) {
        String strZzb;
        String str = zzc;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(String.valueOf(zzbjhVar).length() + 29);
            Objects.toString(zzbjhVar);
            Iterator<String> it = StringsKt.chunked("Deleting data items matching ".concat(String.valueOf(zzbjhVar)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (zzbjhVar.zza()) {
            strZzb = "local";
        } else {
            strZzb = zzbjhVar.zzb();
            if (strZzb == null) {
                strZzb = "*";
            }
        }
        nkm<Integer> nkmVarDeleteDataItems = this.zzb.deleteDataItems(zzbiz.zza.zza(strZzb, zzbjhVar.zzc()), zzbjhVar.zzd() == zzbjg.zzb ? 1 : 0);
        Intrinsics.checkNotNullExpressionValue(nkmVarDeleteDataItems, "deleteDataItems(...)");
        return nkmVarDeleteDataItems;
    }

    private final nkm zzf(String str, byte[] bArr, Map map, boolean z) {
        String str2 = zzc;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(z).length() + 1);
            sb.append("Writing data item ");
            sb.append(str);
            sb.append(" (urgent=");
            sb.append(z);
            sb.append(")");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.d(str2, it.next());
            }
        }
        PutDataRequest data = PutDataRequest.create(str).setData(bArr);
        if (z) {
            data.setUrgent();
        }
        for (Map.Entry entry : map.entrySet()) {
            data.putAsset((String) entry.getKey(), Asset.createFromBytes((byte[]) entry.getValue()));
        }
        nkm<DataItem> nkmVarPutDataItem = this.zzb.putDataItem(data);
        Intrinsics.checkNotNullExpressionValue(nkmVarPutDataItem, "putDataItem(...)");
        return nkmVarPutDataItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbji
    @AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, byte[] bArr, Map map, boolean z, Continuation continuation) {
        zzbkg zzbkgVar;
        Object objZzc;
        if (continuation instanceof zzbkg) {
            zzbkgVar = (zzbkg) continuation;
            int i = zzbkgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbkgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbkgVar = new zzbkg(this, continuation);
            }
        }
        Object obj = zzbkgVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbkgVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm nkmVarZzf = zzf(str, bArr, map, z);
            zzbkgVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarZzf, zzbkgVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        return Result.m4803isSuccessimpl(objZzc) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbji
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(String str, DataMap dataMap, boolean z, Continuation continuation) {
        zzbkh zzbkhVar;
        Object objZzc;
        if (continuation instanceof zzbkh) {
            zzbkhVar = (zzbkh) continuation;
            int i = zzbkhVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbkhVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbkhVar = new zzbkh(this, continuation);
            }
        }
        Object obj = zzbkhVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbkhVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = zzc;
            if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(z).length() + 1);
                sb.append("Writing data map ");
                sb.append(str);
                sb.append(" (urgent=");
                sb.append(z);
                sb.append(")");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str2, it.next());
                }
            }
            PutDataMapRequest putDataMapRequestCreate = PutDataMapRequest.create(str);
            if (z) {
                putDataMapRequestCreate.setUrgent();
            }
            putDataMapRequestCreate.getDataMap().putAll(dataMap);
            nkm<DataItem> nkmVarPutDataItem = this.zzb.putDataItem(putDataMapRequestCreate.asPutDataRequest());
            Intrinsics.checkNotNullExpressionValue(nkmVarPutDataItem, "putDataItem(...)");
            zzbkhVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarPutDataItem, zzbkhVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        return Result.m4803isSuccessimpl(objZzc) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbji
    @AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(zzbjh zzbjhVar, Continuation continuation) {
        zzbkf zzbkfVar;
        Object objZzc;
        if (continuation instanceof zzbkf) {
            zzbkfVar = (zzbkf) continuation;
            int i = zzbkfVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbkfVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbkfVar = new zzbkf(this, continuation);
            }
        }
        Object obj = zzbkfVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbkfVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm nkmVarZze = zze(zzbjhVar);
            zzbkfVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarZze, zzbkfVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        return Result.m4803isSuccessimpl(objZzc) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
    }
}
