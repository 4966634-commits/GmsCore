package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateSlotExportPipeline;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "session", "Landroid/widget/FrameLayout;", "previewHost", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "screenW", "screenH", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Landroid/widget/FrameLayout;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateSlotExportPipeline {

    @NotNull
    public static final TemplateSlotExportPipeline a = new TemplateSlotExportPipeline();

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, @NotNull FrameLayout frameLayout, @NotNull TemplateImageItem templateImageItem, int i, int i2, @NotNull Continuation<? super Boolean> continuation) {
        TemplateSlotExportPipeline$bindBeforeExport$1 templateSlotExportPipeline$bindBeforeExport$1;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2;
        if (continuation instanceof TemplateSlotExportPipeline$bindBeforeExport$1) {
            templateSlotExportPipeline$bindBeforeExport$1 = (TemplateSlotExportPipeline$bindBeforeExport$1) continuation;
            int i3 = templateSlotExportPipeline$bindBeforeExport$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateSlotExportPipeline$bindBeforeExport$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateSlotExportPipeline$bindBeforeExport$1 = new TemplateSlotExportPipeline$bindBeforeExport$1(this, continuation);
            }
        }
        TemplateSlotExportPipeline$bindBeforeExport$1 templateSlotExportPipeline$bindBeforeExport$12 = templateSlotExportPipeline$bindBeforeExport$1;
        Object objE = templateSlotExportPipeline$bindBeforeExport$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateSlotExportPipeline$bindBeforeExport$12.label;
        boolean zBooleanValue = true;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objE);
            if (i <= 0 || i2 <= 0) {
                hnp.g("TemplateSlotExportPipeline", "bindBeforeExport skip invalid canvas " + i + "x" + i2);
                return Boxing.boxBoolean(false);
            }
            if (!templateImageItem.isVideoSlot()) {
                hnp.a("TemplateSlotExportPipeline", "bindBeforeExport static skip rebind widgetId=" + templateImageItem.getWidgetId());
                return Boxing.boxBoolean(zBooleanValue);
            }
            hnp.d("TemplateSlotExportPipeline", "bindBeforeExport video carrier+overlay widgetId=" + templateImageItem.getWidgetId() + " dof=" + templateImageItem.getDofEnabled() + " stroke=" + templateImageItem.getStrokeParams().getEnabled());
            aVar.a0(i, i2);
            TemplateSlotPreviewPipeline templateSlotPreviewPipeline = TemplateSlotPreviewPipeline.a;
            templateSlotExportPipeline$bindBeforeExport$12.L$0 = aVar;
            templateSlotExportPipeline$bindBeforeExport$12.L$1 = SpillingKt.nullOutSpilledVariable(frameLayout);
            templateSlotExportPipeline$bindBeforeExport$12.L$2 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            templateSlotExportPipeline$bindBeforeExport$12.I$0 = i;
            templateSlotExportPipeline$bindBeforeExport$12.I$1 = i2;
            templateSlotExportPipeline$bindBeforeExport$12.label = 1;
            objE = TemplateSlotPreviewPipeline.e(templateSlotPreviewPipeline, aVar, frameLayout, templateImageItem, false, 0.0f, null, null, templateSlotExportPipeline$bindBeforeExport$12, 112, null);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar2 = aVar;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar2 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) templateSlotExportPipeline$bindBeforeExport$12.L$0;
            ResultKt.throwOnFailure(objE);
        }
        zBooleanValue = ((Boolean) objE).booleanValue();
        aVar2.b();
        return Boxing.boxBoolean(zBooleanValue);
    }
}
