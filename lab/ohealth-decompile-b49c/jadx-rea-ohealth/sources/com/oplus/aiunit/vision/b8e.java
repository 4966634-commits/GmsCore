package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes12.dex */
public final class b8e<P extends Parcelable> extends InputStream implements AutoCloseable {
    public final Parcelable.Creator<P> i;
    public final boolean j;
    public final P k;
    public InputStream l;
    public P m;

    public b8e(Parcelable.Creator<P> creator, P p, boolean z) {
        this.i = creator;
        this.k = p;
        this.j = z;
        jse.d(creator != null || z);
    }

    public static <P extends Parcelable> P B(P p, Parcelable.Creator<P> creator) {
        Parcel parcelObtain = Parcel.obtain();
        p.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        P pCreateFromParcel = creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return pCreateFromParcel;
    }

    public static <P extends Parcelable> b8e<P> C(Parcel parcel, ClassLoader classLoader) {
        return new b8e<>(null, parcel.readParcelable(classLoader), true);
    }

    public int S(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        P p = this.k;
        parcel.writeParcelable(p, p.describeContents());
        return parcel.dataPosition() - iDataPosition;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return h().available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.l;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final InputStream h() {
        if (this.l == null) {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeParcelable(this.k, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            this.l = new ByteArrayInputStream(bArrMarshall);
        }
        return this.l;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        InputStream inputStream = this.l;
        if (inputStream != null) {
            inputStream.mark(i);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return h().read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        InputStream inputStream = this.l;
        if (inputStream != null) {
            inputStream.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        if (j <= 0) {
            return 0L;
        }
        return h().skip(j);
    }

    public String toString() {
        return "ParcelableInputStream[V: " + this.k + "]";
    }

    public P v() {
        if (this.j) {
            return this.k;
        }
        if (this.m == null) {
            this.m = (P) B(this.k, (Parcelable.Creator) jse.s(this.i));
        }
        return this.m;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return h().read(bArr, i, i2);
    }
}
