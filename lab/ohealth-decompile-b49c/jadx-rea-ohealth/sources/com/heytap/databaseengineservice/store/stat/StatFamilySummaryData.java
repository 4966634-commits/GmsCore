package com.heytap.databaseengineservice.store.stat;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.HeartRateWarning;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBECGRecord;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.db.table.DBHeartRateWarning;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.databaseengineservice.db.table.DBSpo2Warning;
import com.heytap.databaseengineservice.db.table.DBTrackMetadata;
import com.heytap.databaseengineservice.db.table.DBUserInfo;
import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilDetail;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarWarning;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.FamilyBloodOxygenWarningRecord;
import com.heytap.databaseengineservice.sync.responsebean.FamilySportRecord;
import com.heytap.databaseengineservice.sync.responsebean.GlucoseObject;
import com.heytap.databaseengineservice.sync.responsebean.GlucoseWarnObject;
import com.heytap.databaseengineservice.sync.responsebean.PhysicalMentalObject;
import com.heytap.databaseengineservice.sync.responsebean.SummaryData;
import com.heytap.databaseengineservice.sync.responsebean.WristTemperatureObject;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.av1;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.cgl;
import com.oplus.aiunit.vision.cr9;
import com.oplus.aiunit.vision.ff7;
import com.oplus.aiunit.vision.fol;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gej;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jw1;
import com.oplus.aiunit.vision.l80;
import com.oplus.aiunit.vision.ma9;
import com.oplus.aiunit.vision.mxj;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.o89;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.ome;
import com.oplus.aiunit.vision.os1;
import com.oplus.aiunit.vision.pv1;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.tck;
import com.oplus.aiunit.vision.u6o;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.wyp;
import com.oplus.aiunit.vision.yn6;
import com.oplus.aiunit.vision.zx4;
import io.reactivex.rxjava3.disposables.a;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010\u001dJ\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010\u001dJ\u001f\u0010%\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010\u001dJ\u001f\u0010&\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010\u001dJ\u001f\u0010'\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010\u001dJ\u001f\u0010(\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b(\u0010\u001dJ\u0017\u0010)\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010\"J\u0017\u0010*\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010<R\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010?R\u0014\u0010C\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010BR\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010HR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010JR\u0014\u0010L\u001a\u00020\u00068CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010K¨\u0006M"}, d2 = {"Lcom/heytap/databaseengineservice/store/stat/StatFamilySummaryData;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "mSsoid", "", "o", "(Ljava/lang/String;)V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dataList", "", "needUpdate", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Z)V", "r", "", "lastSyncDate", CmcdData.STREAMING_FORMAT_SS, "(I)V", "", "unSyncDates", "u", "(Ljava/util/List;)V", "startTimestamp", "Lcom/heytap/databaseengineservice/sync/responsebean/SummaryData;", "summaryData", "j", "(JLcom/heytap/databaseengineservice/sync/responsebean/SummaryData;)V", "e", "(J)Ljava/lang/String;", "k", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/databaseengineservice/sync/responsebean/SummaryData;)V", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", "n", "q", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "t", "(J)Lcom/heytap/databaseengineservice/sync/responsebean/SummaryData;", "Lcom/oplus/aiunit/vision/ff7;", "c", "Lcom/oplus/aiunit/vision/ff7;", "api", "Lcom/oplus/aiunit/vision/o89;", "d", "Lcom/oplus/aiunit/vision/o89;", "heartRateStatDao", "Lcom/oplus/aiunit/vision/ma9;", "Lcom/oplus/aiunit/vision/ma9;", "heartRateWarningDao", "Lcom/oplus/aiunit/vision/u6o;", "f", "Lcom/oplus/aiunit/vision/u6o;", "userInfoDao", "Lcom/oplus/aiunit/vision/gej;", "Lcom/oplus/aiunit/vision/gej;", "sleepStatDao", "Lcom/oplus/aiunit/vision/os1;", "Lcom/oplus/aiunit/vision/os1;", "bloodOxygenSaturationStatDao", "Lcom/oplus/aiunit/vision/fol;", "Lcom/oplus/aiunit/vision/fol;", "stressStatDao", "Lcom/oplus/aiunit/vision/yn6;", "Lcom/oplus/aiunit/vision/yn6;", "ecgRecordDao", "Lcom/oplus/aiunit/vision/mxj;", "Lcom/oplus/aiunit/vision/mxj;", "spo2WarningDao", "Ljava/lang/String;", "()Lkotlin/Unit;", "lastSummaryVersion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStatFamilySummaryData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatFamilySummaryData.kt\ncom/heytap/databaseengineservice/store/stat/StatFamilySummaryData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,512:1\n1#2:513\n774#3:514\n865#3,2:515\n1563#3:517\n1634#3,3:518\n1869#3,2:521\n*S KotlinDebug\n*F\n+ 1 StatFamilySummaryData.kt\ncom/heytap/databaseengineservice/store/stat/StatFamilySummaryData\n*L\n306#1:514\n306#1:515,2\n308#1:517\n308#1:518,3\n466#1:521,2\n*E\n"})
/* loaded from: classes8.dex */
public final class StatFamilySummaryData extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ff7 api = (ff7) q42.a.j().T(ff7.class);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final o89 heartRateStatDao;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ma9 heartRateWarningDao;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final u6o userInfoDao;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final gej sleepStatDao;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final os1 bloodOxygenSaturationStatDao;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final fol stressStatDao;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final yn6 ecgRecordDao;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final mxj spo2WarningDao;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public String mSsoid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(DBBaseResponse<Long> response) {
            int i;
            Intrinsics.checkNotNullParameter(response, "response");
            if (!response.isSuccess() || response.getBody() == null) {
                i = h55.i(System.currentTimeMillis());
            } else {
                wm4.a("StatFamilySummaryData", "getLastSummaryVersion response: " + response.getBody());
                Long body = response.getBody();
                Intrinsics.checkNotNull(body);
                i = h55.i(body.longValue());
            }
            StatFamilySummaryData.this.s(i);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public c() {
        }

