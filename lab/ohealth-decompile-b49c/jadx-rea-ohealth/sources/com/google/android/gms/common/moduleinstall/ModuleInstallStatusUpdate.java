package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.keq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new keq();
    private final int zaa;
    private final int zab;

    @Nullable
    private final Long zac;

    @Nullable
    private final Long zad;
    private final int zae;

    @Nullable
    private final a zaf;

    public static class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            ise.p(j2);
            this.a = j;
            this.b = j2;
        }
    }

    public ModuleInstallStatusUpdate(int i, int i2, @Nullable Long l, @Nullable Long l2, int i3) {
        this.zaa = i;
        this.zab = i2;
        this.zac = l;
        this.zad = l2;
        this.zae = i3;
        this.zaf = (l == null || l2 == null || l2.longValue() == 0) ? null : new a(l.longValue(), l2.longValue());
    }

    public int getErrorCode() {
        return this.zae;
    }

    public int getInstallState() {
        return this.zab;
    }

    @Nullable
    public a getProgressInfo() {
        return this.zaf;
    }

    public int getSessionId() {
        return this.zaa;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, getSessionId());
        xoh.u(parcel, 2, getInstallState());
        xoh.C(parcel, 3, this.zac, false);
        xoh.C(parcel, 4, this.zad, false);
        xoh.u(parcel, 5, getErrorCode());
        xoh.b(parcel, iA);
    }
}
