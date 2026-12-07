package com.heytap.health.watchface.business.creation.category.template.preview;

import com.oplus.aiunit.vision.PerImageTimeResolveRequest;
import com.oplus.aiunit.vision.PerImageTimeResolveResult;
import com.oplus.aiunit.vision.d3n;
import com.oplus.aiunit.vision.m2n;
import com.oplus.aiunit.vision.qnm;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/nbe;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.DefaultTemplatePerImageTimeResolver$resolveAll$2", f = "TemplateSmartTimeStyleCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateSmartTimeStyleCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSmartTimeStyleCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/DefaultTemplatePerImageTimeResolver$resolveAll$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1617#2,9:376\n1869#2:385\n1870#2:387\n1626#2:388\n1#3:386\n*S KotlinDebug\n*F\n+ 1 TemplateSmartTimeStyleCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/DefaultTemplatePerImageTimeResolver$resolveAll$2\n*L\n310#1:376,9\n310#1:385\n310#1:387\n310#1:388\n310#1:386\n*E\n"})
/* loaded from: classes2.dex */
public final class DefaultTemplatePerImageTimeResolver$resolveAll$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PerImageTimeResolveResult>>, Object> {
    final /* synthetic */ List<PerImageTimeResolveRequest> $requests;
    final /* synthetic */ qnm $template;
    int label;
    final /* synthetic */ DefaultTemplatePerImageTimeResolver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTemplatePerImageTimeResolver$resolveAll$2(List<PerImageTimeResolveRequest> list, DefaultTemplatePerImageTimeResolver defaultTemplatePerImageTimeResolver, qnm qnmVar, Continuation<? super DefaultTemplatePerImageTimeResolver$resolveAll$2> continuation) {
        super(2, continuation);
        this.$requests = list;
        this.this$0 = defaultTemplatePerImageTimeResolver;
        this.$template = qnmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultTemplatePerImageTimeResolver$resolveAll$2(this.$requests, this.this$0, this.$template, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PerImageTimeResolveResult>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<PerImageTimeResolveResult>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<PerImageTimeResolveRequest> list = this.$requests;
        DefaultTemplatePerImageTimeResolver defaultTemplatePerImageTimeResolver = this.this$0;
        qnm qnmVar = this.$template;
        ArrayList arrayList = new ArrayList();
        for (PerImageTimeResolveRequest perImageTimeResolveRequest : list) {
            TemplateTimeState templateTimeStateB = m2n.b(defaultTemplatePerImageTimeResolver.timeStyleResolver, qnmVar, d3n.b(perImageTimeResolveRequest.getBaseTimeState(), perImageTimeResolveRequest.getTimeStyleId(), null, null, null, qnmVar.getTimePalette(), 14, null), null, null, 12, null);
            PerImageTimeResolveResult perImageTimeResolveResult = templateTimeStateB == null ? null : new PerImageTimeResolveResult(perImageTimeResolveRequest.getImageKey(), templateTimeStateB);
            if (perImageTimeResolveResult != null) {
                arrayList.add(perImageTimeResolveResult);
            }
        }
        return arrayList;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PerImageTimeResolveResult>> continuation) {
        return ((DefaultTemplatePerImageTimeResolver$resolveAll$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
