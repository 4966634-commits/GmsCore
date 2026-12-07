package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

@RequiresApi(28)
/* loaded from: classes9.dex */
public final class re0 {
    public final List<ImageHeaderParser> a;
    public final en0 b;

    public static final class a implements d0h<Drawable> {
        public final AnimatedImageDrawable i;

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.i = animatedImageDrawable;
        }

        @Override // com.oplus.aiunit.vision.d0h
        @NonNull
        public Class<Drawable> a() {
            return Drawable.class;
        }

        @Override // com.oplus.aiunit.vision.d0h
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.d0h
        public int getSize() {
            return this.i.getIntrinsicWidth() * this.i.getIntrinsicHeight() * e9o.j(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // com.oplus.aiunit.vision.d0h
        public void recycle() {
            this.i.stop();
            this.i.clearAnimationCallbacks();
        }
    }

    public static final class b implements l0h<ByteBuffer, Drawable> {
        public final re0 a;

        public b(re0 re0Var) {
            this.a = re0Var;
        }

        @Override // com.oplus.aiunit.vision.l0h
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public d0h<Drawable> a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull npd npdVar) throws IOException {
            return this.a.b(ImageDecoder.createSource(byteBuffer), i, i2, npdVar);
        }

        @Override // com.oplus.aiunit.vision.l0h
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(@NonNull ByteBuffer byteBuffer, @NonNull npd npdVar) throws IOException {
            return this.a.d(byteBuffer);
        }
    }

    public static final class c implements l0h<InputStream, Drawable> {
        public final re0 a;

        public c(re0 re0Var) {
            this.a = re0Var;
        }

        @Override // com.oplus.aiunit.vision.l0h
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public d0h<Drawable> a(@NonNull InputStream inputStream, int i, int i2, @NonNull npd npdVar) throws IOException {
            return this.a.b(ImageDecoder.createSource(m52.b(inputStream)), i, i2, npdVar);
        }

        @Override // com.oplus.aiunit.vision.l0h
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(@NonNull InputStream inputStream, @NonNull npd npdVar) throws IOException {
            return this.a.c(inputStream);
        }
    }

    public re0(List<ImageHeaderParser> list, en0 en0Var) {
        this.a = list;
        this.b = en0Var;
    }

    public static l0h<ByteBuffer, Drawable> a(List<ImageHeaderParser> list, en0 en0Var) {
        return new b(new re0(list, en0Var));
    }

    public static l0h<InputStream, Drawable> f(List<ImageHeaderParser> list, en0 en0Var) {
        return new c(new re0(list, en0Var));
    }

    public d0h<Drawable> b(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull npd npdVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new ee5(i, i2, npdVar));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new a((AnimatedImageDrawable) drawableDecodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    public boolean c(InputStream inputStream) throws IOException {
        return e(com.bumptech.glide.load.a.f(this.a, inputStream, this.b));
    }

    public boolean d(ByteBuffer byteBuffer) throws IOException {
        return e(com.bumptech.glide.load.a.g(this.a, byteBuffer));
    }

    public final boolean e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }
}
