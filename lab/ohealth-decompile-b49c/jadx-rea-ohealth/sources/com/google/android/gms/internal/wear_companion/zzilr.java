package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataMap;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.R;
import com.google.android.libraries.wear.companion.watch.version.VersionInfoModel;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseContent;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseIndex;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseKey;
import com.google.android.libraries.wear.companion.watchlicenses.LicensesModel;
import com.google.android.libraries.wear.companion.watchlicenses.LicensesResult;
import com.google.android.libraries.wear.companion.watchlicenses.SystemLicensePartitionResult;
import com.google.android.libraries.wear.companion.watchlicenses.Version;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzilr implements LicensesModel {
    public Context zza;
    public zzbjd zzb;
    public zzbla zzc;
    public zzbjj zzd;
    public zzbmh zze;
    public zzima zzf;
    public zzbib zzg;
    public zzilx zzh;
    public zziko zzi;
    private final String zzj;
    private final VersionInfoModel zzk;
    private final zzily zzl;
    private final String[] zzm;
    private final CoroutineScope zzn;

    public zzilr(String nodeId, VersionInfoModel versionInfoModel, zzily licenseDataItemFetcher) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(versionInfoModel, "versionInfoModel");
        Intrinsics.checkNotNullParameter(licenseDataItemFetcher, "licenseDataItemFetcher");
        this.zzj = nodeId;
        this.zzk = versionInfoModel;
        this.zzl = licenseDataItemFetcher;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzm = zzbnfVar.zza("LicensesModel", sb.toString());
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzilr.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        zzbmh zzbmhVar = this.zze;
        if (zzbmhVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ioCoroutineDispatcher");
            zzbmhVar = null;
        }
        this.zzn = CoroutineScopeKt.CoroutineScope(zzbmhVar.zza());
    }

    public static final /* synthetic */ void zze(zzilr zzilrVar, zzbir zzbirVar, zzbpe zzbpeVar) {
        zzilrVar.zzu(zzbirVar);
        synchronized (zzbpeVar) {
            zzbpeVar.zzb(new LicensesResult(null));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzo(Continuation continuation) {
        zzilh zzilhVar;
        Object objZza;
        if (continuation instanceof zzilh) {
            zzilhVar = (zzilh) continuation;
            int i = zzilhVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzilhVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzilhVar = new zzilh(this, continuation);
            }
        }
        Object obj = zzilhVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzilhVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzrf zzrfVarZza = zzrk.zza();
            zzrfVarZza.zza(zzrj.zza());
            zzjjo zzjjoVarZzR = zzrfVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzily zzilyVar = this.zzl;
            String strZza = zzrb.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzilhVar.zzc = 1;
            objZza = zzilyVar.zza((zzrk) zzjjoVarZzR, strZza, zzilhVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZza = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl == null) {
            zzbjb zzbjbVar = (zzbjb) objZza;
            String[] strArr = this.zzm;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("System licenses index fetched.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            return zzr(zzbjbVar);
        }
        String[] strArr2 = this.zzm;
        if (Log.isLoggable(strArr2[0], 6)) {
            for (String str3 : StringsKt.chunked("Failed to fetch system licenses index", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.e(strArr2[0], sb2.toString());
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final Object zzp(zzbjb zzbjbVar, Continuation continuation) {
        try {
            zzqo zzqoVarZzb = zzqo.zzb(zzbjbVar.zzb());
            Intrinsics.checkNotNullExpressionValue(zzqoVarZzb, "parseFrom(...)");
            zzbjc zzbjcVar = (zzbjc) zzbjbVar.zzc().get(zzqoVarZzb.zza());
            if (zzbjcVar != null) {
                return zzbjcVar.zzb(continuation);
            }
            String[] strArr = this.zzm;
            if (!Log.isLoggable(strArr[0], 6)) {
                return null;
            }
            for (String str : StringsKt.chunked("Failed to find system license asset.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString());
            }
            return null;
        } catch (zzjkj unused) {
            String[] strArr2 = this.zzm;
            if (!Log.isLoggable(strArr2[0], 6)) {
                return null;
            }
            for (String str3 : StringsKt.chunked("Failed to parse device license proto", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.e(strArr2[0], sb2.toString());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final LicenseIndex zzq(zzbjb zzbjbVar) {
        try {
            zzqu zzquVarZzc = zzqu.zzc(zzbjbVar.zzb());
            Intrinsics.checkNotNullExpressionValue(zzquVarZzc, "parseFrom(...)");
            List listZzb = zzquVarZzc.zzb();
            Intrinsics.checkNotNullExpressionValue(listZzb, "getAppLicensesList(...)");
            List list = listZzb;
            ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((zzql) it.next()).zza());
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (String str : arrayList) {
                Intrinsics.checkNotNull(str);
                arrayList2.add(new LicenseKey(str));
            }
            return new LicenseIndex(arrayList2);
        } catch (zzjkj unused) {
            String[] strArr = this.zzm;
            if (!Log.isLoggable(strArr[0], 6)) {
                return null;
            }
            for (String str2 : StringsKt.chunked("Error parsing license index", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.e(strArr[0], sb.toString());
            }
            return null;
        }
    }

    private final List zzr(zzbjb zzbjbVar) throws zzjkj {
        zzqu zzquVarZzc = zzqu.zzc(zzbjbVar.zzb());
        Intrinsics.checkNotNullExpressionValue(zzquVarZzc, "parseFrom(...)");
        List listZza = zzquVarZzc.zza();
        Intrinsics.checkNotNullExpressionValue(listZza, "getDeviceLicensesList(...)");
        List list = listZza;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzqr) it.next()).zza());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzs(zzbjb zzbjbVar, Continuation continuation) throws IOException {
        zzilj zziljVar;
        if (continuation instanceof zzilj) {
            zziljVar = (zzilj) continuation;
            int i = zziljVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziljVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziljVar = new zzilj(this, continuation);
            }
        }
        Object objZzb = zziljVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziljVar.zzc;
        zziko zzikoVar = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            try {
                zzqi zzqiVarZzb = zzqi.zzb(zzbjbVar.zzb());
                Intrinsics.checkNotNullExpressionValue(zzqiVarZzb, "parseFrom(...)");
                zzbjc zzbjcVar = (zzbjc) zzbjbVar.zzc().get(zzqiVarZzb.zza());
                if (zzbjcVar == null) {
                    String[] strArr = this.zzm;
                    if (Log.isLoggable(strArr[0], 6)) {
                        for (String str : StringsKt.chunked("Failed to find app license asset.", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str2 = strArr[1];
                            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                            sb.append(str2);
                            sb.append(" ");
                            sb.append(str);
                            Log.e(strArr[0], sb.toString());
                        }
                    }
                    return null;
                }
                zziljVar.zzc = 1;
                objZzb = zzbjcVar.zzb(zziljVar);
                if (objZzb == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (zzjkj unused) {
                String[] strArr2 = this.zzm;
                if (Log.isLoggable(strArr2[0], 6)) {
                    for (String str3 : StringsKt.chunked("Failed to parse app license proto", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str4 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.e(strArr2[0], sb2.toString());
                    }
                }
                return null;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzb);
        }
        byte[] bArr = (byte[]) objZzb;
        if (bArr == null) {
            String[] strArr3 = this.zzm;
            if (Log.isLoggable(strArr3[0], 6)) {
                for (String str5 : StringsKt.chunked("Failed to load app license asset bytes.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str6 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.e(strArr3[0], sb3.toString());
                }
            }
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new GZIPInputStream(new ByteArrayInputStream(bArr)), Charsets.UTF_8), 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            zziko zzikoVar2 = this.zzi;
            if (zzikoVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appLicensesHtmlGenerator");
            } else {
                zzikoVar = zzikoVar2;
            }
            return zzikoVar.zza(text);
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzt(DataItem dataItem, zzbpe zzbpeVar, Continuation continuation) {
        zzilq zzilqVar;
        if (continuation instanceof zzilq) {
            zzilqVar = (zzilq) continuation;
            int i = zzilqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzilqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzilqVar = new zzilq(this, continuation);
            }
        }
        Object objZzi = zzilqVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzilqVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzi);
            DataMap dataMapZzh = zza().zzh(dataItem);
            zzqe zzqeVarZza = zzqf.zza();
            zzqeVarZza.zzb(dataMapZzh);
            zzqf zzqfVarZza = zzqeVarZza.zza();
            zzbjd zzbjdVarZza = zza();
            Asset assetZzb = zzqfVarZza.zzb();
            Intrinsics.checkNotNullExpressionValue(assetZzb, "getLicense(...)");
            zzilqVar.zzd = zzbpeVar;
            zzilqVar.zzc = 1;
            objZzi = zzbjdVarZza.zzi(assetZzb, zzilqVar);
            if (objZzi == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbpeVar = zzilqVar.zzd;
            ResultKt.throwOnFailure(objZzi);
        }
        String str = new String((byte[]) objZzi, Charsets.UTF_8);
        synchronized (zzbpeVar) {
            zzbpeVar.zzb(new LicensesResult(str));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzu(zzbir zzbirVar) {
        zzb().zzf(this.zzj, "/license/open_source_licence", zzbirVar);
    }

    @Override // com.google.android.libraries.wear.companion.watchlicenses.LicensesModel
    public final SingleValueStream<Version> getApiVersion() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zzilc(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchlicenses.LicensesModel
    public final SingleValueStream<Result<LicenseContent, Unit>> getAppLicense(LicenseKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String[] strArr = this.zzm;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(key).length() + 20);
            Objects.toString(key);
            for (String str : StringsKt.chunked("Getting license for ".concat(String.valueOf(key)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zzili(key, this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchlicenses.LicensesModel
    public final SingleValueStream<Result<LicenseIndex, Unit>> getIndex() {
        String[] strArr = this.zzm;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Fetching licenses index", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zziln(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchlicenses.LicensesModel
    public final SingleValueStream<LicensesResult> getLicenses() {
        SingleValueStream<LicensesResult> singleValueStreamZzc;
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zzilp(this, zzbpeVar, null), 3, null);
        synchronized (zzbpeVar) {
            singleValueStreamZzc = zzbpeVar.zzc();
        }
        return singleValueStreamZzc;
    }

    @Override // com.google.android.libraries.wear.companion.watchlicenses.LicensesModel
    public final String getLicensesLabel() {
        Context context = this.zza;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        String string = context.getString(R.string.watch_licenses_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.google.android.libraries.wear.companion.watchlicenses.LicensesModel
    public final SingleValueStream<Result<LicenseContent, Unit>> getSystemLicenseContent(String partition) {
        Intrinsics.checkNotNullParameter(partition, "partition");
        String[] strArr = this.zzm;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Getting system license partition content", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zzilk(this, partition, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchlicenses.LicensesModel
    public final SingleValueStream<Result<SystemLicensePartitionResult, Unit>> getSystemLicensePartitions() {
        String[] strArr = this.zzm;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Getting system license partitions", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zzill(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchlicenses.LicensesModel
    public final SingleValueStream<Result<LicenseContent, Unit>> getSystemLicenses() {
        String[] strArr = this.zzm;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Getting system licenses", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzn, null, null, new zzilm(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.watchlicenses.LicensesModel
    public final ValueStream<Boolean> isLicenseSupported() {
        String[] strArr = this.zzm;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Checking whether license is supported", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        return this.zzk.getVersionInfo().map(zzikz.zza);
    }

    public final zzbjd zza() {
        zzbjd zzbjdVar = this.zzb;
        if (zzbjdVar != null) {
            return zzbjdVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataClientReader");
        return null;
    }

    public final zzbjj zzb() {
        zzbjj zzbjjVar = this.zzd;
        if (zzbjjVar != null) {
            return zzbjjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registerableDataClient");
        return null;
    }
}
