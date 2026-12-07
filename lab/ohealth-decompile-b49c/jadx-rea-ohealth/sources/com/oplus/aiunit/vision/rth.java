package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/rth;", "Lcom/oplus/aiunit/vision/v1n;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient;", "client", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient;)V", "Lcom/oplus/aiunit/vision/r6l;", "request", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$d;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/r6l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "release", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class rth implements v1n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TemplateStaticStrokeClient client;

    public rth(@NotNull TemplateStaticStrokeClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    @Override // com.oplus.aiunit.vision.v1n
    @Nullable
    public Object a(@NotNull StaticStrokeRenderRequest staticStrokeRenderRequest, @NotNull Continuation<? super TemplateStaticStrokeClient.StrokeRenderResult> continuation) {
        return this.client.o(staticStrokeRenderRequest.getMattedBitmap(), staticStrokeRenderRequest.getMattedImagePath(), staticStrokeRenderRequest.getSourceImageWidth(), staticStrokeRenderRequest.getSourceImageHeight(), staticStrokeRenderRequest.getStrokeParams(), staticStrokeRenderRequest.getOutputDirPath(), staticStrokeRenderRequest.getWidgetId(), continuation);
    }

    @Override // com.oplus.aiunit.vision.v1n
    public void release() {
        this.client.n();
    }
}
