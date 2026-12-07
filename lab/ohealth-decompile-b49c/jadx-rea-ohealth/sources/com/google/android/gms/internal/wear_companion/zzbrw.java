package com.google.android.gms.internal.wear_companion;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.smartdevice.d2d.AccountTransferResult;
import com.google.android.gms.smartdevice.d2d.DirectTransferListener;
import com.google.android.gms.smartdevice.d2d.SmartDeviceD2DStatusCodes;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbrw implements DirectTransferListener {
    final /* synthetic */ zzbse zza;

    public zzbrw(zzbse zzbseVar) {
        this.zza = zzbseVar;
    }

    @Override // com.google.android.gms.smartdevice.d2d.DirectTransferListener
    public final void onCompleted(List results) {
        Intrinsics.checkNotNullParameter(results, "results");
        String str = zzbsf.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("DirectTransfer- onCompleted", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbpg zzbpgVar = null;
        if (results.isEmpty()) {
            zzbpg zzbpgVar2 = this.zza.zzr;
            if (zzbpgVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resultValueStreamSourceImpl");
            } else {
                zzbpgVar = zzbpgVar2;
            }
            zzbpgVar.zzb(new com.google.android.libraries.wear.companion.accounts.internal.zzh(SmartDeviceD2DStatusCodes.USER_BOOTSTRAP_SKIPPED, "Bootstrap skipped by user."));
            return;
        }
        List list = results;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((AccountTransferResult) it2.next()).getResult() == 1) {
                    zzbse zzbseVar = this.zza;
                    zzbpg zzbpgVar3 = zzbseVar.zzr;
                    if (zzbpgVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resultValueStreamSourceImpl");
                    } else {
                        zzbpgVar = zzbpgVar3;
                    }
                    zzbpgVar.zzb(new com.google.android.libraries.wear.companion.accounts.internal.zzi(zzbseVar.zzg(results)));
                    return;
                }
            }
        }
        String str2 = zzbsf.zza;
        if (Log.isLoggable(str2, 5)) {
            Iterator<String> it3 = StringsKt.chunked("Did not receive any successful results from account transfer", 4064 - str2.length()).iterator();
            while (it3.hasNext()) {
                Log.w(str2, it3.next());
            }
        }
        zzbpg zzbpgVar4 = this.zza.zzr;
        if (zzbpgVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resultValueStreamSourceImpl");
            zzbpgVar4 = null;
        }
        zzbpgVar4.zzb(new com.google.android.libraries.wear.companion.accounts.internal.zzh(((AccountTransferResult) results.get(0)).getResult(), null));
    }

    @Override // com.google.android.gms.smartdevice.d2d.DirectTransferListener
    public final void onError(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        String str = zzbsf.zza;
        if (Log.isLoggable(str, 6)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27 + String.valueOf(errorMessage).length());
            sb.append("DirectTransfer- onError: ");
            sb.append(i);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(errorMessage);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
        zzbpg zzbpgVar = this.zza.zzr;
        if (zzbpgVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resultValueStreamSourceImpl");
            zzbpgVar = null;
        }
        zzbpgVar.zzb(new com.google.android.libraries.wear.companion.accounts.internal.zzh(i, errorMessage));
    }

    @Override // com.google.android.gms.smartdevice.d2d.DirectTransferListener
    public final void onShowUi(PendingIntent intent) throws PendingIntent.CanceledException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str = zzbsf.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("DirectTransfer- onShowUi", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        try {
            if (Build.VERSION.SDK_INT < 34) {
                intent.send();
                return;
            }
            ActivityOptions pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
            Intrinsics.checkNotNullExpressionValue(pendingIntentBackgroundActivityStartMode, "setPendingIntentBackgroundActivityStartMode(...)");
            intent.send(pendingIntentBackgroundActivityStartMode.toBundle());
        } catch (PendingIntent.CanceledException e) {
            String str2 = zzbsf.zza;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it2 = StringsKt.chunked("could not send show UI intent", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next(), e);
                }
            }
        }
    }
}
