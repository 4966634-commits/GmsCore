package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import android.graphics.Typeface;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class TemplatePreviewViewHolder$buildOverlayLayers$1 extends FunctionReferenceImpl implements Function1<TemplateTopOverlayData, Typeface> {
    public TemplatePreviewViewHolder$buildOverlayLayers$1(Object obj) {
        super(1, obj, TemplatePreviewViewHolder.class, "resolveOverlayTypeface", "resolveOverlayTypeface(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTopOverlayData;)Landroid/graphics/Typeface;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Typeface invoke(TemplateTopOverlayData p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((TemplatePreviewViewHolder) this.receiver).F0(p0);
    }
}
