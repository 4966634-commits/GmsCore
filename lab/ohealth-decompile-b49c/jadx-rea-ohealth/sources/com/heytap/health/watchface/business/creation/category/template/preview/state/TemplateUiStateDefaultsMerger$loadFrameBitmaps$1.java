package com.heytap.health.watchface.business.creation.category.template.preview.state;

import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l78;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.state.TemplateUiStateDefaultsMerger$loadFrameBitmaps$1", f = "TemplateUiStateDefaultsMerger.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateUiStateDefaultsMerger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateUiStateDefaultsMerger.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateUiStateDefaultsMerger$loadFrameBitmaps$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,456:1\n295#2,2:457\n*S KotlinDebug\n*F\n+ 1 TemplateUiStateDefaultsMerger.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/state/TemplateUiStateDefaultsMerger$loadFrameBitmaps$1\n*L\n141#1:457,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateUiStateDefaultsMerger$loadFrameBitmaps$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ com $loader;
    final /* synthetic */ Function2<List<TemplateFrameItem>, TemplateFrameItem, Unit> $onLoaded;
    final /* synthetic */ l78 $palette;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateUiStateDefaultsMerger$loadFrameBitmaps$1(l78 l78Var, Function2<? super List<TemplateFrameItem>, ? super TemplateFrameItem, Unit> function2, com comVar, Continuation<? super TemplateUiStateDefaultsMerger$loadFrameBitmaps$1> continuation) {
        super(2, continuation);
        this.$palette = l78Var;
        this.$onLoaded = function2;
        this.$loader = comVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateUiStateDefaultsMerger$loadFrameBitmaps$1(this.$palette, this.$onLoaded, this.$loader, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            TemplateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1 templateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1 = new TemplateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1(this.$palette, this.$loader, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, templateUiStateDefaultsMerger$loadFrameBitmaps$1$loaded$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<TemplateFrameItem> list = (List) obj;
        String strE = this.$palette.e();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((TemplateFrameItem) next).getId(), strE)) {
                obj2 = next;
                break;
            }
        }
        TemplateFrameItem templateFrameItem = (TemplateFrameItem) obj2;
        if (templateFrameItem == null) {
            templateFrameItem = (TemplateFrameItem) CollectionsKt.firstOrNull((List) list);
        }
        this.$onLoaded.invoke(list, templateFrameItem);
        hnp.d("TemplateEditViewModel", "loadFrameBitmaps count=" + list.size() + " defaultId=" + strE);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateUiStateDefaultsMerger$loadFrameBitmaps$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
