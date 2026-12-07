package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u0012\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tJ%\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0011J\u001d\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u001dJ\u0015\u0010!\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\u001dJ1\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J!\u0010'\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\tJ\u0017\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010*J\u001d\u0010/\u001a\u00020\u001b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0-H\u0002¢\u0006\u0004\b/\u00100J/\u00106\u001a\u0002052\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u001b01j\b\u0012\u0004\u0012\u00020\u001b`22\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107J/\u00109\u001a\u0002052\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u001b01j\b\u0012\u0004\u0012\u00020\u001b`22\u0006\u00104\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J/\u0010;\u001a\u0002052\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u001b01j\b\u0012\u0004\u0012\u00020\u001b`22\u0006\u00104\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010:J\u0017\u0010<\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u0010\u001dJ\u0017\u0010=\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010>J#\u0010?\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u0010\t¨\u0006@"}, d2 = {"Lcom/oplus/aiunit/vision/swc;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", TtmlNode.ATTR_TTS_ORIGIN, "", "size", "r", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "o", "", "cornerRadius", "q", "(Landroid/graphics/Bitmap;IF)Landroid/graphics/Bitmap;", "tintColor", TtmlNode.TAG_P, "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "bgImage", "newWidth", "newHeight", "v", "source", "radius", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "bitmap", "", "b", "(Landroid/graphics/Bitmap;)[B", "c", CmcdData.STREAM_TYPE_LIVE, "d", "e", "sourceBitmap", "targetWidth", "targetHeight", "n", "(Landroid/graphics/Bitmap;III)Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "squareBitmap", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "bmp", "k", "", "values", "f", "(Ljava/util/List;)[B", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "data", "value", "", "u", "(Ljava/util/ArrayList;I)V", "", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/ArrayList;J)V", "t", "j", "g", "(I)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationBitmapUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationBitmapUtil.kt\ncom/heytap/health/watch/notification/impl/utils/NotificationBitmapUtil\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,495:1\n52#2:496\n52#2:497\n*S KotlinDebug\n*F\n+ 1 NotificationBitmapUtil.kt\ncom/heytap/health/watch/notification/impl/utils/NotificationBitmapUtil\n*L\n79#1:496\n88#1:497\n*E\n"})
/* loaded from: classes2.dex */
public final class swc {

    @NotNull
    public static final swc a = new swc();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u0004\u0010\rR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u0005\u0010\u000b\"\u0004\b\u000f\u0010\rR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b\u0006\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/swc$a;", "", "", "r", "g", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "<init>", "(IIII)V", "I", "d", "()I", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "c", "f", "e", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public int r;

        /* renamed from: b, reason: from kotlin metadata */
        public int g;

        /* renamed from: c, reason: from kotlin metadata */
        public int b;

        /* renamed from: d, reason: from kotlin metadata */
        public int a;

        public a(int i, int i2, int i3, int i4) {
            this.r = i;
            this.g = i2;
            this.b = i3;
            this.a = i4;
        }

        /* renamed from: a, reason: from getter */
        public final int getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final int getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final int getG() {
            return this.g;
        }

        /* renamed from: d, reason: from getter */
        public final int getR() {
            return this.r;
        }

        public final void e(int i) {
            this.a = i;
        }

        public final void f(int i) {
            this.b = i;
        }

        public final void g(int i) {
            this.g = i;
        }

