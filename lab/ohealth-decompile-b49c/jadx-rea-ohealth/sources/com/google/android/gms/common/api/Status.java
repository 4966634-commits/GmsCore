package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ej3;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.nar;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.zoe;

/* loaded from: classes3.dex */
public final class Status extends AbstractSafeParcelable implements p2h, ReflectedParcelable {
    private final int zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final PendingIntent zzc;

    @Nullable
    private final ConnectionResult zzd;

    @NonNull
    public static final Status RESULT_SUCCESS_CACHE = new Status(-1);

    @NonNull
    public static final Status RESULT_SUCCESS = new Status(0);

    @NonNull
    public static final Status RESULT_INTERRUPTED = new Status(14);

    @NonNull
    public static final Status RESULT_INTERNAL_ERROR = new Status(8);

    @NonNull
    public static final Status RESULT_TIMEOUT = new Status(15);

    @NonNull
    public static final Status RESULT_CANCELED = new Status(16);

    @NonNull
    public static final Status RESULT_API_NOT_CONNECTED = new Status(17);

    @NonNull
    public static final Status RESULT_DEAD_CLIENT = new Status(18);

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = new nar();

    public Status(int i, @Nullable String str, @Nullable PendingIntent pendingIntent, @Nullable ConnectionResult connectionResult) {
        this.zza = i;
        this.zzb = str;
        this.zzc = pendingIntent;
        this.zzd = connectionResult;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.zza == status.zza && icd.a(this.zzb, status.zzb) && icd.a(this.zzc, status.zzc) && icd.a(this.zzd, status.zzd);
    }

    @Nullable
    public ConnectionResult getConnectionResult() {
        return this.zzd;
    }

    @Nullable
    public PendingIntent getResolution() {
        return this.zzc;
    }

    @Override // com.oplus.aiunit.vision.p2h
    @NonNull
    public Status getStatus() {
        return this;
    }

    public int getStatusCode() {
        return this.zza;
    }

    @Nullable
    public String getStatusMessage() {
        return this.zzb;
    }

    public boolean hasResolution() {
        return this.zzc != null;
    }

    public int hashCode() {
        return icd.b(Integer.valueOf(this.zza), this.zzb, this.zzc, this.zzd);
    }

    public boolean isCanceled() {
        return this.zza == 16;
    }

    public boolean isInterrupted() {
        return this.zza == 14;
    }

    public boolean isSuccess() {
        return this.zza <= 0;
    }

    public void startResolutionForResult(@NonNull Activity activity, int i) throws IntentSender.SendIntentException {
        if (hasResolution()) {
            Bundle bundle = zoe.j() ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            PendingIntent pendingIntent = this.zzc;
            ise.l(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0, bundle);
        }
    }

    @NonNull
    public String toString() {
        icd.a aVarC = icd.c(this);
        aVarC.a("statusCode", zza());
        aVarC.a("resolution", this.zzc);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, getStatusCode());
        xoh.H(parcel, 2, getStatusMessage(), false);
        xoh.F(parcel, 3, this.zzc, i, false);
        xoh.F(parcel, 4, getConnectionResult(), i, false);
        xoh.b(parcel, iA);
    }

    @NonNull
    public final String zza() {
        String str = this.zzb;
        return str != null ? str : ej3.getStatusCodeString(this.zza);
    }

    public Status(int i) {
        this(i, (String) null);
    }

    public Status(@NonNull ConnectionResult connectionResult, @NonNull String str) {
        this(connectionResult, str, 17);
    }

    public Status(int i, @Nullable String str) {
        this(i, str, (PendingIntent) null);
    }

    @Deprecated
    public Status(@NonNull ConnectionResult connectionResult, @NonNull String str, int i) {
        this(i, str, connectionResult.getResolution(), connectionResult);
    }

    public Status(int i, @Nullable String str, @Nullable PendingIntent pendingIntent) {
        this(i, str, pendingIntent, null);
    }

    public void startResolutionForResult(@NonNull ActivityResultLauncher<IntentSenderRequest> activityResultLauncher) {
        if (hasResolution()) {
            PendingIntent pendingIntent = this.zzc;
            ise.l(pendingIntent);
            activityResultLauncher.launch(new IntentSenderRequest.Builder(pendingIntent.getIntentSender()).build());
        }
    }
}
