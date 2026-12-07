package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenConfigurationState;
import java.util.Iterator;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzdte extends zzbld {
    final /* synthetic */ String zza;
    final /* synthetic */ Function1 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdte(String str, Function1 function1, CoroutineDispatcher coroutineDispatcher) {
        super(coroutineDispatcher);
        this.zza = str;
        this.zzb = function1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbld
    public final Object zzb(String str, String str2, byte[] bArr, Continuation continuation) {
        LockScreenConfigurationState lockScreenConfigurationState;
        if (!Intrinsics.areEqual(this.zza, str)) {
            String str3 = this.zza;
            String str4 = zzdtq.zza;
            if (Log.isLoggable(str4, 5)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 42 + String.valueOf(str3).length());
                sb.append("Received update from a different node ");
                sb.append(str);
                sb.append(" != ");
                sb.append(str3);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str4.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str4, it.next());
                }
            }
            return Result.INSTANCE.createFailure(Unit.INSTANCE);
        }
        try {
            com.google.android.clockwork.api.common.settings.zzba zzbaVarZzb = com.google.android.clockwork.api.common.settings.zzba.zzb(bArr);
            Intrinsics.checkNotNullExpressionValue(zzbaVarZzb, "parseFrom(...)");
            String str5 = zzdtq.zza;
            if (Log.isLoggable(str5, 4)) {
                com.google.android.clockwork.api.common.settings.zzaz zzazVarZza = zzbaVarZzb.zza();
                new StringBuilder(String.valueOf(zzazVarZza).length() + 40);
                Objects.toString(zzazVarZza);
                Iterator<String> it2 = StringsKt.chunked("Received configuration started request: ".concat(String.valueOf(zzazVarZza)), 4064 - str5.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str5, it2.next());
                }
            }
            int i = zzdtd.zza[zzbaVarZzb.zza().ordinal()];
            if (i == 1) {
                lockScreenConfigurationState = LockScreenConfigurationState.ERROR;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                lockScreenConfigurationState = LockScreenConfigurationState.CONFIGURING_NEW_LOCK_ON_WATCH;
            }
            this.zzb.invoke(lockScreenConfigurationState);
            com.google.android.clockwork.api.common.settings.zzbd zzbdVarZza = com.google.android.clockwork.api.common.settings.zzbd.zza();
            Intrinsics.checkNotNullExpressionValue(zzbdVarZza, "getDefaultInstance(...)");
            return zzbdVarZza.zzah();
        } catch (zzjkj e) {
            String str6 = zzdtq.zza;
            if (Log.isLoggable(str6, 5)) {
                Iterator<String> it3 = StringsKt.chunked("failed parsing response", 4064 - str6.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str6, it3.next(), e);
                }
            }
            this.zzb.invoke(LockScreenConfigurationState.ERROR);
            return Result.INSTANCE.createFailure(Unit.INSTANCE);
        }
    }
}
