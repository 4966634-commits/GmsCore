package com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.oplus.aiunit.vision.ajn;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class WidgetBackgroundChromeOverlay$refreshDelta$1 extends FunctionReferenceImpl implements Function1<TemplateTopOverlayData, Boolean> {
    public WidgetBackgroundChromeOverlay$refreshDelta$1(Object obj) {
        super(1, obj, ajn.class, "isWidgetBackground", "isWidgetBackground(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTopOverlayData;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(TemplateTopOverlayData p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((ajn) this.receiver).e(p0));
    }
}
