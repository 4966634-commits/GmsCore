package com.google.android.gms.smartdevice.quickstart;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class AccountTransferOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountTransferOptions> CREATOR = new zza();

    @Nullable
    private final Intent zza;
    private final boolean zzb;

    public AccountTransferOptions() {
        this(null, false);
    }

    public boolean challengeOnTarget() {
        return this.zzb;
    }

    @Nullable
    public Intent getPostTransferAction() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getPostTransferAction(), i, false);
        xoh.g(parcel, 2, challengeOnTarget());
        xoh.b(parcel, iA);
    }

    public AccountTransferOptions(@Nullable Intent intent, boolean z) {
        this.zza = intent;
        this.zzb = z;
    }
}
