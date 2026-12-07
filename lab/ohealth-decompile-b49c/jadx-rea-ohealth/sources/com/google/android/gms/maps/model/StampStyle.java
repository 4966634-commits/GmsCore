package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.oplus.aiunit.vision.fm1;
import com.oplus.aiunit.vision.lzs;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class StampStyle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StampStyle> CREATOR = new lzs();

    @NonNull
    protected final fm1 zza;

    public static abstract class a<T extends a<T>> {
        public fm1 a;

        public abstract T a();

        public T b(fm1 fm1Var) {
            this.a = fm1Var;
            return (T) a();
        }
    }

    public StampStyle(IBinder iBinder) {
        this.zza = new fm1(IObjectWrapper.Stub.asInterface(iBinder));
    }

    @NonNull
    public fm1 getStamp() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        fm1 fm1Var = this.zza;
        int iA = xoh.a(parcel);
        xoh.t(parcel, 2, fm1Var.a().asBinder(), false);
        xoh.b(parcel, iA);
    }

    public StampStyle(@NonNull fm1 fm1Var) {
        this.zza = fm1Var;
    }
}
