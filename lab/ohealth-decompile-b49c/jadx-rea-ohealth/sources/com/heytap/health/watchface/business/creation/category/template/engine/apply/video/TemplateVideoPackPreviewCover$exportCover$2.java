package com.heytap.health.watchface.business.creation.category.template.engine.apply.video;

import com.heytap.health.watchface.business.creation.category.template.engine.palette.a;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.TemplatePackPreviewCoverExportParams;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jzm;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.video.TemplateVideoPackPreviewCover$exportCover$2", f = "TemplateVideoPackPreviewCover.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {67, 75}, m = "invokeSuspend", n = {"imageItems", "imagePalette", "screenW", "screenH", "exportW", "exportH", "imageItems", "imagePalette", "screenW", "screenH", "exportW", "exportH"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "I$0", "I$1", "I$2", "I$3"})
@SourceDebugExtension({"SMAP\nTemplateVideoPackPreviewCover.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoPackPreviewCover.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/TemplateVideoPackPreviewCover$exportCover$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,412:1\n1761#2,3:413\n1#3:416\n*S KotlinDebug\n*F\n+ 1 TemplateVideoPackPreviewCover.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/TemplateVideoPackPreviewCover$exportCover$2\n*L\n57#1:413,3\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackPreviewCover$exportCover$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ TemplatePackPreviewCoverExportParams $params;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackPreviewCover$exportCover$2(TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams, Continuation<? super TemplateVideoPackPreviewCover$exportCover$2> continuation) {
        super(2, continuation);
        this.$params = templatePackPreviewCoverExportParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoPackPreviewCover$exportCover$2(this.$params, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        List<TemplateImageItem> listB = jzm.a.b(this.$params.getState());
        if (listB.isEmpty()) {
            hnp.g("TemplateVideoPackPreviewCover", "exportCover skip, imageItems empty");
            return "";
        }
        List<TemplateImageItem> list = listB;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((TemplateImageItem) it.next()).isVideoSlot()) {
                    a imagePalette = this.$params.getTemplate().getImagePalette();
                    TemplateVideoPackPreviewCover templateVideoPackPreviewCover = TemplateVideoPackPreviewCover.a;
                    Pair pairM = templateVideoPackPreviewCover.m(imagePalette);
                    int iIntValue = ((Number) pairM.component1()).intValue();
                    int iIntValue2 = ((Number) pairM.component2()).intValue();
                    Integer numBoxInt = Boxing.boxInt(this.$params.getFrame().getScreenWidth());
                    if (numBoxInt.intValue() <= 0) {
                        numBoxInt = null;
                    }
                    int iIntValue3 = numBoxInt != null ? numBoxInt.intValue() : iIntValue;
                    Integer numBoxInt2 = Boxing.boxInt(this.$params.getFrame().getScreenHeight());
                    Integer num = numBoxInt2.intValue() > 0 ? numBoxInt2 : null;
                    int iIntValue4 = num != null ? num.intValue() : iIntValue2;
                    if (this.$params.getFrame().getIsMultiImage()) {
                        TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams = this.$params;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(listB);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(imagePalette);
                        this.I$0 = iIntValue;
                        this.I$1 = iIntValue2;
                        this.I$2 = iIntValue3;
                        this.I$3 = iIntValue4;
                        this.label = 1;
                        Object objF = templateVideoPackPreviewCover.f(templatePackPreviewCoverExportParams, listB, imagePalette, iIntValue3, iIntValue4, this);
                        if (objF != coroutine_suspended) {
                            return objF;
                        }
                    } else {
                        int i2 = iIntValue4;
                        TemplatePackPreviewCoverExportParams templatePackPreviewCoverExportParams2 = this.$params;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(listB);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(imagePalette);
                        this.I$0 = iIntValue;
                        this.I$1 = iIntValue2;
                        this.I$2 = iIntValue3;
                        this.I$3 = i2;
                        this.label = 2;
                        Object objG = templateVideoPackPreviewCover.g(templatePackPreviewCoverExportParams2, listB, iIntValue3, i2, this);
                        if (objG != coroutine_suspended) {
                            return objG;
                        }
                    }
                    return coroutine_suspended;
                }
            }
        }
        hnp.g("TemplateVideoPackPreviewCover", "exportCover skip, no video slot page=" + this.$params.getFrame().getPageId());
        return "";
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((TemplateVideoPackPreviewCover$exportCover$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