        public final SummaryData a(long j) {
            return StatFamilySummaryData.this.t(j);
        }

        @Override // com.oplus.aiunit.vision.g98
        public /* bridge */ /* synthetic */ Object apply(Object obj) {
            return a(((Number) obj).longValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T, R> implements g98 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final udd<? extends DBBaseResponse<Long>> apply(List<SummaryData> list) {
            return StatFamilySummaryData.this.api.b(list);
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/heytap/databaseengineservice/store/stat/StatFamilySummaryData$e", "Lcom/oplus/aiunit/vision/bed;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "Lio/reactivex/rxjava3/disposables/a;", "d", "", "onSubscribe", "(Lio/reactivex/rxjava3/disposables/a;)V", "longBaseResponse", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "onComplete", "()V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements bed<DBBaseResponse<Long>> {
        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(DBBaseResponse<Long> longBaseResponse) {
            Intrinsics.checkNotNullParameter(longBaseResponse, "longBaseResponse");
            wm4.c("StatFamilySummaryData", "updateUnSyncDateData onNext, " + longBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            wm4.c("StatFamilySummaryData", "updateUnSyncDateData onError, e:" + e.getMessage());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(a d) {
            Intrinsics.checkNotNullParameter(d, "d");
        }
    }

    public StatFamilySummaryData() {
        o89 o89VarZ = this.b.Z();
        Intrinsics.checkNotNullExpressionValue(o89VarZ, "heartRateStatDao(...)");
        this.heartRateStatDao = o89VarZ;
        ma9 ma9VarB0 = this.b.b0();
        Intrinsics.checkNotNullExpressionValue(ma9VarB0, "heartRateWarningDao(...)");
        this.heartRateWarningDao = ma9VarB0;
        u6o u6oVarH1 = this.b.h1();
        Intrinsics.checkNotNullExpressionValue(u6oVarH1, "userInfoDao(...)");
        this.userInfoDao = u6oVarH1;
        gej gejVarF0 = this.b.F0();
        Intrinsics.checkNotNullExpressionValue(gejVarF0, "sleepStatDao(...)");
        this.sleepStatDao = gejVarF0;
        os1 os1VarO = this.b.o();
        Intrinsics.checkNotNullExpressionValue(os1VarO, "bloodOxygenSaturationStatDao(...)");
        this.bloodOxygenSaturationStatDao = os1VarO;
        fol folVarV0 = this.b.V0();
        Intrinsics.checkNotNullExpressionValue(folVarV0, "stressStatDao(...)");
        this.stressStatDao = folVarV0;
        yn6 yn6VarG = this.b.G();
        Intrinsics.checkNotNullExpressionValue(yn6VarG, "ecgRecordDao(...)");
        this.ecgRecordDao = yn6VarG;
        mxj mxjVarO0 = this.b.O0();
        Intrinsics.checkNotNullExpressionValue(mxjVarO0, "spo2WarningDao(...)");
        this.spo2WarningDao = mxjVarO0;
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dataList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        r();
    }

    public final String e(long startTimestamp) {
        List<DBHeartRateWarning> listF = this.heartRateWarningDao.f(this.mSsoid, startTimestamp, startTimestamp + 86400000);
        if (l80.b(listF)) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (DBHeartRateWarning dBHeartRateWarning : listF) {
            Intrinsics.checkNotNull(dBHeartRateWarning);
            dBHeartRateWarning.setSsoid("");
            arrayList.add(dBHeartRateWarning);
        }
        String strG = nk8.g(nk8.d(nk8.g(arrayList), HeartRateWarning.class));
        Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
        return strG;
    }

    @SuppressLint({"CheckResult"})
    public final Unit f() {
        this.api.a().d(new b());
        return Unit.INSTANCE;
    }

    public final void g(long startTimestamp, SummaryData summaryData) {
        List<DBAtrialFibrilDetail> listL = this.b.l().l(this.mSsoid, startTimestamp, startTimestamp + 86400000, 1, 1);
        if (listL != null) {
            summaryData.setAtrialFibrillationCount(listL.size());
        }
    }

    public final void h(long startTimestamp, SummaryData summaryData) {
        double dDoubleValue;
        pv1 pv1VarS = this.b.s();
        String str = this.mSsoid;
        if (str == null) {
            str = "";
        }
        DBBloodSugarStat dBBloodSugarStatM = pv1VarS.m(str, summaryData.getDate());
        if (dBBloodSugarStatM == null) {
            return;
        }
        av1 av1VarR = this.b.r();
        String str2 = this.mSsoid;
        List<DBBloodSugar> listI = av1VarR.i(str2 == null ? "" : str2, startTimestamp, h55.l(startTimestamp), 1, 1);
        if (listI == null || listI.isEmpty()) {
            return;
        }
        jw1 jw1VarT = this.b.t();
        String str3 = this.mSsoid;
        List<DBBloodSugarWarning> listF = jw1VarT.f(str3 == null ? "" : str3, startTimestamp, h55.l(startTimestamp), 1);
        if (listF == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listF.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
            if (!zHasNext) {
                break;
            }
            DBBloodSugarWarning dBBloodSugarWarning = (DBBloodSugarWarning) it.next();
            if (dBBloodSugarWarning.getTimestamp() >= 1679281385000L) {
                Long lValueOf = Long.valueOf(dBBloodSugarWarning.getTimestamp());
                Double value = dBBloodSugarWarning.getValue();
                if (value != null) {
                    dDoubleValue = value.doubleValue();
                }
                arrayList.add(new GlucoseWarnObject(lValueOf, dDoubleValue, dBBloodSugarStatM.getHighThreshold(), Integer.valueOf(dBBloodSugarWarning.getWarningType())));
            }
        }
        Double min = dBBloodSugarStatM.getMin();
        Double dValueOf = Double.valueOf(min != null ? min.doubleValue() : 0.0d);
        Double max = dBBloodSugarStatM.getMax();
        if (max != null) {
            dDoubleValue = max.doubleValue();
        }
        summaryData.setBloodGlucose(new GlucoseObject(dValueOf, Double.valueOf(dDoubleValue), Long.valueOf(RangesKt.coerceAtLeast(dBBloodSugarStatM.getDeviceActiveTime(), 1679281385000L)), arrayList));
    }

    public final void i(long startTimestamp, SummaryData summaryData) {
        String clientDataId;
        long j = startTimestamp + 86400000;
        DBECGRecord dBECGRecordR = this.ecgRecordDao.r(this.mSsoid, startTimestamp, j);
        if (dBECGRecordR != null) {
            clientDataId = dBECGRecordR.getClientDataId();
            Intrinsics.checkNotNullExpressionValue(clientDataId, "getClientDataId(...)");
        } else {
            clientDataId = "";
        }
        long jH = this.ecgRecordDao.h(this.mSsoid, startTimestamp, j);
        summaryData.setEcgMaxClientId(clientDataId);
        summaryData.setEcgMaxModifiedTimestamp(jH);
    }

    public final void j(long startTimestamp, SummaryData summaryData) {
        int minHeartRate;
        int restHeartRate;
        int maxHeartRate;
        DBHeartRateDataStat dBHeartRateDataStatM = this.heartRateStatDao.m(this.mSsoid, summaryData.getDate());
        if (dBHeartRateDataStatM != null) {
            minHeartRate = dBHeartRateDataStatM.getMinHeartRate();
            maxHeartRate = dBHeartRateDataStatM.getMaxHeartRate();
            restHeartRate = dBHeartRateDataStatM.getRestHeartRate();
        } else {
            minHeartRate = 0;
            restHeartRate = 0;
            maxHeartRate = 0;
        }
        String strE = e(startTimestamp);
        summaryData.setMinHeartRate(minHeartRate);
        summaryData.setMaxHeartRate(maxHeartRate);
        summaryData.setRestHeartRate(restHeartRate);
        summaryData.setHeartRateWarning(strE);
    }

    public final void k(long startTimestamp, SummaryData summaryData) {
        int minBloodOxygenSaturation;
        int maxBloodOxygenSaturation;
        DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStatM = this.bloodOxygenSaturationStatDao.m(this.mSsoid, summaryData.getDate());
        if (dBBloodOxygenSaturationDataStatM != null) {
            minBloodOxygenSaturation = dBBloodOxygenSaturationDataStatM.getMinBloodOxygenSaturation();
            maxBloodOxygenSaturation = dBBloodOxygenSaturationDataStatM.getMaxBloodOxygenSaturation();
        } else {
            minBloodOxygenSaturation = 0;
            maxBloodOxygenSaturation = 0;
        }
        summaryData.setMinBloodOxygenSaturation(minBloodOxygenSaturation);
        summaryData.setMaxBloodOxygenSaturation(maxBloodOxygenSaturation);
        List<DBSpo2Warning> listH = this.spo2WarningDao.h(this.mSsoid, startTimestamp, startTimestamp + 86400000, "start_timestamp asc");
        ArrayList arrayList = new ArrayList();
        if (l80.b(listH)) {
            return;
        }
        for (DBSpo2Warning dBSpo2Warning : listH) {
            long startTimestamp2 = dBSpo2Warning.getStartTimestamp();
            long endTimestamp = dBSpo2Warning.getTimestamp();
            Integer highestValue = dBSpo2Warning.getHighestValue();
            Intrinsics.checkNotNullExpressionValue(highestValue, "getHighestValue(...)");
            int iIntValue = highestValue.intValue();
            Integer lowestValue = dBSpo2Warning.getLowestValue();
            Intrinsics.checkNotNullExpressionValue(lowestValue, "getLowestValue(...)");
            arrayList.add(new FamilyBloodOxygenWarningRecord(startTimestamp2, endTimestamp, iIntValue, lowestValue.intValue()));
        }
        summaryData.setBloodOxygenWarningRecordList(arrayList);
    }

    public final void l(SummaryData summaryData) {
        ome.Companion aVar = ome.INSTANCE;
        String str = this.mSsoid;
        if (str == null) {
            str = "";
        }
        List<DBPhysicalMentalStat> listJ = this.b.n0().j(aVar.a(str, summaryData.getDate(), summaryData.getDate(), "date", "date desc"));
        if (listJ.isEmpty()) {
            return;
        }
        summaryData.setPhysicalMental(new PhysicalMentalObject(listJ.get(0).getAvgStress(), listJ.get(0).getStressState()));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0130 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(SummaryData summaryData) {
        long totalSleepTime;
        int iIntValue;
        int i;
        int i2;
        List<DBOsaResult> listE;
        List<DBSleepIndex> listK;
        ArrayList arrayList;
        List<DBBloodOxygenSaturation> list;
        Integer avgSleepSpo2;
        Iterator<T> it;
        Object next;
        DBOsaResult dBOsaResult;
        int years;
        int i3;
        DBUserInfo dBUserInfoQuery = this.userInfoDao.query(qm.a.b());
        zx4.g(dBUserInfoQuery, 2);
        DBSleepDataStat dBSleepDataStatM = this.sleepStatDao.m(this.mSsoid, summaryData.getDate());
        int bloodOxygenSaturationValue = 0;
        if (dBSleepDataStatM != null) {
            totalSleepTime = dBSleepDataStatM.getTotalSleepTime();
            if (dBSleepDataStatM.getCheckedSleepScore() != null && dBSleepDataStatM.getCheckedSleepScore().intValue() > 0) {
                Integer checkedSleepScore = dBSleepDataStatM.getCheckedSleepScore();
                Intrinsics.checkNotNullExpressionValue(checkedSleepScore, "getCheckedSleepScore(...)");
                iIntValue = checkedSleepScore.intValue();
            } else if (dBSleepDataStatM.getSleepScore() != null && dBSleepDataStatM.getSleepScore().intValue() > 0) {
                Integer sleepScore = dBSleepDataStatM.getSleepScore();
                Intrinsics.checkNotNullExpressionValue(sleepScore, "getSleepScore(...)");
                iIntValue = sleepScore.intValue();
            }
            if (dBUserInfoQuery == null) {
                if (TextUtils.isEmpty(dBUserInfoQuery.getBirthday())) {
                    years = 28;
                } else {
                    String birthday = dBUserInfoQuery.getBirthday();
                    Intrinsics.checkNotNullExpressionValue(birthday, "getBirthday(...)");
                    years = LocalDateTime.ofInstant(Instant.ofEpochMilli(h55.a(Integer.parseInt(StringsKt.replace$default(birthday, "-", "", false, 4, (Object) null)))), ZoneId.systemDefault()).toLocalDate().until((ChronoLocalDate) LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate()).getYears();
                }
                int i4 = 11;
                if (years <= 2) {
                    i3 = 14;
                } else {
                    i3 = 13;
                    if (years <= 5) {
                        i4 = 10;
                    } else if (years <= 13) {
                        i3 = 11;
                        i4 = 9;
                    } else if (years <= 17) {
                        i4 = 8;
                        i3 = 10;
                    } else {
                        i3 = years <= 64 ? 9 : 8;
                        i4 = 7;
                    }
                }
                i = i4 * 60;
                i2 = i3 * 60;
            } else {
                i = 0;
                i2 = 0;
            }
            summaryData.setTotalSleepTime(totalSleepTime);
            summaryData.setMinSleepTime(i);
            summaryData.setMaxSleepTime(i2);
            summaryData.setSleepScore(iIntValue * 10);
            listE = this.b.i0().e(this.mSsoid, summaryData.getDate(), summaryData.getDate());
            Integer numValueOf = null;
            if (listE != null && listE.size() > 0) {
                it = listE.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = it.next();
                        if (((DBOsaResult) next).getVersion() == 1) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                dBOsaResult = (DBOsaResult) next;
                if (dBOsaResult == null) {
                    dBOsaResult = (DBOsaResult) CollectionsKt.first((List) listE);
                }
                summaryData.setSnoreRiskLevel(dBOsaResult.getOsaLevel());
                summaryData.setSnoreNameType(dBOsaResult.getVersion());
            }
            long jA = h55.a(summaryData.getDate());
            listK = this.b.C0().k(this.mSsoid, jA, jA + 86399999);
            Intrinsics.checkNotNull(listK);
            arrayList = new ArrayList();
            for (Object obj : listK) {
                int iW = cgl.w(((DBSleepIndex) obj).getSleepRecoveryRate());
                if (1 <= iW && iW < 101) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((DBSleepIndex) it2.next()).getSleepRecoveryRate());
                }
                numValueOf = Integer.valueOf((int) CollectionsKt.averageOfInt(arrayList2));
            }
            summaryData.setSleepRecoverRate(numValueOf);
            if (listK.isEmpty() && listK.get(0).getAvgSleepSpo2() != null && ((avgSleepSpo2 = listK.get(0).getAvgSleepSpo2()) == null || avgSleepSpo2.intValue() != 0)) {
                summaryData.setAverageSleepBloodOxygen(listK.get(0).getAvgSleepSpo2().intValue());
                return;
            }
            List<DBBloodOxygenSaturation> listN = this.b.n().n(this.mSsoid, h55.f(jA), h55.e(jA) - 1, 1, CollectionsKt.listOf(1), 0);
            list = listN;
            if (list != null || list.isEmpty()) {
            }
            Iterator<DBBloodOxygenSaturation> it3 = listN.iterator();
            while (it3.hasNext()) {
                bloodOxygenSaturationValue += it3.next().getBloodOxygenSaturationValue();
            }
            summaryData.setAverageSleepBloodOxygen(bloodOxygenSaturationValue / listN.size());
            return;
        }
        totalSleepTime = 0;
        iIntValue = 0;
        if (dBUserInfoQuery == null) {
        }
        summaryData.setTotalSleepTime(totalSleepTime);
        summaryData.setMinSleepTime(i);
        summaryData.setMaxSleepTime(i2);
        summaryData.setSleepScore(iIntValue * 10);
        listE = this.b.i0().e(this.mSsoid, summaryData.getDate(), summaryData.getDate());
        Integer numValueOf2 = null;
        if (listE != null) {
            it = listE.iterator();
            while (true) {
                if (!it.hasNext()) {
                }
            }
            dBOsaResult = (DBOsaResult) next;
            if (dBOsaResult == null) {
            }
            summaryData.setSnoreRiskLevel(dBOsaResult.getOsaLevel());
            summaryData.setSnoreNameType(dBOsaResult.getVersion());
        }
        long jA2 = h55.a(summaryData.getDate());
        listK = this.b.C0().k(this.mSsoid, jA2, jA2 + 86399999);
        Intrinsics.checkNotNull(listK);
        arrayList = new ArrayList();
        while (r4.hasNext()) {
        }
        if (!arrayList.isEmpty()) {
        }
        summaryData.setSleepRecoverRate(numValueOf2);
        if (listK.isEmpty()) {
        }
        List<DBBloodOxygenSaturation> listN2 = this.b.n().n(this.mSsoid, h55.f(jA2), h55.e(jA2) - 1, 1, CollectionsKt.listOf(1), 0);
        list = listN2;
        if (list != null) {
        }
    }

    public final void n(long startTimestamp, SummaryData summaryData) {
        List<DBTrackMetadata> listK = this.b.a1().k(this.mSsoid, startTimestamp, startTimestamp + 86400000);
        if (listK == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (DBTrackMetadata dBTrackMetadata : listK) {
            FamilySportRecord familySportRecord = new FamilySportRecord(dBTrackMetadata.getSportMode());
            familySportRecord.setStartTimestamp(dBTrackMetadata.getStartTimestamp());
            familySportRecord.setEndTimestamp(dBTrackMetadata.getTimestamp());
            familySportRecord.setTotalCalorie(RangesKt.coerceAtLeast(((int) dBTrackMetadata.getTotalCalories()) / 1000, 0));
            familySportRecord.setTotalDuration(RangesKt.coerceAtLeast(dBTrackMetadata.getTotalTime() / 1000, 0L));
            familySportRecord.setTotalDistance(RangesKt.coerceAtLeast(dBTrackMetadata.getTotalDistance(), 0L));
            familySportRecord.setPace(RangesKt.coerceAtLeast(dBTrackMetadata.getAvgPace(), 0));
            familySportRecord.setSportName(q42.a.c().E(dBTrackMetadata.getSportMode(), dBTrackMetadata.getSportName(), dBTrackMetadata.getRunExtra(), dBTrackMetadata.getDeviceCategory()));
            arrayList.add(familySportRecord);
        }
        summaryData.setSportRecordList(arrayList);
    }

    public final void o(@Nullable String mSsoid) {
        this.mSsoid = mSsoid;
    }

    public final void p(long startTimestamp, SummaryData summaryData) throws InterruptedException {
        DBStressDataStat dBStressDataStatM = this.stressStatDao.m(this.mSsoid, summaryData.getDate());
        if (dBStressDataStatM != null) {
            int minStress = dBStressDataStatM.getMinStress();
            int maxStress = dBStressDataStatM.getMaxStress();
            summaryData.setMinStress(minStress);
            summaryData.setMaxStress(maxStress);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(qm.a.b());
            dataReadOption.setStartTime(startTimestamp);
            dataReadOption.setEndTime(startTimestamp + 86400000);
            dataReadOption.setGroupUnitType(11);
            dataReadOption.setDataTable(1017);
            BuildersKt__BuildersKt.runBlocking$default(null, new StatFamilySummaryData$setStressValue$1(dataReadOption, dBStressDataStatM, summaryData, null), 1, null);
            wm4.a("StatFamilySummaryData", "scope execute end");
        }
    }

    public final void q(long startTimestamp, SummaryData summaryData) {
        wyp wypVarN1 = this.b.n1();
        String str = this.mSsoid;
        if (str == null) {
            str = "";
        }
        DBWristTemperatureStat dBWristTemperatureStatM = wypVarN1.m(str, summaryData.getDate());
        if (dBWristTemperatureStatM == null) {
            return;
        }
        long jQ = h55.q(startTimestamp);
        long jP = h55.p(jQ);
        q42 q42Var = q42.a;
        cr9 cr9VarE = q42Var.e();
        String dataClient = dBWristTemperatureStatM.getDataClient();
        if (dataClient == null) {
            dataClient = "";
        }
        int i = cr9VarE.i(dataClient);
        if (i == -1 && dBWristTemperatureStatM.getDayBaseLineWristTemperature() == 0) {
            wm4.c("StatFamilySummaryData", "count down is -1 and base line is 0");
            return;
        }
        Integer numValueOf = Integer.valueOf(i);
        Long lValueOf = Long.valueOf(jQ);
        Long lValueOf2 = Long.valueOf(jP);
        Integer numValueOf2 = Integer.valueOf(dBWristTemperatureStatM.getWristTemperature() - dBWristTemperatureStatM.getDayBaseLineWristTemperature());
        Integer numValueOf3 = Integer.valueOf(dBWristTemperatureStatM.getSymptoms());
        Integer numValueOf4 = Integer.valueOf(dBWristTemperatureStatM.getActions());
        cr9 cr9VarE2 = q42Var.e();
        String dataClient2 = dBWristTemperatureStatM.getDataClient();
        summaryData.setWristTemperature(new WristTemperatureObject(numValueOf, lValueOf, lValueOf2, numValueOf2, numValueOf3, numValueOf4, cr9VarE2.d(dataClient2 != null ? dataClient2 : "")));
    }

    public final void r() {
        f();
    }

    public final void s(int lastSyncDate) {
        String strG = h55.g("yyyyMMdd");
        Intrinsics.checkNotNullExpressionValue(strG, "getCurrentDate(...)");
        long jA = h55.a(Integer.parseInt(strG));
        ArrayList arrayList = new ArrayList();
        for (long jA2 = h55.a(lastSyncDate) - 172800000; jA2 <= jA; jA2 += 86400000) {
            arrayList.add(Long.valueOf(jA2));
        }
        u(arrayList);
    }

    public final SummaryData t(long startTimestamp) throws InterruptedException {
        SummaryData summaryData = new SummaryData(h55.i(startTimestamp));
        j(startTimestamp, summaryData);
        k(startTimestamp, summaryData);
        m(summaryData);
        p(startTimestamp, summaryData);
        i(startTimestamp, summaryData);
        g(startTimestamp, summaryData);
        n(startTimestamp, summaryData);
        q(startTimestamp, summaryData);
        h(startTimestamp, summaryData);
        l(summaryData);
        wm4.c("StatFamilySummaryData", "statDayData summaryData = " + summaryData);
        return summaryData;
    }

    public final void u(List<Long> unSyncDates) {
        wm4.c("StatFamilySummaryData", "unSyncDates: " + unSyncDates);
        ocd.X(unSyncDates).e0(new c()).R0().p(new d()).subscribe(new e());
    }
}
