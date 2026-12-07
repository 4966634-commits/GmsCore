package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
public final class zzcza {
    public static final /* synthetic */ int zza = 0;
    private static final zzcyx zzb = new zzcyx(null);
    private static final String zzf;
    private final zzcta zzc;
    private final zzbla zzd;
    private final WatchApi zze;

    static {
        String strZzb = zzbne.zzb("DetachManager");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    public zzcza(zzcta companionDeviceManagerWrapper, zzbla messageClientSender, WatchApi watchApi) {
        Intrinsics.checkNotNullParameter(companionDeviceManagerWrapper, "companionDeviceManagerWrapper");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        this.zzc = companionDeviceManagerWrapper;
        this.zzd = messageClientSender;
        this.zze = watchApi;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, long j, Function1 function1, Continuation continuation) {
        zzcyy zzcyyVar;
        if (continuation instanceof zzcyy) {
            zzcyyVar = (zzcyy) continuation;
            int i = zzcyyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcyyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcyyVar = new zzcyy(this, continuation);
            }
        }
        zzcyy zzcyyVar2 = zzcyyVar;
        Object obj = zzcyyVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcyyVar2.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        Watch watchByPeerId = this.zze.getWatchByPeerId(str);
        if (watchByPeerId != null) {
            zzcyyVar2.zzc = 1;
            Object objZzb = zzb(watchByPeerId, j, function1, zzcyyVar2);
            return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
        }
        String str2 = zzf;
        if (Log.isLoggable(str2, 5)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 28);
            sb.append("No watch with peer id ");
            sb.append(str);
            sb.append(" found");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.w(str2, it.next());
            }
        }
        return Result.INSTANCE.createFailure(new IllegalArgumentException("Invalid watch: ".concat(String.valueOf(str))));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Watch watch, long j, Function1 function1, Continuation continuation) {
        zzcyz zzcyzVar;
        int i;
        Watch watch2;
        Object zza2;
        Function1 function12;
        Watch watch3;
        if (continuation instanceof zzcyz) {
            zzcyzVar = (zzcyz) continuation;
            int i2 = zzcyzVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzcyzVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzcyzVar = new zzcyz(this, continuation);
            }
        }
        zzcyz zzcyzVar2 = zzcyzVar;
        Object obj = zzcyzVar2.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzcyzVar2.zze;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = zzf;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                String peerId = watch.getPeerId();
                String strM6253toStringimpl = Duration.m6253toStringimpl(j);
                StringBuilder sb = new StringBuilder(String.valueOf(peerId).length() + 41 + String.valueOf(strM6253toStringimpl).length());
                sb.append("Sending detach message to ");
                sb.append(peerId);
                sb.append(" with timeout: ");
                sb.append(strM6253toStringimpl);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            zzbla zzblaVar = this.zzd;
            i = 4;
            String peerId2 = watch.getPeerId();
            String strZza = zzagx.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzcyzVar2.zza = watch;
            zzcyzVar2.zzb = function1;
            zzcyzVar2.zze = 1;
            Object objZzb = zzciz.zzb(zzblaVar, peerId2, strZza, null, 0, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, j, zzcyzVar2, 60, null);
            if (objZzb != coroutine_suspended) {
                watch2 = watch;
                zza2 = objZzb;
                function12 = function1;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            watch3 = (Watch) zzcyzVar2.zza;
            ResultKt.throwOnFailure(obj);
            watch3.disableConnection();
            zzcta zzctaVar = this.zzc;
            String str2 = watch3.getMacAddress().get();
            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
            zzctaVar.zzi(str2);
            this.zze.refreshPairedWatches();
            return Unit.INSTANCE;
        }
        function12 = (Function1) zzcyzVar2.zzb;
        watch2 = (Watch) zzcyzVar2.zza;
        ResultKt.throwOnFailure(obj);
        zza2 = ((Result) obj).getZza();
        i = 4;
        if (!Result.m4803isSuccessimpl(zza2)) {
            return zza2;
        }
        String str3 = zzf;
        if (Log.isLoggable(str3, i)) {
            Iterator<String> it2 = StringsKt.chunked("Successfully sent detach request, updating connection and refreshing watch list", 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str3, it2.next());
            }
        }
        zzcyzVar2.zza = watch2;
        zzcyzVar2.zzb = null;
        zzcyzVar2.zze = 2;
        if (function12.invoke(zzcyzVar2) != coroutine_suspended) {
            watch3 = watch2;
            watch3.disableConnection();
            zzcta zzctaVar2 = this.zzc;
            String str22 = watch3.getMacAddress().get();
            Intrinsics.checkNotNullExpressionValue(str22, "get(...)");
            zzctaVar2.zzi(str22);
            this.zze.refreshPairedWatches();
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
