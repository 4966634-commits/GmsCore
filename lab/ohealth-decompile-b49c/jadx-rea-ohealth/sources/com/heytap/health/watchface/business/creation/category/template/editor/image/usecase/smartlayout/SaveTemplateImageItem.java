package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditActionStrategy;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.CommitChangesRequest;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.SLReq;
import com.oplus.aiunit.vision.SLRsp;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.xea;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SaveTemplateImageItem;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/tmh;", "Lcom/oplus/aiunit/vision/umh;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditActionStrategy;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditActionStrategy;", "imageEditActionStrategy", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSmartLayoutChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartLayoutChain.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/SaveTemplateImageItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,255:1\n1#2:256\n*E\n"})
/* loaded from: classes2.dex */
public final class SaveTemplateImageItem implements xea<SLReq, SLRsp> {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ImageEditActionStrategy imageEditActionStrategy = new ImageEditActionStrategy();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull xea.a<SLReq, SLRsp> aVar, @NotNull Continuation<? super SLRsp> continuation) {
        SaveTemplateImageItem$intercept$1 saveTemplateImageItem$intercept$1;
        SLReq sLReq;
        String str;
        if (continuation instanceof SaveTemplateImageItem$intercept$1) {
            saveTemplateImageItem$intercept$1 = (SaveTemplateImageItem$intercept$1) continuation;
            int i = saveTemplateImageItem$intercept$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                saveTemplateImageItem$intercept$1.label = i - Integer.MIN_VALUE;
            } else {
                saveTemplateImageItem$intercept$1 = new SaveTemplateImageItem$intercept$1(this, continuation);
            }
        }
        Object obj = saveTemplateImageItem$intercept$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = saveTemplateImageItem$intercept$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            SLReq sLReq2 = (SLReq) aVar.request();
            nsh nshVarD = osh.d(sLReq2.getRootDir(), sLReq2.getImageItem().getWidgetId());
            ImageEditActionStrategy imageEditActionStrategy = this.imageEditActionStrategy;
            CommitChangesRequest commitChangesRequest = new CommitChangesRequest(sLReq2.getImageItem(), new MediaEditUiState(null, null, null, null, null, false, false, false, null, false, false, 2047, null), nshVarD, sLReq2.getDeviceInfo());
            saveTemplateImageItem$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            saveTemplateImageItem$intercept$1.L$1 = sLReq2;
            saveTemplateImageItem$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(nshVarD);
            saveTemplateImageItem$intercept$1.label = 1;
            Object objP = imageEditActionStrategy.p(commitChangesRequest, saveTemplateImageItem$intercept$1);
            if (objP == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objP;
            sLReq = sLReq2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sLReq = (SLReq) saveTemplateImageItem$intercept$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        TemplateImageItem templateImageItemCopy$default = (TemplateImageItem) obj;
        String matchedTimeStyleId = sLReq.getMatchedTimeStyleId();
        String str2 = (matchedTimeStyleId == null || StringsKt.isBlank(matchedTimeStyleId)) ? null : matchedTimeStyleId;
        if (str2 == null || sLReq.getImageItem().isVideoSlot()) {
            str = str2;
        } else {
            MatchedColorInfo matched = templateImageItemCopy$default.getMatched();
            MatchedColorInfo matchedColorInfo = (matched == null && (matched = sLReq.getImageItem().getMatched()) == null) ? new MatchedColorInfo(null, null, null, 7, null) : matched;
            str = str2;
            templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, MatchedColorInfo.copy$default(matchedColorInfo, str2, null, null, 6, null), null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -513, 3, null);
            yr6.a.d("SmartLayoutChain", "matched.time set widgetId=" + templateImageItemCopy$default.getWidgetId() + " styleId=" + str + " ");
        }
        yr6.a.d("SmartLayoutChain", "matched.time set matchInfo=" + templateImageItemCopy$default.getMatched());
        return new SLRsp(templateImageItemCopy$default, str);
    }
}
