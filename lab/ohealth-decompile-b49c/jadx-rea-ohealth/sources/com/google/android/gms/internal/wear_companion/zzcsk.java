package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableJob;

/* loaded from: classes3.dex */
public final class zzcsk extends OnBackPressedCallback {
    final /* synthetic */ Ref.BooleanRef zza;
    final /* synthetic */ CompletableJob zzb;
    final /* synthetic */ ComponentActivity zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcsk(Ref.BooleanRef booleanRef, CompletableJob completableJob, zzbpe zzbpeVar, ComponentActivity componentActivity) {
        super(true);
        this.zza = booleanRef;
        this.zzb = completableJob;
        this.zzd = zzbpeVar;
        this.zzc = componentActivity;
    }

    @Override // androidx.activity.OnBackPressedCallback
    public final void handleOnBackPressed() {
        String[] strArr = zzcsw.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Handling back event, canceling discovery", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzcsw.zzs(this.zza, this.zzb, this.zzd, this.zzc);
    }
}
