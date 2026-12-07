package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.AndroidRuntimeException;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.binder.internal.BinderTransport;
import io.grpc.g;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes12.dex */
public final class w7c {
    public static final g.f<Parcelable> a = new a(null, true);

    public static final class a<P extends Parcelable> implements g.f<P> {
        public final Parcelable.Creator<P> a;
        public final boolean b;

        public a(Parcelable.Creator<P> creator, boolean z) {
            this.a = creator;
            this.b = z;
        }

        @Override // io.grpc.g.f
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public P b(InputStream inputStream) {
            if (inputStream instanceof b8e) {
                return (P) ((b8e) inputStream).v();
            }
            throw new UnsupportedOperationException("Can't unmarshall a parcelable from a regular byte stream");
        }

        @Override // io.grpc.g.f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public InputStream a(P p) {
            return new b8e(this.a, p, this.b);
        }
    }

    public static byte[] a(Parcel parcel, int i, int i2) throws StatusException {
        if (i2 + i > 8192) {
            throw Status.n.r("Metadata too large").c();
        }
        byte[] bArr = new byte[i];
        if (i > 0) {
            parcel.readByteArray(bArr);
        }
        return bArr;
    }

    public static io.grpc.g b(Parcel parcel, fr0 fr0Var) throws StatusException {
        int i = parcel.readInt();
        if (i == 0) {
            return new io.grpc.g();
        }
        Object[] objArr = new Object[i * 2];
        int i2 = 0;
        int iDataPosition = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = parcel.readInt();
            int i5 = i2 + 4;
            byte[] bArrA = a(parcel, i4, i5);
            int i6 = i5 + i4;
            int i7 = i3 * 2;
            objArr[i7] = bArrA;
            int i8 = parcel.readInt();
            i2 = i6 + 4;
            if (i8 == -1) {
                w5a w5aVar = (w5a) fr0Var.b(BinderTransport.r);
                if (!w5aVar.c()) {
                    throw Status.l.r("Parcelable metadata values not allowed").c();
                }
                int iDataPosition2 = parcel.dataPosition();
                try {
                    Parcelable parcelable = parcel.readParcelable(w7c.class.getClassLoader());
                    if (parcelable == null) {
                        throw Status.s.r("Read null parcelable in metadata").c();
                    }
                    objArr[i7 + 1] = io.grpc.f.d(a, parcelable);
                    iDataPosition += parcel.dataPosition() - iDataPosition2;
                    if (iDataPosition > w5aVar.a()) {
                        throw Status.n.r("Inbound Parcelables too large according to policy (see InboundParcelablePolicy)").c();
                    }
                } catch (AndroidRuntimeException e) {
                    throw Status.s.q(e).r("Failure reading parcelable in metadata").c();
                }
            } else {
                if (i8 < 0) {
                    throw Status.s.r("Unrecognized metadata sentinel").c();
                }
                byte[] bArrA2 = a(parcel, i8, i2);
                i2 += i8;
                objArr[i7 + 1] = bArrA2;
            }
        }
        return io.grpc.f.c(i, objArr);
    }

    public static void c(Parcel parcel, io.grpc.g gVar) throws StatusException, IOException {
        int i;
        int iA = gVar != null ? io.grpc.f.a(gVar) : 0;
        if (iA == 0) {
            parcel.writeInt(0);
            return;
        }
        Object[] objArrE = io.grpc.f.e(gVar);
        parcel.writeInt(iA);
        for (int i2 = 0; i2 < iA; i2++) {
            int i3 = i2 * 2;
            byte[] bArr = (byte[]) objArrE[i3];
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
            Object obj = objArrE[i3 + 1];
            if (obj instanceof byte[]) {
                byte[] bArr2 = (byte[]) obj;
                parcel.writeInt(bArr2.length);
                parcel.writeByteArray(bArr2);
            } else if (obj instanceof b8e) {
                parcel.writeInt(-1);
                ((b8e) obj).S(parcel);
            } else {
                byte[] bArrA = ho1.a();
                try {
                    InputStream inputStream = (InputStream) obj;
                    int i4 = 0;
                    while (i4 < bArrA.length && (i = inputStream.read(bArrA, i4, bArrA.length - i4)) != -1) {
                        i4 += i;
                    }
                    if (i4 == bArrA.length) {
                        throw Status.n.r("Metadata value too large").c();
                    }
                    parcel.writeInt(i4);
                    if (i4 > 0) {
                        parcel.writeByteArray(bArrA, 0, i4);
                    }
                    ho1.c(bArrA);
                } catch (Throwable th) {
                    ho1.c(bArrA);
                    throw th;
                }
            }
        }
    }
}
