package com.google.android.gms.internal.wear_companion;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.WorkerThread;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataClient;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.bugreport.BugReport;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.oplus.aiunit.vision.nkm;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
public final class zzcas extends zzbir implements zzcbe, MessageClient.OnMessageReceivedListener {
    public static final zzcaf zza = new zzcaf(null);
    private static final String[] zzy = zzbng.zza.zza("WearBR", "[Manager]");
    private static final long zzz;
    private final zzcbb zzA;
    private final zzdrl zzB;
    private final zzbla zzb;
    private final zzbjd zzc;
    private final DataClient zzd;
    private final Context zze;
    private final zzbmh zzf;
    private final CoroutineDispatcher zzg;
    private final zzdsw zzh;
    private final WatchApi zzi;
    private final zzcaz zzj;
    private final zzbld zzk;
    private final Lazy zzl;
    private final Lazy zzm;
    private final Lazy zzn;
    private final zzbpg zzo;
    private final zzbpg zzp;
    private final zzbpg zzq;
    private final zzbpg zzr;
    private final zzbpg zzs;
    private final ValueStream zzt;
    private final ValueStream zzu;
    private final ValueStream zzv;
    private final ValueStream zzw;
    private final ValueStream zzx;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzz = DurationKt.toDuration(3, DurationUnit.SECONDS);
    }

    public zzcas(zzbla messageClientSender, zzbjd dataClientReader, DataClient dataClient, Context context, zzbmh ioCoroutineDispatcher, zzcbb currentTimeProvider, CoroutineDispatcher mainDispatcher, zzdsw invisibleActivityProvider, WatchApi watchApi, zzdrl featureFlags, zzcaz crossStackLogsHelper) {
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(crossStackLogsHelper, "crossStackLogsHelper");
        this.zzb = messageClientSender;
        this.zzc = dataClientReader;
        this.zzd = dataClient;
        this.zze = context;
        this.zzf = ioCoroutineDispatcher;
        this.zzA = currentTimeProvider;
        this.zzg = mainDispatcher;
        this.zzh = invisibleActivityProvider;
        this.zzi = watchApi;
        this.zzB = featureFlags;
        this.zzj = crossStackLogsHelper;
        this.zzk = new zzcar(this, ioCoroutineDispatcher.zza());
        this.zzl = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzcae
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzcas.zzA(this.zza);
            }
        });
        this.zzm = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzcaa
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzcas.zzB(this.zza);
            }
        });
        this.zzn = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzcab
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzcas.zzC(this.zza);
            }
        });
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzo = zzbpgVar;
        zzbpg zzbpgVar2 = new zzbpg(null);
        this.zzp = zzbpgVar2;
        zzbpg zzbpgVar3 = new zzbpg(null);
        this.zzq = zzbpgVar3;
        zzbpg zzbpgVar4 = new zzbpg(null);
        this.zzr = zzbpgVar4;
        zzbpg zzbpgVar5 = new zzbpg(null);
        this.zzs = zzbpgVar5;
        this.zzt = zzbpgVar2.zzc();
        this.zzu = zzbpgVar3.zzc();
        this.zzv = zzbpgVar4.zzc();
        this.zzw = zzbpgVar.zzc();
        this.zzx = zzbpgVar5.zzc();
    }

    public static /* synthetic */ File zzA(zzcas zzcasVar) {
        File file = new File(zzcasVar.zze.getFilesDir(), "bugreports");
        file.mkdir();
        return file;
    }

    public static /* synthetic */ File zzB(zzcas zzcasVar) {
        File file = new File(zzcasVar.zze.getCacheDir(), "bugreports");
        file.mkdir();
        return file;
    }

    public static /* synthetic */ File zzC(zzcas zzcasVar) {
        File file = new File(zzcasVar.zze.getCacheDir(), "bugreports");
        file.mkdir();
        return file;
    }

    public static final /* synthetic */ zzev zzF(zzcas zzcasVar, int i) {
        zzeu zzeuVarZza = zzev.zza();
        zzeuVarZza.zza(i);
        zzjjo zzjjoVarZzR = zzeuVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzev) zzjjoVarZzR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File zzG() {
        return (File) this.zzl.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzH(String str, zzev zzevVar, Continuation continuation) {
        String[] strArr = zzy;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("Sending Bugreport Receipt Acknowledgement status for ".concat(str), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbla zzblaVar = this.zzb;
        String strZza = zzem.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        byte[] bArrZzah = zzevVar.zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        return zzbla.zzb(zzblaVar, str, strZza, bArrZzah, null, 8, null).await(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzI(String str, String str2) {
        if (Intrinsics.areEqual(str2, zzem.zzc.zza())) {
            zzcaz zzcazVar = this.zzj;
            zzfa zzfaVarZza = zzfb.zza();
            zzfaVarZza.zza(zzcazVar.zza(str));
            zzjjo zzjjoVarZzR = zzfaVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            return ((zzfb) zzjjoVarZzR).zzah();
        }
        String[] strArr = zzy;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str3 : StringsKt.chunked("Unknown request path: ".concat(String.valueOf(str2)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb.append(str4);
                sb.append(" ");
                sb.append(str3);
                Log.w(strArr[0], sb.toString());
            }
        }
        return Result.INSTANCE.createFailure(Unit.INSTANCE);
    }

    private final void zzJ(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            zzep zzepVarZza = zzes.zzb(bArr).zza();
            Intrinsics.checkNotNullExpressionValue(zzepVarZza, "getErrorCode(...)");
            this.zzs.zzb(zzepVarZza == zzep.ERROR_CODE_ANOTHER_BUGREPORT_IN_PROGRESS ? com.google.android.libraries.wear.companion.bugreport.zza.zza : com.google.android.libraries.wear.companion.bugreport.zza.zzb);
        } catch (zzjkj e) {
            String[] strArr = zzy;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Unable to parse Bugreport Error Payload", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString(), e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzK(File file, Asset asset, boolean z, boolean z2, Continuation continuation) {
        zzcag zzcagVar;
        Object objZzc;
        if (continuation instanceof zzcag) {
            zzcagVar = (zzcag) continuation;
            int i = zzcagVar.zzf;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcagVar.zzf = i - Integer.MIN_VALUE;
            } else {
                zzcagVar = new zzcag(this, continuation);
            }
        }
        Object obj = zzcagVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcagVar.zzf;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<DataClient.GetFdForAssetResponse> fdForAsset = this.zzd.getFdForAsset(asset);
            Intrinsics.checkNotNullExpressionValue(fdForAsset, "getFdForAsset(...)");
            zzcagVar.zza = file;
            zzcagVar.zzb = z;
            zzcagVar.zzc = z2;
            zzcagVar.zzf = 1;
            objZzc = zzbiy.zzc(fdForAsset, zzcagVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = zzcagVar.zzc;
            z = zzcagVar.zzb;
            file = (File) zzcagVar.zza;
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        if (objZzc == null) {
            objZzc = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        try {
            if (Result.m4803isSuccessimpl(objZzc)) {
                InputStream inputStream = ((DataClient.GetFdForAssetResponse) objZzc).getInputStream();
                try {
                    Intrinsics.checkNotNull(inputStream);
                    File fileZzL = zzL(file, inputStream, z, z2);
                    CloseableKt.closeFinally(inputStream, null);
                    objZzc = fileZzL;
                } finally {
                }
            }
        } catch (Throwable th) {
            if (!(th instanceof Exception)) {
                throw th;
            }
            objZzc = Result.INSTANCE.createFailure(th);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl == null) {
            return (File) objZzc;
        }
        Exception exc = (Exception) objM4798errorOrNullimpl;
        String[] strArr = zzy;
        if (!Log.isLoggable(strArr[0], 5)) {
            return null;
        }
        for (String str : StringsKt.chunked("Unable to write asset data to file", (4063 - strArr[1].length()) - strArr[0].length())) {
            String str2 = strArr[1];
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
            sb.append(str2);
            sb.append(" ");
            sb.append(str);
            Log.w(strArr[0], sb.toString(), exc);
        }
        return null;
    }

    @WorkerThread
    private final File zzL(File file, InputStream inputStream, boolean z, boolean z2) throws IOException {
        OutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        try {
            if (z != z2) {
                if (z) {
                    try {
                        inputStream = new GZIPInputStream(inputStream);
                    } catch (IOException e) {
                        String[] strArr = zzy;
                        if (Log.isLoggable(strArr[0], 5)) {
                            for (String str : StringsKt.chunked("BugReportRunnable: error while writing bug report data...", (4063 - strArr[1].length()) - strArr[0].length())) {
                                String str2 = strArr[1];
                                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                                sb.append(str2);
                                sb.append(" ");
                                sb.append(str);
                                Log.w(strArr[0], sb.toString(), e);
                            }
                        }
                        file = null;
                    }
                }
                if (z2) {
                    bufferedOutputStream = new GZIPOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                }
            }
            ByteStreamsKt.copyTo$default(inputStream, bufferedOutputStream, 0, 2, null);
            try {
                inputStream.close();
                bufferedOutputStream.close();
            } catch (IOException unused) {
            }
            return file;
        } catch (Throwable th) {
            try {
                inputStream.close();
                bufferedOutputStream.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final List zzM(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String[] strArr = zzy;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Failed to open bug report directory.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.startsWith$default(name, "wearable-", false, 2, (Object) null)) {
                arrayList.add(file2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String name2 = ((File) obj).getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            if (zzO(name2) != null) {
                arrayList2.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList2) {
            String name3 = ((File) obj2).getName();
            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
            String strZzO = zzO(name3);
            Object arrayList3 = linkedHashMap.get(strZzO);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(strZzO, arrayList3);
            }
            ((List) arrayList3).add(obj2);
        }
        Set setEntrySet = linkedHashMap.entrySet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : setEntrySet) {
            if (((List) ((Map.Entry) obj3).getValue()).size() == 2) {
                arrayList4.add(obj3);
            }
        }
        List<Map.Entry> listSortedWith = CollectionsKt.sortedWith(arrayList4, new zzcai());
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Map.Entry entry : listSortedWith) {
            String name4 = ((File) ((List) entry.getValue()).get(0)).getName();
            Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
            if (StringsKt.endsWith$default(StringsKt.trim((CharSequence) name4).toString(), "png", false, 2, (Object) null)) {
                Collections.swap((List) entry.getValue(), 0, 1);
            }
            Object obj4 = ((List) entry.getValue()).get(0);
            Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
            String strZzN = zzN((File) obj4);
            Object obj5 = ((List) entry.getValue()).get(0);
            Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
            Object obj6 = ((List) entry.getValue()).get(1);
            Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
            arrayList5.add(new BugReport(strZzN, (File) obj5, (File) obj6));
        }
        return arrayList5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String zzN(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.removeSuffix(StringsKt.removePrefix(name, (CharSequence) "wearable-bugreport-"), (CharSequence) ".zip");
    }

    private final String zzO(String str) {
        Matcher matcher = Pattern.compile("\\d\\d\\d\\d-\\d\\d-\\d\\d-\\d\\d-\\d\\d-\\d\\d").matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzP(ComponentActivity componentActivity, zzbpe zzbpeVar, zzcas zzcasVar, String str, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        componentActivity.finish();
        if (activityResult.getResultCode() != -1) {
            String[] strArr = zzy;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str2 : StringsKt.chunked("Bugreport consent activity result, consent flow failed", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzbpeVar.zzb(SuccessOrFailure.FAILURE);
            return;
        }
        String[] strArr2 = zzy;
        if (Log.isLoggable(strArr2[0], 4)) {
            for (String str4 : StringsKt.chunked("Bugreport consent activity result, consent flow completed", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str5 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb2.append(str5);
                sb2.append(" ");
                sb2.append(str4);
                Log.i(strArr2[0], sb2.toString());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzcasVar.zzg), null, null, new zzcap(zzbpeVar, zzcasVar, str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzQ(Intent intent, final zzbpe zzbpeVar, final zzcas zzcasVar, final String str, final ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        try {
            registry.zza("GMS_BUGREPORT_CONSENT_KEY", activity, new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzcad
                @Override // androidx.activity.result.ActivityResultCallback
                public final /* synthetic */ void onActivityResult(Object obj) {
                    zzcas.zzP(activity, zzbpeVar, zzcasVar, str, (ActivityResult) obj);
                }
            }).launch(intent);
        } catch (ActivityNotFoundException e) {
            String[] strArr = zzy;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str2 : StringsKt.chunked("GMS on phone does not support addtl bugreport consent", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.w(strArr[0], sb.toString(), e);
                }
            }
            zzbpeVar.zzb(SuccessOrFailure.FAILURE);
        }
    }

    public static final /* synthetic */ File zzu(zzcas zzcasVar) {
        return (File) zzcasVar.zzm.getValue();
    }

    public static final /* synthetic */ String zzv(zzcas zzcasVar) {
        zzcbb zzcbbVar = zzcasVar.zzA;
        String str = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", Locale.getDefault()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final /* synthetic */ File zzx(zzcas zzcasVar) {
        return (File) zzcasVar.zzn.getValue();
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String[] strArr = zzy;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(messageEvent).length() + 24);
            Objects.toString(messageEvent);
            for (String str : StringsKt.chunked("message event received: ".concat(String.valueOf(messageEvent)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        if (Intrinsics.areEqual(zzem.zzb.zza(), messageEvent.getPath())) {
            zzJ(messageEvent.getData());
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        int type = dataEvent.getType();
        if (type != 1) {
            if (type != 2) {
                return;
            }
            String[] strArr = zzy;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("Delete event received. Ignoring.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        String path = dataEvent.getDataItem().getUri().getPath();
        if (path == null) {
            path = "";
        }
        if (StringsKt.startsWith$default(path, "/bugreport/bugreport", false, 2, (Object) null)) {
            String[] strArr2 = zzy;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str4 : StringsKt.chunked("Handling bug report data.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.i(strArr2[0], sb2.toString());
                }
            }
            DataItem dataItem = dataEvent.getDataItem();
            Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
            zzcbg.zza.zza(zzG(), 8, 604800000L);
            zzbjd zzbjdVar = this.zzc;
            zzek zzekVarZza = zzel.zza();
            zzekVarZza.zzb(zzbjdVar.zzh(dataItem));
            zzel zzelVarZza = zzekVarZza.zza();
            String host = dataItem.getUri().getHost();
            this.zzd.deleteDataItems(dataItem.getUri());
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzg), null, null, new zzcaj(this, zzelVarZza, host, null), 3, null);
            return;
        }
        if (StringsKt.startsWith$default(path, "/bugreport/screenshot", false, 2, (Object) null)) {
            String[] strArr3 = zzy;
            if (Log.isLoggable(strArr3[0], 4)) {
                for (String str6 : StringsKt.chunked("Handling screenshot data.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str7 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb3.append(str7);
                    sb3.append(" ");
                    sb3.append(str6);
                    Log.i(strArr3[0], sb3.toString());
                }
            }
            DataItem dataItem2 = dataEvent.getDataItem();
            Intrinsics.checkNotNullExpressionValue(dataItem2, "getDataItem(...)");
            zzbjd zzbjdVar2 = this.zzc;
            zzfe zzfeVarZza = zzff.zza();
            zzfeVarZza.zzb(zzbjdVar2.zzh(dataItem2));
            zzff zzffVarZza = zzfeVarZza.zza();
            this.zzd.deleteDataItems(dataItem2.getUri());
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzf.zza()), null, null, new zzcal(zzffVarZza, this, null), 3, null);
            return;
        }
        if (StringsKt.startsWith$default(path, "/bugreport/screen-recording", false, 2, (Object) null)) {
            String[] strArr4 = zzy;
            if (Log.isLoggable(strArr4[0], 4)) {
                for (String str8 : StringsKt.chunked("Handling screen recording data.", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                    String str9 = strArr4[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb4.append(str9);
                    sb4.append(" ");
                    sb4.append(str8);
                    Log.i(strArr4[0], sb4.toString());
                }
            }
            DataItem dataItem3 = dataEvent.getDataItem();
            Intrinsics.checkNotNullExpressionValue(dataItem3, "getDataItem(...)");
            zzbjd zzbjdVar3 = this.zzc;
            zzfc zzfcVarZza = zzfd.zza();
            zzfcVarZza.zzb(zzbjdVar3.zzh(dataItem3));
            zzfd zzfdVarZza = zzfcVarZza.zza();
            this.zzd.deleteDataItems(dataItem3.getUri());
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzf.zza()), null, null, new zzcak(zzfdVarZza, this, null), 3, null);
        }
    }

    public final zzbld zzc() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcbe
    public final ValueStream zzd() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcbe
    public final ValueStream zze() {
        return this.zzu;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcbe
    public final ValueStream zzf() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcbe
    public final ValueStream zzg() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcbe
    public final ValueStream zzh() {
        return this.zzx;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcbe
    public final Object zzi(Continuation continuation) {
        return BuildersKt.withContext(this.zzf.zza(), new zzcah(this, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.google.android.gms.internal.wear_companion.zzcbe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(String str, Continuation continuation) {
        zzcan zzcanVar;
        if (continuation instanceof zzcan) {
            zzcanVar = (zzcan) continuation;
            int i = zzcanVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcanVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcanVar = new zzcan(this, continuation);
            }
        }
        Object objAwait = zzcanVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcanVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            String[] strArr = zzy;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str2 : StringsKt.chunked("Requesting bugreport for ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.i(strArr[0], sb.toString());
                }
            }
            SingleValueStream singleValueStreamZzb = zzbla.zzb(this.zzb, str, "/bugreport/bugreport", null, null, 12, null);
            zzcanVar.zzc = 1;
            objAwait = singleValueStreamZzb.await(zzcanVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        this.zzo.zzb(Boxing.boxBoolean(((SuccessOrFailure) objAwait).isSuccess()));
        return objAwait;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x01f6, code lost:
    
        if (r2 != r4) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    @Override // com.google.android.gms.internal.wear_companion.zzcbe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzk(String str, Continuation continuation) {
        zzcao zzcaoVar;
        zzbpe zzbpeVar;
        String str2;
        Watch watch;
        ?? r19;
        final zzbpe zzbpeVar2;
        final String str3;
        if (continuation instanceof zzcao) {
            zzcaoVar = (zzcao) continuation;
            int i = zzcaoVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcaoVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcaoVar = new zzcao(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzcaoVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcaoVar.zzd;
        boolean z = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            String[] strArr = zzy;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str4 : StringsKt.chunked("Requesting bugreport with consent UI for ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str5 = strArr[1];
                    boolean z2 = z;
                    StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb.append(str5);
                    sb.append(" ");
                    sb.append(str4);
                    Log.i(strArr[z2 ? 1 : 0], sb.toString());
                    z = z2 ? 1 : 0;
                }
            }
            boolean z3 = z;
            zzbpeVar = new zzbpe(null);
            Watch watchByPeerId = this.zzi.getWatchByPeerId(str);
            if (watchByPeerId == null) {
                if (Log.isLoggable(strArr[z3 ? 1 : 0], 5)) {
                    for (String str6 : StringsKt.chunked("Watch object is null", (4063 - strArr[1].length()) - strArr[z3 ? 1 : 0].length())) {
                        String str7 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb2.append(str7);
                        sb2.append(" ");
                        sb2.append(str6);
                        Log.w(strArr[z3 ? 1 : 0], sb2.toString());
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
            long j = zzz;
            zzcaq zzcaqVar = new zzcaq(watchByPeerId, null);
            zzcaoVar.zze = str;
            zzcaoVar.zzf = zzbpeVar;
            zzcaoVar.zza = watchByPeerId;
            zzcaoVar.zzd = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzcaqVar, zzcaoVar);
            if (objM6363withTimeoutOrNullKLykuaI != coroutine_suspended) {
                str2 = str;
                watch = watchByPeerId;
                r19 = z3;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            watch = (Watch) zzcaoVar.zza;
            zzbpeVar = zzcaoVar.zzf;
            str2 = zzcaoVar.zze;
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            r19 = 0;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
                this.zzo.zzb(Boxing.boxBoolean(((SuccessOrFailure) objM6363withTimeoutOrNullKLykuaI).isSuccess()));
                return objM6363withTimeoutOrNullKLykuaI;
            }
            zzbpeVar2 = zzcaoVar.zzf;
            str3 = zzcaoVar.zze;
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            final Intent intent = (Intent) objM6363withTimeoutOrNullKLykuaI;
            this.zzh.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzcac
                @Override // com.google.android.gms.internal.wear_companion.zzdsv
                public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                    zzcas.zzQ(intent, zzbpeVar2, this, str3, componentActivity, zzeVar);
                }
            });
            SingleValueStream singleValueStreamZzc = zzbpeVar2.zzc();
            zzcaoVar.zze = null;
            zzcaoVar.zzf = null;
            zzcaoVar.zzd = 3;
            objM6363withTimeoutOrNullKLykuaI = singleValueStreamZzc.await(zzcaoVar);
        }
        String str8 = (String) objM6363withTimeoutOrNullKLykuaI;
        if (str8 == null) {
            String[] strArr2 = zzy;
            if (Log.isLoggable(strArr2[r19], 5)) {
                for (String str9 : StringsKt.chunked("Manufacturer name is null", (4063 - strArr2[1].length()) - strArr2[r19].length())) {
                    String str10 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                    sb3.append(str10);
                    sb3.append(" ");
                    sb3.append(str9);
                    Log.w(strArr2[r19], sb3.toString());
                }
            }
            return SuccessOrFailure.FAILURE;
        }
        String displayName = watch.getDisplayName();
        zzcaoVar.zze = str2;
        zzcaoVar.zzf = zzbpeVar;
        zzcaoVar.zza = null;
        zzcaoVar.zzd = 2;
        Intent intent2 = new Intent();
        intent2.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.wearable.bugreport.ui.BugreportConsentActivity"));
        intent2.putExtra("WEAR_PEER_ID", str2);
        intent2.putExtra("WEAR_DEVICE_NAME", displayName);
        intent2.putExtra("WEAR_OEM", str8);
        if (intent2 != coroutine_suspended) {
            zzbpeVar2 = zzbpeVar;
            objM6363withTimeoutOrNullKLykuaI = intent2;
            str3 = str2;
            final Intent intent3 = (Intent) objM6363withTimeoutOrNullKLykuaI;
            this.zzh.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzcac
                @Override // com.google.android.gms.internal.wear_companion.zzdsv
                public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                    zzcas.zzQ(intent3, zzbpeVar2, this, str3, componentActivity, zzeVar);
                }
            });
            SingleValueStream singleValueStreamZzc2 = zzbpeVar2.zzc();
            zzcaoVar.zze = null;
            zzcaoVar.zzf = null;
            zzcaoVar.zzd = 3;
            objM6363withTimeoutOrNullKLykuaI = singleValueStreamZzc2.await(zzcaoVar);
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcbe
    public final Object zzl(String str, Continuation continuation) {
        String[] strArr = zzy;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("Requesting screenshot for ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.i(strArr[0], sb.toString());
            }
        }
        return zzbla.zzb(this.zzb, str, "/bugreport/screenshot", null, null, 12, null).await(continuation);
    }
}
