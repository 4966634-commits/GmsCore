package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.wp3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateImageSaveRebaker$rebakeItemAfterFrameMaskChange$2", f = "TemplateImageSaveRebaker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateImageSaveRebaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageSaveRebaker.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker$rebakeItemAfterFrameMaskChange$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,777:1\n1#2:778\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateImageSaveRebaker$rebakeItemAfterFrameMaskChange$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ String $outputDirPath;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ int $slotIndex;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateImageSaveRebaker$rebakeItemAfterFrameMaskChange$2(TemplateImageItem templateImageItem, int i, int i2, String str, int i3, Context context, Continuation<? super TemplateImageSaveRebaker$rebakeItemAfterFrameMaskChange$2> continuation) {
        super(2, continuation);
        this.$item = templateImageItem;
        this.$screenW = i;
        this.$screenH = i2;
        this.$outputDirPath = str;
        this.$slotIndex = i3;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateImageSaveRebaker$rebakeItemAfterFrameMaskChange$2(this.$item, this.$screenW, this.$screenH, this.$outputDirPath, this.$slotIndex, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TemplateImageSaveRebaker templateImageSaveRebaker;
        String strM;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Integer numBoxInt = Boxing.boxInt(this.$item.getWidthPx());
        if (numBoxInt.intValue() <= 0) {
            numBoxInt = null;
        }
        int iIntValue = numBoxInt != null ? numBoxInt.intValue() : this.$screenW;
        Integer numBoxInt2 = Boxing.boxInt(this.$item.getHeightPx());
        if (numBoxInt2.intValue() <= 0) {
            numBoxInt2 = null;
        }
        int iIntValue2 = numBoxInt2 != null ? numBoxInt2.intValue() : this.$screenH;
        if (iIntValue <= 0 || iIntValue2 <= 0 || (strM = (templateImageSaveRebaker = TemplateImageSaveRebaker.a).m(this.$outputDirPath, this.$item, this.$slotIndex)) == null) {
            return null;
        }
        if (this.$item.isVideoSlot()) {
            return templateImageSaveRebaker.e(this.$context, this.$item, strM);
        }
        String str = this.$outputDirPath;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return new wp3().l(this.$item, iIntValue, iIntValue2, osh.d(str, this.$item.getWidgetId()));
            }
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((TemplateImageSaveRebaker$rebakeItemAfterFrameMaskChange$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
