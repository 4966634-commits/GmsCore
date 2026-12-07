package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;
import com.google.android.libraries.wear.companion.accounts.SupervisedAccount;
import com.google.android.libraries.wear.companion.accounts.TransferredAccount;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcwx {
    public static final /* synthetic */ int zza = 0;
    private static final String zzb;

    static {
        String strZzb = zzbne.zzb("ConsentUtils");
        zzbni.zzb(strZzb);
        zzb = strZzb;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x009a, code lost:
    
        if (r9 != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zza(zzfld zzfldVar, Continuation continuation) {
        zzcww zzcwwVar;
        if (continuation instanceof zzcww) {
            zzcwwVar = (zzcww) continuation;
            int i = zzcwwVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcwwVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcwwVar = new zzcww(continuation);
            }
        }
        Object objZzc = zzcwwVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcwwVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            zzcwwVar.zza = zzfldVar;
            zzcwwVar.zzc = 1;
            objZzc = zzfldVar.zzc(zzcwwVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
            boolean zBooleanValue = ((Boolean) objZzc).booleanValue();
            String str = zzb;
            if (Log.isLoggable(str, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(zBooleanValue).length() + 35);
                sb.append("Cloud sync setting enabled result: ");
                sb.append(zBooleanValue);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            return Unit.INSTANCE;
        }
        zzfldVar = (zzfld) zzcwwVar.zza;
        ResultKt.throwOnFailure(objZzc);
        boolean zBooleanValue2 = ((Boolean) objZzc).booleanValue();
        String str2 = zzb;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(zBooleanValue2).length() + 26);
            sb2.append("Cloud sync opt-in result: ");
            sb2.append(zBooleanValue2);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzcwwVar.zza = null;
        zzcwwVar.zzc = 2;
        objZzc = zzfldVar.zzg(true, zzcwwVar);
    }

    public static final Intent zzb(boolean z, StyleConfiguration style, zzgzz setupState, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(zzd(z), "com.google.android.gms.wearable.consent.TermsOfServiceActivity"));
        ThemeConfiguration theme = style.getTheme();
        if (theme != null) {
            intent.putExtra("theme", theme.toString());
        }
        if (style.getDynamicColorEnabled() != null) {
            intent.putExtra("is_dynamic_color_enabled", style.getDynamicColorEnabled());
        }
        intent.putExtra("is_le_device", z);
        if (com.google.android.libraries.wear.companion.setup.model.zzb.zza(setupState.getConnectionUserType())) {
            intent.putExtra("terms_context", 1);
        } else {
            intent.putExtra("terms_context", 0);
        }
        zzf(intent, featureFlags, setupState);
        zzhxk zzhxkVarZzd = setupState.zzd();
        zzg(intent, zzhxkVarZzd != null ? zzhxkVarZzd.getPeerId() : null, true, z, featureFlags);
        return intent;
    }

    public static final Intent zzc(boolean z, StyleConfiguration style, zzdrl featureFlags, String str, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(zzd(z), "com.google.android.gms.wearable.consent.PrivacySettingsActivity"));
        ThemeConfiguration theme = style.getTheme();
        if (theme != null) {
            intent.putExtra("theme", theme.toString());
        }
        if (style.getDynamicColorEnabled() != null) {
            intent.putExtra("is_dynamic_color_enabled", style.getDynamicColorEnabled());
        }
        intent.putExtra("is_le_device", z);
        intent.putExtra("is_watch_supervised", z3);
        zzg(intent, str, z2, z, featureFlags);
        return intent;
    }

    private static final String zzd(boolean z) {
        return true != z ? "com.google.android.gms" : "com.google.android.wearable.app.cn";
    }

    private static final boolean zze(String str) {
        String str2 = zzb;
        if (!Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            return false;
        }
        Iterator<String> it = StringsKt.chunked("Not adding backup extras to terms of service Intent: ".concat(str), 4064 - str2.length()).iterator();
        while (it.hasNext()) {
            Log.d(str2, it.next());
        }
        return false;
    }

    private static final void zzf(Intent intent, zzdrl zzdrlVar, zzgzz zzgzzVar) {
        Account account;
        if (zzh(zzdrlVar, zzgzzVar)) {
            String str = zzb;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("Adding backup extras to terms of service Intent", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            intent.putExtra("show_backup_consent", true);
            zzhxk zzhxkVarZzd = zzgzzVar.zzd();
            String str2 = null;
            intent.putExtra("watch_peer_id", zzhxkVarZzd != null ? zzhxkVarZzd.getPeerId() : null);
            TransferredAccount transferredAccount = (TransferredAccount) CollectionsKt.firstOrNull(zzgzzVar.zzl());
            if (transferredAccount != null && (account = transferredAccount.getAccount()) != null) {
                str2 = account.name;
            }
            intent.putExtra("account_name", str2);
        }
    }

    private static final void zzg(Intent intent, String str, boolean z, boolean z2, zzdrl zzdrlVar) {
        if (str == null) {
            String str2 = zzb;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it = StringsKt.chunked("Watch's nodeId is not provided, skipping watch extras", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str2, it.next());
                }
                return;
            }
            return;
        }
        intent.putExtra("watch_peer_id", str);
        intent.putExtra("is_watch_connected", z);
        if (z2) {
            String str3 = zzb;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it2 = StringsKt.chunked("ConsentsPerWatch is not enabled", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str3, it2.next());
                }
                return;
            }
            return;
        }
        String str4 = zzb;
        if (Log.isLoggable(str4, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it3 = StringsKt.chunked("Adding ConsentsPerWatch extra", 4064 - str4.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str4, it3.next());
            }
        }
        intent.putExtra("use_consent_per_watch", true);
    }

    private static final boolean zzh(zzdrl zzdrlVar, zzgzz zzgzzVar) {
        if (zzgzzVar.zzd() == null) {
            zze("Watch not paired");
            return false;
        }
        if (!zzgzzVar.zzX().contains(zzakr.ENABLE_BACKUP_IN_SETUP_SUPPORTED)) {
            zze("Watch has no enable backup in setup capability");
            return false;
        }
        if (zzgzzVar.zzl().isEmpty()) {
            zze("No Google account transferred");
            return false;
        }
        if (!(CollectionsKt.first(zzgzzVar.zzl()) instanceof SupervisedAccount)) {
            return true;
        }
        zze("Google account on watch is supervised, not eligible for backup");
        return false;
    }
}
