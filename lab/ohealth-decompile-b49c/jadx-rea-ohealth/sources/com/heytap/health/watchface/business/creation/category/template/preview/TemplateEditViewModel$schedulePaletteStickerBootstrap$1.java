package com.heytap.health.watchface.business.creation.category.template.preview;

import com.oplus.aiunit.vision.StickerContentItem;
import com.oplus.aiunit.vision.StickerSnapshot;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.qnm;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$schedulePaletteStickerBootstrap$1", f = "TemplateEditViewModel.kt", i = {}, l = {494}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$schedulePaletteStickerBootstrap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<StickerContentItem> $content;
    final /* synthetic */ qnm $template;
    int label;
    final /* synthetic */ TemplateEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$schedulePaletteStickerBootstrap$1(TemplateEditViewModel templateEditViewModel, qnm qnmVar, List<StickerContentItem> list, Continuation<? super TemplateEditViewModel$schedulePaletteStickerBootstrap$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditViewModel;
        this.$template = qnmVar;
        this.$content = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditViewModel$schedulePaletteStickerBootstrap$1(this.this$0, this.$template, this.$content, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        List<StickerSnapshot> listB;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                TemplateEditViewModel$schedulePaletteStickerBootstrap$1$layer$1 templateEditViewModel$schedulePaletteStickerBootstrap$1$layer$1 = new TemplateEditViewModel$schedulePaletteStickerBootstrap$1$layer$1(this.$content, this.$template, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, templateEditViewModel$schedulePaletteStickerBootstrap$1$layer$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TemplateStickerLayer templateStickerLayer = (TemplateStickerLayer) obj;
            if (this.this$0.paletteImageBootstrapSuppressed) {
                hnp.a("TemplateEditViewModel", "sticker bootstrap skipped suppressed templateId=" + this.$template.j());
                unit = Unit.INSTANCE;
            } else {
                qnm template = ((TemplateUiState) this.this$0._uiState.getValue()).getTemplate();
                if (Intrinsics.areEqual(template != null ? template.j() : null, this.$template.j())) {
                    TemplateStickerLayer sticker = ((TemplateUiState) this.this$0._uiState.getValue()).getSticker();
                    if (sticker != null && (listB = sticker.b()) != null && (!listB.isEmpty())) {
                        hnp.a("TemplateEditViewModel", "sticker bootstrap skipped already set templateId=" + this.$template.j());
                        unit = Unit.INSTANCE;
                    } else {
                        if (templateStickerLayer != null) {
                            hnp.d("TemplateEditViewModel", "sticker bootstrap templateId=" + this.$template.j() + " count=" + templateStickerLayer.b().size());
                            this.this$0.j2(templateStickerLayer);
                            this.this$0.q1("stickerBootstrap");
                            return Unit.INSTANCE;
                        }
                        hnp.g("TemplateEditViewModel", "sticker bootstrap empty templateId=" + this.$template.j() + " content=" + this.$content.size());
                        unit = Unit.INSTANCE;
                    }
                } else {
                    hnp.a("TemplateEditViewModel", "sticker bootstrap skipped stale templateId=" + this.$template.j());
                    unit = Unit.INSTANCE;
                }
            }
            return unit;
        } finally {
            this.this$0.q1("stickerBootstrap");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditViewModel$schedulePaletteStickerBootstrap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
