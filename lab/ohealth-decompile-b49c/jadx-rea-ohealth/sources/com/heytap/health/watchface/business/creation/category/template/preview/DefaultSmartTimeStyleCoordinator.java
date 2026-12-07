package com.heytap.health.watchface.business.creation.category.template.preview;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.MatchedTimeStyleItem;
import com.oplus.aiunit.vision.PerImageTimeResolveRequest;
import com.oplus.aiunit.vision.PerImageTimeResolveResult;
import com.oplus.aiunit.vision.SmartTimeStyleComputationResult;
import com.oplus.aiunit.vision.SmartTimeStyleMatchRequest;
import com.oplus.aiunit.vision.SmartTimeStyleMatchResult;
import com.oplus.aiunit.vision.TemplateTimeRenderItem;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.lhj;
import com.oplus.aiunit.vision.ohj;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.tym;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u000fB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/DefaultSmartTimeStyleCoordinator;", "Lcom/oplus/aiunit/vision/lhj;", "Lcom/oplus/aiunit/vision/ohj;", "matcher", "Lcom/oplus/aiunit/vision/tym;", "perImageResolver", "<init>", "(Lcom/oplus/aiunit/vision/ohj;Lcom/oplus/aiunit/vision/tym;)V", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/mhj;", "matchRequest", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "baseTimeState", "Lcom/oplus/aiunit/vision/khj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/mhj;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ohj;", "b", "Lcom/oplus/aiunit/vision/tym;", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSmartTimeStyleCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSmartTimeStyleCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/DefaultSmartTimeStyleCoordinator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1563#2:376\n1634#2,3:377\n1208#2,2:380\n1236#2,4:382\n1617#2,9:386\n1869#2:395\n1870#2:397\n1626#2:398\n1#3:396\n*S KotlinDebug\n*F\n+ 1 TemplateSmartTimeStyleCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/DefaultSmartTimeStyleCoordinator\n*L\n337#1:376\n337#1:377,3\n345#1:380,2\n345#1:382,4\n346#1:386,9\n346#1:395\n346#1:397\n346#1:398\n346#1:396\n*E\n"})
/* loaded from: classes2.dex */
public final class DefaultSmartTimeStyleCoordinator implements lhj {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ohj matcher;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final tym perImageResolver;

