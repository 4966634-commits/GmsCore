package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public class r7a implements x6b {

    @Nullable
    public volatile Bitmap a;

    @Nullable
    public volatile ByteBuffer b;

    @Nullable
    public volatile bsq c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    @Nullable
    public final Matrix h;

    public r7a(@NonNull Bitmap bitmap, int i) {
        this.a = (Bitmap) ise.l(bitmap);
        this.d = bitmap.getWidth();
        this.e = bitmap.getHeight();
        l(i);
        this.f = i;
        this.g = -1;
        this.h = null;
    }

    @NonNull
    public static r7a a(@NonNull Bitmap bitmap, int i) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        r7a r7aVar = new r7a(bitmap, i);
        n(-1, 1, jElapsedRealtime, bitmap.getHeight(), bitmap.getWidth(), bitmap.getAllocationByteCount(), i);
        return r7aVar;
    }

    @NonNull
    public static r7a b(@NonNull Image image, int i) {
        return m(image, i, null);
    }

    public static int l(int i) {
        boolean z = true;
        if (i != 0 && i != 90 && i != 180) {
            if (i == 270) {
                i = 270;
            } else {
                z = false;
            }
        }
        ise.b(z, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i;
    }

    public static r7a m(@NonNull Image image, int i, @Nullable Matrix matrix) {
        Image image2;
        int i2;
        int iLimit;
        r7a r7aVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ise.m(image, "Please provide a valid image");
        l(i);
        boolean z = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z = false;
        }
        ise.b(z, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            iLimit = image.getPlanes()[0].getBuffer().limit();
            image2 = image;
            i2 = i;
            r7aVar = new r7a(m0a.d().b(image, i), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            image2 = image;
            i2 = i;
            r7a r7aVar2 = new r7a(image2, image.getWidth(), image.getHeight(), i2, matrix);
            iLimit = (image2.getPlanes()[0].getBuffer().limit() * 3) / 2;
            r7aVar = r7aVar2;
        }
        n(image2.getFormat(), 5, jElapsedRealtime, image2.getHeight(), image2.getWidth(), iLimit, i2);
        return r7aVar;
    }

    public static void n(int i, int i2, long j, int i3, int i4, int i5, int i6) {
        yjs.a(sjs.b("vision-common"), i, i2, j, i3, i4, i5, i6);
    }

    @Nullable
    public Bitmap c() {
        return this.a;
    }

    @Nullable
    public ByteBuffer d() {
        return this.b;
    }

    @Nullable
    public Matrix e() {
        return this.h;
    }

    public int f() {
        return this.g;
    }

    public int g() {
        return this.e;
    }

    @Nullable
    public Image h() {
        if (this.c == null) {
            return null;
        }
        return this.c.a();
    }

    @Nullable
    public Image.Plane[] i() {
        if (this.c == null) {
            return null;
        }
        return this.c.b();
    }

    public int j() {
        return this.f;
    }

    public int k() {
        return this.d;
    }

    public r7a(@NonNull Image image, int i, int i2, int i3, @Nullable Matrix matrix) {
        ise.l(image);
        this.c = new bsq(image);
        this.d = i;
        this.e = i2;
        l(i3);
        this.f = i3;
        this.g = 35;
        this.h = matrix;
    }
}
