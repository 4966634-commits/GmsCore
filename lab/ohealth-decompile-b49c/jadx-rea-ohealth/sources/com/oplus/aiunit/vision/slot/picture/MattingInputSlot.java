package com.oplus.aiunit.vision.slot.picture;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.result.picture.ContourPointList;
import com.oplus.aiunit.vision.result.picture.ImageShape;
import com.oplus.aiunit.vision.result.picture.MattingResult;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0003\u0014\u0015\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$MattingOptions;", "options", "", "setValue", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$MattingOptions;)I", "", "Lcom/oplus/aiunit/vision/result/picture/MattingResult;", "mattingResultList", "uhdBitmap", "", "setUhdInputs", "(Ljava/util/List;Landroid/graphics/Bitmap;)V", "Companion", "MattingOptions", "Threshold", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMattingInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MattingInputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/MattingInputSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
/* loaded from: classes11.dex */
public final class MattingInputSlot extends i78 {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$MattingOptions;", "", "threshold", "Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$Threshold;", "(Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$Threshold;)V", "getThreshold", "()Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$Threshold;", "setThreshold", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toJson", "", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @Deprecated(message = "no need")
    @SourceDebugExtension({"SMAP\nMattingInputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MattingInputSlot.kt\ncom/oplus/aiunit/vision/slot/picture/MattingInputSlot$MattingOptions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
    public static final /* data */ class MattingOptions {

        @Nullable
        private Threshold threshold;

        public MattingOptions(@Nullable Threshold threshold) {
            this.threshold = threshold;
        }

        public static /* synthetic */ MattingOptions copy$default(MattingOptions mattingOptions, Threshold threshold, int i, Object obj) {
            if ((i & 1) != 0) {
                threshold = mattingOptions.threshold;
            }
            return mattingOptions.copy(threshold);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final Threshold getThreshold() {
            return this.threshold;
        }

        @NotNull
        public final MattingOptions copy(@Nullable Threshold threshold) {
            return new MattingOptions(threshold);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MattingOptions) && Intrinsics.areEqual(this.threshold, ((MattingOptions) other).threshold);
        }

        @Nullable
        public final Threshold getThreshold() {
            return this.threshold;
        }

        public int hashCode() {
            Threshold threshold = this.threshold;
            if (threshold == null) {
                return 0;
            }
            return threshold.hashCode();
        }

        public final void setThreshold(@Nullable Threshold threshold) {
            this.threshold = threshold;
        }

        @NotNull
        public final String toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            Threshold threshold = this.threshold;
            if (threshold != null) {
                jSONObject.put("threshold", threshold.toJson());
            }
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @NotNull
        public String toString() {
            return "MattingOptions(threshold=" + this.threshold + ')';
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$Threshold;", "", "minSide", "", "maxSide", "(II)V", "getMaxSide", "()I", "setMaxSide", "(I)V", "getMinSide", "setMinSide", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toJson", "", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Threshold {
        private int maxSide;
        private int minSide;

        /* JADX WARN: Illegal instructions before constructor call */
        public Threshold() {
            int i = 0;
            this(i, i, 3, null);
        }

        public static /* synthetic */ Threshold copy$default(Threshold threshold, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = threshold.minSide;
            }
            if ((i3 & 2) != 0) {
                i2 = threshold.maxSide;
            }
            return threshold.copy(i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getMinSide() {
            return this.minSide;
        }

        /* renamed from: component2, reason: from getter */
        public final int getMaxSide() {
            return this.maxSide;
        }

        @NotNull
        public final Threshold copy(int minSide, int maxSide) {
            return new Threshold(minSide, maxSide);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Threshold)) {
                return false;
            }
            Threshold threshold = (Threshold) other;
            return this.minSide == threshold.minSide && this.maxSide == threshold.maxSide;
        }

        public final int getMaxSide() {
            return this.maxSide;
        }

        public final int getMinSide() {
            return this.minSide;
        }

        public int hashCode() {
            return Integer.hashCode(this.maxSide) + (Integer.hashCode(this.minSide) * 31);
        }

        public final void setMaxSide(int i) {
            this.maxSide = i;
        }

        public final void setMinSide(int i) {
            this.minSide = i;
        }

        @NotNull
        public final String toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("minSide", this.minSide);
            jSONObject.put("maxSide", this.maxSide);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @NotNull
        public String toString() {
            return "Threshold(minSide=" + this.minSide + ", maxSide=" + this.maxSide + ')';
        }

        public Threshold(int i, int i2) {
            this.minSide = i;
            this.maxSide = i2;
        }

        public /* synthetic */ Threshold(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MattingInputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    public static /* synthetic */ int setValue$default(MattingInputSlot mattingInputSlot, Bitmap bitmap, MattingOptions mattingOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            mattingOptions = null;
        }
        return mattingInputSlot.setValue(bitmap, mattingOptions);
    }

    public final void setUhdInputs(@NotNull List<MattingResult> mattingResultList, @Nullable Bitmap uhdBitmap) throws JSONException {
        Intrinsics.checkNotNullParameter(mattingResultList, "mattingResultList");
        if (mattingResultList.isEmpty()) {
            o1.a("MattingInputSlot", "input matting result is zero");
            return;
        }
        setCustomParam("uhd_mode", "1");
        setTargetBitmap(uhdBitmap);
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        Iterator<MattingResult> it = mattingResultList.iterator();
        int byteCount = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MattingResult next = it.next();
            Bitmap bitmap = next.getBitmap();
            if (bitmap != null) {
                jSONArray.put(next.getBoxInfo().toJsonObject());
                ContourPointList contourPointList = next.getContourPointList();
                jSONArray2.put(contourPointList != null ? contourPointList.toJsonObject() : null);
                byteCount += bitmap.getByteCount();
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cropCoorList", jSONArray);
        jSONObject.put("contourList", jSONArray2);
        ImageShape firstShape = mattingResultList.get(0).getFirstShape();
        jSONObject.put("firstShape", firstShape != null ? firstShape.toJsonObject() : null);
        setJsonSource(jSONObject.toString());
        FrameUnit frameUnitApplyFrameUnit = getAIContext().applyFrameUnit(byteCount);
        Intrinsics.checkNotNullExpressionValue(frameUnitApplyFrameUnit, "applyFrameUnit(...)");
        frameUnitApplyFrameUnit.setTag("input_1");
        frameUnitApplyFrameUnit.setFlag(1);
        int size = mattingResultList.size();
        for (int i = 0; i < size; i++) {
            Bitmap bitmap2 = mattingResultList.get(i).getBitmap();
            if (bitmap2 != null) {
                setFragmentBitmap(frameUnitApplyFrameUnit, bitmap2, "matting_list[" + i + AbstractJsonLexerKt.END_LIST);
            }
        }
        addFrameUnit(frameUnitApplyFrameUnit);
    }

    @JvmOverloads
    public final int setValue(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return setValue$default(this, bitmap, null, 2, null);
    }

    @JvmOverloads
    public final int setValue(@NotNull Bitmap bitmap, @Nullable MattingOptions options) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (options != null) {
            setJsonSource(options.toJson());
        }
        return setTargetBitmap(bitmap);
    }
}
