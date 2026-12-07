package com.oplus.aiunit.vision.detector.ocr;

import android.content.Context;
import android.os.Bundle;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.r1;
import com.oplus.aiunit.vision.slot.ocr.OCROutputSlot;
import com.oplus.aiunit.vision.y7e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002$%B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/slot/ocr/OCROutputSlot;", "Landroid/content/Context;", "context", "", "name", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "createOutputSlot", "()Lcom/oplus/aiunit/vision/slot/ocr/OCROutputSlot;", "iSlot", "Lcom/oplus/aiunit/vision/j78;", "oSlot", "Lcom/oplus/aiunit/core/FramePackage;", "framePackage", "", "preProcess", "(Lcom/oplus/aiunit/vision/i78;Lcom/oplus/aiunit/vision/j78;Lcom/oplus/aiunit/core/FramePackage;)V", "", "isCamera2Supported", "()Z", "", "getConfigMemoryPool", "()[I", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "", "ocrType", "I", "getOcrType", "()I", "setOcrType", "(I)V", "Companion", "OcrParameters", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OCRDetector extends FrameDetector<i78, OCROutputSlot> {
    public static final int OCR_TYPE_DYNAMIC = 2;
    public static final int OCR_TYPE_STATIC = 1;

    @NotNull
    public static final String PARAM_KEY_OCR_TYPE = "ai::key::ocr::ocr_type";
    public int a;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0002%$B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u001f¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters;", "Lcom/oplus/aiunit/vision/y7e;", "", "performanceDetection", "performanceRecognition", "performanceAR", "<init>", "(III)V", "Lcom/oplus/aiunit/core/ParamPackage;", "applyParam", "()Lcom/oplus/aiunit/core/ParamPackage;", "clone", "()Lcom/oplus/aiunit/vision/y7e;", "", "toString", "()Ljava/lang/String;", "component1", "()I", "component2", "component3", "copy", "(III)Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters;", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "getPerformanceDetection", "setPerformanceDetection", "(I)V", "getPerformanceRecognition", "setPerformanceRecognition", "getPerformanceAR", "setPerformanceAR", "Companion", "Builder", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class OcrParameters extends y7e {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private int performanceAR;
        private int performanceDetection;
        private int performanceRecognition;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters$Builder;", "", "()V", "performanceAR", "", "getPerformanceAR", "()I", "setPerformanceAR", "(I)V", "performanceDetection", "getPerformanceDetection", "setPerformanceDetection", "performanceRecognition", "getPerformanceRecognition", "setPerformanceRecognition", "build", "Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Builder {
            private int performanceAR;
            private int performanceDetection = 1;
            private int performanceRecognition;

            @NotNull
            public final OcrParameters build() {
                return new OcrParameters(this.performanceDetection, this.performanceRecognition, this.performanceAR, null);
            }

            public final int getPerformanceAR() {
                return this.performanceAR;
            }

            public final int getPerformanceDetection() {
                return this.performanceDetection;
            }

            public final int getPerformanceRecognition() {
                return this.performanceRecognition;
            }

            public final void setPerformanceAR(int i) {
                this.performanceAR = i;
            }

            public final void setPerformanceDetection(int i) {
                this.performanceDetection = i;
            }

            public final void setPerformanceRecognition(int i) {
                this.performanceRecognition = i;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters$Companion;", "", "()V", "build", "Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters;", "block", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector$OcrParameters$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @JvmStatic
            @NotNull
            public final OcrParameters build(@NotNull Function1<? super Builder, Unit> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                Builder builder = new Builder();
                block.invoke(builder);
                return builder.build();
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public /* synthetic */ OcrParameters(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3);
        }

        @JvmStatic
        @NotNull
        public static final OcrParameters build(@NotNull Function1<? super Builder, Unit> function1) {
            return INSTANCE.build(function1);
        }

        public static /* synthetic */ OcrParameters copy$default(OcrParameters ocrParameters, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = ocrParameters.performanceDetection;
            }
            if ((i4 & 2) != 0) {
                i2 = ocrParameters.performanceRecognition;
            }
            if ((i4 & 4) != 0) {
                i3 = ocrParameters.performanceAR;
            }
            return ocrParameters.copy(i, i2, i3);
        }

        @Override // com.oplus.aiunit.vision.y7e
        @NotNull
        public ParamPackage applyParam() {
            ParamPackage paramPackage = new ParamPackage();
            paramPackage.setParam("package::parameters_performance::ocr_detection", Integer.valueOf(this.performanceDetection));
            paramPackage.setParam("package::parameters_performance::ocr_recognition", Integer.valueOf(this.performanceRecognition));
            paramPackage.setParam("package::parameters_performance::ocr_ar", Integer.valueOf(this.performanceAR));
            return paramPackage;
        }

        @Override // com.oplus.aiunit.vision.y7e
        @NotNull
        public y7e clone() {
            return copy$default(this, 0, 0, 0, 7, null);
        }

        /* renamed from: component1, reason: from getter */
        public final int getPerformanceDetection() {
            return this.performanceDetection;
        }

        /* renamed from: component2, reason: from getter */
        public final int getPerformanceRecognition() {
            return this.performanceRecognition;
        }

        /* renamed from: component3, reason: from getter */
        public final int getPerformanceAR() {
            return this.performanceAR;
        }

        @NotNull
        public final OcrParameters copy(int performanceDetection, int performanceRecognition, int performanceAR) {
            return new OcrParameters(performanceDetection, performanceRecognition, performanceAR);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OcrParameters)) {
                return false;
            }
            OcrParameters ocrParameters = (OcrParameters) other;
            return this.performanceDetection == ocrParameters.performanceDetection && this.performanceRecognition == ocrParameters.performanceRecognition && this.performanceAR == ocrParameters.performanceAR;
        }

        public final int getPerformanceAR() {
            return this.performanceAR;
        }

        public final int getPerformanceDetection() {
            return this.performanceDetection;
        }

        public final int getPerformanceRecognition() {
            return this.performanceRecognition;
        }

        public int hashCode() {
            return Integer.hashCode(this.performanceAR) + ((Integer.hashCode(this.performanceRecognition) + (Integer.hashCode(this.performanceDetection) * 31)) * 31);
        }

        public final void setPerformanceAR(int i) {
            this.performanceAR = i;
        }

        public final void setPerformanceDetection(int i) {
            this.performanceDetection = i;
        }

        public final void setPerformanceRecognition(int i) {
            this.performanceRecognition = i;
        }

        @NotNull
        public String toString() {
            return "OcrParameters[performanceDetection: " + this.performanceDetection + ", performanceRecognition: " + this.performanceRecognition + ", performanceAR: " + this.performanceAR + ", ]";
        }

        private OcrParameters(int i, int i2, int i3) {
            this.performanceDetection = i;
            this.performanceRecognition = i2;
            this.performanceAR = i3;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OCRDetector(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.l1
    @NotNull
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4};
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public Bundle getExtras() {
        Bundle extras = super.getExtras();
        Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
        extras.putInt(PARAM_KEY_OCR_TYPE, this.a);
        return extras;
    }

    /* renamed from: getOcrType, reason: from getter */
    public final int getA() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.m1
    public /* bridge */ /* synthetic */ int getProtocol() {
        return super.getProtocol();
    }

    public final boolean isCamera2Supported() {
        r1.Companion companion = r1.INSTANCE;
        Context mContext = this.mContext;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        return companion.h(mContext, 400003);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    public final void preProcess(@NotNull i78 iSlot, @NotNull j78 oSlot, @NotNull FramePackage framePackage) {
        Intrinsics.checkNotNullParameter(iSlot, "iSlot");
        Intrinsics.checkNotNullParameter(oSlot, "oSlot");
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        FrameUnit frameUnit = iSlot.getFrameUnit(0);
        if (frameUnit != null && frameUnit.getImageFormat() == ImageFormat.RGB.value() && !isCamera2Supported()) {
            o1.n("OcrDetector", "ocr for format rgb not support on current AIUnit!");
            framePackage.setErrorCode(ErrorCode.kErrorAIUnitVersionNotSupported);
        }
        super.preProcess(iSlot, oSlot, framePackage);
    }

    public final void setOcrType(int i) {
        this.a = i;
    }

    public /* synthetic */ OCRDetector(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? "ocr_detection" : str);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public OCROutputSlot createOutputSlot() {
        return new OCROutputSlot(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OCRDetector(@NotNull Context context, @Nullable String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
