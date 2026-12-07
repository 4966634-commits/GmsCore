package com.heytap.health.watchface.business.creation.category.template.engine.apply.p002static;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewComposer;
import com.oplus.aiunit.vision.TemplatePackPreviewCoverExportParams;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.oym;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/static/TemplateStaticPackPreviewCover;", "Lcom/oplus/aiunit/vision/oym;", "<init>", "()V", "Lcom/oplus/aiunit/vision/nym;", Constants.EXTRA_PARAMS, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nym;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateStaticPackPreviewCover implements oym {

    @NotNull
    public static final TemplateStaticPackPreviewCover a = new TemplateStaticPackPreviewCover();

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.oplus.aiunit.vision.oym
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams, @NotNull Continuation<? super String> continuation) throws Throwable {
        TemplateStaticPackPreviewCover$exportCover$1 templateStaticPackPreviewCover$exportCover$1;
        if (continuation instanceof TemplateStaticPackPreviewCover$exportCover$1) {
            templateStaticPackPreviewCover$exportCover$1 = (TemplateStaticPackPreviewCover$exportCover$1) continuation;
            int i = templateStaticPackPreviewCover$exportCover$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateStaticPackPreviewCover$exportCover$1.label = i - Integer.MIN_VALUE;
            } else {
                templateStaticPackPreviewCover$exportCover$1 = new TemplateStaticPackPreviewCover$exportCover$1(this, continuation);
            }
        }
        TemplateStaticPackPreviewCover$exportCover$1 templateStaticPackPreviewCover$exportCover$12 = templateStaticPackPreviewCover$exportCover$1;
        Object objE = templateStaticPackPreviewCover$exportCover$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateStaticPackPreviewCover$exportCover$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            TemplatePreviewComposer templatePreviewComposer = TemplatePreviewComposer.a;
            TemplatePreviewFrame frame = templatePackPreviewCoverExportParams.getFrame();
            templateStaticPackPreviewCover$exportCover$12.L$0 = templatePackPreviewCoverExportParams;
            templateStaticPackPreviewCover$exportCover$12.label = 1;
            objE = TemplatePreviewComposer.e(templatePreviewComposer, frame, false, templateStaticPackPreviewCover$exportCover$12, 2, null);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            templatePackPreviewCoverExportParams = (TemplatePackPreviewCoverExportParams) templateStaticPackPreviewCover$exportCover$12.L$0;
            ResultKt.throwOnFailure(objE);
        }
        Bitmap bitmap = (Bitmap) objE;
        if (bitmap == null) {
            return "";
        }
        in1.K(bitmap, templatePackPreviewCoverExportParams.getOutputPath());
        if (!new File(templatePackPreviewCoverExportParams.getOutputPath()).exists()) {
            return "";
        }
        hnp.d("TemplateStaticPackPreviewCover", "exportCover composed preview=" + templatePackPreviewCoverExportParams.getOutputPath() + " page=" + templatePackPreviewCoverExportParams.getFrame().getPageId() + " time=" + (templatePackPreviewCoverExportParams.getFrame().getTime() != null));
        return templatePackPreviewCoverExportParams.getOutputPath();
    }
}
