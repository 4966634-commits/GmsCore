package com.google.android.gms.smartdevice.directtransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public class DirectTransferOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DirectTransferOptions> CREATOR = new zzc();
    public static final int FLOW_TYPE_SOURCE_CHALLENGE = 1;
    public static final int FLOW_TYPE_TARGET_CHALLENGE = 2;
    private final int zza;

    public static class Builder {
        private int zza;

        @NonNull
        public DirectTransferOptions build() {
            return new DirectTransferOptions(this.zza);
        }

        @NonNull
        public Builder setFlowType(int i) {
            this.zza = i;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FlowType {
    }

    public DirectTransferOptions(int i) {
        this.zza = i;
    }

    public int getFlowType() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, getFlowType());
        xoh.b(parcel, iA);
    }
}
