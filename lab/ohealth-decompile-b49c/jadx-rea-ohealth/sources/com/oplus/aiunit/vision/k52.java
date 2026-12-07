package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.oplus.aiunit.vision.kd8;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* loaded from: classes9.dex */
public class k52 implements l0h<ByteBuffer, GifDrawable> {
    public static final a f = new a();
    public static final b g = new b();
    public final Context a;
    public final List<ImageHeaderParser> b;
    public final b c;
    public final a d;
    public final jd8 e;

    @VisibleForTesting
    public static class a {
        public kd8 a(kd8.a aVar, rd8 rd8Var, ByteBuffer byteBuffer, int i) {
            return new l4l(aVar, rd8Var, byteBuffer, i);
        }
    }

    @VisibleForTesting
    public static class b {
        public final Queue<sd8> a = e9o.g(0);

        public synchronized sd8 a(ByteBuffer byteBuffer) {
            sd8 sd8VarPoll;
            try {
                sd8VarPoll = this.a.poll();
                if (sd8VarPoll == null) {
                    sd8VarPoll = new sd8();
                }
            } catch (Throwable th) {
                throw th;
            }
            return sd8VarPoll.p(byteBuffer);
        }

        public synchronized void b(sd8 sd8Var) {
            sd8Var.a();
            this.a.offer(sd8Var);
        }
    }

    public k52(Context context, List<ImageHeaderParser> list, cn1 cn1Var, en0 en0Var) {
        this(context, list, cn1Var, en0Var, g, f);
    }

    public static int e(rd8 rd8Var, int i, int i2) {
        int iMin = Math.min(rd8Var.a() / i2, rd8Var.d() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + rd8Var.d() + "x" + rd8Var.a() + "]");
        }
        return iMax;
    }

    @Nullable
    public final nd8 c(ByteBuffer byteBuffer, int i, int i2, sd8 sd8Var, npd npdVar) {
        StringBuilder sb;
        long jB = q1b.b();
        try {
            rd8 rd8VarC = sd8Var.c();
            if (rd8VarC.b() > 0 && rd8VarC.c() == 0) {
                Bitmap.Config config = npdVar.c(td8.a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                kd8 kd8VarA = this.d.a(this.e, rd8VarC, byteBuffer, e(rd8VarC, i, i2));
                kd8VarA.a(config);
                kd8VarA.f();
                Bitmap bitmapE = kd8VarA.e();
                if (bitmapE == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder();
                    }
                    return null;
                }
                nd8 nd8Var = new nd8(new GifDrawable(this.a, kd8VarA, y0o.c(), i, i2, bitmapE));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + q1b.a(jB));
                }
                return nd8Var;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb = new StringBuilder();
            sb.append("Decoded GIF from stream in ");
            sb.append(q1b.a(jB));
            Log.v("BufferGifDecoder", sb.toString());
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + q1b.a(jB));
            }
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public nd8 a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull npd npdVar) {
        sd8 sd8VarA = this.c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, sd8VarA, npdVar);
        } finally {
            this.c.b(sd8VarA);
        }
    }

    @Override // com.oplus.aiunit.vision.l0h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(@NonNull ByteBuffer byteBuffer, @NonNull npd npdVar) throws IOException {
        return !((Boolean) npdVar.c(td8.b)).booleanValue() && com.bumptech.glide.load.a.g(this.b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    @VisibleForTesting
    public k52(Context context, List<ImageHeaderParser> list, cn1 cn1Var, en0 en0Var, b bVar, a aVar) {
        this.a = context.getApplicationContext();
        this.b = list;
        this.d = aVar;
        this.e = new jd8(cn1Var, en0Var);
        this.c = bVar;
    }
}
