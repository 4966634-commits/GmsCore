package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.OpenForTesting;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.wearable.ChannelClient;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

@OpenForTesting
/* loaded from: classes3.dex */
public final class zzcaz {
    public static final zzcau zza = new zzcau(null);
    private static final String[] zzh = zzbng.zza.zza("WearBR", "[CrossStackLogsHelper]");
    private static final long zzi;
    private final Context zzb;
    private final Set zzc;
    private final ChannelClient zzd;
    private final CoroutineDispatcher zze;
    private final File zzf;
    private final AtomicReference zzg;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzi = DurationKt.toDuration(10, DurationUnit.SECONDS);
    }

    public zzcaz(Context context, Set crossStackLoggers, ChannelClient channelClient, CoroutineDispatcher backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crossStackLoggers, "crossStackLoggers");
        Intrinsics.checkNotNullParameter(channelClient, "channelClient");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.zzb = context;
        this.zzc = crossStackLoggers;
        this.zzd = channelClient;
        this.zze = backgroundDispatcher;
        this.zzf = new File(context.getFilesDir(), "cross_stack_logs");
        this.zzg = new AtomicReference(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(2:11|(1:(1:(1:(2:16|17)(2:18|63))(3:19|54|55))(5:20|65|21|48|(3:(1:51)|54|55)(2:56|57)))(2:25|26))(1:27))(3:28|(0)|64)|30|(1:32)|33|67|(4:35|(3:37|(2:40|38)|68)|43|44)(3:45|(3:47|48|(0)(0))|64)) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0148, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0184, code lost:
    
        if (com.google.android.gms.internal.wear_companion.zzbiy.zzb(r0, r4) == r8) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x018d, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x018a A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #0 {all -> 0x0072, blocks: (B:21:0x0067, B:48:0x016b, B:56:0x018a, B:57:0x018c), top: B:65:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(String str, String str2, File file, Continuation continuation) throws Throwable {
        zzcay zzcayVar;
        File file2;
        Object objZzc;
        ChannelClient.Channel channel;
        Object objZzb;
        Object objM4798errorOrNullimpl;
        String str3 = str;
        String str4 = str2;
        if (continuation instanceof zzcay) {
            zzcayVar = (zzcay) continuation;
            int i = zzcayVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcayVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzcayVar = new zzcay(this, continuation);
            }
        }
        Object obj = zzcayVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcayVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<ChannelClient.Channel> nkmVarOpenChannel = this.zzd.openChannel(str3, str4);
            Intrinsics.checkNotNullExpressionValue(nkmVarOpenChannel, "openChannel(...)");
            zzcayVar.zza = str3;
            zzcayVar.zzf = str4;
            file2 = file;
            zzcayVar.zzb = file2;
            zzcayVar.zze = 1;
            objZzc = zzbiy.zzc(nkmVarOpenChannel, zzcayVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Unit unit = (Unit) zzcayVar.zza;
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getZza();
                return unit;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getZza();
                    return Unit.INSTANCE;
                }
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th = (Throwable) zzcayVar.zza;
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getZza();
                throw th;
            }
            channel = (ChannelClient.Channel) zzcayVar.zza;
            try {
                ResultKt.throwOnFailure(obj);
                objZzb = ((Result) obj).getZza();
                objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
                if (objM4798errorOrNullimpl == null) {
                    throw ((Exception) objM4798errorOrNullimpl);
                }
                if (channel != null) {
                    nkm<Void> nkmVarClose = this.zzd.close(channel);
                    Intrinsics.checkNotNullExpressionValue(nkmVarClose, "close(...)");
                    zzcayVar.zza = null;
                    zzcayVar.zze = 4;
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                if (channel != null) {
                    throw th;
                }
                nkm<Void> nkmVarClose2 = this.zzd.close(channel);
                Intrinsics.checkNotNullExpressionValue(nkmVarClose2, "close(...)");
                zzcayVar.zza = th;
                zzcayVar.zzf = null;
                zzcayVar.zzb = null;
                zzcayVar.zze = 5;
                if (zzbiy.zzb(nkmVarClose2, zzcayVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th;
            }
        }
        File file3 = (File) zzcayVar.zzb;
        str4 = zzcayVar.zzf;
        String str5 = (String) zzcayVar.zza;
        ResultKt.throwOnFailure(obj);
        objZzc = ((Result) obj).getZza();
        file2 = file3;
        str3 = str5;
        if (true == (objZzc instanceof com.google.android.libraries.wear.common.result.zza)) {
            objZzc = null;
        }
        ChannelClient.Channel channel2 = (ChannelClient.Channel) objZzc;
        if (channel2 != null) {
            nkm<Void> nkmVarSendFile = this.zzd.sendFile(channel2, Uri.fromFile(file2));
            Intrinsics.checkNotNullExpressionValue(nkmVarSendFile, "sendFile(...)");
            zzcayVar.zza = channel2;
            zzcayVar.zzf = null;
            zzcayVar.zzb = null;
            zzcayVar.zze = 3;
            objZzb = zzbiy.zzb(nkmVarSendFile, zzcayVar);
            if (objZzb != coroutine_suspended) {
                channel = channel2;
                objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
                if (objM4798errorOrNullimpl == null) {
                }
            }
            return coroutine_suspended;
        }
        String[] strArr = zzh;
        if (Log.isLoggable(strArr[0], 6)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 50 + String.valueOf(str4).length());
            sb.append("Failed to open channel for peerId: ");
            sb.append(str3);
            sb.append(", channelPath: ");
            sb.append(str4);
            for (String str6 : StringsKt.chunked(sb.toString(), length)) {
                String str7 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb2.append(str7);
                sb2.append(" ");
                sb2.append(str6);
                Log.e(strArr[0], sb2.toString());
            }
        }
        return Unit.INSTANCE;
    }

    public final List zza(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        if (!((Boolean) this.zzg.getAndSet(Boolean.TRUE)).booleanValue()) {
            Map mapZzb = zzb(this.zzf);
            if (mapZzb.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zzcax(this, mapZzb, peerId, null), 3, null);
            ArrayList arrayList = new ArrayList(mapZzb.size());
            Iterator it = mapZzb.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(zzc((String) ((Map.Entry) it.next()).getKey()));
            }
            return arrayList;
        }
        String[] strArr = zzh;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("File sending already in progress - not sending again.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return CollectionsKt.emptyList();
    }

    @VisibleForTesting
    public final Map zzb(File logsRootDir) {
        Intrinsics.checkNotNullParameter(logsRootDir, "logsRootDir");
        if (!logsRootDir.isDirectory()) {
            throw new IllegalArgumentException("Logs root directory is not a directory");
        }
        Sequence sequenceFilter = SequencesKt.filter(FilesKt.walk$default(logsRootDir, null, 1, null), zzcav.zza);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceFilter) {
            String string = this.zzf.toPath().relativize(((File) obj).toPath()).toString();
            String packageName = this.zzb.getPackageName();
            StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 18 + String.valueOf(string).length());
            sb.append("cross_stack_logs/");
            sb.append(packageName);
            sb.append("/");
            sb.append(string);
            linkedHashMap.put(sb.toString(), obj);
        }
        return linkedHashMap;
    }

    @VisibleForTesting
    public final String zzc(String entryName) {
        Intrinsics.checkNotNullParameter(entryName, "entryName");
        return "/bugreport/debugging_files/".concat(String.valueOf(entryName));
    }
}
