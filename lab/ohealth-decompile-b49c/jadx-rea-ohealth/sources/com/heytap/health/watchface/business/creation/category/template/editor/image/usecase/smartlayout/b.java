package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout;

import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0002\f\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/b;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "timeSide", "", "containerWidth", "containerHeight", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/b$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;FF)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/b$b;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class b {

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/b$b;", "", "Landroid/graphics/RectF;", "areaRect", "<init>", "(Landroid/graphics/RectF;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.b$b, reason: collision with other inner class name and from toString */
    public static final /* data */ class LayoutArea {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final RectF areaRect;

        public LayoutArea(@NotNull RectF areaRect) {
            Intrinsics.checkNotNullParameter(areaRect, "areaRect");
            this.areaRect = areaRect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RectF getAreaRect() {
            return this.areaRect;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LayoutArea) && Intrinsics.areEqual(this.areaRect, ((LayoutArea) other).areaRect);
        }

        public int hashCode() {
            return this.areaRect.hashCode();
        }

        @NotNull
        public String toString() {
            return "LayoutArea(areaRect=" + this.areaRect + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimeSide.values().length];
            try {
                iArr[TimeSide.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeSide.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeSide.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeSide.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final LayoutArea a(@NotNull TimeSide timeSide, float containerWidth, float containerHeight) {
        RectF rectF;
        RectF rectF2;
        Intrinsics.checkNotNullParameter(timeSide, "timeSide");
        float f = containerWidth / 3.0f;
        float f2 = containerHeight / 3.0f;
        int i = c.$EnumSwitchMapping$0[timeSide.ordinal()];
        if (i == 1) {
            rectF = new RectF(0.0f, f2, containerWidth, containerHeight);
        } else {
            if (i != 2) {
                if (i == 3) {
                    rectF2 = new RectF(f, 0.0f, containerWidth, containerHeight);
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    rectF2 = new RectF(0.0f, 0.0f, containerWidth - f, containerHeight);
                }
                yr6.a.d("smartCR", "displayArea grid timeSide=" + timeSide + " container=" + containerWidth + "x" + containerHeight + " rect=(" + rectF2.left + Consistents.CONTACT_DOS + rectF2.top + Consistents.CONTACT_DOS + rectF2.right + Consistents.CONTACT_DOS + rectF2.bottom + ") display=" + rectF2.width() + "x" + rectF2.height());
                return new LayoutArea(rectF2);
            }
            rectF = new RectF(0.0f, 0.0f, containerWidth, containerHeight - f2);
        }
        rectF2 = rectF;
        yr6.a.d("smartCR", "displayArea grid timeSide=" + timeSide + " container=" + containerWidth + "x" + containerHeight + " rect=(" + rectF2.left + Consistents.CONTACT_DOS + rectF2.top + Consistents.CONTACT_DOS + rectF2.right + Consistents.CONTACT_DOS + rectF2.bottom + ") display=" + rectF2.width() + "x" + rectF2.height());
        return new LayoutArea(rectF2);
    }
}
