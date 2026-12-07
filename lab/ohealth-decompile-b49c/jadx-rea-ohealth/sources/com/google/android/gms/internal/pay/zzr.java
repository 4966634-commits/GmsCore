package com.google.android.gms.internal.pay;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class zzr extends zzq {
    private final WeakReference zza;
    private final int zzb;

    public zzr(Activity activity, int i) {
        this.zza = new WeakReference(activity);
        this.zzb = i;
    }

    @Override // com.google.android.gms.internal.pay.zzq, com.google.android.gms.internal.pay.zzf
    public final void zzg(Status status) throws PendingIntent.CanceledException {
        Activity activity = (Activity) this.zza.get();
        if (activity == null) {
            Log.d("PayClientImpl", "Ignoring onPendingIntent, Activity is gone");
            return;
        }
        if (status.hasResolution()) {
            try {
                status.startResolutionForResult(activity, this.zzb);
                return;
            } catch (IntentSender.SendIntentException e) {
                Log.w("PayClientImpl", "Exception starting pending intent", e);
            }
        }
        PendingIntent pendingIntentCreatePendingResult = activity.createPendingResult(this.zzb, new Intent(), 1073741824);
        if (pendingIntentCreatePendingResult == null) {
            Log.w("PayClientImpl", "Null pending result returned for onPendingIntent");
            return;
        }
        try {
            pendingIntentCreatePendingResult.send(status.isSuccess() ? -1 : status.getStatusCode());
        } catch (PendingIntent.CanceledException e2) {
            Log.w("PayClientImpl", "Exception setting pending result", e2);
        }
    }
}
