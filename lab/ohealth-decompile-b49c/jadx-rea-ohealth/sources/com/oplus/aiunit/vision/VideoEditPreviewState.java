package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/pgo;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "", "dofEnabled", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "strokeParams", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;)V", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;", "", "selectedFrameId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "getTemplate", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "Z", "getDofEnabled", "()Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "getStrokeParams", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.pgo, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class VideoEditPreviewState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem template;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean dofEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateStrokeParams strokeParams;

    public VideoEditPreviewState(@NotNull TemplateImageItem template, boolean z, @NotNull TemplateStrokeParams strokeParams) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
        this.template = template;
        this.dofEnabled = z;
        this.strokeParams = strokeParams;
    }

    public static /* synthetic */ String b(VideoEditPreviewState videoEditPreviewState, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return videoEditPreviewState.a(str);
    }

    @NotNull
    public final String a(@Nullable String selectedFrameId) {
        TemplateImageItem templateImageItem = this.template;
        return templateImageItem.getWidgetId() + '|' + templateImageItem.getMediaType() + '|' + templateImageItem.getSourceUri() + '|' + templateImageItem.getCover() + '|' + templateImageItem.getVideoContentKey() + '|' + templateImageItem.getVideoFusedUri() + '|' + templateImageItem.getVideoStrokeMaskUri() + '|' + templateImageItem.getVideoFusionModeName() + '|' + templateImageItem.getUserImagePath() + '|' + this.dofEnabled + '|' + this.strokeParams.getEnabled() + '|' + this.strokeParams.getStyle() + '|' + templateImageItem.getBgColor() + '|' + System.identityHashCode(templateImageItem.getBgMask()) + '|' + System.identityHashCode(templateImageItem.getFgMask()) + '|' + System.identityHashCode(templateImageItem.getBorder()) + '|' + selectedFrameId + '|' + templateImageItem.getBgShadeMask() + '|' + templateImageItem.getBgShadeNotTint();
    }

    @NotNull
    public final ImgTempEditViewModel.UIEditData c() {
        TemplateImageItem templateImageItem = this.template;
        boolean z = this.dofEnabled;
        return new ImgTempEditViewModel.UIEditData(templateImageItem, null, z, z, false, null, 0, 0, null, null, null, this.strokeParams, null, false, false, false, null, 128992, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoEditPreviewState)) {
            return false;
        }
        VideoEditPreviewState videoEditPreviewState = (VideoEditPreviewState) other;
        return Intrinsics.areEqual(this.template, videoEditPreviewState.template) && this.dofEnabled == videoEditPreviewState.dofEnabled && Intrinsics.areEqual(this.strokeParams, videoEditPreviewState.strokeParams);
    }

    public int hashCode() {
        return (((this.template.hashCode() * 31) + Boolean.hashCode(this.dofEnabled)) * 31) + this.strokeParams.hashCode();
    }

    @NotNull
    public String toString() {
        return "VideoEditPreviewState(template=" + this.template + ", dofEnabled=" + this.dofEnabled + ", strokeParams=" + this.strokeParams + ")";
    }

    public /* synthetic */ VideoEditPreviewState(TemplateImageItem templateImageItem, boolean z, TemplateStrokeParams templateStrokeParams, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(templateImageItem, (i & 2) != 0 ? templateImageItem.getDofEnabled() : z, (i & 4) != 0 ? templateImageItem.getStrokeParams() : templateStrokeParams);
    }
}
