package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJG\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JG\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010$\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010%J/\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010(J7\u0010\t\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\rJ'\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010,J7\u0010.\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010/J7\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u00103JO\u00104\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b4\u00105J/\u00106\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u0002092\u0006\u00108\u001a\u00020\u0016H\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010=R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010=R\u0014\u0010@\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010=R\u0014\u0010A\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010=¨\u0006B"}, d2 = {"Lcom/oplus/aiunit/vision/vuj;", "", "<init>", "()V", "", "rgb", "mask01", "", "w", CmcdData.STREAMING_FORMAT_HLS, "radius", "", "d", "([B[BIII)V", "i1", "j1", "i2", "j2", "f", "", "t", "cols", "", "c", "(IIII[B[FI)F", "Lcom/oplus/aiunit/vision/vuj$a;", "heap", "", "negate", "orderStart", "rows", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B[FLcom/oplus/aiunit/vision/vuj$a;ZIII)I", "dst", "sub", "n", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([B[BI)V", "src", "b", "([B[BII)V", "range", "img", "k", "([BII)V", "band", "g", "(Lcom/oplus/aiunit/vision/vuj$a;[BIII)I", "y", "x", "ch", "([BIIII)I", CmcdData.STREAM_TYPE_LIVE, "([B[F[BIIILcom/oplus/aiunit/vision/vuj$a;I)V", "e", "(FFFF)F", "v", "", "j", "(F)B", "", "[I", "DI", "DJ", "CROSS_DX", "CROSS_DY", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class vuj {

    @NotNull
    public static final vuj a = new vuj();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final int[] DI = {-1, 0, 1, 0};

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final int[] DJ = {0, -1, 0, 1};

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final int[] CROSS_DX = {-1, 1, 0, 0};

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final int[] CROSS_DY = {0, 0, -1, 1};

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u000b\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0003J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 R$\u0010$\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b\u0011\u0010#R$\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b\u0012\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/vuj$a;", "", "<init>", "()V", "", "d", "()Z", "", "t", "", "order", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "", "g", "(FIII)V", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "e", "(II)Z", CmcdData.STREAMING_FORMAT_HLS, "(II)V", "c", "", "[F", "tArr", "", "[I", "orderArr", "iArr", "jArr", "I", DBDataCollection.COUNT, "<set-?>", "()I", "topI", "topJ", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public float[] tArr = new float[256];

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public int[] orderArr = new int[256];

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public int[] iArr = new int[256];

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public int[] jArr = new int[256];

        /* renamed from: e, reason: from kotlin metadata */
        public int count;

        /* renamed from: f, reason: from kotlin metadata */
        public int topI;

        /* renamed from: g, reason: from kotlin metadata */
        public int topJ;

        /* renamed from: a, reason: from getter */
        public final int getTopI() {
            return this.topI;
        }

        /* renamed from: b, reason: from getter */
        public final int getTopJ() {
            return this.topJ;
        }

        public final void c() {
            float[] fArr = this.tArr;
            int length = fArr.length * 2;
            float[] fArrCopyOf = Arrays.copyOf(fArr, length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, newSize)");
            this.tArr = fArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.orderArr, length);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.orderArr = iArrCopyOf;
            int[] iArrCopyOf2 = Arrays.copyOf(this.iArr, length);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(this, newSize)");
            this.iArr = iArrCopyOf2;
            int[] iArrCopyOf3 = Arrays.copyOf(this.jArr, length);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf3, "copyOf(this, newSize)");
            this.jArr = iArrCopyOf3;
        }

        public final boolean d() {
            return this.count == 0;
        }

        public final boolean e(int a, int b) {
            float[] fArr = this.tArr;
            float f = fArr[a];
            float f2 = fArr[b];
            if (f < f2) {
                return true;
            }
            if (f > f2) {
                return false;
            }
            int[] iArr = this.orderArr;
            return iArr[a] < iArr[b];
        }

        public final void f() {
            int i = this.count;
            if (i == 0) {
                throw new IllegalStateException("FmmHeap.pop 空堆");
            }
            int[] iArr = this.iArr;
            int i2 = 0;
            this.topI = iArr[0];
            int[] iArr2 = this.jArr;
            this.topJ = iArr2[0];
            int i3 = i - 1;
            this.count = i3;
            if (i3 <= 0) {
                return;
            }
            float[] fArr = this.tArr;
            fArr[0] = fArr[i3];
            int[] iArr3 = this.orderArr;
            iArr3[0] = iArr3[i3];
            iArr[0] = iArr[i3];
            iArr2[0] = iArr2[i3];
            while (true) {
                int i4 = i2 * 2;
                int i5 = i4 + 1;
                int i6 = this.count;
                if (i5 >= i6) {
                    return;
                }
                int i7 = i4 + 2;
                if (i7 >= i6 || !e(i7, i5)) {
                    i7 = i5;
                }
                if (!e(i7, i2)) {
                    return;
                }
                h(i2, i7);
                i2 = i7;
            }
        }

        public final void g(float t, int order, int i, int j) {
            if (this.count == this.tArr.length) {
                c();
            }
            int i2 = this.count;
            this.tArr[i2] = t;
            this.orderArr[i2] = order;
            this.iArr[i2] = i;
            this.jArr[i2] = j;
            this.count = i2 + 1;
            while (i2 > 0) {
                int i3 = (i2 - 1) / 2;
                if (!e(i2, i3)) {
                    return;
                }
                h(i2, i3);
                i2 = i3;
            }
        }

        public final void h(int a, int b) {
            float[] fArr = this.tArr;
            float f = fArr[a];
            fArr[a] = fArr[b];
            fArr[b] = f;
            int[] iArr = this.orderArr;
            int i = iArr[a];
            iArr[a] = iArr[b];
            iArr[b] = i;
            int[] iArr2 = this.iArr;
            int i2 = iArr2[a];
            iArr2[a] = iArr2[b];
            iArr2[b] = i2;
            int[] iArr3 = this.jArr;
            int i3 = iArr3[a];
            iArr3[a] = iArr3[b];
            iArr3[b] = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(byte[] f, float[] t, a heap, boolean negate, int orderStart, int rows, int cols) {
        int i;
        int i2 = cols;
        int i3 = orderStart;
        while (true) {
            if (heap.d()) {
                break;
            }
            heap.f();
            int topI = heap.getTopI();
            int topJ = heap.getTopJ();
            f[(topI * i2) + topJ] = negate ? (byte) 3 : (byte) 0;
            int i4 = i3;
            int i5 = 0;
            while (i5 < 4) {
                int i6 = topI + DI[i5];
                int i7 = topJ + DJ[i5];
                if (i6 <= 0 || i7 <= 0 || i6 >= rows || i7 >= i2) {
                    i = topI;
                } else {
                    int i8 = (i6 * i2) + i7;
                    if (f[i8] == 2) {
                        int i9 = i6 - 1;
                        int i10 = i7 - 1;
                        float fC = c(i9, i7, i6, i10, f, t, i2);
                        int i11 = i6 + 1;
                        i2 = cols;
                        float fC2 = c(i11, i7, i6, i10, f, t, i2);
                        int i12 = i7 + 1;
                        i = topI;
                        float fE = e(fC, fC2, c(i9, i7, i6, i12, f, t, i2), c(i11, i7, i6, i12, f, t, i2));
                        t[i8] = fE;
                        f[i8] = 1;
                        heap.g(fE, i4, i6, i7);
                        i4++;
                    }
                }
                i5++;
                topI = i;
            }
            i3 = i4;
        }
        if (negate) {
            for (int i13 = 0; i13 < rows; i13++) {
                for (int i14 = 0; i14 < i2; i14++) {
                    int i15 = (i13 * i2) + i14;
                    if (f[i15] == 3) {
                        f[i15] = 0;
                        t[i15] = -t[i15];
                    }
                }
            }
        }
        return i3;
    }

    public final void b(byte[] src, byte[] dst, int rows, int cols) {
        ArraysKt.fill$default(dst, (byte) 0, 0, 0, 6, (Object) null);
        for (int i = 0; i < rows; i++) {
            for (int i2 = 0; i2 < cols; i2++) {
                int i3 = (i * cols) + i2;
                boolean z = true;
                boolean z2 = src[i3] != 0;
                if (z2) {
                    z = z2;
                } else {
                    for (int i4 = 0; i4 < 4; i4++) {
                        int i5 = CROSS_DX[i4] + i2;
                        int i6 = CROSS_DY[i4] + i;
                        if (i5 >= 0 && i6 >= 0 && i5 < cols && i6 < rows && src[(i6 * cols) + i5] != 0) {
                            break;
                        }
                    }
                    z = z2;
                }
                if (z) {
                    byte b = src[i3];
                    if (b == 0) {
                        b = 2;
                    }
                    dst[i3] = b;
                }
            }
        }
    }

    public final float c(int i1, int j1, int i2, int j2, byte[] f, float[] t, int cols) {
        int i = (i1 * cols) + j1;
        float f2 = t[i];
        int i3 = (i2 * cols) + j2;
        float f3 = t[i3];
        float fMin = Math.min(f2, f3);
        if (f[i] == 2) {
            return f[i3] != 2 ? f3 + 1.0f : fMin + 1.0f;
        }
        if (f[i3] == 2) {
            return f2 + 1.0f;
        }
        return Math.abs(f2 - f3) >= 1.0f ? fMin + 1.0f : (float) ((f2 + f3 + Math.sqrt(2.0d - (r1 * r1))) * 0.5d);
    }

    public final void d(@NotNull byte[] rgb, @NotNull byte[] mask01, int w, int h, int radius) {
        Intrinsics.checkNotNullParameter(rgb, "rgb");
        Intrinsics.checkNotNullParameter(mask01, "mask01");
        if (w <= 0 || h <= 0) {
            throw new IllegalArgumentException("inpaintRgb888 尺寸非法: w=" + w + " h=" + h);
        }
        int i = w * h;
        int i2 = i * 3;
        if (rgb.length < i2) {
            throw new IllegalArgumentException("inpaintRgb888 rgb 缓冲长度不足: " + rgb.length + " < " + i2);
        }
        if (mask01.length < i) {
            throw new IllegalArgumentException("inpaintRgb888 mask 缓冲长度不足: " + mask01.length + " < " + i);
        }
        int iMax = Math.max(1, Math.min(radius, 100));
        int i3 = h + 2;
        int i4 = w + 2;
        int i5 = i3 * i4;
        byte[] bArr = new byte[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            bArr[i6] = 0;
        }
        for (int i7 = 0; i7 < h; i7++) {
            for (int i8 = 0; i8 < w; i8++) {
                if (mask01[(i7 * w) + i8] != 0) {
                    bArr[((i7 + 1) * i4) + i8 + 1] = 2;
                }
            }
        }
        k(bArr, i3, i4);
        byte[] bArr2 = new byte[i5];
        b(bArr, bArr2, i3, i4);
        byte[] bArr3 = new byte[i5];
        for (int i9 = 0; i9 < i5; i9++) {
            bArr3[i9] = 0;
        }
        float[] fArr = new float[i5];
        for (int i10 = 0; i10 < i5; i10++) {
            fArr[i10] = 1000000.0f;
        }
        for (int i11 = 0; i11 < i5; i11++) {
            if (bArr2[i11] != 0) {
                bArr3[i11] = 1;
                fArr[i11] = 0.0f;
            }
            if (bArr[i11] == 2) {
                bArr3[i11] = 2;
            }
        }
        byte[] bArr4 = new byte[i5];
        h(bArr, bArr4, i3, i4, iMax);
        i(bArr4, bArr, i5);
        a aVar = new a();
        int iG = g(aVar, bArr2, i3, i4, 0);
        i(bArr4, bArr2, i5);
        k(bArr4, i3, i4);
        a(bArr4, fArr, aVar, true, iG, i3, i4);
        a aVar2 = new a();
        l(bArr3, fArr, rgb, w, h, iMax, aVar2, g(aVar2, bArr2, i3, i4, 0));
    }

    public final float e(float a2, float b, float c, float d) {
        return Math.min(Math.min(a2, b), Math.min(c, d));
    }

    public final int f(byte[] rgb, int y, int x, int w, int ch) {
        return rgb[(((y * w) + x) * 3) + ch] & 255;
    }

    public final int g(a heap, byte[] band, int rows, int cols, int orderStart) {
        for (int i = 0; i < rows; i++) {
            for (int i2 = 0; i2 < cols; i2++) {
                if (band[(i * cols) + i2] != 0) {
                    heap.g(0.0f, orderStart, i, i2);
                    orderStart++;
                }
            }
        }
        return orderStart;
    }

    public final void h(byte[] src, byte[] dst, int rows, int cols, int range) {
        byte b;
        ArraysKt.fill$default(dst, (byte) 0, 0, 0, 6, (Object) null);
        for (int i = 0; i < rows; i++) {
            for (int i2 = 0; i2 < cols; i2++) {
                int i3 = -range;
                boolean z = false;
                byte b2 = 0;
                for (int i4 = i3; i4 <= range && !z; i4++) {
                    if (i3 <= range) {
                        int i5 = i3;
                        while (true) {
                            int i6 = i2 + i5;
                            int i7 = i + i4;
                            if (i6 >= 0 && i7 >= 0 && i6 < cols && i7 < rows && (b = src[(i7 * cols) + i6]) != 0) {
                                z = true;
                                b2 = b;
                                break;
                            } else if (i5 != range) {
                                i5++;
                            }
                        }
                    }
                }
                if (z) {
                    dst[(i * cols) + i2] = b2;
                }
            }
        }
    }

    public final void i(byte[] dst, byte[] sub, int n) {
        for (int i = 0; i < n; i++) {
            int i2 = (dst[i] & 255) - (sub[i] & 255);
            if (i2 <= 0) {
                i2 = 0;
            }
            dst[i] = (byte) i2;
        }
    }

    public final byte j(float v) {
        int i = (int) (v + 0.5f);
        if (i < 0) {
            return (byte) 0;
        }
        if (i > 255) {
            return (byte) -1;
        }
        return (byte) i;
    }

    public final void k(byte[] img, int rows, int cols) {
        for (int i = 0; i < cols; i++) {
            img[i] = 0;
            img[((rows - 1) * cols) + i] = 0;
        }
        int i2 = rows - 1;
        for (int i3 = 1; i3 < i2; i3++) {
            int i4 = i3 * cols;
            img[i4] = 0;
            img[i4 + (cols - 1)] = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x041d A[LOOP:5: B:71:0x01a9->B:126:0x041d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x046e A[LOOP:6: B:132:0x046c->B:133:0x046e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x044c A[EDGE_INSN: B:145:0x044c->B:128:0x044c BREAK  A[LOOP:5: B:71:0x01a9->B:126:0x041d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(byte[] f, float[] t, byte[] rgb, int w, int h, int range, a heap, int orderStart) {
        float[] fArr;
        int i;
        float[] fArr2;
        int i2;
        int i3;
        int i4;
        int i5;
        float[] fArr3;
        float[] fArr4;
        int i6;
        int i7;
        float f2;
        float f3;
        int i8;
        float f4;
        float f5;
        int i9;
        int i10;
        vuj vujVar;
        byte b;
        int i11;
        int i12;
        int i13;
        int i14;
        float f6;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        float f7;
        int i29;
        float f8;
        float f9;
        int i30;
        int i31;
        int i32;
        float f10;
        float f11;
        float fSqrt;
        int i33 = w;
        int i34 = h;
        int i35 = i33 + 2;
        float[] fArr5 = new float[3];
        float[] fArr6 = new float[3];
        float[] fArr7 = new float[3];
        float[] fArr8 = new float[3];
        int i36 = range * range;
        int i37 = (range * 2) + 1;
        float[] fArr9 = new float[i37 * i37];
        int i38 = -range;
        if (i38 <= range) {
            int i39 = i38;
            while (true) {
                if (i38 <= range) {
                    int i40 = i38;
                    while (true) {
                        float f12 = -i40;
                        float f13 = -i39;
                        float f14 = (f12 * f12) + (f13 * f13);
                        int i41 = ((i39 + range) * i37) + i40 + range;
                        fArr = fArr5;
                        if (f14 == 0.0f) {
                            fSqrt = 0.0f;
                        } else {
                            double d = f14;
                            fSqrt = (float) (1.0d / (d * Math.sqrt(d)));
                        }
                        fArr9[i41] = fSqrt;
                        if (i40 == range) {
                            break;
                        }
                        i40++;
                        fArr5 = fArr;
                    }
                } else {
                    fArr = fArr5;
                }
                if (i39 == range) {
                    break;
                }
                i39++;
                fArr5 = fArr;
            }
        } else {
            fArr = fArr5;
        }
        int i42 = orderStart;
        while (!heap.d()) {
            heap.f();
            int topI = heap.getTopI();
            int topJ = heap.getTopJ();
            f[(topI * i35) + topJ] = 0;
            int i43 = 0;
            while (i43 < 4) {
                int i44 = DI[i43] + topI;
                int i45 = DJ[i43] + topJ;
                if (i44 <= 0 || i45 <= 0 || i44 > (i6 = i34 + 1) || i45 > (i7 = i33 + 1)) {
                    i = i36;
                    fArr2 = fArr9;
                    i2 = i43;
                    i3 = i35;
                    i4 = topI;
                    i5 = topJ;
                    fArr3 = fArr6;
                    fArr4 = fArr7;
                } else {
                    int i46 = i44 * i35;
                    int i47 = i46 + i45;
                    int i48 = i36;
                    i4 = topI;
                    if (f[i47] != 2) {
                        fArr2 = fArr9;
                        i2 = i43;
                        i3 = i35;
                        i5 = topJ;
                        fArr3 = fArr6;
                        fArr4 = fArr7;
                        i = i48;
                    } else {
                        float[] fArr10 = fArr9;
                        int i49 = i44 - 1;
                        i2 = i43;
                        int i50 = i45 - 1;
                        fArr2 = fArr10;
                        int i51 = i42;
                        int i52 = i6;
                        int i53 = i48;
                        float fC = c(i49, i45, i44, i50, f, t, i35);
                        int i54 = i44 + 1;
                        i5 = topJ;
                        float fC2 = c(i54, i45, i44, i50, f, t, i35);
                        int i55 = i45 + 1;
                        fArr3 = fArr6;
                        fArr4 = fArr7;
                        float fE = e(fC, fC2, c(i49, i45, i44, i55, f, t, i35), c(i54, i45, i44, i55, f, t, i35));
                        t[i47] = fE;
                        int i56 = i46 + i55;
                        if (f[i56] != 2) {
                            int i57 = i46 + i50;
                            f3 = f[i57] != 2 ? (t[i56] - t[i57]) * 0.5f : t[i56] - fE;
                        } else {
                            int i58 = i46 + i50;
                            if (f[i58] != 2) {
                                f3 = fE - t[i58];
                            } else {
                                f2 = 0.0f;
                                i8 = (i54 * i35) + i45;
                                if (f[i8] == 2) {
                                    int i59 = (i49 * i35) + i45;
                                    f5 = f[i59] != 2 ? (t[i8] - t[i59]) * 0.5f : t[i8] - fE;
                                } else {
                                    int i60 = (i49 * i35) + i45;
                                    if (f[i60] != 2) {
                                        f5 = fE - t[i60];
                                    } else {
                                        f4 = 0.0f;
                                        ArraysKt.fill$default(fArr, 0.0f, 0, 0, 6, (Object) null);
                                        ArraysKt.fill$default(fArr3, 0.0f, 0, 0, 6, (Object) null);
                                        ArraysKt.fill$default(fArr4, 0.0f, 0, 0, 6, (Object) null);
                                        ArraysKt.fill$default(fArr8, 1.0E-20f, 0, 0, 6, (Object) null);
                                        float f15 = t[i47];
                                        i9 = i44 - range;
                                        i10 = i44 + range;
                                        if (i9 <= i10) {
                                            int i61 = i9;
                                            while (true) {
                                                int i62 = i61 - 1;
                                                byte b2 = 1;
                                                int i63 = i62 + (i61 == 1 ? 1 : 0);
                                                int i64 = i62 - (i61 == i34 ? 1 : 0);
                                                int i65 = i45 - range;
                                                int i66 = i45 + range;
                                                if (i65 <= i66) {
                                                    while (true) {
                                                        int i67 = i65 - 1;
                                                        int i68 = i67 + (i65 == b2 ? b2 : (byte) 0);
                                                        int i69 = i67 - (i65 == i33 ? b2 : (byte) 0);
                                                        if (i61 <= 0 || i65 <= 0) {
                                                            i13 = i10;
                                                            b = b2;
                                                            i17 = i63;
                                                            i18 = i66;
                                                            i3 = i35;
                                                            i14 = i7;
                                                            i19 = i64;
                                                            i = i53;
                                                            i15 = i52;
                                                        } else {
                                                            i3 = i35;
                                                            int i70 = i52;
                                                            if (i61 >= i70 || i65 >= i7) {
                                                                i13 = i10;
                                                                b = b2;
                                                                i17 = i63;
                                                                i18 = i66;
                                                                i15 = i70;
                                                                i14 = i7;
                                                                i19 = i64;
                                                                i = i53;
                                                            } else {
                                                                int i71 = i61 * i3;
                                                                int i72 = i71 + i65;
                                                                int i73 = i10;
                                                                if (f[i72] != 2) {
                                                                    int i74 = i65 - i45;
                                                                    int i75 = i61 - i44;
                                                                    int i76 = i61;
                                                                    i15 = i70;
                                                                    int i77 = i53;
                                                                    if ((i74 * i74) + (i75 * i75) <= i77) {
                                                                        float f16 = -i74;
                                                                        float f17 = -i75;
                                                                        float f18 = fArr2[((i75 + range) * i37) + i74 + range];
                                                                        float fAbs = 1.0f / (Math.abs(t[i72] - f15) + 1.0f);
                                                                        float f19 = (f16 * f2) + (f17 * f4);
                                                                        if (Math.abs(f19) <= 0.01f) {
                                                                            f19 = 1.0E-6f;
                                                                        }
                                                                        float fAbs2 = Math.abs(f18 * fAbs * f19);
                                                                        int i78 = i65;
                                                                        int i79 = 0;
                                                                        while (i79 < 3) {
                                                                            float f20 = f17;
                                                                            if (f[i71 + i78 + 1] == 2) {
                                                                                int i80 = i63;
                                                                                i22 = i66;
                                                                                i23 = i68;
                                                                                i24 = i73;
                                                                                i25 = i7;
                                                                                i26 = i78;
                                                                                i27 = i77;
                                                                                i28 = i76;
                                                                                f7 = f16;
                                                                                if (f[i71 + i67] != 2) {
                                                                                    i29 = i80;
                                                                                    f9 = f(rgb, i80, i69, w, i79) - f(rgb, i80, i23 - 1, w, i79);
                                                                                    f8 = f9;
                                                                                } else {
                                                                                    i29 = i80;
                                                                                    f8 = 0.0f;
                                                                                }
                                                                            } else if (f[i71 + i67] != 2) {
                                                                                i22 = i66;
                                                                                int i81 = i33;
                                                                                i24 = i73;
                                                                                i25 = i7;
                                                                                i26 = i78;
                                                                                i27 = i77;
                                                                                i28 = i76;
                                                                                f7 = f16;
                                                                                f9 = (f(rgb, r2, i69 + 1, i81, i79) - f(rgb, r2, i68 - 1, w, i79)) * 2.0f;
                                                                                i29 = i63;
                                                                                i23 = i68;
                                                                                f8 = f9;
                                                                            } else {
                                                                                int i82 = i63;
                                                                                i22 = i66;
                                                                                i24 = i73;
                                                                                i25 = i7;
                                                                                i26 = i78;
                                                                                i27 = i77;
                                                                                i28 = i76;
                                                                                f7 = f16;
                                                                                int i83 = i68;
                                                                                i23 = i83;
                                                                                f8 = f(rgb, i82, i69 + 1, w, i79) - f(rgb, i82, i83, w, i79);
                                                                                i29 = i82;
                                                                            }
                                                                            if (f[((i28 + 1) * i3) + i26] == 2) {
                                                                                int i84 = i23;
                                                                                i30 = i29;
                                                                                if (f[(i62 * i3) + i26] != 2) {
                                                                                    int i85 = i64;
                                                                                    i32 = i85;
                                                                                    i31 = i84;
                                                                                    f11 = f(rgb, i85, i84, w, i79) - f(rgb, i30 - 1, i84, w, i79);
                                                                                    f10 = f11;
                                                                                } else {
                                                                                    i31 = i84;
                                                                                    i32 = i64;
                                                                                    f10 = 0.0f;
                                                                                }
                                                                            } else if (f[(i62 * i3) + i26] != 2) {
                                                                                int i86 = i23;
                                                                                i32 = i64;
                                                                                i30 = i29;
                                                                                f10 = (f(rgb, i64 + 1, i86, w, i79) - f(rgb, i29 - 1, i86, w, i79)) * 2.0f;
                                                                                i31 = i86;
                                                                            } else {
                                                                                int i87 = i23;
                                                                                int i88 = i29;
                                                                                i30 = i88;
                                                                                f11 = f(rgb, i64 + 1, i87, w, i79) - f(rgb, i88, i87, w, i79);
                                                                                i31 = i87;
                                                                                i32 = i64;
                                                                                f10 = f11;
                                                                            }
                                                                            fArr[i79] = fArr[i79] + (f(rgb, r2, i67, w, i79) * fAbs2);
                                                                            fArr3[i79] = fArr3[i79] - ((f8 * fAbs2) * f7);
                                                                            fArr4[i79] = fArr4[i79] - ((f10 * fAbs2) * f20);
                                                                            fArr8[i79] = fArr8[i79] + fAbs2;
                                                                            i79++;
                                                                            i66 = i22;
                                                                            f4 = f4;
                                                                            i64 = i32;
                                                                            f16 = f7;
                                                                            f17 = f20;
                                                                            i68 = i31;
                                                                            i63 = i30;
                                                                            i62 = i62;
                                                                            i76 = i28;
                                                                            i77 = i27;
                                                                            i78 = i26;
                                                                            i7 = i25;
                                                                            i73 = i24;
                                                                            i33 = w;
                                                                        }
                                                                        vujVar = this;
                                                                        i17 = i63;
                                                                        i18 = i66;
                                                                        i19 = i64;
                                                                        i20 = i62;
                                                                        i13 = i73;
                                                                        b = 1;
                                                                        i14 = i7;
                                                                        f6 = f4;
                                                                        i21 = i78;
                                                                        i = i77;
                                                                        i16 = i76;
                                                                        if (i21 == i18) {
                                                                            break;
                                                                        }
                                                                        i65 = i21 + 1;
                                                                        i61 = i16;
                                                                        i10 = i13;
                                                                        i66 = i18;
                                                                        f4 = f6;
                                                                        i35 = i3;
                                                                        i53 = i;
                                                                        i7 = i14;
                                                                        i52 = i15;
                                                                        i64 = i19;
                                                                        i63 = i17;
                                                                        i33 = w;
                                                                        i62 = i20;
                                                                        b2 = b;
                                                                    } else {
                                                                        vujVar = this;
                                                                        i17 = i63;
                                                                        i18 = i66;
                                                                        i = i77;
                                                                        i19 = i64;
                                                                        i20 = i62;
                                                                        i13 = i73;
                                                                        i16 = i76;
                                                                        b = 1;
                                                                    }
                                                                } else {
                                                                    i17 = i63;
                                                                    i18 = i66;
                                                                    i15 = i70;
                                                                    i19 = i64;
                                                                    i = i53;
                                                                    i20 = i62;
                                                                    i13 = i73;
                                                                    b = 1;
                                                                    vujVar = this;
                                                                    i16 = i61;
                                                                }
                                                                i14 = i7;
                                                                f6 = f4;
                                                                i21 = i65;
                                                                if (i21 == i18) {
                                                                }
                                                            }
                                                        }
                                                        i20 = i62;
                                                        vujVar = this;
                                                        i16 = i61;
                                                        i21 = i65;
                                                        f6 = f4;
                                                        if (i21 == i18) {
                                                        }
                                                    }
                                                } else {
                                                    i13 = i10;
                                                    b = 1;
                                                    i3 = i35;
                                                    i14 = i7;
                                                    f6 = f4;
                                                    i = i53;
                                                    i15 = i52;
                                                    vujVar = this;
                                                    i16 = i61;
                                                }
                                                if (i16 == i13) {
                                                    break;
                                                }
                                                i61 = i16 + 1;
                                                i34 = h;
                                                i10 = i13;
                                                f4 = f6;
                                                i35 = i3;
                                                i53 = i;
                                                i7 = i14;
                                                i52 = i15;
                                                i33 = w;
                                            }
                                        } else {
                                            vujVar = this;
                                            i3 = i35;
                                            i = i53;
                                            b = 1;
                                        }
                                        i11 = 0;
                                        for (i12 = 3; i11 < i12; i12 = 3) {
                                            float f21 = fArr3[i11];
                                            float f22 = fArr4[i11];
                                            rgb[(((i49 * w) + i50) * 3) + i11] = vujVar.j((fArr[i11] / fArr8[i11]) + ((fArr3[i11] + fArr4[i11]) / (((float) Math.sqrt((f21 * f21) + (f22 * f22))) + 1.0E-20f)));
                                            i11++;
                                        }
                                        f[i47] = b;
                                        heap.g(fE, i51, i44, i45);
                                        i42 = i51 + 1;
                                        i33 = w;
                                        i34 = h;
                                        topI = i4;
                                        i43 = i2 + 1;
                                        fArr9 = fArr2;
                                        fArr6 = fArr3;
                                        topJ = i5;
                                        fArr7 = fArr4;
                                        i35 = i3;
                                        i36 = i;
                                    }
                                }
                                f4 = f5;
                                ArraysKt.fill$default(fArr, 0.0f, 0, 0, 6, (Object) null);
                                ArraysKt.fill$default(fArr3, 0.0f, 0, 0, 6, (Object) null);
                                ArraysKt.fill$default(fArr4, 0.0f, 0, 0, 6, (Object) null);
                                ArraysKt.fill$default(fArr8, 1.0E-20f, 0, 0, 6, (Object) null);
                                float f152 = t[i47];
                                i9 = i44 - range;
                                i10 = i44 + range;
                                if (i9 <= i10) {
                                }
                                i11 = 0;
                                while (i11 < i12) {
                                }
                                f[i47] = b;
                                heap.g(fE, i51, i44, i45);
                                i42 = i51 + 1;
                                i33 = w;
                                i34 = h;
                                topI = i4;
                                i43 = i2 + 1;
                                fArr9 = fArr2;
                                fArr6 = fArr3;
                                topJ = i5;
                                fArr7 = fArr4;
                                i35 = i3;
                                i36 = i;
                            }
                        }
                        f2 = f3;
                        i8 = (i54 * i35) + i45;
                        if (f[i8] == 2) {
                        }
                        f4 = f5;
                        ArraysKt.fill$default(fArr, 0.0f, 0, 0, 6, (Object) null);
                        ArraysKt.fill$default(fArr3, 0.0f, 0, 0, 6, (Object) null);
                        ArraysKt.fill$default(fArr4, 0.0f, 0, 0, 6, (Object) null);
                        ArraysKt.fill$default(fArr8, 1.0E-20f, 0, 0, 6, (Object) null);
                        float f1522 = t[i47];
                        i9 = i44 - range;
                        i10 = i44 + range;
                        if (i9 <= i10) {
                        }
                        i11 = 0;
                        while (i11 < i12) {
                        }
                        f[i47] = b;
                        heap.g(fE, i51, i44, i45);
                        i42 = i51 + 1;
                        i33 = w;
                        i34 = h;
                        topI = i4;
                        i43 = i2 + 1;
                        fArr9 = fArr2;
                        fArr6 = fArr3;
                        topJ = i5;
                        fArr7 = fArr4;
                        i35 = i3;
                        i36 = i;
                    }
                }
                i33 = w;
                i34 = h;
                topI = i4;
                i43 = i2 + 1;
                fArr9 = fArr2;
                fArr6 = fArr3;
                topJ = i5;
                fArr7 = fArr4;
                i35 = i3;
                i36 = i;
            }
            i33 = w;
            i34 = h;
            i36 = i36;
        }
    }
}
