package com.heytap.health.watchface.business.creation.category.template.preview;

import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.m2n;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.r1n;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Ljava/util/LinkedHashMap;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "Lkotlin/collections/LinkedHashMap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1", f = "TemplateEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2382:1\n1878#2,3:2383\n*S KotlinDebug\n*F\n+ 1 TemplateEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1\n*L\n2089#1:2383,3\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LinkedHashMap<String, TemplateTimeState>>, Object> {
    final /* synthetic */ TemplateTimeState $basePrimary;
    final /* synthetic */ Map<String, String> $colorHexByImageKey;
    final /* synthetic */ List<TemplateImageItem> $selectedImages;
    final /* synthetic */ TemplateUiState $state;
    final /* synthetic */ qnm $template;
    int label;
    final /* synthetic */ TemplateEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1(List<TemplateImageItem> list, Map<String, String> map, TemplateUiState templateUiState, TemplateTimeState templateTimeState, TemplateEditViewModel templateEditViewModel, qnm qnmVar, Continuation<? super TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1> continuation) {
        super(2, continuation);
        this.$selectedImages = list;
        this.$colorHexByImageKey = map;
        this.$state = templateUiState;
        this.$basePrimary = templateTimeState;
        this.this$0 = templateEditViewModel;
        this.$template = qnmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1(this.$selectedImages, this.$colorHexByImageKey, this.$state, this.$basePrimary, this.this$0, this.$template, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<TemplateImageItem> list = this.$selectedImages;
        Map<String, String> map = this.$colorHexByImageKey;
        TemplateUiState templateUiState = this.$state;
        TemplateTimeState templateTimeState = this.$basePrimary;
        TemplateEditViewModel templateEditViewModel = this.this$0;
        qnm qnmVar = this.$template;
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) obj2;
            String str = map.get(r1n.b(i));
            if (str != null) {
                String strA = r1n.a(templateImageItem, i);
                TemplateTimeState templateTimeStateG = templateUiState.getTimeRender().g(strA);
                TemplateTimeState templateTimeStateCopy$default = TemplateTimeState.copy$default(templateTimeStateG == null ? templateTimeState : templateTimeStateG, null, null, null, str, 1.0f, str, null, null, null, null, null, null, null, null, null, null, null, null, 262087, null);
                TemplateTimeState templateTimeStateB = m2n.b(templateEditViewModel.primaryTimeStyleResolver, qnmVar, templateTimeStateCopy$default, null, null, 12, null);
                linkedHashMap.put(strA, TemplateTimeState.copy$default(templateTimeStateB == null ? templateTimeStateCopy$default : templateTimeStateB, null, null, null, str, 1.0f, str, null, null, null, null, null, null, null, null, null, null, null, null, 262087, null));
            }
            i = i2;
        }
        return linkedHashMap;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LinkedHashMap<String, TemplateTimeState>> continuation) {
        return ((TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
