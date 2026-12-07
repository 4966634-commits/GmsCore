package com.google.android.gms.internal.wear_companion;

import android.content.ContentResolver;
import android.net.Uri;
import android.telecom.Call;
import com.google.android.libraries.wear.companion.init.configuration.CallBridgingConfiguration;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
public final class zzcfi implements zzcej {
    public static final zzcfe zza = new zzcfe(null);
    private static final long zzd;
    private static final String[] zze;
    private final CallBridgingConfiguration zzb;
    private final zzbmh zzc;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzd = DurationKt.toDuration(100, DurationUnit.MILLISECONDS);
        zze = new String[]{"display_name", "type", "label"};
    }

    public zzcfi(CallBridgingConfiguration callBridgingConfiguration, zzbmh ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(callBridgingConfiguration, "callBridgingConfiguration");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.zzb = callBridgingConfiguration;
        this.zzc = ioCoroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcej
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Call call, ContentResolver contentResolver, Continuation continuation) {
        zzcfg zzcfgVar;
        Call.Details details;
        Uri handle;
        String schemeSpecificPart;
        if (continuation instanceof zzcfg) {
            zzcfgVar = (zzcfg) continuation;
            int i = zzcfgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcfgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcfgVar = new zzcfg(this, continuation);
            }
        }
        Object objM6362withTimeoutKLykuaI = zzcfgVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcfgVar.zzc;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objM6362withTimeoutKLykuaI);
                if (!this.zzb.getContactLookupEnabled() || (details = call.getDetails()) == null || (handle = details.getHandle()) == null || (schemeSpecificPart = handle.getSchemeSpecificPart()) == null) {
                    return zzcef.zza;
                }
                long j = zzd;
                zzcfh zzcfhVar = new zzcfh(this, schemeSpecificPart, contentResolver, null);
                zzcfgVar.zzc = 1;
                objM6362withTimeoutKLykuaI = TimeoutKt.m6362withTimeoutKLykuaI(j, zzcfhVar, zzcfgVar);
                if (objM6362withTimeoutKLykuaI == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objM6362withTimeoutKLykuaI);
            }
            return (zzceh) objM6362withTimeoutKLykuaI;
        } catch (TimeoutCancellationException unused) {
            return zzcef.zza;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcej
    public final zzcee zzb() {
        boolean contactLookupEnabled = this.zzb.getContactLookupEnabled();
        return new zzcee(contactLookupEnabled, contactLookupEnabled ? zzcei.zza : zzcei.zzc);
    }
}
