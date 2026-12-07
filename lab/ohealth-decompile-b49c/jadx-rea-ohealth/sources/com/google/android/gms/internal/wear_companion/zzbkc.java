package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.AnyThread;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataClient;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import com.google.android.gms.wearable.DataItemBuffer;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.DataMapItem;
import com.google.android.libraries.wear.common.result.Result;
import com.google.common.collect.ImmutableMap;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.sug;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzbkc implements zzbjd {
    public static final zzbjm zza = new zzbjm(null);
    private static final String zzd;
    private final DataClient zzb;
    private final CoroutineDispatcher zzc;

    static {
        String strZzb = zzbne.zzb("DataClientReader");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzbkc(DataClient dataClient, CoroutineDispatcher backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.zzb = dataClient;
        this.zzc = backgroundDispatcher;
    }

    private final nkm zzl(String str, String str2) {
        String str3 = zzd;
        if (Log.isLoggable(str3, 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 42 + String.valueOf(str2).length());
            sb.append("Fetching data items with node ");
            sb.append(str);
            sb.append(" and prefix ");
            sb.append(str2);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.d(str3, it.next());
            }
        }
        nkm<DataItemBuffer> dataItems = this.zzb.getDataItems(zzbiz.zza.zza(str, str2), 1);
        Intrinsics.checkNotNullExpressionValue(dataItems, "getDataItems(...)");
        return dataItems;
    }

    private final nkm zzm(String str, String str2) {
        String str3 = zzd;
        if (Log.isLoggable(str3, 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(str2).length());
            sb.append("Fetching data items with node ");
            sb.append(str);
            sb.append(" and path ");
            sb.append(str2);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.d(str3, it.next());
            }
        }
        nkm<DataItemBuffer> dataItems = this.zzb.getDataItems(zzbiz.zza.zza(str, str2), 0);
        Intrinsics.checkNotNullExpressionValue(dataItems, "getDataItems(...)");
        return dataItems;
    }

    private final void zzn(String str) {
        jse.p(!TextUtils.isEmpty(str), "Node cannot be empty", new Object[0]);
        jse.p(!TextUtils.equals(str, "*"), "Wildcard match on node not allowed", new Object[0]);
    }

    private final void zzo(String str) {
        jse.p(StringsKt.endsWith$default(str, "/", false, 2, (Object) null), "Prefix must end with a /", new Object[0]);
    }

    private final Object zzp(InputStream inputStream, int i, Continuation continuation) {
        return BuildersKt.withContext(this.zzc, new zzbkb(inputStream, i, null), continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjd
    public final zzbjb zza(DataItem gmsDataItem) {
        ImmutableMap immutableMapD;
        Intrinsics.checkNotNullParameter(gmsDataItem, "gmsDataItem");
        Uri uri = gmsDataItem.getUri();
        Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
        byte[] data = gmsDataItem.getData();
        if (data == null) {
            data = new byte[0];
        }
        if (gmsDataItem.getAssets().isEmpty()) {
            immutableMapD = ImmutableMap.of();
            Intrinsics.checkNotNullExpressionValue(immutableMapD, "of(...)");
        } else {
            ImmutableMap.b bVarBuilder = ImmutableMap.builder();
            Intrinsics.checkNotNullExpressionValue(bVarBuilder, "builder(...)");
            Map<String, DataItemAsset> assets = gmsDataItem.getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            for (Map.Entry<String, DataItemAsset> entry : assets.entrySet()) {
                String key = entry.getKey();
                DataItemAsset value = entry.getValue();
                Intrinsics.checkNotNull(value);
                bVarBuilder.h(key, new zzbju(this, value));
            }
            immutableMapD = bVarBuilder.d();
            Intrinsics.checkNotNullExpressionValue(immutableMapD, "buildOrThrow(...)");
        }
        return new zzbjb(uri, data, immutableMapD);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbjd
    @AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, Continuation continuation) {
        zzbka zzbkaVar;
        Object objZzc;
        if (continuation instanceof zzbka) {
            zzbkaVar = (zzbka) continuation;
            int i = zzbkaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbkaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbkaVar = new zzbka(this, continuation);
            }
        }
        Object obj = zzbkaVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbkaVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzo(str);
            nkm nkmVarZzl = zzl("*", str);
            zzbkaVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarZzl, zzbkaVar);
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
        return new zzbjt(this, (DataItemBuffer) (true != (objZzc instanceof com.google.android.libraries.wear.common.result.zza) ? objZzc : null), Result.m4802isFailureimpl(objZzc));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbjd
    @AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(String str, String str2, Continuation continuation) {
        zzbjy zzbjyVar;
        Object objZzc;
        if (continuation instanceof zzbjy) {
            zzbjyVar = (zzbjy) continuation;
            int i = zzbjyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbjyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbjyVar = new zzbjy(this, continuation);
            }
        }
        Object obj = zzbjyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbjyVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzn(str);
            zzo(str2);
            nkm nkmVarZzl = zzl(str, str2);
            zzbjyVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarZzl, zzbjyVar);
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
        return new zzbjt(this, (DataItemBuffer) (true != (objZzc instanceof com.google.android.libraries.wear.common.result.zza) ? objZzc : null), Result.m4802isFailureimpl(objZzc));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjd
    @AnyThread
    public final Object zzd(String str, Continuation continuation) {
        return zzc("local", str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbjd
    @AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, Continuation continuation) {
        zzbjz zzbjzVar;
        Object objZzc;
        if (continuation instanceof zzbjz) {
            zzbjzVar = (zzbjz) continuation;
            int i = zzbjzVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbjzVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbjzVar = new zzbjz(this, continuation);
            }
        }
        Object obj = zzbjzVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbjzVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm nkmVarZzm = zzm("*", str);
            zzbjzVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarZzm, zzbjzVar);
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
        return new zzbjt(this, (DataItemBuffer) (true != (objZzc instanceof com.google.android.libraries.wear.common.result.zza) ? objZzc : null), Result.m4802isFailureimpl(objZzc));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbjd
    @AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(String str, String str2, Continuation continuation) {
        zzbjx zzbjxVar;
        Object objZzc;
        if (continuation instanceof zzbjx) {
            zzbjxVar = (zzbjx) continuation;
            int i = zzbjxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbjxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbjxVar = new zzbjx(this, continuation);
            }
        }
        Object obj = zzbjxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbjxVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzn(str);
            nkm nkmVarZzm = zzm(str, str2);
            zzbjxVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarZzm, zzbjxVar);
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
        return new zzbjt(this, (DataItemBuffer) (true != (objZzc instanceof com.google.android.libraries.wear.common.result.zza) ? objZzc : null), Result.m4802isFailureimpl(objZzc));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjd
    @AnyThread
    public final Object zzg(String str, Continuation continuation) {
        return zzf("local", str, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbjd
    public final DataMap zzh(DataItem dataItem) {
        Intrinsics.checkNotNullParameter(dataItem, "dataItem");
        DataMap dataMap = DataMapItem.fromDataItem(dataItem).getDataMap();
        Intrinsics.checkNotNullExpressionValue(dataMap, "getDataMap(...)");
        return dataMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0093 A[Catch: IllegalStateException -> 0x00ae, TRY_ENTER, TryCatch #0 {IllegalStateException -> 0x00ae, blocks: (B:35:0x0093, B:41:0x009e, B:42:0x00a1, B:19:0x003a, B:26:0x005d, B:27:0x006a, B:29:0x0070, B:43:0x00a2, B:44:0x00ad, B:22:0x0047), top: B:54:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e A[Catch: IllegalStateException -> 0x00ae, TryCatch #0 {IllegalStateException -> 0x00ae, blocks: (B:35:0x0093, B:41:0x009e, B:42:0x00a1, B:19:0x003a, B:26:0x005d, B:27:0x006a, B:29:0x0070, B:43:0x00a2, B:44:0x00ad, B:22:0x0047), top: B:54:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbjd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(Asset asset, Continuation continuation) throws Throwable {
        zzbjv zzbjvVar;
        Object objZzc;
        Throwable th;
        sug sugVar;
        if (continuation instanceof zzbjv) {
            zzbjvVar = (zzbjv) continuation;
            int i = zzbjvVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbjvVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbjvVar = new zzbjv(this, continuation);
            }
        }
        Object objZzp = zzbjvVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbjvVar.zzd;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objZzp);
                nkm<DataClient.GetFdForAssetResponse> fdForAsset = this.zzb.getFdForAsset(asset);
                Intrinsics.checkNotNullExpressionValue(fdForAsset, "getFdForAsset(...)");
                zzbjvVar.zzd = 1;
                objZzc = zzbiy.zzc(fdForAsset, zzbjvVar);
                if (objZzc == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sugVar = (sug) zzbjvVar.zza;
                try {
                    ResultKt.throwOnFailure(objZzp);
                    byte[] bArr = (byte[]) objZzp;
                    if (sugVar != null) {
                        sugVar.release();
                    }
                    return bArr;
                } catch (Throwable th2) {
                    th = th2;
                    if (sugVar != null) {
                        sugVar.release();
                    }
                    throw th;
                }
            }
            ResultKt.throwOnFailure(objZzp);
            objZzc = ((Result) objZzp).getZza();
            if (objZzc == null) {
                objZzc = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
            }
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
            if (objM4798errorOrNullimpl != null) {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                throw new IllegalStateException(exc.getMessage(), exc);
            }
            DataClient.GetFdForAssetResponse getFdForAssetResponse = (DataClient.GetFdForAssetResponse) objZzc;
            try {
                int statSize = (int) getFdForAssetResponse.getFdForAsset().getStatSize();
                InputStream inputStream = getFdForAssetResponse.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                zzbjvVar.zza = getFdForAssetResponse;
                zzbjvVar.zzd = 2;
                objZzp = zzp(inputStream, statSize, zzbjvVar);
                if (objZzp != coroutine_suspended) {
                    sugVar = getFdForAssetResponse;
                    byte[] bArr2 = (byte[]) objZzp;
                    if (sugVar != null) {
                    }
                    return bArr2;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                sugVar = getFdForAssetResponse;
                if (sugVar != null) {
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            String str = zzd;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Could not read asset", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
            return new byte[0];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0093 A[Catch: IllegalStateException -> 0x00ae, TRY_ENTER, TryCatch #0 {IllegalStateException -> 0x00ae, blocks: (B:35:0x0093, B:41:0x009e, B:42:0x00a1, B:19:0x003a, B:26:0x005d, B:27:0x006a, B:29:0x0070, B:43:0x00a2, B:44:0x00ad, B:22:0x0047), top: B:54:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e A[Catch: IllegalStateException -> 0x00ae, TryCatch #0 {IllegalStateException -> 0x00ae, blocks: (B:35:0x0093, B:41:0x009e, B:42:0x00a1, B:19:0x003a, B:26:0x005d, B:27:0x006a, B:29:0x0070, B:43:0x00a2, B:44:0x00ad, B:22:0x0047), top: B:54:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzbjd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(DataItemAsset dataItemAsset, Continuation continuation) throws Throwable {
        zzbjw zzbjwVar;
        Object objZzc;
        Throwable th;
        sug sugVar;
        if (continuation instanceof zzbjw) {
            zzbjwVar = (zzbjw) continuation;
            int i = zzbjwVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbjwVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbjwVar = new zzbjw(this, continuation);
            }
        }
        Object objZzp = zzbjwVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbjwVar.zzd;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objZzp);
                nkm<DataClient.GetFdForAssetResponse> fdForAsset = this.zzb.getFdForAsset(dataItemAsset);
                Intrinsics.checkNotNullExpressionValue(fdForAsset, "getFdForAsset(...)");
                zzbjwVar.zzd = 1;
                objZzc = zzbiy.zzc(fdForAsset, zzbjwVar);
                if (objZzc == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sugVar = (sug) zzbjwVar.zza;
                try {
                    ResultKt.throwOnFailure(objZzp);
                    byte[] bArr = (byte[]) objZzp;
                    if (sugVar != null) {
                        sugVar.release();
                    }
                    return bArr;
                } catch (Throwable th2) {
                    th = th2;
                    if (sugVar != null) {
                        sugVar.release();
                    }
                    throw th;
                }
            }
            ResultKt.throwOnFailure(objZzp);
            objZzc = ((Result) objZzp).getZza();
            if (objZzc == null) {
                objZzc = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
            }
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
            if (objM4798errorOrNullimpl != null) {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                throw new IllegalStateException(exc.getMessage(), exc);
            }
            DataClient.GetFdForAssetResponse getFdForAssetResponse = (DataClient.GetFdForAssetResponse) objZzc;
            try {
                int statSize = (int) getFdForAssetResponse.getFdForAsset().getStatSize();
                InputStream inputStream = getFdForAssetResponse.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                zzbjwVar.zza = getFdForAssetResponse;
                zzbjwVar.zzd = 2;
                objZzp = zzp(inputStream, statSize, zzbjwVar);
                if (objZzp != coroutine_suspended) {
                    sugVar = getFdForAssetResponse;
                    byte[] bArr2 = (byte[]) objZzp;
                    if (sugVar != null) {
                    }
                    return bArr2;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                sugVar = getFdForAssetResponse;
                if (sugVar != null) {
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            String str = zzd;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Could not read asset", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
            return new byte[0];
        }
    }
}
