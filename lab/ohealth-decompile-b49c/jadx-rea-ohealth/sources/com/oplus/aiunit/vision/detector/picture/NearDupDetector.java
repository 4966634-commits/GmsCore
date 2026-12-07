package com.oplus.aiunit.vision.detector.picture;

import android.content.Context;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import com.oplus.aiunit.vision.slot.picture.DupOutputSlot;
import com.oplus.aiunit.vision.y7e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0003\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\r\u000eB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/DupOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "createInputSlot", "createOutputSlot", "getConfigMemoryPool", "", "Companion", "DupParameters", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class NearDupDetector extends FrameDetector<DupInputSlot, DupOutputSlot> {

    @NotNull
    public final Context a;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0002)(B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0014J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010%R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010%¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "Lcom/oplus/aiunit/vision/y7e;", "", "threshold", "", "featureLength", "configType", "<init>", "(FII)V", "Lcom/oplus/aiunit/core/ParamPackage;", "applyParam", "()Lcom/oplus/aiunit/core/ParamPackage;", "clone", "()Lcom/oplus/aiunit/vision/y7e;", "", "toString", "()Ljava/lang/String;", "component1", "()F", "component2", "()I", "component3", "copy", "(FII)Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", UserInfo.SEX_FEMALE, "getThreshold", "setThreshold", "(F)V", "I", "getFeatureLength", "setFeatureLength", "(I)V", "getConfigType", "setConfigType", "Companion", "Builder", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DupParameters extends y7e {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int DEFAULT_CONFIG_TYPE = 0;
        public static final int DEFAULT_FEATURE_LEN = 256;
        public static final float DEFAULT_THRESHOLD = 0.35f;

        @NotNull
        private static final String PARAM_KEY_CONFIG_TYPE = "custom::near_dup_config_type";

        @NotNull
        private static final String PARAM_KEY_FEATURE_LEN = "custom::near_dup_feature_len";

        @NotNull
        private static final String PARAM_KEY_THRESHOLD = "custom::near_dup_threshold";
        private int configType;
        private int featureLength;
        private float threshold;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters$Builder;", "", "()V", "configType", "", "getConfigType", "()I", "setConfigType", "(I)V", "featureLength", "getFeatureLength", "setFeatureLength", "threshold", "", "getThreshold", "()F", "setThreshold", "(F)V", "build", "Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Builder {
            private int configType;
            private float threshold = 0.35f;
            private int featureLength = 256;

            @NotNull
            public final DupParameters build() {
                return new DupParameters(this.threshold, this.featureLength, this.configType, null);
            }

            public final int getConfigType() {
                return this.configType;
            }

            public final int getFeatureLength() {
                return this.featureLength;
            }

            public final float getThreshold() {
                return this.threshold;
            }

            public final void setConfigType(int i) {
                this.configType = i;
            }

            public final void setFeatureLength(int i) {
                this.featureLength = i;
            }

            public final void setThreshold(float f) {
                this.threshold = f;
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\f\u001a\u00020\r2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\u0087\bø\u0001\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters$Companion;", "", "()V", "DEFAULT_CONFIG_TYPE", "", "DEFAULT_FEATURE_LEN", "DEFAULT_THRESHOLD", "", "PARAM_KEY_CONFIG_TYPE", "", "PARAM_KEY_FEATURE_LEN", "PARAM_KEY_THRESHOLD", "build", "Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "block", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @JvmStatic
            @NotNull
            public final DupParameters build(@NotNull Function1<? super Builder, Unit> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                Builder builder = new Builder();
                block.invoke(builder);
                return builder.build();
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public /* synthetic */ DupParameters(float f, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, i, i2);
        }

        @JvmStatic
        @NotNull
        public static final DupParameters build(@NotNull Function1<? super Builder, Unit> function1) {
            return INSTANCE.build(function1);
        }

        public static /* synthetic */ DupParameters copy$default(DupParameters dupParameters, float f, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                f = dupParameters.threshold;
            }
            if ((i3 & 2) != 0) {
                i = dupParameters.featureLength;
            }
            if ((i3 & 4) != 0) {
                i2 = dupParameters.configType;
            }
            return dupParameters.copy(f, i, i2);
        }

        @Override // com.oplus.aiunit.vision.y7e
        @NotNull
        public ParamPackage applyParam() {
            ParamPackage paramPackage = new ParamPackage();
            paramPackage.setParam(PARAM_KEY_THRESHOLD, Float.valueOf(this.threshold));
            paramPackage.setParam(PARAM_KEY_FEATURE_LEN, Integer.valueOf(this.featureLength));
            paramPackage.setParam(PARAM_KEY_CONFIG_TYPE, Integer.valueOf(this.configType));
            return paramPackage;
        }

        @Override // com.oplus.aiunit.vision.y7e
        @NotNull
        public y7e clone() {
            return copy$default(this, 0.0f, 0, 0, 7, null);
        }

        /* renamed from: component1, reason: from getter */
        public final float getThreshold() {
            return this.threshold;
        }

        /* renamed from: component2, reason: from getter */
        public final int getFeatureLength() {
            return this.featureLength;
        }

        /* renamed from: component3, reason: from getter */
        public final int getConfigType() {
            return this.configType;
        }

        @NotNull
        public final DupParameters copy(float threshold, int featureLength, int configType) {
            return new DupParameters(threshold, featureLength, configType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DupParameters)) {
                return false;
            }
            DupParameters dupParameters = (DupParameters) other;
            return Float.compare(this.threshold, dupParameters.threshold) == 0 && this.featureLength == dupParameters.featureLength && this.configType == dupParameters.configType;
        }

        public final int getConfigType() {
            return this.configType;
        }

        public final int getFeatureLength() {
            return this.featureLength;
        }

        public final float getThreshold() {
            return this.threshold;
        }

        public int hashCode() {
            return Integer.hashCode(this.configType) + ((Integer.hashCode(this.featureLength) + (Float.hashCode(this.threshold) * 31)) * 31);
        }

        public final void setConfigType(int i) {
            this.configType = i;
        }

        public final void setFeatureLength(int i) {
            this.featureLength = i;
        }

        public final void setThreshold(float f) {
            this.threshold = f;
        }

        @NotNull
        public String toString() {
            return "DupParameters[threshold: " + this.threshold + ", featureLength: " + this.featureLength + ", configType: " + this.configType + AbstractJsonLexerKt.END_LIST;
        }

        private DupParameters(float f, int i, int i2) {
            this.threshold = f;
            this.featureLength = i;
            this.configType = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearDupDetector(@NotNull Context context) {
        super(context, "image_near_dup");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // com.oplus.aiunit.vision.l1
    @NotNull
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024};
    }

    @NotNull
    /* renamed from: getContext, reason: from getter */
    public final Context getA() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.m1
    public /* bridge */ /* synthetic */ int getProtocol() {
        return super.getProtocol();
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public DupInputSlot createInputSlot() {
        return new DupInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public DupOutputSlot createOutputSlot() {
        return new DupOutputSlot(this);
    }
}
