package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.b;
import com.oplus.aiunit.vision.cn1;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.e9o;
import com.oplus.aiunit.vision.en0;
import com.oplus.aiunit.vision.en1;
import com.oplus.aiunit.vision.epd;
import com.oplus.aiunit.vision.htn;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.pse;
import com.oplus.aiunit.vision.q1b;
import com.oplus.aiunit.vision.xo8;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* loaded from: classes9.dex */
public final class a {
    public static final epd<DecodeFormat> f = epd.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);
    public static final epd<PreferredColorSpace> g = epd.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    @Deprecated
    public static final epd<DownsampleStrategy> h = DownsampleStrategy.h;
    public static final epd<Boolean> i;
    public static final epd<Boolean> j;
    public static final Set<String> k;
    public static final b l;
    public static final Set<ImageHeaderParser.ImageType> m;
    public static final Queue<BitmapFactory.Options> n;
    public final cn1 a;
    public final DisplayMetrics b;
    public final en0 c;
    public final List<ImageHeaderParser> d;
    public final xo8 e = xo8.b();

    /* renamed from: com.bumptech.glide.load.resource.bitmap.a$a, reason: collision with other inner class name */
    public class C0160a implements b {
        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public void a(cn1 cn1Var, Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public void b() {
        }
    }

    public interface b {
        void a(cn1 cn1Var, Bitmap bitmap) throws IOException;

        void b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        i = epd.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        j = epd.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        l = new C0160a();
        m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        n = e9o.g(0);
    }

    public a(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, cn1 cn1Var, en0 en0Var) {
        this.d = list;
        this.b = (DisplayMetrics) pse.d(displayMetrics);
        this.a = (cn1) pse.d(cn1Var);
        this.c = (en0) pse.d(en0Var);
    }

    public static int a(double d) {
        return x((d / (r1 / r0)) * x(l(d) * d));
    }

    public static void c(ImageHeaderParser.ImageType imageType, com.bumptech.glide.load.resource.bitmap.b bVar, b bVar2, cn1 cn1Var, DownsampleStrategy downsampleStrategy, int i2, int i3, int i4, int i5, int i6, BitmapFactory.Options options) throws IOException {
        int i7;
        int i8;
        int i9;
        int iFloor;
        int iFloor2;
        if (i3 <= 0 || i4 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i5 + "x" + i6 + "]");
                return;
            }
            return;
        }
        if (r(i2)) {
            i8 = i3;
            i7 = i4;
        } else {
            i7 = i3;
            i8 = i4;
        }
        float fB = downsampleStrategy.b(i7, i8, i5, i6);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + downsampleStrategy + ", source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i6 + "]");
        }
        DownsampleStrategy.SampleSizeRounding sampleSizeRoundingA = downsampleStrategy.a(i7, i8, i5, i6);
        if (sampleSizeRoundingA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f2 = i7;
        float f3 = i8;
        int i10 = i7;
        int i11 = i8;
        int iX = i10 / x(fB * f2);
        int iX2 = i11 / x(fB * f3);
        DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(sampleSizeRoundingA == sampleSizeRounding ? Math.max(iX, iX2) : Math.min(iX, iX2)));
        if (sampleSizeRoundingA == sampleSizeRounding && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            i9 = 0;
            iFloor = (int) Math.ceil(f2 / fMin);
            iFloor2 = (int) Math.ceil(f3 / fMin);
            int i12 = iMax / 8;
            if (i12 > 0) {
                iFloor /= i12;
                iFloor2 /= i12;
            }
        } else {
            i9 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f4 = iMax;
                iFloor = (int) Math.floor(f2 / f4);
                iFloor2 = (int) Math.floor(f3 / f4);
            } else if (imageType.isWebp()) {
                float f5 = iMax;
                iFloor = Math.round(f2 / f5);
                iFloor2 = Math.round(f3 / f5);
            } else if (i10 % iMax == 0 && i11 % iMax == 0) {
                iFloor = i10 / iMax;
                iFloor2 = i11 / iMax;
            } else {
                int[] iArrM = m(bVar, options, bVar2, cn1Var);
                iFloor = iArrM[0];
                iFloor2 = iArrM[1];
            }
        }
        double dB = downsampleStrategy.b(iFloor, iFloor2, i5, i6);
        options.inTargetDensity = a(dB);
        options.inDensity = l(dB);
        if (s(options)) {
            options.inScaled = true;
        } else {
            int i13 = i9;
            options.inTargetDensity = i13;
            options.inDensity = i13;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i3 + "x" + i4 + "], degreesToRotate: " + i2 + ", target: [" + i5 + "x" + i6 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + fB + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dB + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap i(com.bumptech.glide.load.resource.bitmap.b bVar, BitmapFactory.Options options, b bVar2, cn1 cn1Var) throws IOException {
        Bitmap bitmapI;
        if (!options.inJustDecodeBounds) {
            bVar2.b();
            bVar.a();
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        String str = options.outMimeType;
        htn.i().lock();
        try {
            try {
                bitmapI = bVar.c(options);
            } catch (IllegalArgumentException e) {
                IOException iOExceptionU = u(e, i2, i3, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", iOExceptionU);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOExceptionU;
                }
                try {
                    cn1Var.c(bitmap);
                    options.inBitmap = null;
                    bitmapI = i(bVar, options, bVar2, cn1Var);
                } catch (IOException unused) {
                    throw iOExceptionU;
                }
            }
            return bitmapI;
        } finally {
            htn.i().unlock();
        }
    }

    @Nullable
    @TargetApi(19)
    public static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = n;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            w(optionsPoll);
        }
        return optionsPoll;
    }

    public static int l(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    public static int[] m(com.bumptech.glide.load.resource.bitmap.b bVar, BitmapFactory.Options options, b bVar2, cn1 cn1Var) throws IOException {
        options.inJustDecodeBounds = true;
        i(bVar, options, bVar2, cn1Var);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    public static boolean r(int i2) {
        return i2 == 90 || i2 == 270;
    }

    public static boolean s(BitmapFactory.Options options) {
        int i2;
        int i3 = options.inTargetDensity;
        return i3 > 0 && (i2 = options.inDensity) > 0 && i3 != i2;
    }

    public static void t(int i2, int i3, String str, BitmapFactory.Options options, Bitmap bitmap, int i4, int i5, long j2) {
        Log.v("Downsampler", "Decoded " + j(bitmap) + " from [" + i2 + "x" + i3 + "] " + str + " with inBitmap " + n(options) + " for [" + i4 + "x" + i5 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + q1b.a(j2));
    }

    public static IOException u(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    public static void v(BitmapFactory.Options options) {
        w(options);
        Queue<BitmapFactory.Options> queue = n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    public static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static int x(double d) {
        return (int) (d + 0.5d);
    }

    @TargetApi(26)
    public static void y(BitmapFactory.Options options, cn1 cn1Var, int i2, int i3) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config == Bitmap.Config.HARDWARE) {
            return;
        }
        Bitmap.Config config2 = options.outConfig;
        if (config2 != null) {
            config = config2;
        }
        options.inBitmap = cn1Var.e(i2, i3, config);
    }

    public final void b(com.bumptech.glide.load.resource.bitmap.b bVar, DecodeFormat decodeFormat, boolean z, boolean z2, BitmapFactory.Options options, int i2, int i3) {
        boolean zHasAlpha;
        if (this.e.g(i2, i3, options, z, z2)) {
            return;
        }
        if (decodeFormat == DecodeFormat.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = bVar.d().hasAlpha();
        } catch (IOException e) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    @RequiresApi(21)
    public d0h<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i2, int i3, npd npdVar) throws IOException {
        return e(new b.c(parcelFileDescriptor, this.d, this.c), i2, i3, npdVar, l);
    }

    public final d0h<Bitmap> e(com.bumptech.glide.load.resource.bitmap.b bVar, int i2, int i3, npd npdVar, b bVar2) throws IOException {
        byte[] bArr = (byte[]) this.c.c(65536, byte[].class);
        BitmapFactory.Options optionsK = k();
        optionsK.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) npdVar.c(f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) npdVar.c(g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) npdVar.c(DownsampleStrategy.h);
        boolean zBooleanValue = ((Boolean) npdVar.c(i)).booleanValue();
        epd<Boolean> epdVar = j;
        try {
            return en1.c(h(bVar, optionsK, downsampleStrategy, decodeFormat, preferredColorSpace, npdVar.c(epdVar) != null && ((Boolean) npdVar.c(epdVar)).booleanValue(), i2, i3, zBooleanValue, bVar2), this.a);
        } finally {
            v(optionsK);
            this.c.e(bArr);
        }
    }

    public d0h<Bitmap> f(InputStream inputStream, int i2, int i3, npd npdVar, b bVar) throws IOException {
        return e(new b.C0161b(inputStream, this.d, this.c), i2, i3, npdVar, bVar);
    }

    public d0h<Bitmap> g(ByteBuffer byteBuffer, int i2, int i3, npd npdVar) throws IOException {
        return e(new b.a(byteBuffer, this.d, this.c), i2, i3, npdVar, l);
    }

    public final Bitmap h(com.bumptech.glide.load.resource.bitmap.b bVar, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i2, int i3, boolean z2, b bVar2) throws IOException {
        int i4;
        String str;
        ColorSpace colorSpace;
        int iRound;
        int i5;
        long jB = q1b.b();
        int[] iArrM = m(bVar, options, bVar2, this.a);
        int i6 = iArrM[0];
        int i7 = iArrM[1];
        String str2 = options.outMimeType;
        boolean z3 = (i6 == -1 || i7 == -1) ? false : z;
        int iB = bVar.b();
        int iJ = htn.j(iB);
        boolean zM = htn.m(iB);
        int i8 = i2;
        if (i8 != Integer.MIN_VALUE) {
            i4 = i3;
        } else if (r(iJ)) {
            i4 = i3;
            i8 = i7;
        } else {
            i4 = i3;
            i8 = i6;
        }
        if (i4 == Integer.MIN_VALUE) {
            i4 = r(iJ) ? i6 : i7;
        }
        ImageHeaderParser.ImageType imageTypeD = bVar.d();
        c(imageTypeD, bVar, bVar2, this.a, downsampleStrategy, iJ, i6, i7, i8, i4, options);
        int i9 = i8;
        int i10 = i4;
        b(bVar, decodeFormat, z3, zM, options, i9, i10);
        if (z(imageTypeD)) {
            if (i6 < 0 || i7 < 0 || !z2) {
                float f2 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i11 = options.inSampleSize;
                float f3 = i6;
                float f4 = i11;
                int iCeil = (int) Math.ceil(f3 / f4);
                int iCeil2 = (int) Math.ceil(i7 / f4);
                int iRound2 = Math.round(iCeil * f2);
                iRound = Math.round(iCeil2 * f2);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(iRound2);
                    sb.append("x");
                    sb.append(iRound);
                    i5 = iRound2;
                    sb.append("] for source [");
                    sb.append(i6);
                    sb.append("x");
                    sb.append(i7);
                    sb.append("], sampleSize: ");
                    sb.append(i11);
                    sb.append(", targetDensity: ");
                    sb.append(options.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f2);
                    Log.v(str, sb.toString());
                } else {
                    i5 = iRound2;
                }
                i9 = i5;
            } else {
                str = "Downsampler";
                iRound = i10;
            }
            if (i9 > 0 && iRound > 0) {
                y(options, this.a, i9, iRound);
            }
        } else {
            str = "Downsampler";
        }
        if (preferredColorSpace != null) {
            options.inPreferredColorSpace = ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        }
        Bitmap bitmapI = i(bVar, options, bVar2, this.a);
        bVar2.a(this.a, bitmapI);
        if (Log.isLoggable(str, 2)) {
            t(i6, i7, str2, options, bitmapI, i2, i3, jB);
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.b.densityDpi);
        Bitmap bitmapN = htn.n(this.a, bitmapI, iB);
        if (!bitmapI.equals(bitmapN)) {
            this.a.c(bitmapI);
        }
        return bitmapN;
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.b();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    public final boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }
}
