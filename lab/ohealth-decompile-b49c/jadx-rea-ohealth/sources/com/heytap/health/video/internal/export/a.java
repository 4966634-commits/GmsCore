package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.yve;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0010J%\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/video/internal/export/a;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "Ljava/io/File;", "file", "Lcom/heytap/health/video/model/ExportImageFormat;", "imageFormat", "", "maxBytes", "", "e", "(Landroid/graphics/Bitmap;Ljava/io/File;Lcom/heytap/health/video/model/ExportImageFormat;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/Bitmap;Ljava/io/File;I)V", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "j", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "d", "(Landroid/graphics/Bitmap;)[B", "bytes", "k", "(Ljava/io/File;[B)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/video/internal/export/a$a;", "", "", "maxBytes", "<init>", "(I)V", "Landroid/graphics/Bitmap;", "bitmap", "Ljava/io/File;", "file", "", "b", "(Landroid/graphics/Bitmap;Ljava/io/File;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)V", "I", "", "Ljava/lang/Float;", "lockedScale", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.internal.export.a$a, reason: collision with other inner class name */
    public static final class C0408a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int maxBytes;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public Float lockedScale;

        public C0408a(int i) {
            this.maxBytes = i;
        }

        public final void a(Bitmap bitmap) {
            if (this.lockedScale != null) {
                return;
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(this.maxBytes, 8192);
            byte[] bArrD = a.a.d(bitmap);
            if (bArrD == null) {
                throw new IllegalStateException("PNG 压缩失败");
            }
            this.lockedScale = bArrD.length <= iCoerceAtLeast ? Float.valueOf(1.0f) : Float.valueOf(RangesKt.coerceIn(((float) Math.sqrt(iCoerceAtLeast / bArrD.length)) * 0.92f, 0.1f, 0.95f));
        }

        public final void b(@NotNull Bitmap bitmap, @NotNull File file) {
            Bitmap bitmapCreateScaledBitmap;
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(file, "file");
            a aVar = a.a;
            Bitmap bitmapJ = aVar.j(bitmap);
            try {
                a(bitmapJ);
                Float f = this.lockedScale;
                float fFloatValue = f != null ? f.floatValue() : 1.0f;
                if (fFloatValue >= 0.999f) {
                    byte[] bArrD = aVar.d(bitmapJ);
                    if (bArrD == null) {
                        throw new IllegalStateException("PNG 压缩失败");
                    }
                    aVar.k(file, bArrD);
                    if (bitmapJ != bitmap) {
                        return;
                    } else {
                        return;
                    }
                }
                int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (bitmapJ.getWidth() * fFloatValue), 1);
                int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) (bitmapJ.getHeight() * fFloatValue), 1);
                if (iCoerceAtLeast == bitmapJ.getWidth() && iCoerceAtLeast2 == bitmapJ.getHeight()) {
                    bitmapCreateScaledBitmap = bitmapJ;
                } else {
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapJ, iCoerceAtLeast, iCoerceAtLeast2, true);
                    Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
                }
                try {
                    byte[] bArrD2 = aVar.d(bitmapCreateScaledBitmap);
                    if (bArrD2 == null) {
                        throw new IllegalStateException("PNG 压缩失败");
                    }
                    aVar.k(file, bArrD2);
                    if (bitmapJ != bitmap) {
                        bitmapJ.recycle();
                    }
                } finally {
                    if (bitmapCreateScaledBitmap != bitmapJ) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                }
            } finally {
                if (bitmapJ != bitmap) {
                    bitmapJ.recycle();
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportImageFormat.values().length];
            try {
                iArr[ExportImageFormat.PNG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportImageFormat.WEBP_LOSSY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportImageFormat.JPEG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final byte[] d(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }

    public final void e(@NotNull Bitmap bitmap, @NotNull File file, @NotNull ExportImageFormat imageFormat, int maxBytes) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(imageFormat, "imageFormat");
        int i = b.$EnumSwitchMapping$0[imageFormat.ordinal()];
        if (i == 1) {
            g(bitmap, file, maxBytes);
        } else if (i == 2) {
            i(bitmap, file, maxBytes);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f(bitmap, file, maxBytes);
        }
    }

    public final void f(@NotNull Bitmap bitmap, @NotNull File file, int maxBytes) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(file, "file");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(maxBytes, 8192);
        int[] iArr = {95, 90, 85, 80, 75, 70, 60, 50, 40, 30, 20, 10};
        byte[] bArr = null;
        int i = 0;
        byte[] bArr2 = null;
        while (true) {
            if (i >= 12) {
                break;
            }
            int i2 = iArr[i];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (bitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream)) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (bArr2 == null || byteArray.length < bArr2.length) {
                    bArr2 = byteArray;
                }
                if (byteArray.length <= iCoerceAtLeast) {
                    bArr = byteArray;
                    break;
                }
            }
            i++;
        }
        if (bArr == null) {
            if (bArr2 == null) {
                throw new IllegalStateException("JPEG 压缩失败");
            }
            bArr = bArr2;
        }
        k(file, bArr);
    }

    public final void g(@NotNull Bitmap bitmap, @NotNull File file, int maxBytes) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(file, "file");
        Bitmap bitmapJ = j(bitmap);
        try {
            h(bitmapJ, file, maxBytes);
        } finally {
            if (bitmapJ != bitmap) {
                bitmapJ.recycle();
            }
        }
    }

    public final void h(Bitmap bitmap, File file, int maxBytes) throws Throwable {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(maxBytes, 8192);
        byte[] bArrD = d(bitmap);
        if (bArrD == null) {
            throw new IllegalStateException("PNG 压缩失败");
        }
        if (bArrD.length <= iCoerceAtLeast) {
            k(file, bArrD);
            return;
        }
        float fCoerceIn = RangesKt.coerceIn((float) (Math.sqrt(iCoerceAtLeast / bArrD.length) * 0.92d), 0.1f, 0.95f);
        Bitmap bitmap2 = null;
        for (int i = 0; i < 2; i++) {
            try {
                int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) (bitmap.getWidth() * fCoerceIn), 1);
                int iCoerceAtLeast3 = RangesKt.coerceAtLeast((int) (bitmap.getHeight() * fCoerceIn), 1);
                if (iCoerceAtLeast2 < bitmap.getWidth() || iCoerceAtLeast3 < bitmap.getHeight()) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iCoerceAtLeast2, iCoerceAtLeast3, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                    try {
                        a aVar = a;
                        byte[] bArrD2 = aVar.d(bitmapCreateScaledBitmap);
                        if (bArrD2 != null) {
                            if (bArrD2.length < bArrD.length) {
                                bArrD = bArrD2;
                            }
                            if (bArrD2.length <= iCoerceAtLeast) {
                                aVar.k(file, bArrD2);
                                if (bitmapCreateScaledBitmap != null) {
                                    bitmapCreateScaledBitmap.recycle();
                                    return;
                                }
                                return;
                            }
                            fCoerceIn = RangesKt.coerceAtLeast(fCoerceIn * 0.85f, 0.1f);
                        }
                        bitmap2 = bitmapCreateScaledBitmap;
                    } catch (Throwable th) {
                        th = th;
                        bitmap2 = bitmapCreateScaledBitmap;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        throw th;
                    }
                } else {
                    fCoerceIn = RangesKt.coerceAtLeast(fCoerceIn * 0.85f, 0.1f);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        k(file, bArrD);
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
    }

    public final void i(@NotNull Bitmap bitmap, @NotNull File file, int maxBytes) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(file, "file");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(maxBytes, 8192);
        int[] iArr = {90, 80, 70, 60, 50, 40, 30, 25, 20, 15, 10};
        byte[] bArr = null;
        int i = 0;
        byte[] bArr2 = null;
        while (true) {
            if (i >= 11) {
                break;
            }
            int i2 = iArr[i];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (bitmap.compress(Bitmap.CompressFormat.WEBP, i2, byteArrayOutputStream)) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (bArr2 == null || byteArray.length < bArr2.length) {
                    bArr2 = byteArray;
                }
                if (byteArray.length <= iCoerceAtLeast) {
                    bArr = byteArray;
                    break;
                }
            }
            i++;
        }
        if (bArr == null) {
            if (bArr2 == null) {
                throw new IllegalStateException("WebP 压缩失败");
            }
            bArr = bArr2;
        }
        k(file, bArr);
    }

    public final Bitmap j(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return bitmap;
        }
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        if (!yve.a.a(iArr)) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final void k(File file, byte[] bytes) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bytes);
            fileOutputStream.flush();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
        } finally {
        }
    }
}
