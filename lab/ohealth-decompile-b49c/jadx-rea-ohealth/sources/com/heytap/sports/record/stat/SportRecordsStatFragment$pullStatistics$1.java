package com.heytap.sports.record.stat;

import androidx.fragment.app.FragmentActivity;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.R$string;
import com.heytap.sports.record.stat.card.SportStatDataCard;
import com.heytap.sports.record.stat.p004const.SportStatDateType;
import com.heytap.sports.record.stat.vm.SportStatisticsViewModel;
import com.oplus.aiunit.vision.AllSportModeChatBean;
import com.oplus.aiunit.vision.SportStatCardBean;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.x80;
import com.oplus.aiunit.vision.xy1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.stat.SportRecordsStatFragment$pullStatistics$1", f = "SportRecordsStatFragment.kt", i = {1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {319, 343, 349, 355, 367, 371, 381}, m = "invokeSuspend", n = {"lastDate", "lastStartEnd", "newCardList", "lastDate", "lastStartEnd", "newCardList", "totalTime", "lastDate", "lastStartEnd", "newCardList", "totalTime", "totalCalories", "lastDate", "lastStartEnd", "newCardList", "lastDate", "lastStartEnd", "newCardList", "statDataList", "lastDate", "lastStartEnd", "newCardList", "statDataList", "runAvgTimeData", "$this$forEach$iv", "element$iv", "it", "$this$getOrPut$iv", "key$iv", "value$iv", "$i$f$forEach", "$i$a$-forEach-SportRecordsStatFragment$pullStatistics$1$1", "cardType", "$i$f$getOrPut", "$i$a$-getOrPut-SportRecordsStatFragment$pullStatistics$1$1$1"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4"})
@SourceDebugExtension({"SMAP\nSportRecordsStatFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordsStatFragment.kt\ncom/heytap/sports/record/stat/SportRecordsStatFragment$pullStatistics$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,775:1\n1#2:776\n1869#3:777\n1870#3:785\n382#4,7:778\n*S KotlinDebug\n*F\n+ 1 SportRecordsStatFragment.kt\ncom/heytap/sports/record/stat/SportRecordsStatFragment$pullStatistics$1\n*L\n373#1:777\n373#1:785\n380#1:778,7\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordsStatFragment$pullStatistics$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ SportRecordsStatFragment this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportStatDateType.values().length];
            try {
                iArr[SportStatDateType.Week.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportStatDateType.Month.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportStatDateType.Year.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordsStatFragment$pullStatistics$1(SportRecordsStatFragment sportRecordsStatFragment, Continuation<? super SportRecordsStatFragment$pullStatistics$1> continuation) {
        super(2, continuation);
        this.this$0 = sportRecordsStatFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(String str, SportRecordsStatFragment sportRecordsStatFragment) {
        pqc.a().a("moduleid", 6).a("element", str).b();
        f2b.c("SportRecordsStatFragment", "BottomJumpToRecordsCard() sportType:" + sportRecordsStatFragment.mSportMode + "; mEndTime=" + sportRecordsStatFragment.mEndTime);
        u1.c().a("/sports/RecordListPage").withInt(Consistents.BUND_TAG, sportRecordsStatFragment.mSportMode).withLong("KEY_JUMP_DATE_TIME", sportRecordsStatFragment.mEndTime).navigation(sportRecordsStatFragment.requireActivity());
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordsStatFragment$pullStatistics$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00f4, code lost:
    
        if (r1 == r7) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:32:0x0157, B:35:0x018a], limit reached: 121 */
    /* JADX WARN: Path cross not found for [B:35:0x018a, B:32:0x0157], limit reached: 121 */
    /* JADX WARN: Removed duplicated region for block: B:126:0x04d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x022c A[PHI: r0 r6 r8 r9 r11
  0x022c: PHI (r0v41 java.lang.Object) = (r0v37 java.lang.Object), (r0v47 java.lang.Object) binds: [B:42:0x0228, B:10:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r6v3 java.util.Calendar) = (r6v1 java.util.Calendar), (r6v4 java.util.Calendar) binds: [B:42:0x0228, B:10:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r8v7 kotlin.Pair<java.lang.Long, java.lang.Long>) = (r8v5 kotlin.Pair<java.lang.Long, java.lang.Long>), (r8v8 kotlin.Pair<java.lang.Long, java.lang.Long>) binds: [B:42:0x0228, B:10:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r9v3 java.util.ArrayList) = (r9v1 java.util.ArrayList), (r9v4 java.util.ArrayList) binds: [B:42:0x0228, B:10:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r11v4 com.oplus.aiunit.vision.v80$a) = (r11v3 com.oplus.aiunit.vision.v80$a), (r11v5 com.oplus.aiunit.vision.v80$a) binds: [B:42:0x0228, B:10:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x044e  */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x035e -> B:77:0x03e1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x03ca -> B:74:0x03d0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x03da -> B:76:0x03dd). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SportRecordsStatFragment sportRecordsStatFragment;
        Object objE;
        Calendar calendar;
        Calendar calendar2;
        SportRecordsStatFragment sportRecordsStatFragment2;
        Pair<Long, Long> pair;
        ArrayList arrayList;
        Pair<Long, Long> pair2;
        Object objZ;
        AllSportModeChatBean.a aVar;
        Object objZ2;
        AllSportModeChatBean.a aVar2;
        Object objZ3;
        Calendar calendar3;
        Pair<Long, Long> pair3;
        ArrayList arrayList2;
        AllSportModeChatBean.a aVar3;
        Object objH;
        Pair<Long, Long> pair4;
        Calendar calendar4;
        List list;
        Object objG;
        ArrayList arrayList3;
        Pair<Long, Long> pair5;
        Calendar calendar5;
        Map map;
        Calendar calendar6;
        Iterable iterable;
        List list2;
        int i;
        SportRecordsStatFragment sportRecordsStatFragment3;
        Iterator it;
        Pair<Long, Long> pair6;
        List list3;
        RecyclerCardController recyclerCardController;
        final String string;
        ArrayList arrayList4;
        SportStatCardBean sportStatCardBean;
        Integer numBoxInt;
        SportStatCardBean sportStatCardBean2;
        Object objC;
        Map map2;
        ?? r8;
        SportStatCardBean sportStatCardBean3;
        TrackMetadataStat trackMetadataStat;
        ArrayList arrayList5;
        TrackMetadataStat trackMetadataStat2;
        ArrayList arrayList6;
        SportRecordsStatFragment$pullStatistics$1 sportRecordsStatFragment$pullStatistics$1 = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (sportRecordsStatFragment$pullStatistics$1.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (sportRecordsStatFragment$pullStatistics$1.this$0.mRecordStartTime == null) {
                    sportRecordsStatFragment = sportRecordsStatFragment$pullStatistics$1.this$0;
                    SportStatisticsViewModel sportStatisticsViewModelJ1 = sportRecordsStatFragment.j1();
                    int i2 = sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode;
                    sportRecordsStatFragment$pullStatistics$1.L$0 = sportRecordsStatFragment;
                    sportRecordsStatFragment$pullStatistics$1.label = 1;
                    objE = sportStatisticsViewModelJ1.E(i2, sportRecordsStatFragment$pullStatistics$1);
                    break;
                } else {
                    if (sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime == 0 && sportRecordsStatFragment$pullStatistics$1.this$0.mPageType == SportStatDateType.Total) {
                        SportRecordsStatFragment sportRecordsStatFragment4 = sportRecordsStatFragment$pullStatistics$1.this$0;
                        Long l = sportRecordsStatFragment4.mRecordStartTime;
                        Intrinsics.checkNotNull(l);
                        sportRecordsStatFragment4.mStartTime = sportRecordsStatFragment4.k1(l.longValue(), true);
                    }
                    calendar = Calendar.getInstance();
                    calendar2 = sportRecordsStatFragment$pullStatistics$1.this$0.mDate;
                    if (calendar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDate");
                        calendar2 = null;
                    }
                    calendar.setTimeInMillis(calendar2.getTimeInMillis());
                    sportRecordsStatFragment2 = sportRecordsStatFragment$pullStatistics$1.this$0;
                    Intrinsics.checkNotNull(calendar);
                    if (sportRecordsStatFragment2.c1(calendar, false)) {
                        long jK1 = sportRecordsStatFragment$pullStatistics$1.this$0.k1(calendar.getTimeInMillis(), true);
                        long jK12 = sportRecordsStatFragment$pullStatistics$1.this$0.k1(calendar.getTimeInMillis(), false);
                        Long l2 = sportRecordsStatFragment$pullStatistics$1.this$0.mRecordStartTime;
                        Intrinsics.checkNotNull(l2);
                        pair = jK12 > l2.longValue() ? TuplesKt.to(Boxing.boxLong(jK1), Boxing.boxLong(jK12)) : null;
                        arrayList = new ArrayList();
                        if (sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode == -2) {
                            SportStatisticsViewModel sportStatisticsViewModelJ12 = sportRecordsStatFragment$pullStatistics$1.this$0.j1();
                            FragmentActivity fragmentActivityRequireActivity = sportRecordsStatFragment$pullStatistics$1.this$0.requireActivity();
                            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                            SportStatDateType sportStatDateType = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                            Pair<Long, Long> pair7 = TuplesKt.to(Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime), Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mEndTime));
                            sportRecordsStatFragment$pullStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(calendar);
                            sportRecordsStatFragment$pullStatistics$1.L$1 = pair;
                            sportRecordsStatFragment$pullStatistics$1.L$2 = arrayList;
                            sportRecordsStatFragment$pullStatistics$1.label = 2;
                            objZ = sportStatisticsViewModelJ12.z(fragmentActivityRequireActivity, 600030, sportStatDateType, pair7, sportRecordsStatFragment$pullStatistics$1);
                            if (objZ != coroutine_suspended) {
                                aVar = (AllSportModeChatBean.a) objZ;
                                SportStatisticsViewModel sportStatisticsViewModelJ13 = sportRecordsStatFragment$pullStatistics$1.this$0.j1();
                                FragmentActivity fragmentActivityRequireActivity2 = sportRecordsStatFragment$pullStatistics$1.this$0.requireActivity();
                                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                                SportStatDateType sportStatDateType2 = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                                Pair<Long, Long> pair8 = TuplesKt.to(Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime), Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mEndTime));
                                sportRecordsStatFragment$pullStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(calendar);
                                sportRecordsStatFragment$pullStatistics$1.L$1 = pair;
                                sportRecordsStatFragment$pullStatistics$1.L$2 = arrayList;
                                sportRecordsStatFragment$pullStatistics$1.L$3 = aVar;
                                sportRecordsStatFragment$pullStatistics$1.label = 3;
                                objZ2 = sportStatisticsViewModelJ13.z(fragmentActivityRequireActivity2, 600028, sportStatDateType2, pair8, sportRecordsStatFragment$pullStatistics$1);
                                if (objZ2 != coroutine_suspended) {
                                    aVar2 = (AllSportModeChatBean.a) objZ2;
                                    SportStatisticsViewModel sportStatisticsViewModelJ14 = sportRecordsStatFragment$pullStatistics$1.this$0.j1();
                                    FragmentActivity fragmentActivityRequireActivity3 = sportRecordsStatFragment$pullStatistics$1.this$0.requireActivity();
                                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                                    SportStatDateType sportStatDateType3 = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                                    Pair<Long, Long> pair9 = TuplesKt.to(Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime), Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mEndTime));
                                    sportRecordsStatFragment$pullStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(calendar);
                                    sportRecordsStatFragment$pullStatistics$1.L$1 = pair;
                                    sportRecordsStatFragment$pullStatistics$1.L$2 = arrayList;
                                    sportRecordsStatFragment$pullStatistics$1.L$3 = aVar;
                                    sportRecordsStatFragment$pullStatistics$1.L$4 = aVar2;
                                    sportRecordsStatFragment$pullStatistics$1.label = 4;
                                    objZ3 = sportStatisticsViewModelJ14.z(fragmentActivityRequireActivity3, 600032, sportStatDateType3, pair9, sportRecordsStatFragment$pullStatistics$1);
                                    if (objZ3 != coroutine_suspended) {
                                        calendar3 = calendar;
                                        pair3 = pair;
                                        arrayList2 = arrayList;
                                        aVar3 = aVar;
                                        AllSportModeChatBean allSportModeChatBean = new AllSportModeChatBean(aVar3, aVar2, (AllSportModeChatBean.a) objZ3);
                                        SportRecordsStatFragment sportRecordsStatFragment5 = sportRecordsStatFragment$pullStatistics$1.this$0;
                                        arrayList2.add(new x80(sportRecordsStatFragment5, allSportModeChatBean, sportRecordsStatFragment5.mGroupByIndex));
                                        arrayList = arrayList2;
                                        calendar = calendar3;
                                        pair2 = pair3;
                                        SportStatisticsViewModel sportStatisticsViewModelJ15 = sportRecordsStatFragment$pullStatistics$1.this$0.j1();
                                        SportStatDateType sportStatDateType4 = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                                        int i3 = sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode;
                                        Pair<Long, Long> pair10 = TuplesKt.to(Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime), Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mEndTime));
                                        sportRecordsStatFragment$pullStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(calendar);
                                        sportRecordsStatFragment$pullStatistics$1.L$1 = SpillingKt.nullOutSpilledVariable(pair2);
                                        sportRecordsStatFragment$pullStatistics$1.L$2 = arrayList;
                                        sportRecordsStatFragment$pullStatistics$1.L$3 = null;
                                        sportRecordsStatFragment$pullStatistics$1.L$4 = null;
                                        sportRecordsStatFragment$pullStatistics$1.label = 5;
                                        objH = sportStatisticsViewModelJ15.H(sportStatDateType4, i3, pair10, pair2, sportRecordsStatFragment$pullStatistics$1);
                                        if (objH != coroutine_suspended) {
                                            pair4 = pair2;
                                            calendar4 = calendar;
                                            list = (List) objH;
                                            if (bfk.j(sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode)) {
                                                SportStatisticsViewModel sportStatisticsViewModelJ16 = sportRecordsStatFragment$pullStatistics$1.this$0.j1();
                                                SportStatDateType sportStatDateType5 = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                                                long j = sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime;
                                                long j2 = sportRecordsStatFragment$pullStatistics$1.this$0.mEndTime;
                                                sportRecordsStatFragment$pullStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(calendar4);
                                                sportRecordsStatFragment$pullStatistics$1.L$1 = SpillingKt.nullOutSpilledVariable(pair4);
                                                sportRecordsStatFragment$pullStatistics$1.L$2 = arrayList;
                                                sportRecordsStatFragment$pullStatistics$1.L$3 = list;
                                                sportRecordsStatFragment$pullStatistics$1.label = 6;
                                                objG = sportStatisticsViewModelJ16.G(sportStatDateType5, j, j2, sportRecordsStatFragment$pullStatistics$1);
                                                sportRecordsStatFragment$pullStatistics$1 = sportRecordsStatFragment$pullStatistics$1;
                                                if (objG != coroutine_suspended) {
                                                    arrayList3 = arrayList;
                                                    pair5 = pair4;
                                                    calendar5 = calendar4;
                                                    Map map3 = (Map) objG;
                                                    if (list == null) {
                                                        List list4 = list;
                                                        map = map3;
                                                        calendar6 = calendar5;
                                                        iterable = list4;
                                                        list2 = list;
                                                        i = 0;
                                                        sportRecordsStatFragment3 = sportRecordsStatFragment$pullStatistics$1.this$0;
                                                        it = list4.iterator();
                                                        pair6 = pair5;
                                                        arrayList4 = arrayList3;
                                                        if (it.hasNext()) {
                                                            Object next = it.next();
                                                            sportStatCardBean = (SportStatCardBean) next;
                                                            int cardType = sportStatCardBean.getCardType();
                                                            if (sportRecordsStatFragment3.bestRunRecordMap.containsKey(Boxing.boxInt(cardType))) {
                                                                trackMetadataStat = (TrackMetadataStat) sportRecordsStatFragment3.bestRunRecordMap.get(Boxing.boxInt(cardType));
                                                                sportStatCardBean2 = sportStatCardBean;
                                                                arrayList5 = arrayList4;
                                                                sportStatCardBean.g(trackMetadataStat);
                                                                sportStatCardBean2.i((Double) map.get(Boxing.boxInt(sportStatCardBean2.getCardType())));
                                                                arrayList4 = arrayList5;
                                                                if (it.hasNext()) {
                                                                }
                                                            } else {
                                                                Map map4 = sportRecordsStatFragment3.bestRunRecordMap;
                                                                numBoxInt = Boxing.boxInt(cardType);
                                                                ?? r16 = map4.get(numBoxInt);
                                                                if (r16 == 0) {
                                                                    SportStatisticsViewModel sportStatisticsViewModelJ17 = sportRecordsStatFragment3.j1();
                                                                    Pair<Long, Long> pair11 = pair6;
                                                                    sportRecordsStatFragment$pullStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(calendar6);
                                                                    sportRecordsStatFragment$pullStatistics$1.L$1 = SpillingKt.nullOutSpilledVariable(pair11);
                                                                    sportRecordsStatFragment$pullStatistics$1.L$2 = arrayList4;
                                                                    sportRecordsStatFragment$pullStatistics$1.L$3 = list2;
                                                                    sportRecordsStatFragment$pullStatistics$1.L$4 = map;
                                                                    sportRecordsStatFragment$pullStatistics$1.L$5 = SpillingKt.nullOutSpilledVariable(iterable);
                                                                    sportRecordsStatFragment$pullStatistics$1.L$6 = sportRecordsStatFragment3;
                                                                    sportRecordsStatFragment$pullStatistics$1.L$7 = it;
                                                                    sportRecordsStatFragment$pullStatistics$1.L$8 = SpillingKt.nullOutSpilledVariable(next);
                                                                    sportRecordsStatFragment$pullStatistics$1.L$9 = sportStatCardBean;
                                                                    sportRecordsStatFragment$pullStatistics$1.L$10 = map4;
                                                                    sportRecordsStatFragment$pullStatistics$1.L$11 = numBoxInt;
                                                                    sportRecordsStatFragment$pullStatistics$1.L$12 = SpillingKt.nullOutSpilledVariable(r16);
                                                                    sportRecordsStatFragment$pullStatistics$1.L$13 = sportStatCardBean;
                                                                    sportRecordsStatFragment$pullStatistics$1.I$0 = i;
                                                                    sportRecordsStatFragment$pullStatistics$1.I$1 = 0;
                                                                    sportRecordsStatFragment$pullStatistics$1.I$2 = cardType;
                                                                    sportRecordsStatFragment$pullStatistics$1.I$3 = 0;
                                                                    sportRecordsStatFragment$pullStatistics$1.I$4 = 0;
                                                                    sportRecordsStatFragment$pullStatistics$1.label = 7;
                                                                    objC = sportStatisticsViewModelJ17.C(cardType, sportRecordsStatFragment$pullStatistics$1);
                                                                    if (objC != coroutine_suspended) {
                                                                        sportStatCardBean2 = sportStatCardBean;
                                                                        pair6 = pair11;
                                                                        map2 = map4;
                                                                        r8 = arrayList4;
                                                                        sportStatCardBean3 = sportStatCardBean2;
                                                                        TrackMetadataStat trackMetadataStat3 = (TrackMetadataStat) objC;
                                                                        map2.put(numBoxInt, trackMetadataStat3);
                                                                        sportStatCardBean = sportStatCardBean3;
                                                                        trackMetadataStat2 = trackMetadataStat3;
                                                                        arrayList6 = r8;
                                                                        trackMetadataStat = trackMetadataStat2;
                                                                        arrayList5 = arrayList6;
                                                                        sportStatCardBean.g(trackMetadataStat);
                                                                        sportStatCardBean2.i((Double) map.get(Boxing.boxInt(sportStatCardBean2.getCardType())));
                                                                        arrayList4 = arrayList5;
                                                                        if (it.hasNext()) {
                                                                            arrayList = arrayList4;
                                                                            list = list2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    sportStatCardBean2 = sportStatCardBean;
                                                                    arrayList6 = arrayList4;
                                                                    trackMetadataStat2 = r16;
                                                                    trackMetadataStat = trackMetadataStat2;
                                                                    arrayList5 = arrayList6;
                                                                    sportStatCardBean.g(trackMetadataStat);
                                                                    sportStatCardBean2.i((Double) map.get(Boxing.boxInt(sportStatCardBean2.getCardType())));
                                                                    arrayList4 = arrayList5;
                                                                    if (it.hasNext()) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        arrayList = arrayList3;
                                                    }
                                                }
                                            }
                                            SportStatDateType sportStatDateType6 = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                                            int[] iArr = a.$EnumSwitchMapping$0;
                                            int i4 = iArr[sportStatDateType6.ordinal()];
                                            SportStatDataCard.Style style = i4 == 1 ? i4 != 2 ? i4 != 3 ? SportStatDataCard.Style.TOTAL : SportStatDataCard.Style.YEAR : SportStatDataCard.Style.MONTH : SportStatDataCard.Style.WEEK;
                                            if (sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode == 31) {
                                                arrayList.add(sportRecordsStatFragment$pullStatistics$1.this$0.b1(list));
                                                arrayList.add(sportRecordsStatFragment$pullStatistics$1.this$0.a1(style, list));
                                            }
                                            arrayList.addAll(sportRecordsStatFragment$pullStatistics$1.this$0.Z0(style, list));
                                            if (sportRecordsStatFragment$pullStatistics$1.this$0.showRecordsClickItem) {
                                                int i5 = iArr[sportRecordsStatFragment$pullStatistics$1.this$0.mPageType.ordinal()];
                                                if (i5 == 1) {
                                                    string = sportRecordsStatFragment$pullStatistics$1.this$0.getString(R$string.sports_stat_jump_to_records_week);
                                                } else if (i5 == 2) {
                                                    Calendar calendar7 = sportRecordsStatFragment$pullStatistics$1.this$0.mDate;
                                                    if (calendar7 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("mDate");
                                                        calendar7 = null;
                                                    }
                                                    string = sportRecordsStatFragment$pullStatistics$1.this$0.getString(R$string.sports_stat_jump_to_records_month, op9.d(calendar7.getTimeInMillis(), "MMMM"));
                                                } else if (i5 != 3) {
                                                    string = sportRecordsStatFragment$pullStatistics$1.this$0.getString(R$string.sports_stat_jump_to_records_total);
                                                } else {
                                                    Calendar calendar8 = sportRecordsStatFragment$pullStatistics$1.this$0.mDate;
                                                    if (calendar8 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("mDate");
                                                        calendar8 = null;
                                                    }
                                                    string = sportRecordsStatFragment$pullStatistics$1.this$0.getString(R$string.sports_stat_jump_to_records_year, op9.d(calendar8.getTimeInMillis(), "yyyy"));
                                                }
                                                Intrinsics.checkNotNull(string);
                                                final SportRecordsStatFragment sportRecordsStatFragment6 = sportRecordsStatFragment$pullStatistics$1.this$0;
                                                arrayList.add(new xy1(string, new Function0() { // from class: com.heytap.sports.record.stat.a
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return SportRecordsStatFragment$pullStatistics$1.invokeSuspend$lambda$3(string, sportRecordsStatFragment6);
                                                    }
                                                }));
                                            }
                                            list3 = sportRecordsStatFragment$pullStatistics$1.this$0.mCardList;
                                            SportRecordsStatFragment sportRecordsStatFragment7 = sportRecordsStatFragment$pullStatistics$1.this$0;
                                            synchronized (list3) {
                                                try {
                                                    RecyclerCardController recyclerCardController2 = sportRecordsStatFragment7.recyclerCardController;
                                                    if (recyclerCardController2 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("recyclerCardController");
                                                        recyclerCardController = null;
                                                    } else {
                                                        recyclerCardController = recyclerCardController2;
                                                    }
                                                    recyclerCardController.j(arrayList);
                                                    sportRecordsStatFragment7.mCardList = arrayList;
                                                    Unit unit = Unit.INSTANCE;
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                            sportRecordsStatFragment$pullStatistics$1.this$0.X0();
                                            sportRecordsStatFragment$pullStatistics$1.this$0.X1();
                                            SportRecordsStatFragment sportRecordsStatFragment8 = sportRecordsStatFragment$pullStatistics$1.this$0;
                                            sportRecordsStatFragment8.N1(sportRecordsStatFragment8.mStartTime, sportRecordsStatFragment$pullStatistics$1.this$0.mEndTime);
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            }
                        } else {
                            pair2 = pair;
                            SportStatisticsViewModel sportStatisticsViewModelJ152 = sportRecordsStatFragment$pullStatistics$1.this$0.j1();
                            SportStatDateType sportStatDateType42 = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                            int i32 = sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode;
                            Pair<Long, Long> pair102 = TuplesKt.to(Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime), Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mEndTime));
                            sportRecordsStatFragment$pullStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(calendar);
                            sportRecordsStatFragment$pullStatistics$1.L$1 = SpillingKt.nullOutSpilledVariable(pair2);
                            sportRecordsStatFragment$pullStatistics$1.L$2 = arrayList;
                            sportRecordsStatFragment$pullStatistics$1.L$3 = null;
                            sportRecordsStatFragment$pullStatistics$1.L$4 = null;
                            sportRecordsStatFragment$pullStatistics$1.label = 5;
                            objH = sportStatisticsViewModelJ152.H(sportStatDateType42, i32, pair102, pair2, sportRecordsStatFragment$pullStatistics$1);
                            if (objH != coroutine_suspended) {
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    if (sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode == -2) {
                    }
                }
                return coroutine_suspended;
            case 1:
                sportRecordsStatFragment = (SportRecordsStatFragment) sportRecordsStatFragment$pullStatistics$1.L$0;
                ResultKt.throwOnFailure(obj);
                objE = obj;
                Long lBoxLong = (Long) objE;
                if (lBoxLong == null) {
                    lBoxLong = Boxing.boxLong(SlicePageUtil.CHART_DETAILS_START_TIME);
                }
                sportRecordsStatFragment.mRecordStartTime = lBoxLong;
                if (sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime == 0) {
                    SportRecordsStatFragment sportRecordsStatFragment42 = sportRecordsStatFragment$pullStatistics$1.this$0;
                    Long l3 = sportRecordsStatFragment42.mRecordStartTime;
                    Intrinsics.checkNotNull(l3);
                    sportRecordsStatFragment42.mStartTime = sportRecordsStatFragment42.k1(l3.longValue(), true);
                    break;
                }
                calendar = Calendar.getInstance();
                calendar2 = sportRecordsStatFragment$pullStatistics$1.this$0.mDate;
                if (calendar2 == null) {
                }
                calendar.setTimeInMillis(calendar2.getTimeInMillis());
                sportRecordsStatFragment2 = sportRecordsStatFragment$pullStatistics$1.this$0;
                Intrinsics.checkNotNull(calendar);
                if (sportRecordsStatFragment2.c1(calendar, false)) {
                }
                arrayList = new ArrayList();
                if (sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode == -2) {
                }
                break;
            case 2:
                ?? r02 = (List) sportRecordsStatFragment$pullStatistics$1.L$2;
                Pair<Long, Long> pair12 = (Pair) sportRecordsStatFragment$pullStatistics$1.L$1;
                Calendar calendar9 = (Calendar) sportRecordsStatFragment$pullStatistics$1.L$0;
                ResultKt.throwOnFailure(obj);
                arrayList = r02;
                pair = pair12;
                calendar = calendar9;
                objZ = obj;
                aVar = (AllSportModeChatBean.a) objZ;
                SportStatisticsViewModel sportStatisticsViewModelJ132 = sportRecordsStatFragment$pullStatistics$1.this$0.j1();
                FragmentActivity fragmentActivityRequireActivity22 = sportRecordsStatFragment$pullStatistics$1.this$0.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity22, "requireActivity(...)");
                SportStatDateType sportStatDateType22 = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                Pair<Long, Long> pair82 = TuplesKt.to(Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime), Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mEndTime));
                sportRecordsStatFragment$pullStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(calendar);
                sportRecordsStatFragment$pullStatistics$1.L$1 = pair;
                sportRecordsStatFragment$pullStatistics$1.L$2 = arrayList;
                sportRecordsStatFragment$pullStatistics$1.L$3 = aVar;
                sportRecordsStatFragment$pullStatistics$1.label = 3;
                objZ2 = sportStatisticsViewModelJ132.z(fragmentActivityRequireActivity22, 600028, sportStatDateType22, pair82, sportRecordsStatFragment$pullStatistics$1);
                if (objZ2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                AllSportModeChatBean.a aVar4 = (AllSportModeChatBean.a) sportRecordsStatFragment$pullStatistics$1.L$3;
                ?? r1 = (List) sportRecordsStatFragment$pullStatistics$1.L$2;
                Pair<Long, Long> pair13 = (Pair) sportRecordsStatFragment$pullStatistics$1.L$1;
                Calendar calendar10 = (Calendar) sportRecordsStatFragment$pullStatistics$1.L$0;
                ResultKt.throwOnFailure(obj);
                aVar = aVar4;
                arrayList = r1;
                pair = pair13;
                calendar = calendar10;
                objZ2 = obj;
                aVar2 = (AllSportModeChatBean.a) objZ2;
                SportStatisticsViewModel sportStatisticsViewModelJ142 = sportRecordsStatFragment$pullStatistics$1.this$0.j1();
                FragmentActivity fragmentActivityRequireActivity32 = sportRecordsStatFragment$pullStatistics$1.this$0.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity32, "requireActivity(...)");
                SportStatDateType sportStatDateType32 = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                Pair<Long, Long> pair92 = TuplesKt.to(Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime), Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mEndTime));
                sportRecordsStatFragment$pullStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(calendar);
                sportRecordsStatFragment$pullStatistics$1.L$1 = pair;
                sportRecordsStatFragment$pullStatistics$1.L$2 = arrayList;
                sportRecordsStatFragment$pullStatistics$1.L$3 = aVar;
                sportRecordsStatFragment$pullStatistics$1.L$4 = aVar2;
                sportRecordsStatFragment$pullStatistics$1.label = 4;
                objZ3 = sportStatisticsViewModelJ142.z(fragmentActivityRequireActivity32, 600032, sportStatDateType32, pair92, sportRecordsStatFragment$pullStatistics$1);
                if (objZ3 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                AllSportModeChatBean.a aVar5 = (AllSportModeChatBean.a) sportRecordsStatFragment$pullStatistics$1.L$4;
                aVar3 = (AllSportModeChatBean.a) sportRecordsStatFragment$pullStatistics$1.L$3;
                ?? r2 = (List) sportRecordsStatFragment$pullStatistics$1.L$2;
                pair3 = (Pair) sportRecordsStatFragment$pullStatistics$1.L$1;
                calendar3 = (Calendar) sportRecordsStatFragment$pullStatistics$1.L$0;
                ResultKt.throwOnFailure(obj);
                aVar2 = aVar5;
                objZ3 = obj;
                arrayList2 = r2;
                AllSportModeChatBean allSportModeChatBean2 = new AllSportModeChatBean(aVar3, aVar2, (AllSportModeChatBean.a) objZ3);
                SportRecordsStatFragment sportRecordsStatFragment52 = sportRecordsStatFragment$pullStatistics$1.this$0;
                arrayList2.add(new x80(sportRecordsStatFragment52, allSportModeChatBean2, sportRecordsStatFragment52.mGroupByIndex));
                arrayList = arrayList2;
                calendar = calendar3;
                pair2 = pair3;
                SportStatisticsViewModel sportStatisticsViewModelJ1522 = sportRecordsStatFragment$pullStatistics$1.this$0.j1();
                SportStatDateType sportStatDateType422 = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                int i322 = sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode;
                Pair<Long, Long> pair1022 = TuplesKt.to(Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mStartTime), Boxing.boxLong(sportRecordsStatFragment$pullStatistics$1.this$0.mEndTime));
                sportRecordsStatFragment$pullStatistics$1.L$0 = SpillingKt.nullOutSpilledVariable(calendar);
                sportRecordsStatFragment$pullStatistics$1.L$1 = SpillingKt.nullOutSpilledVariable(pair2);
                sportRecordsStatFragment$pullStatistics$1.L$2 = arrayList;
                sportRecordsStatFragment$pullStatistics$1.L$3 = null;
                sportRecordsStatFragment$pullStatistics$1.L$4 = null;
                sportRecordsStatFragment$pullStatistics$1.label = 5;
                objH = sportStatisticsViewModelJ1522.H(sportStatDateType422, i322, pair1022, pair2, sportRecordsStatFragment$pullStatistics$1);
                if (objH != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 5:
                ?? r03 = (List) sportRecordsStatFragment$pullStatistics$1.L$2;
                Pair<Long, Long> pair14 = (Pair) sportRecordsStatFragment$pullStatistics$1.L$1;
                Calendar calendar11 = (Calendar) sportRecordsStatFragment$pullStatistics$1.L$0;
                ResultKt.throwOnFailure(obj);
                arrayList = r03;
                pair4 = pair14;
                calendar4 = calendar11;
                objH = obj;
                list = (List) objH;
                if (bfk.j(sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode)) {
                }
                SportStatDateType sportStatDateType62 = sportRecordsStatFragment$pullStatistics$1.this$0.mPageType;
                int[] iArr2 = a.$EnumSwitchMapping$0;
                int i42 = iArr2[sportStatDateType62.ordinal()];
                if (i42 == 1) {
                }
                if (sportRecordsStatFragment$pullStatistics$1.this$0.mSportMode == 31) {
                }
                arrayList.addAll(sportRecordsStatFragment$pullStatistics$1.this$0.Z0(style, list));
                if (sportRecordsStatFragment$pullStatistics$1.this$0.showRecordsClickItem) {
                }
                list3 = sportRecordsStatFragment$pullStatistics$1.this$0.mCardList;
                SportRecordsStatFragment sportRecordsStatFragment72 = sportRecordsStatFragment$pullStatistics$1.this$0;
                synchronized (list3) {
                }
                break;
            case 6:
                List list5 = (List) sportRecordsStatFragment$pullStatistics$1.L$3;
                ?? r12 = (List) sportRecordsStatFragment$pullStatistics$1.L$2;
                pair5 = (Pair) sportRecordsStatFragment$pullStatistics$1.L$1;
                calendar5 = (Calendar) sportRecordsStatFragment$pullStatistics$1.L$0;
                ResultKt.throwOnFailure(obj);
                list = list5;
                objG = obj;
                arrayList3 = r12;
                Map map32 = (Map) objG;
                if (list == null) {
                }
                break;
            case 7:
                i = sportRecordsStatFragment$pullStatistics$1.I$0;
                sportStatCardBean3 = (SportStatCardBean) sportRecordsStatFragment$pullStatistics$1.L$13;
                Integer num = (Integer) sportRecordsStatFragment$pullStatistics$1.L$11;
                map2 = (Map) sportRecordsStatFragment$pullStatistics$1.L$10;
                sportStatCardBean2 = (SportStatCardBean) sportRecordsStatFragment$pullStatistics$1.L$9;
                it = (Iterator) sportRecordsStatFragment$pullStatistics$1.L$7;
                sportRecordsStatFragment3 = (SportRecordsStatFragment) sportRecordsStatFragment$pullStatistics$1.L$6;
                iterable = (Iterable) sportRecordsStatFragment$pullStatistics$1.L$5;
                map = (Map) sportRecordsStatFragment$pullStatistics$1.L$4;
                list2 = (List) sportRecordsStatFragment$pullStatistics$1.L$3;
                r8 = (List) sportRecordsStatFragment$pullStatistics$1.L$2;
                pair6 = (Pair) sportRecordsStatFragment$pullStatistics$1.L$1;
                calendar6 = (Calendar) sportRecordsStatFragment$pullStatistics$1.L$0;
                ResultKt.throwOnFailure(obj);
                numBoxInt = num;
                objC = obj;
                TrackMetadataStat trackMetadataStat32 = (TrackMetadataStat) objC;
                map2.put(numBoxInt, trackMetadataStat32);
                sportStatCardBean = sportStatCardBean3;
                trackMetadataStat2 = trackMetadataStat32;
                arrayList6 = r8;
                trackMetadataStat = trackMetadataStat2;
                arrayList5 = arrayList6;
                sportStatCardBean.g(trackMetadataStat);
                sportStatCardBean2.i((Double) map.get(Boxing.boxInt(sportStatCardBean2.getCardType())));
                arrayList4 = arrayList5;
                if (it.hasNext()) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordsStatFragment$pullStatistics$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
