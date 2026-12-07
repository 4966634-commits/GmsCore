package com.oplus.aiunit.vision;

import android.os.Parcel;
import java.io.Closeable;

/* loaded from: classes12.dex */
public class a8e implements Closeable, AutoCloseable {
    public Parcel i;

    public a8e(Parcel parcel) {
        this.i = parcel;
    }

    public static a8e v() {
        return new a8e(Parcel.obtain());
    }

    public Parcel B() {
        Parcel parcelH = h();
        this.i = null;
        return parcelH;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Parcel parcel = this.i;
        if (parcel != null) {
            parcel.recycle();
            this.i = null;
        }
    }

    public Parcel h() {
        jse.z(this.i != null, "get() after close()/release()");
        return this.i;
    }
}
