package com.google.android.libraries.wear.companion.locale.impl;

import android.content.Context;
import android.util.Log;
import androidx.core.os.ConfigurationCompat;
import com.google.android.clockwork.api.common.settings.zzcc;
import com.google.android.clockwork.api.common.settings.zzce;
import com.google.android.clockwork.api.common.settings.zzcf;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdsy;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzk implements zzdsy {
    public static final zzi zza = new zzi(null);
    private static final String zzd;
    private final Context zzb;
    private final a zzc;

    static {
        String strZzb = zzbne.zzb("LocaleUpdater");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzk(Context context, a settingManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zzb = context;
        this.zzc = settingManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzdsy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zzj zzjVar;
        String languageTags;
        Object objAwait;
        String str;
        String str2;
        if (continuation instanceof zzj) {
            zzjVar = (zzj) continuation;
            int i = zzjVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzjVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzjVar = new zzj(this, continuation);
            }
        }
        Object obj = zzjVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzjVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            languageTags = ConfigurationCompat.getLocales(this.zzb.getResources().getConfiguration()).toLanguageTags();
            Intrinsics.checkNotNullExpressionValue(languageTags, "toLanguageTags(...)");
            a aVar = this.zzc;
            SharedSetting SETTING_SUPPORTED_LOCALES = zzcc.zza;
            Intrinsics.checkNotNullExpressionValue(SETTING_SUPPORTED_LOCALES, "SETTING_SUPPORTED_LOCALES");
            SingleValueStream singleValueStreamZzb = aVar.zzb(SETTING_SUPPORTED_LOCALES);
            zzjVar.zzd = languageTags;
            zzjVar.zzc = 1;
            objAwait = singleValueStreamZzb.await(zzjVar);
            if (objAwait != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzjVar.zzd;
            ResultKt.throwOnFailure(obj);
            SuccessOrFailure successOrFailure = (SuccessOrFailure) obj;
            str2 = zzd;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 31 + String.valueOf(successOrFailure).length());
                sb.append("Locales updated to: ");
                sb.append(str);
                sb.append(", success: ");
                sb.append(successOrFailure);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            return Unit.INSTANCE;
        }
        String str3 = zzjVar.zzd;
        ResultKt.throwOnFailure(obj);
        objAwait = obj;
        languageTags = str3;
        zzcf zzcfVar = (zzcf) ((SettingResult) objAwait).getValue();
        if (Intrinsics.areEqual(zzcfVar != null ? zzcfVar.zza() : null, languageTags)) {
            String str4 = zzd;
            if (Log.isLoggable(str4, 3)) {
                Iterator<String> it2 = StringsKt.chunked("Skipping locale update, already up to-date: ".concat(String.valueOf(languageTags)), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str4, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        a aVar2 = this.zzc;
        SharedSetting SETTING_SUPPORTED_LOCALES2 = zzcc.zza;
        Intrinsics.checkNotNullExpressionValue(SETTING_SUPPORTED_LOCALES2, "SETTING_SUPPORTED_LOCALES");
        zzce zzceVarZzc = zzcf.zzc();
        zzceVarZzc.zza(languageTags);
        SingleValueStream singleValueStreamZza = aVar2.zza(SETTING_SUPPORTED_LOCALES2, zzceVarZzc.zzR());
        zzjVar.zzd = languageTags;
        zzjVar.zzc = 2;
        Object objAwait2 = singleValueStreamZza.await(zzjVar);
        if (objAwait2 != coroutine_suspended) {
            String str5 = languageTags;
            obj = objAwait2;
            str = str5;
            SuccessOrFailure successOrFailure2 = (SuccessOrFailure) obj;
            str2 = zzd;
            if (Log.isLoggable(str2, 4)) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
