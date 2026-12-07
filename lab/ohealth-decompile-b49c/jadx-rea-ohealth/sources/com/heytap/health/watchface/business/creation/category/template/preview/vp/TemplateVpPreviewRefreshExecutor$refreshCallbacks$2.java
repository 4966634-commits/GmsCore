package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.VpRefreshPlan;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class TemplateVpPreviewRefreshExecutor$refreshCallbacks$2 extends FunctionReferenceImpl implements Function3<Integer, TemplatePreviewFrame, VpRefreshPlan, Unit> {
    public TemplateVpPreviewRefreshExecutor$refreshCallbacks$2(Object obj) {
        super(3, obj, TemplateVpPreviewRefreshExecutor.class, "deferOffscreenPreviewRefresh", "deferOffscreenPreviewRefresh(ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewFrame;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpRefreshPlan;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, TemplatePreviewFrame templatePreviewFrame, VpRefreshPlan vpRefreshPlan) {
        invoke(num.intValue(), templatePreviewFrame, vpRefreshPlan);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, TemplatePreviewFrame p1, VpRefreshPlan p2) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((TemplateVpPreviewRefreshExecutor) this.receiver).o(i, p1, p2);
    }
}
