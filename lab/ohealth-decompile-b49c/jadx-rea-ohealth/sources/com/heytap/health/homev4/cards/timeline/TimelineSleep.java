package com.heytap.health.homev4.cards.timeline;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayFrgData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.home.impl.R$string;
import com.heytap.health.homev4.cards.timeline.TimelineSleep;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.snore.SnoreHistoryActivity;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nfj;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.srj;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.vfj;
import com.oplus.aiunit.vision.vjm;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xhn;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J=\u0010\u0012\u001a\u00020\u00112\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007H\u0082@¢\u0006\u0004\b\u0015\u0010\u0006J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0004\b\u0016\u0010\u0006J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\u0017\u0010\u0006R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineSleep;", "Lcom/heytap/health/homev4/cards/timeline/c;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ugn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "snoreResult", "Lcom/heytap/databaseengine/model/UserInfo;", "userInfo", "", "totalSleepTime", "", "Lcom/oplus/aiunit/vision/vjm;", "tags", "", "j", "(Ljava/util/List;Lcom/heytap/databaseengine/model/UserInfo;ILjava/util/List;)V", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayFrgData;", "q", TtmlNode.TAG_P, "n", "Lcom/oplus/aiunit/vision/vfj;", "Lkotlin/Lazy;", "o", "()Lcom/oplus/aiunit/vision/vfj;", "sleepTransform", "b", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TimelineSleep extends c {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepTransform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ohn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimelineSleep.r();
        }
    });

    public static final Unit k() {
        u1.c().a("/sleep/SleepHistoryActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final boolean l(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.g8() || applyInfo.p8();
    }

    public static final Unit m() {
        SnoreHistoryActivity.Companion companion = SnoreHistoryActivity.INSTANCE;
        Context contextL = bt.j().l();
        if (contextL == null) {
            contextL = jf8.a();
        }
        Intrinsics.checkNotNull(contextL);
        companion.a(contextL);
        return Unit.INSTANCE;
    }

    public static final vfj r() {
        return new vfj();
    }

    @Override // com.heytap.health.homev4.cards.timeline.c
    @Nullable
    public Object a(@NotNull Continuation<? super TimelineData> continuation) {
        return CoroutineScopeKt.coroutineScope(new TimelineSleep$fetchData$2(this, null), continuation);
    }

    public final void j(List<? extends OsaResultBean> snoreResult, UserInfo userInfo, int totalSleepTime, List<vjm> tags) {
        int years = TextUtils.isEmpty(userInfo != null ? userInfo.getBirthday() : null) ? 28 : LocalDateTime.ofInstant(Instant.ofEpochMilli(i55.h(userInfo != null ? userInfo.getBirthday() : null, "yyyy-MM-dd")), ZoneId.systemDefault()).toLocalDate().until((ChronoLocalDate) LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate()).getYears();
        if (totalSleepTime >= 240) {
            SleepDayBean sleepDayBean = new SleepDayBean();
            sleepDayBean.setAge(years);
            sleepDayBean.setTotalSleepTime(totalSleepTime);
            if (o().b(sleepDayBean) >= 0) {
                tags.add(new nfj(new Function0() { // from class: com.oplus.aiunit.vision.lhn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimelineSleep.k();
                    }
                }));
            }
        }
        boolean zBooleanValue = ((Boolean) ur5.d(lo4.managerApi.getActiveNodeId()).a(new Function1() { // from class: com.oplus.aiunit.vision.mhn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimelineSleep.l((uv5) obj));
            }
        })).booleanValue();
        f2b.o("TimelineSleep", "isColumbus=" + zBooleanValue);
        if (zBooleanValue) {
            return;
        }
        byte osaLevel = 0;
        for (OsaResultBean osaResultBean : snoreResult) {
            if (osaResultBean.getOsaLevel() > osaLevel) {
                osaLevel = osaResultBean.getOsaLevel();
            }
        }
        Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.nhn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimelineSleep.m();
            }
        };
        if (osaLevel == 1) {
            tags.add(new srj(w0h.j(R$string.home_tl_tag_snore_low), function0));
        } else if (osaLevel == 2) {
            tags.add(new srj(w0h.j(R$string.home_tl_tag_snore_medium), function0));
        } else {
            if (osaLevel != 3) {
                return;
            }
            tags.add(new srj(w0h.j(R$string.home_tl_tag_snore_high), function0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Continuation<? super UserInfo> continuation) {
        TimelineSleep$fetchUserInfo$1 timelineSleep$fetchUserInfo$1;
        if (continuation instanceof TimelineSleep$fetchUserInfo$1) {
            timelineSleep$fetchUserInfo$1 = (TimelineSleep$fetchUserInfo$1) continuation;
            int i = timelineSleep$fetchUserInfo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineSleep$fetchUserInfo$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineSleep$fetchUserInfo$1 = new TimelineSleep$fetchUserInfo$1(this, continuation);
            }
        }
        Object objC = timelineSleep$fetchUserInfo$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineSleep$fetchUserInfo$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            String ssoid = bm.a().getSsoid();
            ocd<CommonBackBean> userInfo = SportHealthDataAPI.getInstance().getUserInfo(ssoid);
            Intrinsics.checkNotNullExpressionValue(userInfo, "getUserInfo(...)");
            timelineSleep$fetchUserInfo$1.L$0 = SpillingKt.nullOutSpilledVariable(ssoid);
            timelineSleep$fetchUserInfo$1.label = 1;
            objC = qeh.c(userInfo, timelineSleep$fetchUserInfo$1);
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
        if (listB.isEmpty()) {
            return null;
        }
        Object obj = listB.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.databaseengine.model.UserInfo");
        return (UserInfo) obj;
    }

    public final vfj o() {
        return (vfj) this.sleepTransform.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(Continuation<? super List<? extends OsaResultBean>> continuation) {
        TimelineSleep$querySnoreOsaResult$1 timelineSleep$querySnoreOsaResult$1;
        if (continuation instanceof TimelineSleep$querySnoreOsaResult$1) {
            timelineSleep$querySnoreOsaResult$1 = (TimelineSleep$querySnoreOsaResult$1) continuation;
            int i = timelineSleep$querySnoreOsaResult$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineSleep$querySnoreOsaResult$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineSleep$querySnoreOsaResult$1 = new TimelineSleep$querySnoreOsaResult$1(this, continuation);
            }
        }
        Object objC = timelineSleep$querySnoreOsaResult$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineSleep$querySnoreOsaResult$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOption dataReadOption = new DataReadOption();
            long jCurrentTimeMillis = System.currentTimeMillis();
            w45 w45Var = w45.a;
            long jD = w45Var.d(jCurrentTimeMillis);
            long jC = w45Var.c(jCurrentTimeMillis);
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setDataTable(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR);
            dataReadOption.setDataReadType("osa_incomplete_result");
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jC);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineSleep$querySnoreOsaResult$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineSleep$querySnoreOsaResult$1.J$0 = jCurrentTimeMillis;
            timelineSleep$querySnoreOsaResult$1.J$1 = jD;
            timelineSleep$querySnoreOsaResult$1.J$2 = jC;
            timelineSleep$querySnoreOsaResult$1.label = 1;
            objC = qeh.c(sportHealthData, timelineSleep$querySnoreOsaResult$1);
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
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.snore.OsaResultBean>");
        return listB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Continuation<? super List<SleepDayFrgData>> continuation) {
        TimelineSleep$queryTodaySleepStat$1 timelineSleep$queryTodaySleepStat$1;
        if (continuation instanceof TimelineSleep$queryTodaySleepStat$1) {
            timelineSleep$queryTodaySleepStat$1 = (TimelineSleep$queryTodaySleepStat$1) continuation;
            int i = timelineSleep$queryTodaySleepStat$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineSleep$queryTodaySleepStat$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineSleep$queryTodaySleepStat$1 = new TimelineSleep$queryTodaySleepStat$1(this, continuation);
            }
        }
        Object objC = timelineSleep$queryTodaySleepStat$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineSleep$queryTodaySleepStat$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = w45.a.d(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setDataTable(1052);
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jCurrentTimeMillis);
            dataReadOption.setCount(1);
            dataReadOption.setSortOrder(1);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineSleep$queryTodaySleepStat$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineSleep$queryTodaySleepStat$1.J$0 = jCurrentTimeMillis;
            timelineSleep$queryTodaySleepStat$1.J$1 = jD;
            timelineSleep$queryTodaySleepStat$1.label = 1;
            objC = qeh.c(sportHealthData, timelineSleep$queryTodaySleepStat$1);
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
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.sleepdaystat.SleepDayStat>");
        return !listB.isEmpty() ? ((SleepDayStat) listB.get(0)).getSleepDayFrgDataList() : CollectionsKt.emptyList();
    }
}
