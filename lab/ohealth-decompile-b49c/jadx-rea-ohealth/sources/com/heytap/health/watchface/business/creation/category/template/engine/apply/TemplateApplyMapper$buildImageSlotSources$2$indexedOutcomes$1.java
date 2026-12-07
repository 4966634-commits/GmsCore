package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.PackContext;
import com.oplus.aiunit.vision.TemplateSlotPackExportOutcome;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lkotlin/Pair;", "", "Lcom/oplus/aiunit/vision/l1n;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1", f = "TemplateApplyMapper.kt", i = {0}, l = {1815}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nTemplateApplyMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateApplyMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2813:1\n1573#2:2814\n1604#2,4:2815\n1056#2:2819\n*S KotlinDebug\n*F\n+ 1 TemplateApplyMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1\n*L\n1802#1:2814\n1802#1:2815,4\n1815#1:2819\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends Integer, ? extends TemplateSlotPackExportOutcome>>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ PackContext $ctx;
    final /* synthetic */ List<TemplateImageItem> $imageItems;
    final /* synthetic */ boolean $isLinkage;
    final /* synthetic */ String $packRoot;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TemplateApplyMapper this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateApplyMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1\n*L\n1#1,328:1\n1815#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Pair) t).getFirst(), (Integer) ((Pair) t2).getFirst());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1(List<TemplateImageItem> list, TemplateApplyMapper templateApplyMapper, Context context, PackContext packContext, int i, int i2, String str, boolean z, Continuation<? super TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1> continuation) {
        super(2, continuation);
        this.$imageItems = list;
        this.this$0 = templateApplyMapper;
        this.$context = context;
        this.$ctx = packContext;
        this.$screenW = i;
        this.$screenH = i2;
        this.$packRoot = str;
        this.$isLinkage = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1 templateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1 = new TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1(this.$imageItems, this.this$0, this.$context, this.$ctx, this.$screenW, this.$screenH, this.$packRoot, this.$isLinkage, continuation);
        templateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1.L$0 = obj;
        return templateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends Integer, ? extends TemplateSlotPackExportOutcome>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Pair<Integer, TemplateSlotPackExportOutcome>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objAwaitAll;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<TemplateImageItem> list = this.$imageItems;
            TemplateApplyMapper templateApplyMapper = this.this$0;
            Context context = this.$context;
            PackContext packContext = this.$ctx;
            int i2 = this.$screenW;
            int i3 = this.$screenH;
            String str = this.$packRoot;
            boolean z = this.$isLinkage;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i4 = 0;
            for (Object obj2 : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int i6 = i3;
                String str2 = str;
                boolean z2 = z;
                TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1$1$1 templateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1$1$1 = new TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1$1$1(i4, templateApplyMapper, context, packContext, (TemplateImageItem) obj2, i2, i6, str2, z2, null);
                ArrayList arrayList2 = arrayList;
                arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, templateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1$1$1, 3, null));
                arrayList = arrayList2;
                i3 = i6;
                str = str2;
                z = z2;
                i4 = i5;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objAwaitAll = obj;
        }
        return CollectionsKt.sortedWith((Iterable) objAwaitAll, new a());
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Pair<Integer, TemplateSlotPackExportOutcome>>> continuation) {
        return ((TemplateApplyMapper$buildImageSlotSources$2$indexedOutcomes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
