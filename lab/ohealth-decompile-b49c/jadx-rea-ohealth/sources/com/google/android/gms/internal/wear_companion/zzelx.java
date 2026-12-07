package com.google.android.gms.internal.wear_companion;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.google.android.gms.wearable.MessageClient;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzelx {
    private static final zzelo zza = new zzelo(null);
    private static final String zzh;
    private static final long zzi;
    private final Context zzb;
    private final CoroutineDispatcher zzc;
    private final MessageClient zzd;
    private final CoroutineScope zze;
    private final Lazy zzf;

    @RequiresApi(35)
    private final Flow zzg;

    static {
        String strZzb = zzbne.zzb("OpenRoutingPermission");
        zzbni.zzb(strZzb);
        zzh = strZzb;
        zzi = DurationKt.toDuration(90, DurationUnit.SECONDS);
    }

    public zzelx(Context context, CoroutineDispatcher backgroundDispatcher, MessageClient messageClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(messageClient, "messageClient");
        this.zzb = context;
        this.zzc = backgroundDispatcher;
        this.zzd = messageClient;
        this.zze = CoroutineScopeKt.CoroutineScope(backgroundDispatcher);
        this.zzf = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzelp
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzelx.zzj(this.zza);
            }
        });
        this.zzg = FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.callbackFlow(new zzels(this, null))));
    }

    public static final /* synthetic */ AppOpsManager zzh(zzelx zzelxVar) {
        return (AppOpsManager) zzelxVar.zzf.getValue();
    }

    public static /* synthetic */ AppOpsManager zzj(zzelx zzelxVar) {
        return (AppOpsManager) zzelxVar.zzb.getSystemService(AppOpsManager.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(35)
    public final Object zzk(String str, zzaay zzaayVar, long j, Continuation continuation) {
        Object objM6362withTimeoutKLykuaI = TimeoutKt.m6362withTimeoutKLykuaI(j, new zzelw(this, str, zzaayVar, null), continuation);
        return objM6362withTimeoutKLykuaI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM6362withTimeoutKLykuaI : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, byte[] bArr, Continuation continuation) {
        zzelx zzelxVar;
        if (Build.VERSION.SDK_INT < 35) {
            String str2 = zzh;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it = StringsKt.chunked("Request coming for device running Android SDK below minimum supported SDK level.", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str2, it.next());
                }
            }
            return Unit.INSTANCE;
        }
        if (bArr == null) {
            String str3 = zzh;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Invalid request.", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str3, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        try {
            zzaay zzaayVarZzd = zzaay.zzd(bArr);
            Intrinsics.checkNotNull(zzaayVarZzd);
            if (zzaayVarZzd.zzb()) {
                zzjiq zzjiqVarZzc = zzaayVarZzd.zzc();
                Intrinsics.checkNotNullExpressionValue(zzjiqVarZzc, "getPermissionUpdateResponseWindow(...)");
                Duration.Companion companion = Duration.INSTANCE;
                long jM6242plusLRDsOJo = Duration.m6242plusLRDsOJo(DurationKt.toDuration(zzjiqVarZzc.zzc(), DurationUnit.SECONDS), DurationKt.toDuration(zzjiqVarZzc.zzd(), DurationUnit.NANOSECONDS));
                if (Duration.m6212compareToLRDsOJo(jM6242plusLRDsOJo, Duration.INSTANCE.m6304getZEROUwyO8pc()) > 0) {
                    zzelxVar = this;
                    BuildersKt__Builders_commonKt.launch$default(this.zze, null, null, new zzelt(zzelxVar, str, zzaayVarZzd, jM6242plusLRDsOJo, null), 3, null);
                } else {
                    zzelxVar = this;
                }
            }
            Context context = zzelxVar.zzb;
            Intent intent = new Intent("android.settings.REQUEST_MEDIA_ROUTING_CONTROL");
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            intent.setFlags(268468224);
            context.startActivity(intent);
            return Unit.INSTANCE;
        } catch (zzjkj e) {
            String str4 = zzh;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it3 = StringsKt.chunked("InvalidProtocolBufferException while parsing request.", 4064 - str4.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str4, it3.next(), e);
                }
            }
            return Unit.INSTANCE;
        }
    }
}