        public final void h(int i) {
            this.r = i;
        }
    }

    @Nullable
    public final Bitmap a(@Nullable Bitmap origin, int targetWidth) {
        if (origin == null) {
            return null;
        }
        int width = origin.getWidth();
        int height = origin.getHeight();
        if (width <= targetWidth) {
            return origin;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(origin, targetWidth, (int) (height * (targetWidth / width)), true);
        Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
        return bitmapCreateScaledBitmap;
    }

    @NotNull
    public final byte[] b(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        byte[] bArr = new byte[height * width * 2];
        int i = 0;
        for (int i2 = 0; i2 < height; i2++) {
            for (int i3 = 0; i3 < width; i3++) {
                int pixel = bitmap.getPixel(i3, i2);
                if (Color.alpha(pixel) == 0) {
                    bArr[i + 1] = 0;
                    bArr[i] = 0;
                } else {
                    int iRed = Color.red(pixel);
                    int iGreen = Color.green(pixel);
                    int iBlue = Color.blue(pixel);
                    bArr[i + 1] = (byte) ((iRed & 248) | ((iGreen >> 5) & 7));
                    bArr[i] = (byte) (((iBlue >> 3) & 31) | ((iGreen << 3) & 224));
                }
                i += 2;
            }
        }
        return bArr;
    }

    @NotNull
    public final byte[] c(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @NotNull
    public final byte[] d(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @NotNull
    public final byte[] e(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ArrayList<byte[]> arrayList = new ArrayList<>();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        u(arrayList, 19778);
        s(arrayList, (height * width * 2) + 54);
        u(arrayList, 0);
        u(arrayList, 0);
        s(arrayList, 54L);
        s(arrayList, 40L);
        t(arrayList, width);
        t(arrayList, height);
        u(arrayList, 1);
        u(arrayList, 16);
        s(arrayList, 0L);
        s(arrayList, 0L);
        t(arrayList, 0L);
        t(arrayList, 0L);
        s(arrayList, 0L);
        s(arrayList, 0L);
        arrayList.add(j(bitmap));
        return f(arrayList);
    }

    public final byte[] f(List<byte[]> values) {
        List<byte[]> list = values;
        int size = list.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += values.get(i).length;
        }
        byte[] bArr = new byte[length];
        int size2 = list.size();
        int length2 = 0;
        for (int i2 = 0; i2 < size2; i2++) {
            byte[] bArr2 = values.get(i2);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    public final int g(int n) {
        return Math.max(Math.min(n, 255), 0);
    }

    public final Bitmap h(Bitmap squareBitmap) {
        int iRoundToInt;
        int width = squareBitmap.getWidth() / 2;
        int height = squareBitmap.getHeight() / 2;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= width) {
                i2 = 0;
                break;
            }
            if (Color.alpha(squareBitmap.getPixel(i2, height)) != 0) {
                break;
            }
            i2++;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= height) {
                break;
            }
            if (Color.alpha(squareBitmap.getPixel(width, i3)) != 0) {
                i = i3;
                break;
            }
            i3++;
        }
        if ((i2 == 0 && i == 0) || i2 > (iRoundToInt = MathKt.roundToInt(squareBitmap.getWidth() * 0.05f)) || i > iRoundToInt) {
            return squareBitmap;
        }
        int iMin = Math.min(i2, i) + 2;
        int i4 = (width - iMin) * 2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(squareBitmap, iMin, iMin, i4, i4);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final Bitmap i(Bitmap sourceBitmap, int cornerRadius) {
        if (sourceBitmap == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sourceBitmap.getWidth(), sourceBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        Rect rect = new Rect(0, 0, sourceBitmap.getWidth(), sourceBitmap.getHeight());
        float f = cornerRadius;
        canvas.drawRoundRect(new RectF(rect), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(sourceBitmap, rect, rect, paint);
        paint.setXfermode(null);
        return bitmapCreateBitmap;
    }

    public final byte[] j(Bitmap bitmap) {
        swc swcVar = this;
        byte[] bArr = new byte[bitmap.getWidth() * bitmap.getHeight() * 2];
        int width = bitmap.getWidth() + 2;
        a[] aVarArr = new a[width];
        int i = 0;
        for (int i2 = 0; i2 < width; i2++) {
            aVarArr[i2] = new a(0, 0, 0, 0);
        }
        int height = bitmap.getHeight();
        int i3 = 0;
        while (i3 < height) {
            a[] aVarArr2 = new a[width];
            for (int i4 = i; i4 < width; i4++) {
                aVarArr2[i4] = new a(i, i, i, i);
            }
            a aVar = new a(i, i, i, i);
            int width2 = bitmap.getWidth();
            int i5 = i;
            while (i5 < width2) {
                int pixel = bitmap.getPixel(i5, i3);
                int iRed = Color.red(pixel);
                int r = aVar.getR();
                int i6 = i5 + 1;
                a aVar2 = aVarArr[i6];
                Intrinsics.checkNotNull(aVar2);
                int r2 = iRed + ((r + aVar2.getR()) / 16);
                int iGreen = Color.green(pixel);
                int g = aVar.getG();
                a aVar3 = aVarArr[i6];
                Intrinsics.checkNotNull(aVar3);
                int g2 = iGreen + ((g + aVar3.getG()) / 16);
                int iBlue = Color.blue(pixel);
                int b = aVar.getB();
                a aVar4 = aVarArr[i6];
                Intrinsics.checkNotNull(aVar4);
                int b2 = iBlue + ((b + aVar4.getB()) / 16);
                int iAlpha = Color.alpha(pixel);
                int a2 = aVar.getA();
                a aVar5 = aVarArr[i6];
                Intrinsics.checkNotNull(aVar5);
                int a3 = iAlpha + ((a2 + aVar5.getA()) / 16);
                byte[] bArr2 = bArr;
                int iG = swcVar.g(b2) >>> 4;
                a[] aVarArr3 = aVarArr;
                int iG2 = swcVar.g(g2) >>> 4;
                int iG3 = swcVar.g(r2) >>> 4;
                int iG4 = swcVar.g(a3) >>> 4;
                int i7 = height;
                int i8 = (iG3 << 12) | (iG2 << 8) | (iG << 4) | iG4;
                int i9 = i5 * 2;
                int i10 = i3;
                bArr2[i9 + (bitmap.getWidth() * 2 * i3)] = (byte) i8;
                bArr2[i9 + 1 + (bitmap.getWidth() * 2 * i10)] = (byte) (i8 >>> 8);
                int i11 = r2 - ((iG3 * 255) / 15);
                aVar.h(i11 * 7);
                a aVar6 = aVarArr2[i5];
                Intrinsics.checkNotNull(aVar6);
                aVar6.h(aVar6.getR() + (i11 * 3));
                a aVar7 = aVarArr2[i6];
                Intrinsics.checkNotNull(aVar7);
                aVar7.h(aVar7.getR() + (i11 * 5));
                int i12 = i5 + 2;
                a aVar8 = aVarArr2[i12];
                Intrinsics.checkNotNull(aVar8);
                aVar8.h(i11);
                int i13 = g2 - ((iG2 * 255) / 15);
                aVar.g(i13 * 7);
                a aVar9 = aVarArr2[i5];
                Intrinsics.checkNotNull(aVar9);
                aVar9.g(aVar9.getG() + (i13 * 3));
                a aVar10 = aVarArr2[i6];
                Intrinsics.checkNotNull(aVar10);
                aVar10.g(aVar10.getG() + (i13 * 5));
                a aVar11 = aVarArr2[i12];
                Intrinsics.checkNotNull(aVar11);
                aVar11.g(i13);
                int i14 = b2 - ((iG * 255) / 15);
                aVar.f(i14 * 7);
                a aVar12 = aVarArr2[i5];
                Intrinsics.checkNotNull(aVar12);
                aVar12.f(aVar12.getB() + (i14 * 3));
                a aVar13 = aVarArr2[i6];
                Intrinsics.checkNotNull(aVar13);
                aVar13.f(aVar13.getB() + (i14 * 5));
                a aVar14 = aVarArr2[i12];
                Intrinsics.checkNotNull(aVar14);
                aVar14.f(i14);
                int i15 = a3 - ((iG4 * 255) / 15);
                aVar.e(i15 * 7);
                a aVar15 = aVarArr2[i5];
                Intrinsics.checkNotNull(aVar15);
                aVar15.e(aVar15.getA() + (i15 * 3));
                a aVar16 = aVarArr2[i6];
                Intrinsics.checkNotNull(aVar16);
                aVar16.e(aVar16.getA() + (i15 * 5));
                a aVar17 = aVarArr2[i12];
                Intrinsics.checkNotNull(aVar17);
                aVar17.e(i15);
                swcVar = this;
                i5 = i6;
                bArr = bArr2;
                aVarArr = aVarArr3;
                height = i7;
                i3 = i10;
            }
            Object[] objArrCopyOf = Arrays.copyOf(aVarArr2, width);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            aVarArr = (a[]) objArrCopyOf;
            i3++;
            swcVar = this;
            bArr = bArr;
            i = 0;
        }
        return bArr;
    }

    public final Bitmap k(Bitmap bmp) {
        int width = bmp.getWidth();
        int height = bmp.getHeight();
        if (height > width) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bmp, 0, (height - width) / 2, width, width);
            Intrinsics.checkNotNull(bitmapCreateBitmap);
            return bitmapCreateBitmap;
        }
        if (height >= width) {
            return bmp;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bmp, (width - height) / 2, 0, height, height);
        Intrinsics.checkNotNull(bitmapCreateBitmap2);
        return bitmapCreateBitmap2;
    }

    @NotNull
    public final byte[] l(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 100;
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        while (byteArrayOutputStream.size() > 8192) {
            byteArrayOutputStream.reset();
            i -= 2;
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
        }
        f2b.o("NTF_BitmapUtil", "iWatchBmpJpgByteArray quality: " + i);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @NotNull
    public final Bitmap m(@NotNull Bitmap source, float radius) {
        Intrinsics.checkNotNullParameter(source, "source");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source.getWidth(), source.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(source, tileMode, tileMode));
        paint.setAntiAlias(true);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, source.getWidth(), source.getHeight()), radius, radius, paint);
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Bitmap n(@Nullable Bitmap sourceBitmap, int targetWidth, int targetHeight, int cornerRadius) {
        if (sourceBitmap == null) {
            return null;
        }
        int width = sourceBitmap.getWidth();
        int height = sourceBitmap.getHeight();
        if (width <= targetWidth && height <= targetHeight) {
            return i(sourceBitmap, cornerRadius);
        }
        int iRoundToInt = MathKt.roundToInt(height * (targetWidth / width));
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(sourceBitmap, targetWidth, iRoundToInt, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        if (iRoundToInt > targetHeight) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap, 0, (iRoundToInt - targetHeight) / 2, targetWidth, targetHeight);
            bitmapCreateScaledBitmap.recycle();
            bitmapCreateScaledBitmap = bitmapCreateBitmap;
        }
        Bitmap bitmapI = i(bitmapCreateScaledBitmap, cornerRadius);
        bitmapCreateScaledBitmap.recycle();
        return bitmapI;
    }

    @NotNull
    public final Bitmap o(@NotNull Bitmap origin, int size) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Bitmap bitmapH = h(k(origin));
        if (bitmapH.getWidth() >= size) {
            return v(m(bitmapH, bitmapH.getWidth() / 2.0f), size, size);
        }
        return m(v(bitmapH, size, size), r3.getWidth() / 2.0f);
    }

    @NotNull
    public final Bitmap p(@NotNull Bitmap origin, int size, int tintColor) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (tintColor == 0 || tintColor == -1 || tintColor == -16777216) {
            tintColor = Color.parseColor("#B0B5BF");
        }
        int width = origin.getWidth();
        float fSqrt = (float) Math.sqrt((width * width) / 2.0f);
        Paint paint = new Paint();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(tintColor);
        float f = (width - fSqrt) / 2;
        int i = (int) fSqrt;
        canvas.drawBitmap(v(origin, i, i), f, f, paint);
        if (bitmapCreateBitmap.getWidth() >= size) {
            return v(m(bitmapCreateBitmap, bitmapCreateBitmap.getWidth() / 2.0f), size, size);
        }
        return m(v(bitmapCreateBitmap, size, size), r7.getWidth() / 2.0f);
    }

    @NotNull
    public final Bitmap q(@NotNull Bitmap origin, int size, float cornerRadius) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Bitmap bitmapH = h(k(origin));
        return bitmapH.getWidth() < size ? m(v(bitmapH, size, size), cornerRadius) : v(m(bitmapH, cornerRadius * (bitmapH.getWidth() / size)), size, size);
    }

    @NotNull
    public final Bitmap r(@NotNull Bitmap origin, int size) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return v(origin, size, size);
    }

    public final void s(ArrayList<byte[]> data, long value) {
        data.add(new byte[]{(byte) (value & 255), (byte) ((value >> 8) & 255), (byte) ((value >> 16) & 255), (byte) ((value >> 24) & 255)});
    }

    public final void t(ArrayList<byte[]> data, long value) {
        data.add(new byte[]{(byte) (value & 255), (byte) ((value >> 8) & 255), (byte) ((value >> 16) & 255), (byte) ((value >> 24) & 255)});
    }

    public final void u(ArrayList<byte[]> data, int value) {
        data.add(new byte[]{(byte) (value & 255), (byte) ((value >> 8) & 255)});
    }

    @NotNull
    public final Bitmap v(@NotNull Bitmap bgImage, int newWidth, int newHeight) {
        Intrinsics.checkNotNullParameter(bgImage, "bgImage");
        int width = bgImage.getWidth();
        int height = bgImage.getHeight();
        Matrix matrix = new Matrix();
        matrix.setScale(newWidth / width, newHeight / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bgImage, 0, 0, width, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }
}
