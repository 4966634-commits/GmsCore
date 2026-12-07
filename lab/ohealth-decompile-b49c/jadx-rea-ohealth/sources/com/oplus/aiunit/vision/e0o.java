package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public final class e0o implements l0h<Bitmap, Bitmap> {

    public static final class a implements d0h<Bitmap> {
        public final Bitmap i;

        public a(@NonNull Bitmap bitmap) {
            this.i = bitmap;
        }

        @Override // com.oplus.aiunit.vision.d0h
        @NonNull
        public Class<Bitmap> a() {
            return Bitmap.class;
        }

        @Override // com.oplus.aiunit.vision.d0h
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.d0h
        public int getSize() {
            return e9o.i(this.i);
        }

        @Override // com.oplus.aiunit.vision.d0h
        public void recycle() {
        }
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d0h<Bitmap> a(@NonNull Bitmap bitmap, int i, int i2, @NonNull npd npdVar) {
        return new a(bitmap);
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull Bitmap bitmap, @NonNull npd npdVar) {
        return true;
    }
}
