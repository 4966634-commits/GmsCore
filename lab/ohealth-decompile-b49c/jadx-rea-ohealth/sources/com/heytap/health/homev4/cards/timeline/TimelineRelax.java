package com.heytap.health.homev4.cards.timeline;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.relax.Relax;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.home.impl.R$drawable;
import com.heytap.health.homev4.cards.timeline.TimelineRelax;
import com.heytap.health.relax.R$string;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ce5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xhn;
import java.math.BigDecimal;
import java.math.RoundingMode;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineRelax;", "Lcom/heytap/health/homev4/cards/timeline/c;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ugn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "duration", "", "f", "(I)Ljava/lang/String;", "", "Lcom/heytap/databaseengine/model/relax/Relax;", "e", "relax", "", "g", "(Lcom/heytap/databaseengine/model/relax/Relax;)J", "type", CmcdData.STREAMING_FORMAT_HLS, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimelineRelax.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineRelax.kt\ncom/heytap/health/homev4/cards/timeline/TimelineRelax\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n774#2:98\n865#2,2:99\n*S KotlinDebug\n*F\n+ 1 TimelineRelax.kt\ncom/heytap/health/homev4/cards/timeline/TimelineRelax\n*L\n83#1:98\n83#1:99,2\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineRelax extends c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d() {
        u1.c().a("/relax/RelaxActivity").navigation();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.homev4.cards.timeline.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super TimelineData> continuation) {
        TimelineRelax$fetchData$1 timelineRelax$fetchData$1;
        List list;
        if (continuation instanceof TimelineRelax$fetchData$1) {
            timelineRelax$fetchData$1 = (TimelineRelax$fetchData$1) continuation;
            int i = timelineRelax$fetchData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineRelax$fetchData$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineRelax$fetchData$1 = new TimelineRelax$fetchData$1(this, continuation);
            }
        }
        Object obj = timelineRelax$fetchData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineRelax$fetchData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            timelineRelax$fetchData$1.L$0 = arrayList;
            timelineRelax$fetchData$1.label = 1;
            Object objE = e(timelineRelax$fetchData$1);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = objE;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) timelineRelax$fetchData$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        for (Relax relax : (List) obj) {
            ce5 ce5Var = new ce5(NodeType.RELAX, relax.getStartTimestamp(), g(relax));
            ce5Var.v(R$drawable.home_timeline_relax);
            ce5Var.u(R$drawable.home_timeline_relax_bg);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(h(relax.getType()), Arrays.copyOf(new Object[]{f(relax.getRelaxDuration())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ce5Var.t(str);
            ce5Var.w(new Function0() { // from class: com.oplus.aiunit.vision.ihn
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimelineRelax.d();
                }
            });
            list.add(ce5Var);
        }
        f2b.c("TimelineRelax", "stress nodes result > " + list);
        return new TimelineData(list, CollectionsKt.emptyList());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Continuation<? super List<? extends Relax>> continuation) {
        TimelineRelax$fetchRelaxDetail$1 timelineRelax$fetchRelaxDetail$1;
        long j;
        if (continuation instanceof TimelineRelax$fetchRelaxDetail$1) {
            timelineRelax$fetchRelaxDetail$1 = (TimelineRelax$fetchRelaxDetail$1) continuation;
            int i = timelineRelax$fetchRelaxDetail$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineRelax$fetchRelaxDetail$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineRelax$fetchRelaxDetail$1 = new TimelineRelax$fetchRelaxDetail$1(this, continuation);
            }
        }
        Object objC = timelineRelax$fetchRelaxDetail$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineRelax$fetchRelaxDetail$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jA = xhn.a(jCurrentTimeMillis);
            long jD = w45.a.d(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setDataTable(1024);
            dataReadOption.setStartTime(jA);
            dataReadOption.setEndTime(jCurrentTimeMillis);
            dataReadOption.setSortOrder(1);
            dataReadOption.setIsParse(2);
            dataReadOption.setReadHealthDataType(-2);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineRelax$fetchRelaxDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineRelax$fetchRelaxDetail$1.J$0 = jCurrentTimeMillis;
            timelineRelax$fetchRelaxDetail$1.J$1 = jA;
            timelineRelax$fetchRelaxDetail$1.J$2 = jD;
            timelineRelax$fetchRelaxDetail$1.label = 1;
            objC = qeh.c(sportHealthData, timelineRelax$fetchRelaxDetail$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jD;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = timelineRelax$fetchRelaxDetail$1.J$2;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        List<Object> listB = xhn.b((CommonBackBean) objC);
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.relax.Relax>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (g((Relax) obj) > j) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String f(int duration) {
        if (duration <= 0) {
            String string = jf8.a().getString(R$string.health_relax_total_minute_empty);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        BigDecimal bigDecimal = new BigDecimal(60);
        BigDecimal bigDecimal2 = new BigDecimal(duration);
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal bigDecimalDivide = bigDecimal2.divide(bigDecimal, 0, roundingMode);
        if (bigDecimalDivide.compareTo(bigDecimal) < 0) {
            String string2 = jf8.a().getString(com.heytap.health.health_base.R$string.health_base_minute_noblank, bigDecimalDivide.toString());
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = jf8.a().getString(R$string.health_relax_total_hour, bigDecimalDivide.divide(bigDecimal, 1, roundingMode).toString());
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public final long g(Relax relax) {
        return relax.getStartTimestamp() + (relax.getRelaxDuration() * 1000);
    }

    public final String h(int type) {
        return type != 1 ? type != 2 ? "" : w0h.j(com.heytap.health.home.impl.R$string.home_tl_relax_meditation) : w0h.j(com.heytap.health.home.impl.R$string.home_tl_relax_breath);
    }
}
