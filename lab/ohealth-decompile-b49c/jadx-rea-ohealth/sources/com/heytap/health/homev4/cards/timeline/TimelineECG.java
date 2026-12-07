package com.heytap.health.homev4.cards.timeline;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.router.providers.IECGService;
import com.heytap.health.home.impl.R$drawable;
import com.heytap.health.home.impl.R$string;
import com.heytap.health.homev4.cards.timeline.TimelineECG;
import com.heytap.health.operation.operation.OperationWebViewActivity;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ce5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fp6;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.mq6;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xhn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineECG;", "Lcom/heytap/health/homev4/cards/timeline/c;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ugn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/ECGRecord;", "g", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TimelineECG extends c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e() {
        ((IECGService) u1.c().g(IECGService.class)).m(true, null);
        return Unit.INSTANCE;
    }

    public static final Unit f(ECGRecord eCGRecord) {
        Context contextA = jf8.a();
        Intent intent = new Intent(contextA, (Class<?>) OperationWebViewActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("jumpUrl", "ecg/index.html?page=EcgRecord&id=" + eCGRecord.getClientDataId());
        contextA.startActivity(intent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.heytap.health.homev4.cards.timeline.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super TimelineData> continuation) {
        TimelineECG$fetchData$1 timelineECG$fetchData$1;
        List list;
        List list2;
        if (continuation instanceof TimelineECG$fetchData$1) {
            timelineECG$fetchData$1 = (TimelineECG$fetchData$1) continuation;
            int i = timelineECG$fetchData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineECG$fetchData$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineECG$fetchData$1 = new TimelineECG$fetchData$1(this, continuation);
            }
        }
        Object obj = timelineECG$fetchData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineECG$fetchData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            timelineECG$fetchData$1.L$0 = arrayList;
            timelineECG$fetchData$1.L$1 = arrayList2;
            timelineECG$fetchData$1.label = 1;
            Object objG = g(timelineECG$fetchData$1);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = objG;
            list2 = arrayList2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) timelineECG$fetchData$1.L$1;
            list = (List) timelineECG$fetchData$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.vgn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimelineECG.e();
            }
        };
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"1", "2", "3", "4", "5", "6", "7"});
        boolean z = false;
        for (final ECGRecord eCGRecord : (List) obj) {
            if (mq6.a(eCGRecord)) {
                ce5 ce5Var = new ce5(NodeType.ECG, eCGRecord.getStartTimestamp(), 0L, 4, null);
                ce5Var.v(R$drawable.home_timeline_ecg);
                String strX1 = ((IECGService) u1.c().g(IECGService.class)).x1(eCGRecord);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(w0h.j(R$string.home_tl_ecg_result), Arrays.copyOf(new Object[]{strX1}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                ce5Var.t(str);
                ce5Var.w(new Function0() { // from class: com.oplus.aiunit.vision.wgn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimelineECG.f(eCGRecord);
                    }
                });
                list.add(ce5Var);
                if (!z && !TextUtils.isEmpty(eCGRecord.getEcgResultId()) && listListOf.contains(eCGRecord.getEcgResultId())) {
                    z = true;
                }
            }
        }
        if (z) {
            list2.add(new fp6(function0));
        }
        f2b.c("TimelineECG", "ecg nodes result > " + list);
        f2b.c("TimelineECG", "ecg tags result > " + list2);
        return new TimelineData(list, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Continuation<? super List<? extends ECGRecord>> continuation) {
        TimelineECG$fetchEcgRecord$1 timelineECG$fetchEcgRecord$1;
        if (continuation instanceof TimelineECG$fetchEcgRecord$1) {
            timelineECG$fetchEcgRecord$1 = (TimelineECG$fetchEcgRecord$1) continuation;
            int i = timelineECG$fetchEcgRecord$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineECG$fetchEcgRecord$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineECG$fetchEcgRecord$1 = new TimelineECG$fetchEcgRecord$1(this, continuation);
            }
        }
        Object objC = timelineECG$fetchEcgRecord$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineECG$fetchEcgRecord$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setDataTable(1012);
            dataReadOption.setEndTime(jCurrentTimeMillis);
            dataReadOption.setStartTime(w45.a.d(jCurrentTimeMillis));
            dataReadOption.setIsParse(2);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineECG$fetchEcgRecord$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineECG$fetchEcgRecord$1.J$0 = jCurrentTimeMillis;
            timelineECG$fetchEcgRecord$1.label = 1;
            objC = qeh.c(sportHealthData, timelineECG$fetchEcgRecord$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        List<Object> listB = xhn.b((CommonBackBean) objC);
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.ECGRecord>");
        return listB;
    }
}
