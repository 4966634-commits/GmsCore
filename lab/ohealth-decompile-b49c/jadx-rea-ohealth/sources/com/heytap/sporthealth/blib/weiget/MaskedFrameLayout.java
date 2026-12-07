package com.heytap.sporthealth.blib.weiget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.internal.view.SupportMenu;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.weiget.MaskedFrameLayout;
import com.oplus.aiunit.vision.ml0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 f2\u00020\u0001:\u0003ghiB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010$\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u001eJ!\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010/J3\u00106\u001a\u0004\u0018\u0001052\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107R*\u0010@\u001a\u0002082\u0006\u00109\u001a\u0002088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010CR\u0014\u0010G\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FRF\u0010O\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\f\u0018\u00010H2\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\f\u0018\u00010H8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010_\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010QR\u0014\u0010a\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010QR\u0014\u0010c\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010\\R\u0014\u0010e\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010\\¨\u0006j"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Bitmap;", "bitmap", "", "setMaskBitmap", "(Landroid/graphics/Bitmap;)V", "color", "setFillColor", "(Ljava/lang/Integer;)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "onDrawForeground", "k", "()V", "maskW", "maskH", "", "viewW", "viewH", "c", "(IIFF)V", "", "j", "()Z", "g", "mask", "Landroid/graphics/Matrix;", "matrix", "Landroid/graphics/RectF;", "d", "(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;)Landroid/graphics/RectF;", "", "pixels", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "alphaThreshold", "Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout$BoundingBox;", "e", "([IIII)Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout$BoundingBox;", "Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout$MaskMode;", "value", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout$MaskMode;", "getMaskMode", "()Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout$MaskMode;", "setMaskMode", "(Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout$MaskMode;)V", "maskMode", "Landroid/graphics/Bitmap;", "maskBitmap", "Ljava/lang/Integer;", "fillColor", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/Matrix;", "maskMatrix", "Lkotlin/Function1;", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/jvm/functions/Function1;", "getOnMaskBoundsDetected", "()Lkotlin/jvm/functions/Function1;", "setOnMaskBoundsDetected", "(Lkotlin/jvm/functions/Function1;)V", "onMaskBoundsDetected", "n", "Landroid/graphics/RectF;", "debugBoundsRect", "Ljava/lang/Thread;", "o", "Ljava/lang/Thread;", "boundsCalcJob", TtmlNode.TAG_P, "I", "boundsCalcGeneration", "Landroid/graphics/Paint;", "q", "Landroid/graphics/Paint;", "debugBoundsPaint", "r", "srcRect", CmcdData.STREAMING_FORMAT_SS, "dstRect", "t", "dstInPaint", "u", "dstOutPaint", "v", "MaskMode", "BoundingBox", "Companion", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaskedFrameLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaskedFrameLayout.kt\ncom/heytap/sporthealth/blib/weiget/MaskedFrameLayout\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,324:1\n254#2:325\n1#3:326\n*S KotlinDebug\n*F\n+ 1 MaskedFrameLayout.kt\ncom/heytap/sporthealth/blib/weiget/MaskedFrameLayout\n*L\n200#1:325\n*E\n"})
/* loaded from: classes10.dex */
public final class MaskedFrameLayout extends FrameLayout {
    public static final int w = 8;
    public static boolean x = ml0.l();
    public static boolean y;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public MaskMode maskMode;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Bitmap maskBitmap;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Integer fillColor;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Matrix maskMatrix;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Function1<? super RectF, Unit> onMaskBoundsDetected;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public RectF debugBoundsRect;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Thread boundsCalcJob;

    /* renamed from: p, reason: from kotlin metadata */
    public int boundsCalcGeneration;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Paint debugBoundsPaint;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final RectF srcRect;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final RectF dstRect;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Paint dstInPaint;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Paint dstOutPaint;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout$BoundingBox;", "", "", "top", "bottom", TtmlNode.LEFT, TtmlNode.RIGHT, "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "c", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BoundingBox {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int top;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int bottom;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int left;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int right;

        public BoundingBox(int i, int i2, int i3, int i4) {
            this.top = i;
            this.bottom = i2;
            this.left = i3;
            this.right = i4;
        }

        /* renamed from: a, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        /* renamed from: b, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        /* renamed from: c, reason: from getter */
        public final int getRight() {
            return this.right;
        }

        /* renamed from: d, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BoundingBox)) {
                return false;
            }
            BoundingBox boundingBox = (BoundingBox) other;
            return this.top == boundingBox.top && this.bottom == boundingBox.bottom && this.left == boundingBox.left && this.right == boundingBox.right;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.top) * 31) + Integer.hashCode(this.bottom)) * 31) + Integer.hashCode(this.left)) * 31) + Integer.hashCode(this.right);
        }

        @NotNull
        public String toString() {
            return "BoundingBox(top=" + this.top + ", bottom=" + this.bottom + ", left=" + this.left + ", right=" + this.right + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/MaskedFrameLayout$MaskMode;", "", "<init>", "(Ljava/lang/String;I)V", "KEEP_OPAQUE", "KEEP_TRANSPARENT", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MaskMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MaskMode[] $VALUES;
        public static final MaskMode KEEP_OPAQUE = new MaskMode("KEEP_OPAQUE", 0);
        public static final MaskMode KEEP_TRANSPARENT = new MaskMode("KEEP_TRANSPARENT", 1);

        private static final /* synthetic */ MaskMode[] $values() {
            return new MaskMode[]{KEEP_OPAQUE, KEEP_TRANSPARENT};
        }

        static {
            MaskMode[] maskModeArr$values = $values();
            $VALUES = maskModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(maskModeArr$values);
        }

        private MaskMode(String str, int i) {
        }

        @NotNull
        public static EnumEntries<MaskMode> getEntries() {
            return $ENTRIES;
        }

        public static MaskMode valueOf(String str) {
            return (MaskMode) Enum.valueOf(MaskMode.class, str);
        }

        public static MaskMode[] values() {
            return (MaskMode[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MaskedFrameLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ BoundingBox f(MaskedFrameLayout maskedFrameLayout, int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            i3 = 128;
        }
        return maskedFrameLayout.e(iArr, i, i2, i3);
    }

    public static final void h(final MaskedFrameLayout maskedFrameLayout, final Bitmap bitmap, Matrix matrix, final int i) {
        final RectF rectFD;
        if (Thread.currentThread().isInterrupted() || (rectFD = maskedFrameLayout.d(bitmap, matrix)) == null) {
            return;
        }
        maskedFrameLayout.post(new Runnable() { // from class: com.oplus.aiunit.vision.dab
            @Override // java.lang.Runnable
            public final void run() {
                MaskedFrameLayout.i(i, maskedFrameLayout, bitmap, rectFD);
            }
        });
    }

    public static final void i(int i, MaskedFrameLayout maskedFrameLayout, Bitmap bitmap, RectF rectF) {
        if (i == maskedFrameLayout.boundsCalcGeneration && maskedFrameLayout.maskBitmap == bitmap && !bitmap.isRecycled()) {
            if (y) {
                maskedFrameLayout.debugBoundsRect = new RectF(rectF);
                maskedFrameLayout.invalidate();
            }
            Function1<? super RectF, Unit> function1 = maskedFrameLayout.onMaskBoundsDetected;
            if (function1 != null) {
                function1.invoke(rectF);
            }
        }
    }

    public final void c(int maskW, int maskH, float viewW, float viewH) {
        if (maskW <= 0 || maskH <= 0) {
            return;
        }
        float f = maskH * viewW;
        if (Math.abs((maskW * viewH) - f) > f * 0.001f) {
            String str = "Mask aspect ratio mismatch: mask=" + maskW + "x" + maskH + ", view=" + ((int) viewW) + "x" + ((int) viewH) + ". MaskedFrameLayout requires equal aspect ratio to avoid CENTER crop.";
            if (x) {
                throw new IllegalStateException(str);
            }
        }
    }

    public final RectF d(Bitmap mask, Matrix matrix) {
        boolean z = mask.getConfig() == Bitmap.Config.HARDWARE;
        if (z && (mask = mask.copy(Bitmap.Config.ARGB_8888, false)) == null) {
            return null;
        }
        Bitmap bitmap = mask;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                int[] iArr = new int[width * height];
                bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                if (f(this, iArr, width, height, 0, 8, null) == null) {
                    if (z && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    return null;
                }
                RectF rectF = new RectF(r12.getLeft(), r12.getTop(), r12.getRight() + 1, r12.getBottom() + 1);
                matrix.mapRect(rectF);
                if (z && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return rectF;
            }
            if (z && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return null;
        } finally {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        RectF rectF;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.maskBitmap;
        if ((bitmap == null || bitmap.isRecycled()) && this.fillColor == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        Integer num = this.fillColor;
        if (num != null) {
            canvas.drawColor(num.intValue());
        }
        super.dispatchDraw(canvas);
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(bitmap, this.maskMatrix, this.maskMode == MaskMode.KEEP_OPAQUE ? this.dstInPaint : this.dstOutPaint);
        }
        canvas.restoreToCount(iSaveLayer);
        if (!y || bitmap == null || bitmap.isRecycled() || (rectF = this.debugBoundsRect) == null) {
            return;
        }
        canvas.drawRect(rectF, this.debugBoundsPaint);
    }

    public final BoundingBox e(int[] pixels, int width, int height, int alphaThreshold) {
        int i = -1;
        int i2 = -1;
        int i3 = width;
        int i4 = height;
        for (int i5 = 0; i5 < height; i5++) {
            int i6 = i5 * width;
            for (int i7 = 0; i7 < width; i7++) {
                if ((pixels[i6 + i7] >>> 24) > alphaThreshold) {
                    if (i7 < i3) {
                        i3 = i7;
                    }
                    if (i5 < i4) {
                        i4 = i5;
                    }
                    if (i7 > i) {
                        i = i7;
                    }
                    if (i5 > i2) {
                        i2 = i5;
                    }
                }
            }
        }
        if (i < 0) {
            return null;
        }
        return new BoundingBox(i4, i2, i3, i);
    }

    public final void g() {
        final Bitmap bitmap = this.maskBitmap;
        if (bitmap != null && j() && getWidth() > 0 && getHeight() > 0) {
            final int i = this.boundsCalcGeneration + 1;
            this.boundsCalcGeneration = i;
            final Matrix matrix = new Matrix(this.maskMatrix);
            Thread thread = this.boundsCalcJob;
            if (thread != null) {
                thread.interrupt();
            }
            Thread thread2 = new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.cab
                @Override // java.lang.Runnable
                public final void run() {
                    MaskedFrameLayout.h(this.i, bitmap, matrix, i);
                }
            });
            thread2.setDaemon(true);
            thread2.start();
            this.boundsCalcJob = thread2;
        }
    }

    @NotNull
    public final MaskMode getMaskMode() {
        return this.maskMode;
    }

    @Nullable
    public final Function1<RectF, Unit> getOnMaskBoundsDetected() {
        return this.onMaskBoundsDetected;
    }

    public final boolean j() {
        return this.onMaskBoundsDetected != null;
    }

    public final void k() {
        Bitmap bitmap = this.maskBitmap;
        if (bitmap == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        c(bitmap.getWidth(), bitmap.getHeight(), width, height);
        this.srcRect.set(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        this.dstRect.set(0.0f, 0.0f, width, height);
        this.maskMatrix.setRectToRect(this.srcRect, this.dstRect, Matrix.ScaleToFit.CENTER);
    }

    @Override // android.view.View
    public void onDrawForeground(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.maskBitmap;
        if (bitmap != null && !bitmap.isRecycled() && getWidth() > 0 && getHeight() > 0) {
            Drawable foreground = getForeground();
            Integer num = this.fillColor;
            if (foreground == null && num == null) {
                return;
            }
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
            super.onDrawForeground(canvas);
            canvas.drawBitmap(bitmap, this.maskMatrix, this.dstOutPaint);
            canvas.restoreToCount(iSaveLayer);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w2, int h, int oldw, int oldh) {
        super.onSizeChanged(w2, h, oldw, oldh);
        k();
        g();
    }

    public final void setFillColor(@Nullable Integer color) {
        this.fillColor = color;
        invalidate();
    }

    public final void setMaskBitmap(@Nullable Bitmap bitmap) {
        if (Intrinsics.areEqual(this.maskBitmap, bitmap)) {
            return;
        }
        this.maskBitmap = bitmap;
        k();
        this.debugBoundsRect = null;
        invalidate();
        if (bitmap != null) {
            g();
        }
    }

    public final void setMaskMode(@NotNull MaskMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.maskMode == value) {
            return;
        }
        this.maskMode = value;
        invalidate();
    }

    public final void setOnMaskBoundsDetected(@Nullable Function1<? super RectF, Unit> function1) {
        this.onMaskBoundsDetected = function1;
        if (function1 != null) {
            g();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MaskedFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MaskedFrameLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MaskedFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.maskMode = MaskMode.KEEP_OPAQUE;
        this.maskMatrix = new Matrix();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(SupportMenu.CATEGORY_MASK);
        paint.setStrokeWidth(4.0f);
        this.debugBoundsPaint = paint;
        this.srcRect = new RectF();
        this.dstRect = new RectF();
        Paint paint2 = new Paint(3);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.dstInPaint = paint2;
        Paint paint3 = new Paint(3);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.dstOutPaint = paint3;
        setWillNotDraw(false);
        setLayerType(2, null);
    }
}
