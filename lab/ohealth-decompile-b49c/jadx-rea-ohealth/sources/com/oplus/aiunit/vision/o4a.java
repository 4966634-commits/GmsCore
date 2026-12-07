package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.mlkit.common.MlKitException;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public class o4a {
    public static final tg8 a = new tg8("MLKitImageUtils", "");
    public static final o4a b = new o4a();

    @NonNull
    public static o4a b() {
        return b;
    }

    @NonNull
    public IObjectWrapper a(@NonNull r7a r7aVar) throws MlKitException {
        int iF = r7aVar.f();
        if (iF == -1) {
            return ObjectWrapper.wrap((Bitmap) ise.l(r7aVar.c()));
        }
        if (iF != 17) {
            if (iF == 35) {
                return ObjectWrapper.wrap(r7aVar.h());
            }
            if (iF != 842094169) {
                throw new MlKitException("Unsupported image format: " + r7aVar.f(), 3);
            }
        }
        return ObjectWrapper.wrap((ByteBuffer) ise.l(r7aVar.d()));
    }

    public int c(@NonNull r7a r7aVar) {
        if (r7aVar.f() == -1) {
            return ((Bitmap) ise.l(r7aVar.c())).getAllocationByteCount();
        }
        if (r7aVar.f() == 17 || r7aVar.f() == 842094169) {
            return ((ByteBuffer) ise.l(r7aVar.d())).limit();
        }
        if (r7aVar.f() != 35) {
            return 0;
        }
        return (((Image.Plane[]) ise.l(r7aVar.i()))[0].getBuffer().limit() * 3) / 2;
    }

    @Nullable
    public Matrix d(int i, int i2, int i3) {
        if (i3 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
        matrix.postRotate(i3 * 90);
        int i4 = i3 % 2;
        int i5 = i4 != 0 ? i2 : i;
        if (i4 == 0) {
            i = i2;
        }
        matrix.postTranslate(i5 / 2.0f, i / 2.0f);
        return matrix;
    }
}
