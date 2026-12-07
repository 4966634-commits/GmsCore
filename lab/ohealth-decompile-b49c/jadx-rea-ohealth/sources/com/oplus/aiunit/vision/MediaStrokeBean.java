package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/xsb;", "", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", Constants.EXTRA_PARAMS, "", "dynamicSupport", "", "", "supportedStyles", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;ZLjava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;ZLjava/util/List;)Lcom/oplus/aiunit/vision/xsb;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "b", "Z", "getDynamicSupport", "()Z", "Ljava/util/List;", "d", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.xsb, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MediaStrokeBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final StrokeParams params;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean dynamicSupport;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> supportedStyles;

    public MediaStrokeBean() {
        this(null, false, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaStrokeBean b(MediaStrokeBean mediaStrokeBean, StrokeParams strokeParams, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            strokeParams = mediaStrokeBean.params;
        }
        if ((i & 2) != 0) {
            z = mediaStrokeBean.dynamicSupport;
        }
        if ((i & 4) != 0) {
            list = mediaStrokeBean.supportedStyles;
        }
        return mediaStrokeBean.a(strokeParams, z, list);
    }

    @NotNull
    public final MediaStrokeBean a(@NotNull StrokeParams params, boolean dynamicSupport, @NotNull List<Integer> supportedStyles) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(supportedStyles, "supportedStyles");
        return new MediaStrokeBean(params, dynamicSupport, supportedStyles);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final StrokeParams getParams() {
        return this.params;
    }

    @NotNull
    public final List<Integer> d() {
        return this.supportedStyles;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaStrokeBean)) {
            return false;
        }
        MediaStrokeBean mediaStrokeBean = (MediaStrokeBean) other;
        return Intrinsics.areEqual(this.params, mediaStrokeBean.params) && this.dynamicSupport == mediaStrokeBean.dynamicSupport && Intrinsics.areEqual(this.supportedStyles, mediaStrokeBean.supportedStyles);
    }

    public int hashCode() {
        return (((this.params.hashCode() * 31) + Boolean.hashCode(this.dynamicSupport)) * 31) + this.supportedStyles.hashCode();
    }

    @NotNull
    public String toString() {
        return "MediaStrokeBean(params=" + this.params + ", dynamicSupport=" + this.dynamicSupport + ", supportedStyles=" + this.supportedStyles + ")";
    }

    public MediaStrokeBean(@NotNull StrokeParams params, boolean z, @NotNull List<Integer> supportedStyles) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(supportedStyles, "supportedStyles");
        this.params = params;
        this.dynamicSupport = z;
        this.supportedStyles = supportedStyles;
    }

    public /* synthetic */ MediaStrokeBean(StrokeParams strokeParams, boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new StrokeParams(false, false, 0, 0.0f, 0.0f, 0, 0, 127, null) : strokeParams, (i & 2) != 0 ? false : z, (i & 4) != 0 ? StrokeParams.INSTANCE.a() : list);
    }
}
