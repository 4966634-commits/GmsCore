package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class TemplateVpPreviewRefreshExecutor$refreshCallbacks$3 extends FunctionReferenceImpl implements Function0<VpBindMode> {
    public TemplateVpPreviewRefreshExecutor$refreshCallbacks$3(Object obj) {
        super(0, obj, TemplateVpPreviewRefreshExecutor.class, "resolveStaticRecreateTrackMode", "resolveStaticRecreateTrackMode()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final VpBindMode invoke() {
        return ((TemplateVpPreviewRefreshExecutor) this.receiver).z();
    }
}
