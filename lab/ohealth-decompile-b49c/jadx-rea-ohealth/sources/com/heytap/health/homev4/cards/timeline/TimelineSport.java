package com.heytap.health.homev4.cards.timeline;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.home.impl.R$drawable;
import com.heytap.health.home.impl.R$string;
import com.heytap.health.homev4.cards.timeline.TimelineSport;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sports.record.list.helper.DataHelper;
import com.heytap.sports.record.list.model.SportRecordListRepository;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.ce5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.pvk;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xhn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0004\b\t\u0010\u0006R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineSport;", "Lcom/heytap/health/homev4/cards/timeline/c;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ugn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sports/record/list/model/SportRecordListRepository;", "Lcom/heytap/sports/record/list/model/SportRecordListRepository;", "mRepository", "b", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimelineSport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineSport.kt\ncom/heytap/health/homev4/cards/timeline/TimelineSport\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,109:1\n774#2:110\n865#2,2:111\n*S KotlinDebug\n*F\n+ 1 TimelineSport.kt\ncom/heytap/health/homev4/cards/timeline/TimelineSport\n*L\n107#1:110\n107#1:111,2\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineSport extends c {
    public static final int c = SportRecordListRepository.d;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SportRecordListRepository mRepository = new SportRecordListRepository();

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
    public static final Unit f(Ref.ObjectRef objectRef, String str, Object valueStr, double d, String str2) {
        Intrinsics.checkNotNullParameter(valueStr, "valueStr");
        Intrinsics.checkNotNullParameter(str2, "str");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        ?? r1 = String.format(str2, Arrays.copyOf(new Object[]{str, valueStr}, 2));
        Intrinsics.checkNotNullExpressionValue(r1, "format(...)");
        objectRef.element = r1;
        return Unit.INSTANCE;
    }

    public static final Unit g(TrackMetadataStat trackMetadataStat) {
        u1.c().a("/sports/RecordDetailsActivity").withString("EXTRA_KEY_RECORD_SPORT", trackMetadataStat.getClientDataId()).withInt("EXTRA_KEY_MOVEMENT_TYPE", trackMetadataStat.getSportMode()).navigation();
        return Unit.INSTANCE;
    }

    public static final Unit h() {
        u1.c().a("/daily/DailyActivityDetailActivity").navigation();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.heytap.health.homev4.cards.timeline.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super TimelineData> continuation) throws Resources.NotFoundException {
        TimelineSport$fetchData$1 timelineSport$fetchData$1;
        List list;
        List list2;
        if (continuation instanceof TimelineSport$fetchData$1) {
            timelineSport$fetchData$1 = (TimelineSport$fetchData$1) continuation;
            int i = timelineSport$fetchData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineSport$fetchData$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineSport$fetchData$1 = new TimelineSport$fetchData$1(this, continuation);
            }
        }
        Object obj = timelineSport$fetchData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineSport$fetchData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("TimelineSport", "get sport nodes");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            timelineSport$fetchData$1.L$0 = arrayList;
            timelineSport$fetchData$1.L$1 = arrayList2;
            timelineSport$fetchData$1.label = 1;
            Object objI = i(timelineSport$fetchData$1);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = objI;
            list2 = arrayList2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) timelineSport$fetchData$1.L$1;
            list = (List) timelineSport$fetchData$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        List<TrackMetadataStat> list3 = (List) obj;
        if (list3.isEmpty()) {
            f2b.o("TimelineSport", "sport records empty");
            return new TimelineData(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        Context contextA = jf8.a();
        int iMax = 0;
        for (final TrackMetadataStat trackMetadataStat : list3) {
            DataHelper dataHelper = DataHelper.a;
            Intrinsics.checkNotNull(contextA);
            Pair<String, Integer> pairG = dataHelper.g(contextA, trackMetadataStat);
            final String strComponent1 = pairG.component1();
            int iIntValue = pairG.component2().intValue();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            DataHelper.k(dataHelper, contextA, false, trackMetadataStat, new Function3() { // from class: com.oplus.aiunit.vision.rhn
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return TimelineSport.f(objectRef, strComponent1, obj2, ((Double) obj3).doubleValue(), (String) obj4);
                }
            }, 2, null);
            ce5 ce5Var = new ce5(NodeType.SPORT, trackMetadataStat.getStartTimestamp(), trackMetadataStat.getEndTimestamp());
            ce5Var.v(iIntValue);
            ce5Var.u(R$drawable.home_timeline_sport_bg);
            String str = (String) objectRef.element;
            if (str == null) {
                str = "";
            }
            ce5Var.t(str);
            ce5Var.w(new Function0() { // from class: com.oplus.aiunit.vision.shn
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimelineSport.g(trackMetadataStat);
                }
            });
            list.add(ce5Var);
            iMax = trackMetadataStat.getTotalTime() >= 1800000 ? Math.max(iMax, 3) : Math.max(iMax, 2);
        }
        Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.thn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimelineSport.h();
            }
        };
        if (iMax == 2) {
            list2.add(new pvk(iMax, w0h.j(R$string.home_tl_tag_more_active), function0));
        } else if (iMax == 3) {
            list2.add(new pvk(iMax, w0h.j(R$string.home_tl_tag_very_active), function0));
        }
        f2b.c("TimelineSport", "sport nodes result > " + list);
        f2b.c("TimelineSport", "sport tags result > " + list2);
        return new TimelineData(list, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Continuation<? super List<? extends TrackMetadataStat>> continuation) {
        TimelineSport$readTodayRecords$1 timelineSport$readTodayRecords$1;
        long j;
        List listEmptyList;
        if (continuation instanceof TimelineSport$readTodayRecords$1) {
            timelineSport$readTodayRecords$1 = (TimelineSport$readTodayRecords$1) continuation;
            int i = timelineSport$readTodayRecords$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineSport$readTodayRecords$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineSport$readTodayRecords$1 = new TimelineSport$readTodayRecords$1(this, continuation);
            }
        }
        TimelineSport$readTodayRecords$1 timelineSport$readTodayRecords$12 = timelineSport$readTodayRecords$1;
        Object objB = timelineSport$readTodayRecords$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineSport$readTodayRecords$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jA = xhn.a(jCurrentTimeMillis);
            long jD = w45.a.d(jCurrentTimeMillis);
            SportRecordListRepository sportRecordListRepository = this.mRepository;
            timelineSport$readTodayRecords$12.J$0 = jCurrentTimeMillis;
            timelineSport$readTodayRecords$12.J$1 = jA;
            timelineSport$readTodayRecords$12.J$2 = jD;
            timelineSport$readTodayRecords$12.label = 1;
            objB = sportRecordListRepository.b(-2, jA, jCurrentTimeMillis, 1, 0, 0, timelineSport$readTodayRecords$12);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jD;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = timelineSport$readTodayRecords$12.J$2;
            ResultKt.throwOnFailure(objB);
        }
        NetResult netResult = (NetResult) objB;
        if (netResult.isSucceed()) {
            D d = netResult.body;
            Intrinsics.checkNotNull(d);
            listEmptyList = (List) d;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            if (((TrackMetadataStat) obj).getEndTimestamp() > j) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
