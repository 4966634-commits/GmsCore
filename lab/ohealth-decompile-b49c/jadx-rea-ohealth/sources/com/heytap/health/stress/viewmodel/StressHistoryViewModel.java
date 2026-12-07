package com.heytap.health.stress.viewmodel;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.stress.Stress;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.stress.bean.StressBean;
import com.heytap.health.stress.bean.StressDayBean;
import com.heytap.health.stress.util.ChartType;
import com.heytap.health.stress.viewmodel.StressHistoryViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ijl;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.rnl;
import com.oplus.aiunit.vision.unl;
import io.reactivex.rxjava3.disposables.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\tJ1\u0010\u0011\u001a\u00020\u00072\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012JG\u0010\u0019\u001a\u00020\u00072\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001d\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010 \u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001f0\r2\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b \u0010!J5\u0010\"\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001f0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R#\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u000e0\r8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,R#\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8\u0006¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b2\u0010,R#\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u000e0\r8\u0006¢\u0006\f\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,R\"\u0010>\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "startTime", "endTime", "", "x", "(JJ)V", "y", "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/base/livedata/OLiveData;", "", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", "liveData", "r", "(Lcom/heytap/health/base/livedata/OLiveData;JJ)V", "Lcom/heytap/health/stress/bean/StressBean;", "", "groupUnitType", "defaultStartTime", "Lcom/heytap/health/stress/util/ChartType;", "chartType", "B", "(Lcom/heytap/health/base/livedata/OLiveData;IJJJLcom/heytap/health/stress/util/ChartType;)V", "", "statList", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/base/livedata/OLiveData;Ljava/util/List;)V", "", "u", "(Lcom/heytap/health/base/livedata/OLiveData;Ljava/util/List;Lcom/heytap/health/stress/util/ChartType;)V", "w", "(Lcom/heytap/health/base/livedata/OLiveData;JJLcom/heytap/health/stress/util/ChartType;)V", "Lcom/oplus/aiunit/vision/unl;", "j", "Lcom/oplus/aiunit/vision/unl;", "repository", "Lcom/heytap/health/stress/bean/StressDayBean;", "k", "Lcom/heytap/health/base/livedata/OLiveData;", "D", "()Lcom/heytap/health/base/livedata/OLiveData;", "dayLiveData", CmcdData.STREAM_TYPE_LIVE, ExifInterface.LONGITUDE_EAST, "dayStatLiveData", CmcdData.OBJECT_TYPE_MANIFEST, UserInfo.SEX_FEMALE, "dayStatLiveData2", "Lcom/heytap/databaseengine/model/stress/Stress;", "n", "C", "dayLastDataLiveData", "o", "Ljava/lang/String;", "getSsoid", "()Ljava/lang/String;", "G", "(Ljava/lang/String;)V", "ssoid", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StressHistoryViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final unl repository = new unl();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<List<StressDayBean>> dayLiveData = new OLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<List<StressDataStat>> dayStatLiveData = new OLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<List<StressDataStat>> dayStatLiveData2 = new OLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<List<Stress>> dayLastDataLiveData = new OLiveData<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public String ssoid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ OLiveData<List<StressDataStat>> i;

        public b(OLiveData<List<StressDataStat>> oLiveData) {
            this.i = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.stress.StressDataStat>");
            List<StressDataStat> list = (List) obj;
            rnl.a("StressHistoryViewModel", "fetchAllStatData success, size = " + list.size());
            this.i.postValue(list);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ OLiveData<List<StressDataStat>> i;

        public c(OLiveData<List<StressDataStat>> oLiveData) {
            this.i = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            rnl.b("StressHistoryViewModel", "fetch stat data failed, message: " + throwable.getMessage());
            this.i.postValue(new ArrayList());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ OLiveData<String> i;

        public d(OLiveData<String> oLiveData) {
            this.i = oLiveData;
        }

        public final void a(int i) {
            if (i != 0) {
                this.i.postValue(String.valueOf(i));
            } else {
                this.i.postValue("- -");
            }
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Number) obj).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public final /* synthetic */ OLiveData<String> i;

        public e(OLiveData<String> oLiveData) {
            this.i = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            rnl.b("StressHistoryViewModel", "fetchAverage failed, " + throwable);
            this.i.postValue("- -");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public final /* synthetic */ OLiveData<Float> i;

        public f(OLiveData<Float> oLiveData) {
            this.i = oLiveData;
        }

        public final void a(float f) {
            rnl.a("StressHistoryViewModel", "fetchBalance success, value = " + f);
            this.i.postValue(Float.valueOf(f));
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Number) obj).floatValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public final /* synthetic */ OLiveData<Float> i;

        public g(OLiveData<Float> oLiveData) {
            this.i = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            rnl.b("StressHistoryViewModel", "fetchBalance failed, " + throwable);
            this.i.postValue(Float.valueOf(-1.0f));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T> implements a04 {
        public final /* synthetic */ OLiveData<Float> j;
        public final /* synthetic */ ChartType k;

        public h(OLiveData<Float> oLiveData, ChartType chartType) {
            this.j = oLiveData;
            this.k = chartType;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.stress.StressDataStat?>");
            List<? extends StressDataStat> list = (List) obj;
            rnl.a("StressHistoryViewModel", "fetchBalanceData size = " + list.size());
            StressHistoryViewModel.this.u(this.j, list, this.k);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements a04 {
        public final /* synthetic */ OLiveData<Float> i;

        public i(OLiveData<Float> oLiveData) {
            this.i = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            rnl.b("StressHistoryViewModel", "fetchBalanceData failed, " + throwable);
            this.i.postValue(Float.valueOf(-1.0f));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T, R> implements g98 {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public j(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<StressDayBean> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Collection<com.heytap.databaseengine.model.stress.StressDataStat>");
                arrayList.addAll((Collection) obj);
            }
            rnl.a("StressHistoryViewModel", "fetch stress day data success, " + arrayList);
            return ijl.f(this.i, this.j, arrayList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k<T> implements a04 {
        public k() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends StressDayBean> dayBeanList) {
            Intrinsics.checkNotNullParameter(dayBeanList, "dayBeanList");
            rnl.c("StressHistoryViewModel", "fetchDayData size = " + dayBeanList.size());
            StressHistoryViewModel.this.D().postValue(dayBeanList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class l<T> implements a04 {
        public l() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            rnl.b("StressHistoryViewModel", "fetchDayData failed, " + throwable);
            StressHistoryViewModel.this.D().postValue(CollectionsKt.emptyList());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class m<T> implements a04 {
        public m() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getObj() != null && commonBackBean.getErrorCode() == 0) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.stress.Stress>");
                arrayList.addAll((List) obj);
            }
            rnl.c("StressHistoryViewModel", "fetchDayLastData, size = " + arrayList.size() + " ,code:" + commonBackBean.getErrorCode());
            StressHistoryViewModel.this.C().postValue(arrayList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class n<T> implements a04 {
        public n() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            rnl.b("StressHistoryViewModel", "fetchDayLastData failed, " + throwable.getMessage());
            StressHistoryViewModel.this.C().postValue(CollectionsKt.emptyList());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class o<T, R> implements g98 {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public o(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<StressDataStat> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getObj() == null || commonBackBean.getErrorCode() != 0) {
                return ijl.j(new ArrayList(), this.i, this.j);
            }
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.stress.StressDataStat?>");
            return ijl.j((List) obj, this.i, this.j);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class p<T> implements a04 {
        public p() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends StressDataStat> dataStatList) {
            Intrinsics.checkNotNullParameter(dataStatList, "dataStatList");
            rnl.c("StressHistoryViewModel", "fetchDayStatData size = " + dataStatList.size());
            StressHistoryViewModel.this.E().postValue(dataStatList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class q<T> implements a04 {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;
        public final /* synthetic */ StressHistoryViewModel k;

        public q(long j, long j2, StressHistoryViewModel stressHistoryViewModel) {
            this.i = j;
            this.j = j2;
            this.k = stressHistoryViewModel;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            rnl.b("StressHistoryViewModel", "fetchDayStatData failed, " + throwable);
            this.k.E().postValue(ijl.j(new ArrayList(), this.i, this.j));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class r<T, R> implements g98 {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public r(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<StressDataStat> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getObj() == null || commonBackBean.getErrorCode() != 0) {
                return new ArrayList();
            }
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.stress.StressDataStat?>");
            return ijl.j((List) obj, this.i, this.j);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class s<T> implements a04 {
        public s() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends StressDataStat> dataStatList) {
            Intrinsics.checkNotNullParameter(dataStatList, "dataStatList");
            rnl.c("StressHistoryViewModel", "fetchDayStatData size = " + dataStatList.size());
            StressHistoryViewModel.this.F().postValue(dataStatList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class t<T> implements a04 {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;
        public final /* synthetic */ StressHistoryViewModel k;

        public t(long j, long j2, StressHistoryViewModel stressHistoryViewModel) {
            this.i = j;
            this.j = j2;
            this.k = stressHistoryViewModel;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            rnl.b("StressHistoryViewModel", "fetchDayStatData failed, " + throwable);
            this.k.F().postValue(ijl.j(new ArrayList(), this.i, this.j));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class u<T, R> implements g98 {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;
        public final /* synthetic */ ChartType k;

        public u(long j, long j2, ChartType chartType) {
            this.i = j;
            this.j = j2;
            this.k = chartType;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StressBean apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.stress.StressDataStat?>");
            List list = (List) obj;
            rnl.a("StressHistoryViewModel", "fetch stat data success, size = " + list.size());
            return ijl.d(list, this.i, this.j, this.k);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class v<T> implements a04 {
        public final /* synthetic */ OLiveData<StressBean> i;

        public v(OLiveData<StressBean> oLiveData) {
            this.i = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(StressBean stressBean) {
            Intrinsics.checkNotNullParameter(stressBean, "stressBean");
            rnl.a("StressHistoryViewModel", "fetchStatData, " + stressBean);
            this.i.postValue(stressBean);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class w<T> implements a04 {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;
        public final /* synthetic */ ChartType k;
        public final /* synthetic */ OLiveData<StressBean> l;

        public w(long j, long j2, ChartType chartType, OLiveData<StressBean> oLiveData) {
            this.i = j;
            this.j = j2;
            this.k = chartType;
            this.l = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            rnl.b("StressHistoryViewModel", "fetch stat data failed, " + throwable);
            this.l.postValue(ijl.d(new ArrayList(), this.i, this.j, this.k));
        }
    }

    public StressHistoryViewModel() {
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        this.ssoid = ssoid;
    }

    public static final void t(List list, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(Integer.valueOf(ijl.a(list)));
        emitter.onComplete();
    }

    public static final void v(List list, ChartType chartType, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(Float.valueOf(ijl.b(list, chartType)));
        emitter.onComplete();
    }

    public final void A(long startTime, long endTime) {
        a aVarB = this.repository.c(this.ssoid, 4, startTime, endTime).e0(new r(startTime, endTime)).b(new s(), new t<>(startTime, endTime, this));
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void B(@NotNull OLiveData<StressBean> liveData, int groupUnitType, long startTime, long endTime, long defaultStartTime, @Nullable ChartType chartType) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        a aVarB = this.repository.c(this.ssoid, groupUnitType, startTime, endTime).e0(new u(defaultStartTime, endTime, chartType)).b(new v(liveData), new w<>(defaultStartTime, endTime, chartType, liveData));
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    @NotNull
    public final OLiveData<List<Stress>> C() {
        return this.dayLastDataLiveData;
    }

    @NotNull
    public final OLiveData<List<StressDayBean>> D() {
        return this.dayLiveData;
    }

    @NotNull
    public final OLiveData<List<StressDataStat>> E() {
        return this.dayStatLiveData;
    }

    @NotNull
    public final OLiveData<List<StressDataStat>> F() {
        return this.dayStatLiveData2;
    }

    public final void G(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ssoid = str;
    }

    public final void r(@NotNull OLiveData<List<StressDataStat>> liveData, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        a aVarB = this.repository.c(this.ssoid, 8, startTime, endTime).h0(oc0.b()).b(new b(liveData), new c(liveData));
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void s(@NotNull OLiveData<String> liveData, @Nullable final List<? extends StressDataStat> statList) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        odd oddVar = new odd() { // from class: com.oplus.aiunit.vision.fnl
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                StressHistoryViewModel.t(statList, addVar);
            }
        };
        Intrinsics.checkNotNull(oddVar, "null cannot be cast to non-null type io.reactivex.rxjava3.core.ObservableOnSubscribe<kotlin.Int>");
        a aVarB = ocd.q(oddVar).D0(mqh.d()).b(new d(liveData), new e(liveData));
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void u(@NotNull OLiveData<Float> liveData, @Nullable final List<? extends StressDataStat> statList, @Nullable final ChartType chartType) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        odd oddVar = new odd() { // from class: com.oplus.aiunit.vision.enl
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                StressHistoryViewModel.v(statList, chartType, addVar);
            }
        };
        Intrinsics.checkNotNull(oddVar, "null cannot be cast to non-null type io.reactivex.rxjava3.core.ObservableOnSubscribe<kotlin.Float>");
        a aVarB = ocd.q(oddVar).D0(mqh.d()).b(new f(liveData), new g(liveData));
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void w(@NotNull OLiveData<Float> liveData, long startTime, long endTime, @Nullable ChartType chartType) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        a aVarB = this.repository.c(this.ssoid, 4, startTime, endTime).b(new h(liveData, chartType), new i(liveData));
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void x(long startTime, long endTime) {
        a aVarB = this.repository.a(this.ssoid, 11, startTime, endTime).e0(new j(startTime, endTime)).b(new k(), new l<>());
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void y(long startTime, long endTime) {
        a aVarB = this.repository.b(this.ssoid, startTime, endTime, 1, 1).b(new m(), new n());
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    public final void z(long startTime, long endTime) {
        a aVarB = this.repository.c(this.ssoid, 4, startTime, endTime).e0(new o(startTime, endTime)).b(new p(), new q<>(startTime, endTime, this));
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }
}
