package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;)Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class kql {
    @NotNull
    public static final StrokeParams a(@NotNull TemplateStrokeParams templateStrokeParams) {
        Intrinsics.checkNotNullParameter(templateStrokeParams, "<this>");
        return new StrokeParams(templateStrokeParams.getEnabled(), false, templateStrokeParams.getColor(), templateStrokeParams.getStrokeWidth(), templateStrokeParams.getStrokeOffset(), templateStrokeParams.getStyle(), templateStrokeParams.getCapStyle(), 2, null);
    }

    @NotNull
    public static final TemplateStrokeParams b(@NotNull StrokeParams strokeParams) {
        Intrinsics.checkNotNullParameter(strokeParams, "<this>");
        return new TemplateStrokeParams(strokeParams.getEnabled(), strokeParams.getColor(), strokeParams.getStrokeWidth(), strokeParams.getStrokeOffset(), strokeParams.getStyle(), strokeParams.getCapStyle());
    }
}
