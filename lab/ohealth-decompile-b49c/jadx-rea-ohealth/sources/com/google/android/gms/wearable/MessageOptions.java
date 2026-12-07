package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

@zzv
/* loaded from: classes3.dex */
public class MessageOptions extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<MessageOptions> CREATOR = new zzr();

    @zzv
    public static final int MESSAGE_PRIORITY_HIGH = 1;

    @zzv
    public static final int MESSAGE_PRIORITY_LOW = 0;
    private final int zza;

    @zzv
    public MessageOptions(int i) {
        this.zza = i;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof MessageOptions) && this.zza == ((MessageOptions) obj).zza;
    }

    @zzv
    public int getPriority() {
        return this.zza;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza));
    }

    @NonNull
    @zzv
    public String toString() {
        return "MessageOptions[ priority=" + this.zza + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, getPriority());
        xoh.b(parcel, iA);
    }
}
