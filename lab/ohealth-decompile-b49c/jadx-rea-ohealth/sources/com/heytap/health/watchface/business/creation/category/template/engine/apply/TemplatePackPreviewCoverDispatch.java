package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.p002static.TemplateStaticPackPreviewCover;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.video.TemplateVideoPackPreviewCover;
import com.oplus.aiunit.vision.TemplatePackPreviewCoverExportParams;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.dzm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.oym;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackPreviewCoverDispatch;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "Lcom/oplus/aiunit/vision/oym;", "b", "(Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/oym;", "Lcom/oplus/aiunit/vision/nym;", Constants.EXTRA_PARAMS, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nym;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplatePackPreviewCoverDispatch {

    @NotNull
    public static final TemplatePackPreviewCoverDispatch a = new TemplatePackPreviewCoverDispatch();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams, @NotNull Continuation<? super String> continuation) {
        TemplatePackPreviewCoverDispatch$exportCover$1 templatePackPreviewCoverDispatch$exportCover$1;
        if (continuation instanceof TemplatePackPreviewCoverDispatch$exportCover$1) {
            templatePackPreviewCoverDispatch$exportCover$1 = (TemplatePackPreviewCoverDispatch$exportCover$1) continuation;
            int i = templatePackPreviewCoverDispatch$exportCover$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templatePackPreviewCoverDispatch$exportCover$1.label = i - Integer.MIN_VALUE;
            } else {
                templatePackPreviewCoverDispatch$exportCover$1 = new TemplatePackPreviewCoverDispatch$exportCover$1(this, continuation);
            }
        }
        Object objA = templatePackPreviewCoverDispatch$exportCover$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templatePackPreviewCoverDispatch$exportCover$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            oym oymVarB = b(templatePackPreviewCoverExportParams.getFrame());
            templatePackPreviewCoverDispatch$exportCover$1.L$0 = templatePackPreviewCoverExportParams;
            templatePackPreviewCoverDispatch$exportCover$1.L$1 = SpillingKt.nullOutSpilledVariable(oymVarB);
            templatePackPreviewCoverDispatch$exportCover$1.label = 1;
            objA = oymVarB.a(templatePackPreviewCoverExportParams, templatePackPreviewCoverDispatch$exportCover$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            templatePackPreviewCoverExportParams = (TemplatePackPreviewCoverExportParams) templatePackPreviewCoverDispatch$exportCover$1.L$0;
            ResultKt.throwOnFailure(objA);
        }
        String str = (String) objA;
        if ((StringsKt.isBlank(str) || !new File(str).exists()) && dzm.a(templatePackPreviewCoverExportParams.getFrame())) {
            hnp.g("TemplatePackPreviewCoverDispatch", "exportCover video failed (no composer fallback) page=" + templatePackPreviewCoverExportParams.getFrame().getPageId());
        }
        return str;
    }

    @NotNull
    public final oym b(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return dzm.a(frame) ? TemplateVideoPackPreviewCover.a : TemplateStaticPackPreviewCover.a;
    }
}
