package com.google.android.gms.internal.wear_companion;

import android.companion.CompanionDeviceManager;
import android.content.IntentSender;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;

/* loaded from: classes3.dex */
public final class zzcsr extends CompanionDeviceManager.Callback {
    final /* synthetic */ CompletableDeferred zza;

    public zzcsr(CompletableDeferred completableDeferred) {
        this.zza = completableDeferred;
    }

    @Override // android.companion.CompanionDeviceManager.Callback
    public final void onDeviceFound(IntentSender chooserLauncher) {
        Intrinsics.checkNotNullParameter(chooserLauncher, "chooserLauncher");
        this.zza.complete(Result.m4794boximpl(chooserLauncher));
    }

    @Override // android.companion.CompanionDeviceManager.Callback
    public final void onFailure(CharSequence charSequence) {
        String[] strArr = zzcsw.zzj;
        if (Log.isLoggable(strArr[0], 5)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(charSequence).length() + 23);
            Objects.toString(charSequence);
            for (String str : StringsKt.chunked("Failed to find device: ".concat(String.valueOf(charSequence)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
        this.zza.complete(Result.m4794boximpl(Result.INSTANCE.createFailure(Unit.INSTANCE)));
    }
}
