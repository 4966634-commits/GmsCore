package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.internal.view.SupportMenu;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.InflaterInputStream;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/s3e;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "b", "png", "c", "([B)[B", "[B", "cached", "", "Z", "unavailable", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPackP3Icc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackP3Icc.kt\ncom/heytap/health/watch/watchface/utils/PackP3Icc\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
/* loaded from: classes2.dex */
public final class s3e {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile byte[] cached;

    /* renamed from: c, reason: from kotlin metadata */
    public static volatile boolean unavailable;

    @NotNull
    public static final s3e a = new s3e();
    public static final int d = 8;

    @Nullable
    public final byte[] a() {
        byte[] bArr = cached;
        if (bArr != null) {
            return bArr;
        }
        if (unavailable) {
            return null;
        }
        synchronized (this) {
            try {
                byte[] bArr2 = cached;
                if (bArr2 != null) {
                    return bArr2;
                }
                if (unavailable) {
                    return null;
                }
                byte[] bArrB = a.b();
                if (bArrB == null || bArrB.length == 0) {
                    unavailable = true;
                    hnp.g("PackP3Icc", "p3 icc unavailable");
                } else {
                    cached = bArrB;
                    hnp.d("PackP3Icc", "p3 icc ready size=" + bArrB.length);
                }
                return cached;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final byte[] b() {
        try {
            ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
            Intrinsics.checkNotNullExpressionValue(colorSpace, "get(...)");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888, false, colorSpace);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            bitmapCreateBitmap.eraseColor(SupportMenu.CATEGORY_MASK);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
            boolean zCompress = bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            if (!bitmapCreateBitmap.isRecycled()) {
                bitmapCreateBitmap.recycle();
            }
            if (!zCompress) {
                return null;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return c(byteArray);
        } catch (Throwable th) {
            hnp.g("PackP3Icc", "extract p3 icc failed: " + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x007d, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] c(byte[] png) {
        int i;
        int i2;
        int i3 = 8;
        while (true) {
            int i4 = i3 + 8;
            if (i4 > png.length || (i = ((png[i3] & 255) << 24) | ((png[i3 + 1] & 255) << 16) | ((png[i3 + 2] & 255) << 8) | (png[i3 + 3] & 255)) < 0 || i3 + 12 + i > png.length) {
                break;
            }
            String str = new String(png, i3 + 4, 4, Charsets.US_ASCII);
            if (Intrinsics.areEqual(str, "iCCP")) {
                int i5 = i4;
                while (true) {
                    i2 = i4 + i;
                    if (i5 >= i2 || png[i5] == 0) {
                        break;
                    }
                    i5++;
                }
                int i6 = i5 + 2;
                if (i6 >= i2) {
                    return null;
                }
                InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(ArraysKt.copyOfRange(png, i6, i2)));
                try {
                    byte[] bytes = ByteStreamsKt.readBytes(inflaterInputStream);
                    CloseableKt.closeFinally(inflaterInputStream, null);
                    return bytes;
                } finally {
                }
            } else {
                if (Intrinsics.areEqual(str, "IEND")) {
                    return null;
                }
                i3 = i4 + i + 4;
            }
        }
    }
}
