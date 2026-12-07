package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import com.oplus.aiunit.vision.VpRefreshPlan;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class TemplateVpPreviewRefreshExecutor$refreshCallbacks$1 extends FunctionReferenceImpl implements Function2<Integer, VpRefreshPlan, Unit> {
    public TemplateVpPreviewRefreshExecutor$refreshCallbacks$1(Object obj) {
        super(2, obj, TemplateVpPreviewRefreshExecutor.class, "markDeferredPreviewRefresh", "markDeferredPreviewRefresh(ILcom/heytap/health/watchface/business/creation/category/template/preview/session/VpRefreshPlan;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, VpRefreshPlan vpRefreshPlan) {
        invoke(num.intValue(), vpRefreshPlan);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, VpRefreshPlan p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((TemplateVpPreviewRefreshExecutor) this.receiver).q(i, p1);
    }
}
