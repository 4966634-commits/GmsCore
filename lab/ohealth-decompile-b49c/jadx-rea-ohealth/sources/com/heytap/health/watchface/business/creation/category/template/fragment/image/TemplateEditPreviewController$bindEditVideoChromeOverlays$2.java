package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.graphics.Typeface;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class TemplateEditPreviewController$bindEditVideoChromeOverlays$2 extends FunctionReferenceImpl implements Function1<TemplateTopOverlayData, Typeface> {
    public TemplateEditPreviewController$bindEditVideoChromeOverlays$2(Object obj) {
        super(1, obj, TemplatePackExportOverlayBinder.class, "defaultResolveTypeface", "defaultResolveTypeface(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTopOverlayData;)Landroid/graphics/Typeface;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Typeface invoke(TemplateTopOverlayData p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((TemplatePackExportOverlayBinder) this.receiver).f(p0);
    }
}
