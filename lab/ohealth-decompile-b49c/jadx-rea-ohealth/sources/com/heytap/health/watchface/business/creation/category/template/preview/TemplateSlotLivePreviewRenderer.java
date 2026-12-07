package com.heytap.health.watchface.business.creation.category.template.preview;

import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.jc4;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotLivePreviewRenderer;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "session", "Landroid/widget/FrameLayout;", "previewHost", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Landroid/widget/FrameLayout;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateSlotLivePreviewRenderer {

    @NotNull
    public static final TemplateSlotLivePreviewRenderer a = new TemplateSlotLivePreviewRenderer();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, @NotNull FrameLayout frameLayout, @NotNull TemplateImageItem templateImageItem, @NotNull Continuation<? super Unit> continuation) {
        TemplateSlotLivePreviewRenderer$restoreEditVideoWindow$1 templateSlotLivePreviewRenderer$restoreEditVideoWindow$1;
        int height;
        ic4 ic4VarA;
        int i;
        TextureWindowState textureWindowState;
        TemplateImageItem templateImageItem2;
        int i2;
        int i3;
        if (continuation instanceof TemplateSlotLivePreviewRenderer$restoreEditVideoWindow$1) {
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1 = (TemplateSlotLivePreviewRenderer$restoreEditVideoWindow$1) continuation;
            int i4 = templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.label = i4 - Integer.MIN_VALUE;
            } else {
                templateSlotLivePreviewRenderer$restoreEditVideoWindow$1 = new TemplateSlotLivePreviewRenderer$restoreEditVideoWindow$1(this, continuation);
            }
        }
        Object obj = templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            int width = frameLayout.getWidth();
            height = frameLayout.getHeight();
            if (width <= 0 || height <= 0) {
                return Unit.INSTANCE;
            }
            erm ermVar = erm.a;
            Pair<Integer, Integer> pairZ = ermVar.z(frameLayout.getContext(), templateImageItem);
            Pair<Integer, Integer> pairA = ermVar.A(templateImageItem, width, height);
            int iIntValue = pairA.component1().intValue();
            int iIntValue2 = pairA.component2().intValue();
            TextureWindowState textureWindowStateW = ermVar.w(templateImageItem, iIntValue, iIntValue2, pairZ, frameLayout.getContext());
            ic4.Companion companion = ic4.INSTANCE;
            ic4VarA = companion.a(textureWindowStateW);
            TextureWindowState textureWindowStateA = jc4.a(aVar.x());
            if (!companion.b(textureWindowStateW) && ermVar.j(textureWindowStateA, textureWindowStateW)) {
                return Unit.INSTANCE;
            }
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.L$1 = SpillingKt.nullOutSpilledVariable(frameLayout);
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.L$2 = templateImageItem;
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.L$3 = SpillingKt.nullOutSpilledVariable(pairZ);
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.L$4 = textureWindowStateW;
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.L$5 = ic4VarA;
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.L$6 = SpillingKt.nullOutSpilledVariable(textureWindowStateA);
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.I$0 = width;
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.I$1 = height;
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.I$2 = iIntValue;
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.I$3 = iIntValue2;
            templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.label = 1;
            if (aVar.Z(ic4VarA, templateSlotLivePreviewRenderer$restoreEditVideoWindow$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = width;
            textureWindowState = textureWindowStateW;
            templateImageItem2 = templateImageItem;
            i2 = iIntValue;
            i3 = iIntValue2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.I$3;
            i2 = templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.I$2;
            int i6 = templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.I$1;
            i = templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.I$0;
            ic4 ic4Var = (ic4) templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.L$5;
            textureWindowState = (TextureWindowState) templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.L$4;
            TemplateImageItem templateImageItem3 = (TemplateImageItem) templateSlotLivePreviewRenderer$restoreEditVideoWindow$1.L$2;
            ResultKt.throwOnFailure(obj);
            ic4VarA = ic4Var;
            height = i6;
            templateImageItem2 = templateImageItem3;
        }
        hnp.a("TemplateSlotLivePreview", "restoreEditVideoWindow widgetId=" + templateImageItem2.getWidgetId() + " target=" + ic4VarA + " crop=" + i2 + "x" + i3 + " host=" + i + "x" + height + " defaultLike=" + ic4.INSTANCE.b(textureWindowState));
        return Unit.INSTANCE;
    }
}
