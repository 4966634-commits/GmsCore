package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.oplus.aiunit.vision.pab;

/* loaded from: classes4.dex */
public class xm6 {
    public static final pab.b e = new a();
    public static final pab.a f = new b();

    @StyleRes
    public final int a;

    @NonNull
    public final pab.b b;

    @NonNull
    public final pab.a c;

    @Nullable
    public Integer d;

    public class a implements pab.b {
    }

    public class b implements pab.a {
    }

    public static class c {

        @StyleRes
        public int a;

        @NonNull
        public pab.b b = xm6.e;

        @NonNull
        public pab.a c = xm6.f;

        @Nullable
        public Bitmap d;

        @Nullable
        public Integer e;

        @NonNull
        public xm6 f() {
            return new xm6(this, null);
        }

        @NonNull
        public c g(@NonNull Bitmap bitmap) {
            this.d = bitmap;
            this.e = null;
            w1b.c("DynamicColorsOptions", "setContentBasedSource() setContentBasedSource");
            return this;
        }
    }

    public /* synthetic */ xm6(c cVar, a aVar) {
        this(cVar);
    }

    public static int c(Bitmap bitmap) {
        w1b.c("DynamicColorsOptions", "extractSeedColorFromImage() extractSeedColorFromImage start");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return rsh.a(d5f.a(iArr, 128)).get(0).intValue();
    }

    @Nullable
    public Integer d() {
        return this.d;
    }

    public xm6(c cVar) {
        this.a = cVar.a;
        this.b = cVar.b;
        this.c = cVar.c;
        if (cVar.e != null) {
            this.d = cVar.e;
        } else if (cVar.d != null) {
            this.d = Integer.valueOf(c(cVar.d));
        }
    }
}
