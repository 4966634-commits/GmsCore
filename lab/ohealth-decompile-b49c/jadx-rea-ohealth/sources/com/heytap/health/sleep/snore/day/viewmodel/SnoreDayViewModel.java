package com.heytap.health.sleep.snore.day.viewmodel;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreDbFileInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.sleep.snore.bean.QueryUserFileRsp;
import com.heytap.health.sleep.snore.day.viewmodel.SnoreDayViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.bmj;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.cp7;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.k98;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.on7;
import com.oplus.aiunit.vision.pij;
import com.oplus.aiunit.vision.pm7;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.tij;
import com.oplus.aiunit.vision.tw9;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.vij;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.yb1;
import com.oplus.aiunit.vision.ykj;
import io.reactivex.rxjava3.disposables.a;
import java.io.File;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 82\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\fH\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 R\"\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00104\u001a\n 1*\u0004\u0018\u000100008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/heytap/health/sleep/snore/day/viewmodel/SnoreDayViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "time", "Lcom/oplus/aiunit/vision/tij;", ExifInterface.LONGITUDE_EAST, "(J)Lcom/oplus/aiunit/vision/tij;", "startTime", "endTime", "Lcom/heytap/health/base/livedata/OLiveData;", "", UserInfo.SEX_FEMALE, "(JJ)Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/ykj;", "snoreExcerptBean", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/aiunit/vision/ykj;)Lcom/heytap/health/base/livedata/OLiveData;", "dataList", "Lcom/oplus/aiunit/vision/bmj;", "B", "(Ljava/util/List;)Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/heytap/health/sleep/snore/bean/QueryUserFileRsp;", "queryUserFileRspList", "G", "(Ljava/util/List;Ljava/util/List;)Lcom/heytap/health/base/livedata/OLiveData;", "queryUserFileRsp", "Lcom/oplus/aiunit/vision/ocd;", "", "C", "(Ljava/util/List;Lcom/heytap/health/sleep/snore/bean/QueryUserFileRsp;)Lcom/oplus/aiunit/vision/ocd;", "j", "Lcom/heytap/health/base/livedata/OLiveData;", "snoreDayOLiveData", "k", "deleteAudioOLiveData", CmcdData.STREAM_TYPE_LIVE, "downSnoreFileOLiveData", "Lcom/oplus/aiunit/vision/vij;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/vij;", "snoreDayRepository", "Lcom/oplus/aiunit/vision/pij;", "n", "Lcom/oplus/aiunit/vision/pij;", "snoreDataTransform", "Lcom/oplus/aiunit/vision/tw9;", "kotlin.jvm.PlatformType", "o", "Lcom/oplus/aiunit/vision/tw9;", "snoreDbFileInfoService", TtmlNode.TAG_P, "I", "num", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreDayViewModel extends BaseViewModel {
    public static final int r = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public OLiveData<List<tij>> snoreDayOLiveData;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public OLiveData<Boolean> deleteAudioOLiveData = new OLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public OLiveData<bmj> downSnoreFileOLiveData = new OLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final vij snoreDayRepository = new vij();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final pij snoreDataTransform = new pij();

    /* renamed from: o, reason: from kotlin metadata */
    public final tw9 snoreDbFileInfoService = (tw9) k3h.b(tw9.class);

    /* renamed from: p, reason: from kotlin metadata */
    public int num;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ ykj i;
        public final /* synthetic */ SnoreDayViewModel j;

        public b(ykj ykjVar, SnoreDayViewModel snoreDayViewModel) {
            this.i = ykjVar;
            this.j = snoreDayViewModel;
        }

        public final void a(boolean z) {
            f2b.o("SnoreDayViewModel", "deleteAudio result:" + z);
            if (z) {
                this.i.x(null);
                this.i.q(null);
            }
            this.j.deleteAudioOLiveData.postValue(Boolean.valueOf(z));
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/sleep/snore/day/viewmodel/SnoreDayViewModel$c", "Lcom/oplus/aiunit/vision/yb1;", "", "Lcom/heytap/health/sleep/snore/bean/QueryUserFileRsp;", "result", "", "e", "(Ljava/util/List;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends yb1<List<? extends QueryUserFileRsp>> {
        public final /* synthetic */ List<ykj> j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends ykj> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            f2b.g("SnoreDayViewModel", "downAudio error:" + errMsg);
            SnoreDayViewModel.this.downSnoreFileOLiveData.postValue(new bmj(this.j, -2));
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<? extends QueryUserFileRsp> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (!bwa.a(result)) {
                SnoreDayViewModel.this.G(this.j, result);
            } else {
                f2b.g("SnoreDayViewModel", "downAudio No data in the cloud!");
                SnoreDayViewModel.this.downSnoreFileOLiveData.postValue(new bmj(this.j, -1));
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/heytap/health/sleep/snore/day/viewmodel/SnoreDayViewModel$d", "Lcom/oplus/aiunit/vision/bed;", "", "Lio/reactivex/rxjava3/disposables/a;", "d", "", "onSubscribe", "(Lio/reactivex/rxjava3/disposables/a;)V", "aFloat", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "onComplete", "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements bed<Float> {
        public final /* synthetic */ add<Integer> j;

        public d(add<Integer> addVar) {
            this.j = addVar;
        }

        public void a(float aFloat) {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            f2b.c("SnoreDayViewModel", "onComplete1");
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            f2b.g("SnoreDayViewModel", "onError1:" + e.getMessage());
            this.j.onError(e);
        }

        @Override // com.oplus.aiunit.vision.bed
        public /* bridge */ /* synthetic */ void onNext(Float f) {
            a(f.floatValue());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(a d) {
            Intrinsics.checkNotNullParameter(d, "d");
            SnoreDayViewModel.this.n(d);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T, R> implements g98 {
        public static final e<T, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer apply(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            String message = throwable.getMessage();
            if (TextUtils.equals(message, "File path does not match")) {
                return -6;
            }
            if (TextUtils.equals(message, "download failed ! Path mismatch")) {
                return -4;
            }
            if (TextUtils.equals(message, "File is too small")) {
                return -7;
            }
            if (TextUtils.equals(message, "decrypt file error")) {
                return -9;
            }
            f2b.g("SnoreDayViewModel", throwable.getMessage());
            return -3;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T1, T2, T3, T4, T5, T6, R> implements k98 {
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;

        public f(long j, long j2) {
            this.b = j;
            this.c = j2;
        }

        @Override // com.oplus.aiunit.vision.k98
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List<tij> a(List<BloodOxygenSaturation> spo2List, List<OsaResultBean> osaResultBeanList, List<SnoreDbBuff> snoreDbBuffsList, List<SnoreDbFileInfo> snoreDbFileInfoList, List<SleepIndex> sleepIndexList, List<SleepDataStat> sleepDataStatList) {
            Intrinsics.checkNotNullParameter(spo2List, "spo2List");
            Intrinsics.checkNotNullParameter(osaResultBeanList, "osaResultBeanList");
            Intrinsics.checkNotNullParameter(snoreDbBuffsList, "snoreDbBuffsList");
            Intrinsics.checkNotNullParameter(snoreDbFileInfoList, "snoreDbFileInfoList");
            Intrinsics.checkNotNullParameter(sleepIndexList, "sleepIndexList");
            Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
            return SnoreDayViewModel.this.snoreDataTransform.a(this.b, this.c, spo2List, osaResultBeanList, snoreDbBuffsList, snoreDbFileInfoList, sleepIndexList, sleepDataStatList);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T, R> implements g98 {
        public final /* synthetic */ long j;

        public g(long j) {
            this.j = j;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<tij> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.g("SnoreDayViewModel", "getSnoreDataList error: " + it.getMessage());
            return CollectionsKt.arrayListOf(SnoreDayViewModel.this.snoreDataTransform.b(this.j));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T> implements a04 {
        public h() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<tij> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SnoreDayViewModel.this.snoreDayOLiveData.postValue(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T, R> implements g98 {
        public final /* synthetic */ List<ykj> j;

        /* JADX WARN: Multi-variable type inference failed */
        public i(List<? extends ykj> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final udd<? extends Integer> apply(QueryUserFileRsp queryUserFileRsp) {
            Intrinsics.checkNotNullParameter(queryUserFileRsp, "queryUserFileRsp");
            return SnoreDayViewModel.this.C(this.j, queryUserFileRsp);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T, R> implements g98 {
        public static final j<T, R> i = new j<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer apply(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            if (TextUtils.equals(throwable.getMessage(), "download snore Audio timeout 30s")) {
                return -5;
            }
            f2b.g("SnoreDayViewModel", throwable.getMessage());
            return -3;
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/heytap/health/sleep/snore/day/viewmodel/SnoreDayViewModel$k", "Lcom/oplus/aiunit/vision/bed;", "", "Lio/reactivex/rxjava3/disposables/a;", "d", "", "onSubscribe", "(Lio/reactivex/rxjava3/disposables/a;)V", TypedValues.Custom.S_INT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "onComplete", "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class k implements bed<Integer> {
        public final /* synthetic */ bmj i;
        public final /* synthetic */ SnoreDayViewModel j;

        public k(bmj bmjVar, SnoreDayViewModel snoreDayViewModel) {
            this.i = bmjVar;
            this.j = snoreDayViewModel;
        }

        public void a(int integer) {
            f2b.o("SnoreDayViewModel", "onNext2:" + integer);
            this.i.c(integer);
            if (integer != 0) {
                this.j.onCleared();
                this.j.downSnoreFileOLiveData.postValue(this.i);
            }
            SnoreDayViewModel snoreDayViewModel = this.j;
            snoreDayViewModel.num--;
            if (this.j.num <= 0) {
                this.j.downSnoreFileOLiveData.postValue(this.i);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            f2b.o("SnoreDayViewModel", "onComplete2");
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            f2b.g("SnoreDayViewModel", "onError2:" + e.getMessage());
            this.j.onCleared();
            this.j.downSnoreFileOLiveData.postValue(this.i);
        }

        @Override // com.oplus.aiunit.vision.bed
        public /* bridge */ /* synthetic */ void onNext(Integer num) {
            a(num.intValue());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(a d) {
            Intrinsics.checkNotNullParameter(d, "d");
        }
    }

    public SnoreDayViewModel() {
        this.snoreDayOLiveData = new OLiveData<>();
        this.snoreDayOLiveData = new OLiveData<>();
    }

    public static final void D(QueryUserFileRsp queryUserFileRsp, List list, SnoreDayViewModel snoreDayViewModel, add emitter) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        f2b.c("SnoreDayViewModel", "queryUserFileRsp:" + queryUserFileRsp);
        Iterator it = list.iterator();
        ykj ykjVar = null;
        while (it.hasNext()) {
            ykj ykjVar2 = (ykj) it.next();
            if (ykjVar2.p()) {
                SnoreDbFileInfo snoreDbFileInfoL = ykjVar2.l();
                f2b.c("SnoreDayViewModel", "item:" + snoreDbFileInfoL);
                if (!TextUtils.equals(snoreDbFileInfoL.getClientFileId(), queryUserFileRsp.getClientDataId())) {
                    continue;
                } else {
                    if (queryUserFileRsp.getFileSizeInBytes() < 1000) {
                        emitter.onError(new Throwable("File is too small"));
                        return;
                    }
                    ykjVar = ykjVar2;
                }
            }
        }
        if (ykjVar == null) {
            emitter.onError(new Throwable("File path does not match"));
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(queryUserFileRsp.getKey());
        boolean z = !zIsEmpty;
        String fileName = ykjVar.l().getFileName();
        String str = cp7.j() + "/" + fileName;
        String filePath = ykjVar.l().getFilePath();
        File parentFile = new File(str).getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        File parentFile2 = new File(filePath).getParentFile();
        if (parentFile2 != null && !parentFile2.exists()) {
            parentFile2.mkdirs();
        }
        if (zIsEmpty) {
            String filePath2 = ykjVar.l().getFilePath();
            Intrinsics.checkNotNullExpressionValue(filePath2, "getFilePath(...)");
            String filePath3 = ykjVar.l().getFilePath();
            Intrinsics.checkNotNullExpressionValue(filePath3, "getFilePath(...)");
            strSubstring = filePath2.substring(0, StringsKt.lastIndexOf$default((CharSequence) filePath3, "/", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = cp7.j();
        }
        f2b.o("SnoreDayViewModel", "downAudio filePath:" + strSubstring + " ,fileName:" + fileName + " ,isResEncrypted:" + z);
        pm7.k().i(queryUserFileRsp.getFileUrl(), strSubstring, fileName).subscribe(snoreDayViewModel.new d(emitter));
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public final OLiveData<Boolean> A(@NotNull ykj snoreExcerptBean) {
        Intrinsics.checkNotNullParameter(snoreExcerptBean, "snoreExcerptBean");
        f2b.o("SnoreDayViewModel", "deleteAudio:" + snoreExcerptBean.a().d());
        vij vijVar = this.snoreDayRepository;
        String strD = snoreExcerptBean.a().d();
        Intrinsics.checkNotNullExpressionValue(strD, "getClientFileId(...)");
        vijVar.b(strD).d(new b(snoreExcerptBean, this));
        return this.deleteAudioOLiveData;
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public final OLiveData<bmj> B(@NotNull List<? extends ykj> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        f2b.o("SnoreDayViewModel", "download jude:" + dataList.size());
        ArrayList arrayList = new ArrayList();
        for (ykj ykjVar : dataList) {
            if (ykjVar.p()) {
                String filePath = ykjVar.l().getFilePath();
                Intrinsics.checkNotNull(filePath);
                String strSubstring = filePath.substring(0, StringsKt.lastIndexOf$default((CharSequence) filePath, "/", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                f2b.o("SnoreDayViewModel", "down path:" + strSubstring + "#" + ykjVar.l().getFileName());
                String clientFileId = ykjVar.l().getClientFileId();
                Intrinsics.checkNotNullExpressionValue(clientFileId, "getClientFileId(...)");
                arrayList.add(clientFileId);
            }
        }
        if (arrayList.size() <= 0) {
            f2b.o("SnoreDayViewModel", "No download required");
            this.downSnoreFileOLiveData.postValue(new bmj(dataList, 0));
            return this.downSnoreFileOLiveData;
        }
        if (!wrc.e()) {
            f2b.o("SnoreDayViewModel", "No netWork!");
            this.downSnoreFileOLiveData.postValue(new bmj(dataList, -8));
            return this.downSnoreFileOLiveData;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("clientFileIdList", arrayList);
        concurrentHashMap.put("key", on7.INSTANCE.a());
        this.snoreDbFileInfoService.a(concurrentHashMap).D0(pz8.a()).subscribe(new c(dataList));
        return this.downSnoreFileOLiveData;
    }

    public final ocd<Integer> C(final List<? extends ykj> dataList, final QueryUserFileRsp queryUserFileRsp) {
        ocd<Integer> ocdVarN0 = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.wij
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                SnoreDayViewModel.D(queryUserFileRsp, dataList, this, addVar);
            }
        }).n0(e.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @NotNull
    public final tij E(long time) {
        return this.snoreDataTransform.b(time);
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public final OLiveData<List<tij>> F(long startTime, long endTime) {
        long epochMilli = LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).plusDays(1L).toLocalDate(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long epochMilli2 = LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        f2b.o("SnoreDayViewModel", "getSnoreDataList startTime:" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(startTime))) + "/endTime:" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(endTime))) + "/startMin:" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(epochMilli))) + "/endMax:" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(epochMilli2))));
        long j2 = endTime - 1;
        ocd.a1(this.snoreDayRepository.e(startTime, j2), this.snoreDayRepository.h(epochMilli, epochMilli2), this.snoreDayRepository.f(startTime, j2), this.snoreDayRepository.g(epochMilli, epochMilli2), this.snoreDayRepository.c(epochMilli, epochMilli2), this.snoreDayRepository.d(epochMilli, epochMilli2), new f(startTime, endTime)).D0(pz8.a()).n0(new g(endTime)).d(new h());
        return this.snoreDayOLiveData;
    }

    @SuppressLint({"CheckResult"})
    public final OLiveData<bmj> G(List<? extends ykj> dataList, List<? extends QueryUserFileRsp> queryUserFileRspList) {
        f2b.o("SnoreDayViewModel", "start down,frg size " + dataList.size() + "/need down size:" + queryUserFileRspList.size());
        bmj bmjVar = new bmj(dataList, -3);
        this.num = queryUserFileRspList.size();
        ocd.X(queryUserFileRspList).N(new i(dataList)).L0(30000L, TimeUnit.MILLISECONDS, ocd.K(new Throwable("download snore Audio timeout 30s"))).n0(j.i).subscribe(new k(bmjVar, this));
        return this.downSnoreFileOLiveData;
    }
}
