package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultCallback;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zzigr implements ActivityResultCallback {
    final /* synthetic */ ComponentActivity zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ CancellableContinuation zzc;

    public zzigr(ComponentActivity componentActivity, zziic zziicVar, CancellableContinuation cancellableContinuation) {
        this.zza = componentActivity;
        this.zzb = zziicVar;
        this.zzc = cancellableContinuation;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public final void onActivityResult(Object obj) {
        ComponentActivity componentActivity = this.zza;
        componentActivity.finish();
        List listZzaK = this.zzb.zzaK(obj);
        Iterator it = listZzaK.iterator();
        while (it.hasNext()) {
            componentActivity.getContentResolver().takePersistableUriPermission((Uri) it.next(), 1);
        }
        this.zzc.resumeWith(Result.m4889constructorimpl(listZzaK));
    }
}
