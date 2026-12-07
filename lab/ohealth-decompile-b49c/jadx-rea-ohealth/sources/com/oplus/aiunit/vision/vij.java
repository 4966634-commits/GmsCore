package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreDbFileInfo;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000bJ)\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000bJ)\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\b0\u00072\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000bJ)\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\b0\u00072\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u000bJ\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00072\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u000bR\u0014\u0010\u001f\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/vij;", "", "<init>", "()V", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "e", "(JJ)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/databaseengine/model/snore/SnoreDbBuff;", "f", "firstSleepEndTime", "Lcom/heytap/databaseengine/model/snore/SnoreDbFileInfo;", "g", "startTime1", "Lcom/heytap/databaseengine/model/SleepIndex;", "c", "", "clientDataId", "", "b", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/SleepDataStat;", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class vij {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SnoreDayRepository";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            return Boolean.valueOf(commonBackBean.getErrorCode() == 0);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c(vij.this.TAG, "deleteAudio error:" + it);
            return Boolean.FALSE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepIndex> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.SleepIndex>");
                arrayList.addAll((List) obj);
            }
            f2b.o(vij.this.TAG, "getSleepIndex result size:" + arrayList.size() + "/code:" + commonBackBean.getErrorCode());
            return new w5j().b(arrayList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T, R> implements g98 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepIndex> apply(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.g(vij.this.TAG, "getSleepIndex error:" + throwable.getMessage());
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T, R> implements g98 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepDataStat> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.SleepDataStat>");
                arrayList.addAll((List) obj);
            }
            f2b.o(vij.this.TAG, "querySleepHistoryStatData size:" + arrayList.size() + " ,errorCode:" + it.getErrorCode());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T, R> implements g98 {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SleepDataStat> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c(vij.this.TAG, "querySleepHistoryStatData error:" + it);
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T, R> implements g98 {
        public static final g<T, R> i = new g<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<BloodOxygenSaturation> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation>");
                arrayList.addAll((List) obj);
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T, R> implements g98 {
        public static final h<T, R> i = new h<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<BloodOxygenSaturation> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T, R> implements g98 {
        public i() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SnoreDbBuff> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c(vij.this.TAG, "querySnoreDBuffer:" + it);
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.snore.SnoreDbBuff>");
                arrayList.addAll((List) obj);
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T, R> implements g98 {
        public j() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SnoreDbBuff> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c(vij.this.TAG, "querySnoreDBuffer error:" + it);
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k<T, R> implements g98 {
        public k() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SnoreDbFileInfo> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.snore.SnoreDbFileInfo>");
                arrayList.addAll((List) obj);
            }
            f2b.o(vij.this.TAG, "querySnoreDbFileList size:" + arrayList.size());
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class l<T, R> implements g98 {
        public l() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SnoreDbFileInfo> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o(vij.this.TAG, "querySnoreDbFileList error:" + it.getMessage());
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class m<T, R> implements g98 {
        public m() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<OsaResultBean> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c(vij.this.TAG, "querySnoreOsaResult:" + it);
            ArrayList arrayList = new ArrayList();
            if (it.getErrorCode() == 0 && it.getObj() != null) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.snore.OsaResultBean>");
                arrayList.addAll((List) obj);
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class n<T, R> implements g98 {
        public n() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<OsaResultBean> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c(vij.this.TAG, "querySnoreOsaResult error:" + it);
            return new ArrayList();
        }
    }

    @NotNull
    public final ocd<Boolean> b(@NotNull String clientDataId) {
        Intrinsics.checkNotNullParameter(clientDataId, "clientDataId");
        DataDeleteOption dataDeleteOption = new DataDeleteOption();
        dataDeleteOption.setSsoid(bm.a().getSsoid());
        dataDeleteOption.setDataTable(AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED);
        dataDeleteOption.setClientDataId(clientDataId);
        ocd<Boolean> ocdVarN0 = SportHealthDataAPI.getInstance().deleteSportHealthData(dataDeleteOption).e0(a.i).n0(new b());
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<SleepIndex>> c(long startTime1, long endTime) {
        f2b.o(this.TAG, "getSleepIndex: start:" + startTime1 + " endTime = " + endTime);
        if (startTime1 < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            startTime1 = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1049);
        dataReadOption.setStartTime(startTime1);
        dataReadOption.setEndTime(endTime);
        ocd<List<SleepIndex>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new c()).n0(new d());
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<SleepDataStat>> d(long startTime, long endTime) {
        f2b.o(this.TAG, "querySleepHistoryStatData");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1011);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(0);
        dataReadOption.setGroupUnitType(4);
        ocd<List<SleepDataStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new e()).n0(new f());
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<BloodOxygenSaturation>> e(long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(1014);
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(0);
        dataReadOption.setReadHealthDataType(0);
        ocd<List<BloodOxygenSaturation>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(g.i).n0(h.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<SnoreDbBuff>> f(long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(AnalyticsListener.EVENT_DRM_SESSION_RELEASED);
        dataReadOption.setReadSportMode(2);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(0);
        ocd<List<SnoreDbBuff>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new i()).n0(new j());
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<SnoreDbFileInfo>> g(long firstSleepEndTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED);
        dataReadOption.setStartTime(firstSleepEndTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(0);
        ocd<List<SnoreDbFileInfo>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new k()).n0(new l());
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final ocd<List<OsaResultBean>> h(long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        ocd<List<OsaResultBean>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new m()).n0(new n());
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }
}