    public DefaultSmartTimeStyleCoordinator(@NotNull ohj matcher, @NotNull tym perImageResolver) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        Intrinsics.checkNotNullParameter(perImageResolver, "perImageResolver");
        this.matcher = matcher;
        this.perImageResolver = perImageResolver;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e7 A[LOOP:0: B:28:0x00e1->B:30:0x00e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.lhj
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull qnm qnmVar, @NotNull SmartTimeStyleMatchRequest smartTimeStyleMatchRequest, @NotNull TemplateTimeState templateTimeState, @NotNull Continuation<? super SmartTimeStyleComputationResult> continuation) {
        DefaultSmartTimeStyleCoordinator$compute$1 defaultSmartTimeStyleCoordinator$compute$1;
        SmartTimeStyleMatchResult smartTimeStyleMatchResult;
        SmartTimeStyleMatchRequest smartTimeStyleMatchRequest2;
        TemplateTimeRenderItem templateTimeRenderItem;
        TemplateTimeState timeState;
        if (continuation instanceof DefaultSmartTimeStyleCoordinator$compute$1) {
            defaultSmartTimeStyleCoordinator$compute$1 = (DefaultSmartTimeStyleCoordinator$compute$1) continuation;
            int i = defaultSmartTimeStyleCoordinator$compute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                defaultSmartTimeStyleCoordinator$compute$1.label = i - Integer.MIN_VALUE;
            } else {
                defaultSmartTimeStyleCoordinator$compute$1 = new DefaultSmartTimeStyleCoordinator$compute$1(this, continuation);
            }
        }
        Object objA = defaultSmartTimeStyleCoordinator$compute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = defaultSmartTimeStyleCoordinator$compute$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            ohj ohjVar = this.matcher;
            defaultSmartTimeStyleCoordinator$compute$1.L$0 = qnmVar;
            defaultSmartTimeStyleCoordinator$compute$1.L$1 = smartTimeStyleMatchRequest;
            defaultSmartTimeStyleCoordinator$compute$1.L$2 = templateTimeState;
            defaultSmartTimeStyleCoordinator$compute$1.label = 1;
            objA = ohjVar.a(smartTimeStyleMatchRequest, defaultSmartTimeStyleCoordinator$compute$1);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            smartTimeStyleMatchResult = (SmartTimeStyleMatchResult) defaultSmartTimeStyleCoordinator$compute$1.L$3;
            smartTimeStyleMatchRequest2 = (SmartTimeStyleMatchRequest) defaultSmartTimeStyleCoordinator$compute$1.L$1;
            ResultKt.throwOnFailure(objA);
            Iterable iterable = (Iterable) objA;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterable, 10)), 16));
            for (Object obj : iterable) {
                linkedHashMap.put(((PerImageTimeResolveResult) obj).getImageKey(), obj);
            }
            List<MatchedTimeStyleItem> listB = smartTimeStyleMatchResult.b();
            ArrayList arrayList = new ArrayList();
            for (MatchedTimeStyleItem matchedTimeStyleItem : listB) {
                PerImageTimeResolveResult perImageTimeResolveResult = (PerImageTimeResolveResult) linkedHashMap.get(matchedTimeStyleItem.getImageKey());
                if (perImageTimeResolveResult == null || (timeState = perImageTimeResolveResult.getTimeState()) == null) {
                    templateTimeRenderItem = null;
                } else {
                    hnp.d("SmartTimeStyleCoordinator", "compute style resolved imageKey=" + matchedTimeStyleItem.getImageKey() + " matchedStyleId=" + matchedTimeStyleItem.getMatchedTimeStyleId() + " reason=" + matchedTimeStyleItem.getReasonCode());
                    templateTimeRenderItem = new TemplateTimeRenderItem(matchedTimeStyleItem.getImageKey(), matchedTimeStyleItem.getMatchedTimeStyleId(), timeState);
                }
                if (templateTimeRenderItem != null) {
                    arrayList.add(templateTimeRenderItem);
                }
            }
            hnp.d("SmartTimeStyleCoordinator", "compute done sessionId=" + smartTimeStyleMatchRequest2.getSessionId() + " timeItems=" + arrayList.size() + " updatedImages=" + smartTimeStyleMatchResult.a().size());
            return new SmartTimeStyleComputationResult(smartTimeStyleMatchRequest2.getSessionId(), arrayList, smartTimeStyleMatchResult.a());
        }
        templateTimeState = (TemplateTimeState) defaultSmartTimeStyleCoordinator$compute$1.L$2;
        smartTimeStyleMatchRequest = (SmartTimeStyleMatchRequest) defaultSmartTimeStyleCoordinator$compute$1.L$1;
        qnmVar = (qnm) defaultSmartTimeStyleCoordinator$compute$1.L$0;
        ResultKt.throwOnFailure(objA);
        SmartTimeStyleMatchResult smartTimeStyleMatchResult2 = (SmartTimeStyleMatchResult) objA;
        List<MatchedTimeStyleItem> listB2 = smartTimeStyleMatchResult2.b();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB2, 10));
        for (MatchedTimeStyleItem matchedTimeStyleItem2 : listB2) {
            arrayList2.add(new PerImageTimeResolveRequest(matchedTimeStyleItem2.getImageKey(), matchedTimeStyleItem2.getMatchedTimeStyleId(), templateTimeState));
        }
        tym tymVar = this.perImageResolver;
        defaultSmartTimeStyleCoordinator$compute$1.L$0 = SpillingKt.nullOutSpilledVariable(qnmVar);
        defaultSmartTimeStyleCoordinator$compute$1.L$1 = smartTimeStyleMatchRequest;
        defaultSmartTimeStyleCoordinator$compute$1.L$2 = SpillingKt.nullOutSpilledVariable(templateTimeState);
        defaultSmartTimeStyleCoordinator$compute$1.L$3 = smartTimeStyleMatchResult2;
        defaultSmartTimeStyleCoordinator$compute$1.L$4 = SpillingKt.nullOutSpilledVariable(arrayList2);
        defaultSmartTimeStyleCoordinator$compute$1.label = 2;
        Object objA2 = tymVar.a(qnmVar, arrayList2, defaultSmartTimeStyleCoordinator$compute$1);
        if (objA2 != coroutine_suspended) {
            objA = objA2;
            smartTimeStyleMatchResult = smartTimeStyleMatchResult2;
            smartTimeStyleMatchRequest2 = smartTimeStyleMatchRequest;
            Iterable iterable2 = (Iterable) objA;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterable2, 10)), 16));
            while (r11.hasNext()) {
            }
            List<MatchedTimeStyleItem> listB3 = smartTimeStyleMatchResult.b();
            ArrayList arrayList3 = new ArrayList();
            while (r11.hasNext()) {
            }
            hnp.d("SmartTimeStyleCoordinator", "compute done sessionId=" + smartTimeStyleMatchRequest2.getSessionId() + " timeItems=" + arrayList3.size() + " updatedImages=" + smartTimeStyleMatchResult.a().size());
            return new SmartTimeStyleComputationResult(smartTimeStyleMatchRequest2.getSessionId(), arrayList3, smartTimeStyleMatchResult.a());
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ DefaultSmartTimeStyleCoordinator(ohj ohjVar, tym tymVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new DefaultSmartTimeStyleMatcher() : ohjVar, (i & 2) != 0 ? new DefaultTemplatePerImageTimeResolver(null, 1, 0 == true ? 1 : 0) : tymVar);
    }
}
