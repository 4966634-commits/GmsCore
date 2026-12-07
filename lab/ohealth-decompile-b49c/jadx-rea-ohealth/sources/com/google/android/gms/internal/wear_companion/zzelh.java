package com.google.android.gms.internal.wear_companion;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzelh {
    private static final zzelf zza = new zzelf(null);
    private static final String zzg;
    private final Context zzb;
    private final CoroutineDispatcher zzc;
    private final MessageClient zzd;
    private final CoroutineScope zze;
    private final Lazy zzf;

    static {
        String strZzb = zzbne.zzb("AvailabilityStatus");
        zzbni.zzb(strZzb);
        zzg = strZzb;
    }

    public zzelh(Context context, CoroutineDispatcher backgroundDispatcher, MessageClient messageClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(messageClient, "messageClient");
        this.zzb = context;
        this.zzc = backgroundDispatcher;
        this.zzd = messageClient;
        this.zze = CoroutineScopeKt.CoroutineScope(backgroundDispatcher);
        this.zzf = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzele
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzelh.zzd(this.zza);
            }
        });
    }

    public static /* synthetic */ AppOpsManager zzd(zzelh zzelhVar) {
        return (AppOpsManager) zzelhVar.zzb.getSystemService(AppOpsManager.class);
    }

    public final Object zza(String str, byte[] bArr, Continuation continuation) {
        int i;
        try {
            zzabh zzabhVarZzb = zzabh.zzb(bArr);
            Intrinsics.checkNotNull(zzabhVarZzb);
            if (Build.VERSION.SDK_INT < 35) {
                i = zzabe.zzb;
            } else {
                i = ((AppOpsManager) this.zzf.getValue()).noteOpNoThrow("android:media_routing_control", Process.myUid(), this.zzb.getPackageName(), null, null) == 0 ? zzabe.zzd : zzabe.zzc;
            }
            int i2 = i;
            String strZza = zzabhVarZzb.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getRequestId(...)");
            BuildersKt__Builders_commonKt.launch$default(this.zze, null, null, new zzelg(this, str, strZza, i2, null), 3, null);
            return Unit.INSTANCE;
        } catch (zzjkj e) {
            String str2 = zzg;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it = StringsKt.chunked("Failed to parse request.", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str2, it.next(), e);
                }
            }
            return Unit.INSTANCE;
        }
    }
}
