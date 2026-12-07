package com.heytap.health.sleep.disturb.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.DisturbSleepStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.sleep.disturb.bean.DisturbCombinedData;
import com.heytap.health.sleep.disturb.bean.RankItem;
import com.heytap.health.sleep.disturb.viewmodel.DisturbWeekViewModel;
import com.oplus.aiunit.vision.DisturbWeekBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jd6;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.oe6;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.u4o;
import com.oplus.aiunit.vision.uc6;
import io.reactivex.rxjava3.disposables.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 52\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tJ-\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\u0019\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00040\u0011¢\u0006\u0004\b\u0018\u0010\u0014J\u0019\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00040\u0011¢\u0006\u0004\b\u0019\u0010\u0014J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011¢\u0006\u0004\b\u001b\u0010\u0014J\u001d\u0010\u001c\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00150\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010+R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010+¨\u00067"}, d2 = {"Lcom/heytap/health/sleep/disturb/viewmodel/DisturbWeekViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/DisturbSleepStat;", "statList", "", "G", "(Ljava/util/List;)V", "M", ExifInterface.LONGITUDE_EAST, "", "startTime", "endTime", "L", "(JJLjava/util/List;)V", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/lf6;", "U", "()Lcom/heytap/health/base/livedata/OLiveData;", "", "P", "Lcom/heytap/health/sleep/disturb/bean/RankItem;", ExifInterface.GPS_DIRECTION_TRUE, UserInfo.SEX_OTHER, "Lcom/heytap/health/sleep/disturb/bean/DisturbCombinedData;", "R", "K", "(JJ)V", "I", "Lcom/oplus/aiunit/vision/oe6;", "j", "Lkotlin/Lazy;", "Q", "()Lcom/oplus/aiunit/vision/oe6;", "repository", "Lcom/oplus/aiunit/vision/u4o;", "k", "S", "()Lcom/oplus/aiunit/vision/u4o;", "transform", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/livedata/OLiveData;", "weekBeanLiveData", CmcdData.OBJECT_TYPE_MANIFEST, "averageLiveData", "n", "typeRankListLiveData", "o", "appRankListLiveData", TtmlNode.TAG_P, "tendencyDataLiveData", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DisturbWeekViewModel extends BaseViewModel {
    public static final int r = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xf6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DisturbWeekViewModel.V();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy transform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yf6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DisturbWeekViewModel.W();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<DisturbWeekBean> weekBeanLiveData = new OLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Integer> averageLiveData = new OLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<List<RankItem>> typeRankListLiveData = new OLiveData<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<List<RankItem>> appRankListLiveData = new OLiveData<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<DisturbCombinedData> tendencyDataLiveData = new OLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<RankItem> list) {
            jd6.c("DisturbWeekViewModel", "fetchAppRankList, size = " + list.size());
            DisturbWeekViewModel.this.appRankListLiveData.postValue(list);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            jd6.b("DisturbWeekViewModel", "fetchAppRankList, " + it.getMessage());
            DisturbWeekViewModel.this.appRankListLiveData.postValue(Collections.EMPTY_LIST);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Integer it) {
            Intrinsics.checkNotNullParameter(it, "it");
            DisturbWeekViewModel.this.averageLiveData.postValue(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            jd6.b("DisturbWeekViewModel", "fetchTypeRankList, " + it.getMessage());
            DisturbWeekViewModel.this.averageLiveData.postValue(0);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T, R> implements g98 {
        public static final f<T, R> i = new f<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<DisturbSleepStat> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            List<DisturbSleepStat> list = (List) it.getObj();
            return list == null ? new ArrayList() : list;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public g(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends DisturbSleepStat> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            jd6.c("DisturbWeekViewModel", "fetchBottomCardData, size = " + it.size());
            DisturbWeekViewModel.this.G(it);
            DisturbWeekViewModel.this.M(it);
            DisturbWeekViewModel.this.E(it);
            DisturbWeekViewModel.this.L(this.j, this.k, it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T> implements a04 {
        public static final h<T> i = new h<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            jd6.b("DisturbWeekViewModel", "fetchBottomCardData, " + it.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T, R> implements g98 {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public i(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DisturbWeekBean apply(CommonBackBean commonDataBean) {
            Intrinsics.checkNotNullParameter(commonDataBean, "commonDataBean");
            List arrayList = (List) commonDataBean.getObj();
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            return uc6.j(arrayList, this.i, this.j);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T> implements a04 {
        public j() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(DisturbWeekBean disturbWeekBean) {
            jd6.c("DisturbWeekViewModel", "fetchDisturbWeekBean size = " + disturbWeekBean.a().size());
            DisturbWeekViewModel.this.weekBeanLiveData.postValue(disturbWeekBean);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k<T> implements a04 {
        public static final k<T> i = new k<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            jd6.b("DisturbWeekViewModel", "fetchDisturbWeekBean, " + it.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class l<T, R> implements g98 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;
        public final /* synthetic */ List<DisturbSleepStat> l;

        /* JADX WARN: Multi-variable type inference failed */
        public l(long j, long j2, List<? extends DisturbSleepStat> list) {
            this.j = j;
            this.k = j2;
            this.l = list;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DisturbCombinedData apply(List<SleepMainData> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            List<SleepMainData> listA = DisturbWeekViewModel.this.S().a(this.j, this.k, it);
            jd6.c("DisturbWeekViewModel", "week sleepDayData, " + it.size() + " ," + listA.size());
            return uc6.f(listA, this.l);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class m<T> implements a04 {
        public m() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(DisturbCombinedData disturbCombinedData) {
            jd6.c("DisturbWeekViewModel", "fetchTendencyCardData, " + disturbCombinedData);
            DisturbWeekViewModel.this.tendencyDataLiveData.postValue(disturbCombinedData);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class n<T> implements a04 {
        public static final n<T> i = new n<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            jd6.b("DisturbWeekViewModel", "fetchTendencyCardData, " + it.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class o<T> implements a04 {
        public o() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<RankItem> list) {
            jd6.c("DisturbWeekViewModel", "fetchTypeRankList, size = " + list.size());
            DisturbWeekViewModel.this.typeRankListLiveData.postValue(list);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class p<T> implements a04 {
        public p() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            jd6.b("DisturbWeekViewModel", "fetchTypeRankList, " + it.getMessage());
            DisturbWeekViewModel.this.typeRankListLiveData.postValue(Collections.EMPTY_LIST);
        }
    }

    public static final void F(List list, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(uc6.h(list, 5, 0));
        emitter.onComplete();
    }

    public static final void H(List list, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(Integer.valueOf(uc6.m(list)));
        emitter.onComplete();
    }

    public static final void N(List list, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(uc6.h(list, 3, 1));
        emitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u4o S() {
        return (u4o) this.transform.getValue();
    }

    public static final oe6 V() {
        return new oe6();
    }

    public static final u4o W() {
        return new u4o();
    }

    public final void E(final List<? extends DisturbSleepStat> statList) {
        a aVarB = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bg6
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                DisturbWeekViewModel.F(statList, addVar);
            }
        }).D0(pz8.a()).b(new b(), new c());
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void G(final List<? extends DisturbSleepStat> statList) {
        a aVarB = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ag6
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                DisturbWeekViewModel.H(statList, addVar);
            }
        }).D0(pz8.a()).b(new d(), new e());
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void I(long startTime, long endTime) {
        jd6.c("DisturbWeekViewModel", "fetchBottomCardData startTime = " + h55.t(startTime, "yyy-MMM-dd HH:mm") + ", endTime = " + h55.t(endTime, "yyy-MMM-dd HH:mm"));
        a aVarB = Q().e(4, startTime, endTime).e0(f.i).D0(pz8.a()).b(new g(startTime, endTime), h.i);
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void K(long startTime, long endTime) {
        a aVarB = Q().e(4, startTime, endTime).e0(new i(startTime, endTime)).b(new j(), k.i);
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void L(long startTime, long endTime, List<? extends DisturbSleepStat> statList) {
        a aVarB = Q().f(startTime, endTime).e0(new l(startTime, endTime, statList)).D0(pz8.a()).b(new m(), n.i);
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void M(final List<? extends DisturbSleepStat> statList) {
        a aVarB = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.zf6
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                DisturbWeekViewModel.N(statList, addVar);
            }
        }).D0(pz8.a()).b(new o(), new p());
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    @NotNull
    public final OLiveData<List<RankItem>> O() {
        return this.appRankListLiveData;
    }

    @NotNull
    public final OLiveData<Integer> P() {
        return this.averageLiveData;
    }

    public final oe6 Q() {
        return (oe6) this.repository.getValue();
    }

    @NotNull
    public final OLiveData<DisturbCombinedData> R() {
        return this.tendencyDataLiveData;
    }

    @NotNull
    public final OLiveData<List<RankItem>> T() {
        return this.typeRankListLiveData;
    }

    @NotNull
    public final OLiveData<DisturbWeekBean> U() {
        return this.weekBeanLiveData;
    }
}
