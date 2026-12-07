package com.heytap.health.watchface.provider.nfc;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/provider/nfc/NfcSlotImageScaler;", "", "<init>", "()V", "Ljava/io/File;", "source", "dest", "Lcom/heytap/health/watchface/provider/nfc/NfcSlotImageScaler$OutputFormat;", "format", "", "b", "(Ljava/io/File;Ljava/io/File;Lcom/heytap/health/watchface/provider/nfc/NfcSlotImageScaler$OutputFormat;)V", "", "sourceWidth", "sourceHeight", "maxWidth", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(III)Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "bitmap", "c", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "OutputFormat", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NfcSlotImageScaler {

    @NotNull
    public static final NfcSlotImageScaler a = new NfcSlotImageScaler();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/provider/nfc/NfcSlotImageScaler$OutputFormat;", "", "<init>", "(Ljava/lang/String;I)V", "Png", "Jpeg", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OutputFormat {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OutputFormat[] $VALUES;
        public static final OutputFormat Png = new OutputFormat("Png", 0);
        public static final OutputFormat Jpeg = new OutputFormat("Jpeg", 1);

        private static final /* synthetic */ OutputFormat[] $values() {
            return new OutputFormat[]{Png, Jpeg};
        }

        static {
            OutputFormat[] outputFormatArr$values = $values();
            $VALUES = outputFormatArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(outputFormatArr$values);
        }

        private OutputFormat(String str, int i) {
        }

        @NotNull
        public static EnumEntries<OutputFormat> getEntries() {
            return $ENTRIES;
        }

        public static OutputFormat valueOf(String str) {
            return (OutputFormat) Enum.valueOf(OutputFormat.class, str);
        }

        public static OutputFormat[] values() {
            return (OutputFormat[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OutputFormat.values().length];
            try {
                iArr[OutputFormat.Png.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OutputFormat.Jpeg.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final Pair<Integer, Integer> a(int sourceWidth, int sourceHeight, int maxWidth) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(sourceWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(sourceHeight, 1);
        if (iCoerceAtLeast <= maxWidth) {
            return TuplesKt.to(Integer.valueOf(iCoerceAtLeast), Integer.valueOf(iCoerceAtLeast2));
        }
        return TuplesKt.to(Integer.valueOf(maxWidth), Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt((iCoerceAtLeast2 * maxWidth) / iCoerceAtLeast), 1)));
    }

    public final void b(@NotNull File source, @NotNull File dest, @NotNull OutputFormat format) throws Throwable {
        Throwable th;
        Bitmap bitmapU;
        Exception exc;
        Bitmap bitmap;
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Intrinsics.checkNotNullParameter(format, "format");
        File parentFile = dest.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            hnp.g("NfcSlotImageScaler", "scaleImageToFile mkdir failed dest=" + dest + ", fallback copy");
            FilesKt.copyTo$default(source, dest, true, 0, 4, null);
            return;
        }
        Bitmap bitmap3 = null;
        try {
            bitmapU = in1.u(source.getAbsolutePath());
            if (bitmapU == null) {
                throw new IllegalStateException("getBestSampleBitmap null path=" + source.getAbsolutePath());
            }
            try {
                int width = bitmapU.getWidth();
                int height = bitmapU.getHeight();
                Bitmap bitmapC = c(bitmapU, 720);
                int i = a.$EnumSwitchMapping$0[format.ordinal()];
                if (i == 1) {
                    in1.K(bitmapC, dest.getAbsolutePath());
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    in1.J(bitmapC, dest.getAbsolutePath(), 95);
                }
                if (!dest.isFile() || dest.length() <= 0) {
                    throw new IllegalStateException("save produced empty file dest=" + dest);
                }
                hnp.d("NfcSlotImageScaler", "scaleImageToFile ok before=" + width + "x" + height + " after=" + bitmapC.getWidth() + "x" + bitmapC.getHeight() + " format=" + format + " dest=" + dest.getAbsolutePath());
                if (bitmapC != bitmapU && !bitmapC.isRecycled()) {
                    bitmapC.recycle();
                }
                if (bitmapU.isRecycled()) {
                    return;
                }
                bitmapU.recycle();
            } catch (Exception e) {
                exc = e;
                bitmap = null;
                bitmap2 = bitmapU;
                try {
                    hnp.g("NfcSlotImageScaler", "scaleImageToFile error: " + exc.getMessage() + ", fallback copy src=" + source.getAbsolutePath() + " dest=" + dest);
                    FilesKt.copyTo$default(source, dest, true, 0, 4, null);
                    if (bitmap != null && bitmap != bitmap2 && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    if (bitmap2 == null || bitmap2.isRecycled()) {
                        return;
                    }
                    bitmap2.recycle();
                } catch (Throwable th2) {
                    th = th2;
                    bitmap3 = bitmap;
                    bitmapU = bitmap2;
                    if (bitmap3 != null && bitmap3 != bitmapU && !bitmap3.isRecycled()) {
                        bitmap3.recycle();
                    }
                    if (bitmapU == null || bitmapU.isRecycled()) {
                        throw th;
                    }
                    bitmapU.recycle();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                }
                if (bitmapU == null) {
                    throw th;
                }
                throw th;
            }
        } catch (Exception e2) {
            exc = e2;
            bitmap = null;
            bitmap2 = null;
        } catch (Throwable th4) {
            th = th4;
            bitmapU = null;
        }
    }

    public final Bitmap c(Bitmap bitmap, int maxWidth) {
        Pair<Integer, Integer> pairA = a(bitmap.getWidth(), bitmap.getHeight(), maxWidth);
        int iIntValue = pairA.component1().intValue();
        int iIntValue2 = pairA.component2().intValue();
        if (iIntValue == bitmap.getWidth() && iIntValue2 == bitmap.getHeight()) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iIntValue, iIntValue2, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }
}
