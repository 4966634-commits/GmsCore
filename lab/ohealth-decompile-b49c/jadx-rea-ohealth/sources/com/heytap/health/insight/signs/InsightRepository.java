package com.heytap.health.insight.signs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.base.router.IUnitsService;
import com.heytap.health.base.router.TemperatureUnit;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.insight.signs.InsightRepository;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.RelativeDateRange;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.abj;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.brj;
import com.oplus.aiunit.vision.dgj;
import com.oplus.aiunit.vision.drj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.l8a;
import com.oplus.aiunit.vision.lxi;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.s8a;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v7j;
import com.oplus.aiunit.vision.v9k;
import com.oplus.aiunit.vision.vaa;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zqj;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 U2\u00020\u0001:\u00060E@;6JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"H\u0086@¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\tH\u0087@¢\u0006\u0004\b%\u0010$J\u001d\u0010(\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010*H\u0087@¢\u0006\u0004\b+\u0010$J\u001e\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00101\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u00101\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u00101\u001a\u0004\bK\u0010LR\u001b\u0010P\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u00101\u001a\u0004\bO\u0010LR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006V"}, d2 = {"Lcom/heytap/health/insight/signs/InsightRepository;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/abj;", "scoreComparedBean", "", UserInfo.SEX_FEMALE, "(Lcom/oplus/aiunit/vision/abj;)Z", "Lcom/heytap/health/insight/signs/InsightRepository$b;", "S", "(Lcom/oplus/aiunit/vision/abj;)Lcom/heytap/health/insight/signs/InsightRepository$b;", "", "data", "", "w", "(Ljava/lang/String;)I", "ssoid", "", "time", "I", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceUniqueId", "", "Lcom/heytap/databaseengine/model/SleepIndex;", "L", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dataList", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaResult", "G", "(I)Z", "Lcom/heytap/health/insight/signs/InsightRepository$f;", "K", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J", "code", "result", "u", "(Ljava/lang/String;Z)V", "Lcom/heytap/health/insight/signs/InsightRepository$e;", "M", "", "H", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/vaa;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "y", "()Lcom/oplus/aiunit/vision/vaa;", "insightNetHelper", "Lcom/oplus/aiunit/vision/s8a;", "b", "x", "()Lcom/oplus/aiunit/vision/s8a;", "dataChecker", "Lcom/oplus/aiunit/vision/brj;", "c", "C", "()Lcom/oplus/aiunit/vision/brj;", "snoreWeekRepository", "Lcom/oplus/aiunit/vision/drj;", "d", "D", "()Lcom/oplus/aiunit/vision/drj;", "snoreWeekTransform", "Lcom/oplus/aiunit/vision/v7j;", "e", "B", "()Lcom/oplus/aiunit/vision/v7j;", "sleepScoreRepository", "Lcom/oplus/aiunit/vision/dgj;", "f", "z", "()Lcom/oplus/aiunit/vision/dgj;", "scoreTransform", "g", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "scoreWeekTransform", "Lkotlinx/coroutines/CoroutineExceptionHandler;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightRepository.kt\ncom/heytap/health/insight/signs/InsightRepository\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,468:1\n46#2,4:469\n1869#3:473\n1870#3:475\n774#3:487\n865#3,2:488\n774#3:490\n865#3,2:491\n1573#3:493\n1604#3,4:494\n1573#3:498\n1604#3,4:499\n1563#3:514\n1634#3,3:515\n774#3:518\n865#3,2:519\n1869#3,2:521\n1#4:474\n351#5,11:476\n351#5,11:503\n*S KotlinDebug\n*F\n+ 1 InsightRepository.kt\ncom/heytap/health/insight/signs/InsightRepository\n*L\n82#1:469,4\n113#1:473\n113#1:475\n198#1:487\n198#1:488,2\n199#1:490\n199#1:491,2\n218#1:493\n218#1:494,4\n228#1:498\n228#1:499,4\n324#1:514\n324#1:515,3\n414#1:518\n414#1:519,2\n421#1:521,2\n137#1:476,11\n257#1:503,11\n*E\n"})
/* loaded from: classes10.dex */
public final class InsightRepository {
    public static final int j = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy insightNetHelper = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jba
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightRepository.E();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataChecker = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kba
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightRepository.v();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy snoreWeekRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lba
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightRepository.Q();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy snoreWeekTransform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mba
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightRepository.R();
        }
    });

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepScoreRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nba
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightRepository.P();
        }
    });

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy scoreTransform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oba
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightRepository.N();
        }
    });

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy scoreWeekTransform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pba
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightRepository.O();
        }
    });

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new m(CoroutineExceptionHandler.INSTANCE);

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/insight/signs/InsightRepository$b;", "", "", "Lcom/heytap/health/insight/signs/InsightRepository$c;", "scoreData", "", "beforeAvgScore", "afterAvgScore", "<init>", "(Ljava/util/List;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "I", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.insight.signs.InsightRepository$b, reason: from toString */
    public static final /* data */ class DevScoreData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DevSingleScore> scoreData;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int beforeAvgScore;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int afterAvgScore;

        public DevScoreData(@NotNull List<DevSingleScore> scoreData, int i, int i2) {
            Intrinsics.checkNotNullParameter(scoreData, "scoreData");
            this.scoreData = scoreData;
            this.beforeAvgScore = i;
            this.afterAvgScore = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getAfterAvgScore() {
            return this.afterAvgScore;
        }

        /* renamed from: b, reason: from getter */
        public final int getBeforeAvgScore() {
            return this.beforeAvgScore;
        }

        @NotNull
        public final List<DevSingleScore> c() {
            return this.scoreData;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DevScoreData)) {
                return false;
            }
            DevScoreData devScoreData = (DevScoreData) other;
            return Intrinsics.areEqual(this.scoreData, devScoreData.scoreData) && this.beforeAvgScore == devScoreData.beforeAvgScore && this.afterAvgScore == devScoreData.afterAvgScore;
        }

        public int hashCode() {
            return (((this.scoreData.hashCode() * 31) + Integer.hashCode(this.beforeAvgScore)) * 31) + Integer.hashCode(this.afterAvgScore);
        }

        @NotNull
        public String toString() {
            return "DevScoreData(scoreData=" + this.scoreData + ", beforeAvgScore=" + this.beforeAvgScore + ", afterAvgScore=" + this.afterAvgScore + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/insight/signs/InsightRepository$c;", "", "", "time", "", "score", "<init>", "(JI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "I", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.insight.signs.InsightRepository$c, reason: from toString */
    public static final /* data */ class DevSingleScore {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long time;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int score;

        public DevSingleScore(long j, int i) {
            this.time = j;
            this.score = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        /* renamed from: b, reason: from getter */
        public final long getTime() {
            return this.time;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DevSingleScore)) {
                return false;
            }
            DevSingleScore devSingleScore = (DevSingleScore) other;
            return this.time == devSingleScore.time && this.score == devSingleScore.score;
        }

        public int hashCode() {
            return (Long.hashCode(this.time) * 31) + Integer.hashCode(this.score);
        }

        @NotNull
        public String toString() {
            return "DevSingleScore(time=" + this.time + ", score=" + this.score + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/insight/signs/InsightRepository$d;", "", "", "time", "", "snoreLevel", "<init>", "(JI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "I", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.insight.signs.InsightRepository$d, reason: from toString */
    public static final /* data */ class DevSingleSnore {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long time;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int snoreLevel;

        public DevSingleSnore(long j, int i) {
            this.time = j;
            this.snoreLevel = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getSnoreLevel() {
            return this.snoreLevel;
        }

        /* renamed from: b, reason: from getter */
        public final long getTime() {
            return this.time;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DevSingleSnore)) {
                return false;
            }
            DevSingleSnore devSingleSnore = (DevSingleSnore) other;
            return this.time == devSingleSnore.time && this.snoreLevel == devSingleSnore.snoreLevel;
        }

        public int hashCode() {
            return (Long.hashCode(this.time) * 31) + Integer.hashCode(this.snoreLevel);
        }

        @NotNull
        public String toString() {
            return "DevSingleSnore(time=" + this.time + ", snoreLevel=" + this.snoreLevel + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/insight/signs/InsightRepository$e;", "", "", "Lcom/heytap/health/insight/signs/InsightRepository$d;", "snoreData", "", "snoreEvaResult", "<init>", "(Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.insight.signs.InsightRepository$e, reason: from toString */
    public static final /* data */ class DevSnoreData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DevSingleSnore> snoreData;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int snoreEvaResult;

        public DevSnoreData(@NotNull List<DevSingleSnore> snoreData, int i) {
            Intrinsics.checkNotNullParameter(snoreData, "snoreData");
            this.snoreData = snoreData;
            this.snoreEvaResult = i;
        }

        @NotNull
        public final List<DevSingleSnore> a() {
            return this.snoreData;
        }

        /* renamed from: b, reason: from getter */
        public final int getSnoreEvaResult() {
            return this.snoreEvaResult;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DevSnoreData)) {
                return false;
            }
            DevSnoreData devSnoreData = (DevSnoreData) other;
            return Intrinsics.areEqual(this.snoreData, devSnoreData.snoreData) && this.snoreEvaResult == devSnoreData.snoreEvaResult;
        }

        public int hashCode() {
            return (this.snoreData.hashCode() * 31) + Integer.hashCode(this.snoreEvaResult);
        }

        @NotNull
        public String toString() {
            return "DevSnoreData(snoreData=" + this.snoreData + ", snoreEvaResult=" + this.snoreEvaResult + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/insight/signs/InsightRepository$f;", "", "", "Lcom/heytap/health/health/insight/DevSignsData;", "signsData", "crossData", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "()Ljava/util/List;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.insight.signs.InsightRepository$f, reason: from toString */
    public static final /* data */ class InsightNetData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DevSignsData> signsData;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DevSignsData> crossData;

        public InsightNetData(@NotNull List<DevSignsData> signsData, @NotNull List<DevSignsData> crossData) {
            Intrinsics.checkNotNullParameter(signsData, "signsData");
            Intrinsics.checkNotNullParameter(crossData, "crossData");
            this.signsData = signsData;
            this.crossData = crossData;
        }

        @NotNull
        public final List<DevSignsData> a() {
            return this.crossData;
        }

        @NotNull
        public final List<DevSignsData> b() {
            return this.signsData;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InsightNetData)) {
                return false;
            }
            InsightNetData insightNetData = (InsightNetData) other;
            return Intrinsics.areEqual(this.signsData, insightNetData.signsData) && Intrinsics.areEqual(this.crossData, insightNetData.crossData);
        }

        public int hashCode() {
            return (this.signsData.hashCode() * 31) + this.crossData.hashCode();
        }

        @NotNull
        public String toString() {
            return "InsightNetData(signsData=" + this.signsData + ", crossData=" + this.crossData + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T, R> implements g98 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;
        public final /* synthetic */ long l;

        public g(long j, long j2, long j3) {
            this.j = j;
            this.k = j2;
            this.l = j3;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kwi apply(List<SleepDataStat> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return InsightRepository.this.z().b(this.j, this.k, this.l, it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T, R> implements g98 {
        public static final h<T, R> i = new h<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kwi apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.g("InsightRepository", "queryScoreData error:" + it.getMessage());
            return new kwi(new ArrayList(), true, 0L, 0L);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements a04 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;
        public final /* synthetic */ CancellableContinuation<DevScoreData> l;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Function1<Throwable, Unit> {
            public static final a i = new a();

            public final void a(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                f2b.g("InsightRepository", "queryScoreData cancel error:" + it.getMessage());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                a(th);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public i(long j, long j2, CancellableContinuation<? super DevScoreData> cancellableContinuation) {
            this.j = j;
            this.k = j2;
            this.l = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(kwi chartBean) {
            List<Integer> listB;
            List<Integer> listF;
            Intrinsics.checkNotNullParameter(chartBean, "chartBean");
            lxi lxiVarE = InsightRepository.this.A().e(this.j, this.k, chartBean.f());
            abj sleepScoreComparedBean = lxiVarE.getSleepScoreComparedBean();
            int size = 0;
            int size2 = (sleepScoreComparedBean == null || (listF = sleepScoreComparedBean.f()) == null) ? 0 : listF.size();
            abj sleepScoreComparedBean2 = lxiVarE.getSleepScoreComparedBean();
            if (sleepScoreComparedBean2 != null && (listB = sleepScoreComparedBean2.b()) != null) {
                size = listB.size();
            }
            f2b.o("InsightRepository", "sleepTimeComparedBean, beforeSize:" + size2 + ", afterSize:" + size);
            abj sleepScoreComparedBean3 = lxiVarE.getSleepScoreComparedBean();
            DevScoreData devScoreDataS = null;
            if (sleepScoreComparedBean3 != null) {
                if (!InsightRepository.this.F(sleepScoreComparedBean3)) {
                    sleepScoreComparedBean3 = null;
                }
                if (sleepScoreComparedBean3 != null) {
                    InsightRepository insightRepository = InsightRepository.this;
                    f2b.c("InsightRepository", "queryScoreData dbScoreData:" + sleepScoreComparedBean3);
                    devScoreDataS = insightRepository.S(sleepScoreComparedBean3);
                }
            }
            f2b.o("InsightRepository", "final score result:" + devScoreDataS);
            this.l.resume((CancellableContinuation<DevScoreData>) devScoreDataS, (Function1<? super Throwable, Unit>) a.i);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T, R> implements g98 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public j(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final zqj apply(List<OsaResultBean> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return InsightRepository.this.D().b(this.j, this.k, it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k<T, R> implements g98 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public k(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final zqj apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return InsightRepository.this.D().b(this.j, this.k, new ArrayList());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInsightRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightRepository.kt\ncom/heytap/health/insight/signs/InsightRepository$querySnoreData$2$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,468:1\n1563#2:469\n1634#2,3:470\n*S KotlinDebug\n*F\n+ 1 InsightRepository.kt\ncom/heytap/health/insight/signs/InsightRepository$querySnoreData$2$3\n*L\n266#1:469\n266#1:470,3\n*E\n"})
    public static final class l<T> implements a04 {
        public final /* synthetic */ CancellableContinuation<DevSnoreData> j;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Function1<Throwable, Unit> {
            public static final a i = new a();

            public final void a(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                f2b.g("InsightRepository", "querySnoreData error:" + it.getMessage());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                a(th);
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class b implements Function1<Throwable, Unit> {
            public static final b i = new b();

            public final void a(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                f2b.g("InsightRepository", "querySnoreData snore not reach result:" + it.getMessage());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                a(th);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public l(CancellableContinuation<? super DevSnoreData> cancellableContinuation) {
            this.j = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(zqj snoreWeekBean) {
            Intrinsics.checkNotNullParameter(snoreWeekBean, "snoreWeekBean");
            List<SnoreLevelData> listA = snoreWeekBean.a();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
            for (SnoreLevelData snoreLevelData : listA) {
                arrayList.add(new DevSingleSnore(snoreLevelData.getTimestamp(), snoreLevelData.getLevel()));
            }
            int iC = InsightRepository.this.D().c(0, arrayList.size() - 1, snoreWeekBean.a());
            if (InsightRepository.this.G(iC)) {
                this.j.resume((CancellableContinuation<DevSnoreData>) new DevSnoreData(arrayList, iC), (Function1<? super Throwable, Unit>) a.i);
            } else {
                this.j.resume((CancellableContinuation<DevSnoreData>) null, b.i);
            }
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 InsightRepository.kt\ncom/heytap/health/insight/signs/InsightRepository\n*L\n1#1,48:1\n83#2,3:49\n*E\n"})
    public static final class m extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public m(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("InsightRepository", "exceptionHandler:" + exception.getMessage());
            f2b.c("InsightRepository", "exceptionHandler:" + ExceptionsKt.stackTraceToString(exception));
        }
    }

    public static final vaa E() {
        return new vaa();
    }

    public static final dgj N() {
        return new dgj();
    }

    public static final dgj O() {
        return new dgj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final v7j P() {
        return new v7j(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final brj Q() {
        return new brj(null, 1, 0 == true ? 1 : 0);
    }

    public static final drj R() {
        return new drj();
    }

    public static final boolean T(DevSingleScore it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getScore() <= 0;
    }

    public static final boolean U(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final s8a v() {
        return new s8a();
    }

    public final dgj A() {
        return (dgj) this.scoreWeekTransform.getValue();
    }

    public final v7j B() {
        return (v7j) this.sleepScoreRepository.getValue();
    }

    public final brj C() {
        return (brj) this.snoreWeekRepository.getValue();
    }

    public final drj D() {
        return (drj) this.snoreWeekTransform.getValue();
    }

    public final boolean F(abj scoreComparedBean) {
        List<Integer> listF = scoreComparedBean.f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (((Number) obj).intValue() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        List<Integer> listB = scoreComparedBean.b();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listB) {
            if (((Number) obj2).intValue() > 0) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        f2b.o("InsightRepository", "isScoreReachingSingleDimen before:(" + size + Consistents.CONTACT_DOS + scoreComparedBean.getBeforeSleepAverageScore() + "),(" + size2 + Consistents.CONTACT_DOS + scoreComparedBean.getAfterSleepAverageScore() + ")");
        return size >= 3 && size2 >= 3 && Math.abs(scoreComparedBean.getAfterSleepAverageScore() - scoreComparedBean.getBeforeSleepAverageScore()) >= 5;
    }

    public final boolean G(int evaResult) {
        return evaResult >= 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0175 A[LOOP:0: B:34:0x016f->B:36:0x0175, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(long j2, @NotNull Continuation<? super List<Float>> continuation) {
        InsightRepository$queryReserveHr$1 insightRepository$queryReserveHr$1;
        long j3;
        String str;
        int i2;
        int iW;
        double d;
        Iterator it;
        if (continuation instanceof InsightRepository$queryReserveHr$1) {
            insightRepository$queryReserveHr$1 = (InsightRepository$queryReserveHr$1) continuation;
            int i3 = insightRepository$queryReserveHr$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                insightRepository$queryReserveHr$1.label = i3 - Integer.MIN_VALUE;
            } else {
                insightRepository$queryReserveHr$1 = new InsightRepository$queryReserveHr$1(this, continuation);
            }
        }
        Object objI = insightRepository$queryReserveHr$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = insightRepository$queryReserveHr$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objI);
            f2b.o("InsightRepository", "queryReserveHr time:" + z45.u(j2));
            String strT = hnh.l().t("user_ssoid");
            ocd<CommonBackBean> userInfo = SportHealthDataAPI.getInstance().getUserInfo(strT);
            Intrinsics.checkNotNullExpressionValue(userInfo, "getUserInfo(...)");
            insightRepository$queryReserveHr$1.L$0 = strT;
            j3 = j2;
            insightRepository$queryReserveHr$1.J$0 = j3;
            insightRepository$queryReserveHr$1.I$0 = 23;
            insightRepository$queryReserveHr$1.label = 1;
            Object objC = qeh.c(userInfo, insightRepository$queryReserveHr$1);
            if (objC != coroutine_suspended) {
                str = strT;
                objI = objC;
                i2 = 23;
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d = insightRepository$queryReserveHr$1.D$0;
            ResultKt.throwOnFailure(objI);
            int iIntValue = ((Number) objI).intValue();
            f2b.o("InsightRepository", "queryReserveHr ^^" + iIntValue);
            float fRoundToInt = (float) MathKt.roundToInt(d - ((double) iIntValue));
            List listListOf = CollectionsKt.listOf((Object[]) new Float[]{Boxing.boxFloat(0.3f * fRoundToInt), Boxing.boxFloat(0.5f * fRoundToInt), Boxing.boxFloat(0.65f * fRoundToInt), Boxing.boxFloat(0.8f * fRoundToInt), Boxing.boxFloat(0.9f * fRoundToInt), Boxing.boxFloat(fRoundToInt)});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(Boxing.boxFloat(((Number) it.next()).floatValue() + iIntValue));
            }
            return arrayList;
        }
        i2 = insightRepository$queryReserveHr$1.I$0;
        j3 = insightRepository$queryReserveHr$1.J$0;
        str = (String) insightRepository$queryReserveHr$1.L$0;
        ResultKt.throwOnFailure(objI);
        CommonBackBean commonBackBean = (CommonBackBean) objI;
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.UserInfo>");
            String birthday = ((UserInfo) ((List) obj).get(0)).getBirthday();
            Intrinsics.checkNotNullExpressionValue(birthday, "getBirthday(...)");
            if (!TextUtils.isEmpty(birthday)) {
                iW = w(birthday);
                f2b.o("InsightRepository", "queryReserveHr --" + iW);
                double d2 = ((double) 208) - (((double) iW) * 0.7d);
                Intrinsics.checkNotNull(str);
                insightRepository$queryReserveHr$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                insightRepository$queryReserveHr$1.J$0 = j3;
                insightRepository$queryReserveHr$1.I$0 = i2;
                insightRepository$queryReserveHr$1.I$1 = iW;
                insightRepository$queryReserveHr$1.D$0 = d2;
                insightRepository$queryReserveHr$1.label = 2;
                objI = I(str, j3, insightRepository$queryReserveHr$1);
                if (objI != coroutine_suspended) {
                    d = d2;
                    int iIntValue2 = ((Number) objI).intValue();
                    f2b.o("InsightRepository", "queryReserveHr ^^" + iIntValue2);
                    float fRoundToInt2 = (float) MathKt.roundToInt(d - ((double) iIntValue2));
                    List listListOf2 = CollectionsKt.listOf((Object[]) new Float[]{Boxing.boxFloat(0.3f * fRoundToInt2), Boxing.boxFloat(0.5f * fRoundToInt2), Boxing.boxFloat(0.65f * fRoundToInt2), Boxing.boxFloat(0.8f * fRoundToInt2), Boxing.boxFloat(0.9f * fRoundToInt2), Boxing.boxFloat(fRoundToInt2)});
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf2, 10));
                    it = listListOf2.iterator();
                    while (it.hasNext()) {
                    }
                    return arrayList2;
                }
                return coroutine_suspended;
            }
            f2b.g("InsightRepository", "queryReserveHr error, db return null");
        }
        iW = i2;
        f2b.o("InsightRepository", "queryReserveHr --" + iW);
        double d22 = ((double) 208) - (((double) iW) * 0.7d);
        Intrinsics.checkNotNull(str);
        insightRepository$queryReserveHr$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        insightRepository$queryReserveHr$1.J$0 = j3;
        insightRepository$queryReserveHr$1.I$0 = i2;
        insightRepository$queryReserveHr$1.I$1 = iW;
        insightRepository$queryReserveHr$1.D$0 = d22;
        insightRepository$queryReserveHr$1.label = 2;
        objI = I(str, j3, insightRepository$queryReserveHr$1);
        if (objI != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I(String str, long j2, Continuation<? super Integer> continuation) {
        InsightRepository$queryRestHr$1 insightRepository$queryRestHr$1;
        int i2;
        if (continuation instanceof InsightRepository$queryRestHr$1) {
            insightRepository$queryRestHr$1 = (InsightRepository$queryRestHr$1) continuation;
            int i3 = insightRepository$queryRestHr$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                insightRepository$queryRestHr$1.label = i3 - Integer.MIN_VALUE;
            } else {
                insightRepository$queryRestHr$1 = new InsightRepository$queryRestHr$1(this, continuation);
            }
        }
        Object objC = insightRepository$queryRestHr$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = insightRepository$queryRestHr$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(str);
            dataReadOption.setStartTime(z45.m(j2));
            dataReadOption.setEndTime(z45.e(j2));
            dataReadOption.setDataTable(1009);
            dataReadOption.setGroupUnitType(4);
            dataReadOption.setSortOrder(0);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            insightRepository$queryRestHr$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            insightRepository$queryRestHr$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            insightRepository$queryRestHr$1.J$0 = j2;
            i2 = 60;
            insightRepository$queryRestHr$1.I$0 = 60;
            insightRepository$queryRestHr$1.label = 1;
            objC = qeh.c(sportHealthData, insightRepository$queryRestHr$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = insightRepository$queryRestHr$1.I$0;
            ResultKt.throwOnFailure(objC);
        }
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) {
            f2b.o("InsightRepository", "queryRestHr something error:" + i2);
        } else {
            f2b.c("InsightRepository", "queryRestHr result back");
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.HeartRateDataStat>");
            int restHeartRate = ((HeartRateDataStat) ((List) obj).get(0)).getRestHeartRate();
            if (restHeartRate != 0) {
                i2 = restHeartRate;
            }
            f2b.o("InsightRepository", "queryRestHr return result:" + i2);
        }
        return Boxing.boxInt(i2);
    }

    @SuppressLint({"CheckResult"})
    @Nullable
    public final Object J(@NotNull Continuation<? super DevScoreData> continuation) {
        f2b.o("InsightRepository", "queryScoreData");
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        RelativeDateRange relativeDateRangeZ = z45.z(localDateNow);
        long jX = z45.x(relativeDateRangeZ.h());
        long jX2 = z45.x(relativeDateRangeZ.g());
        long jX3 = z45.x(relativeDateRangeZ.f());
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        B().a(4, jX3, jX2, 0).e0(new g(jX3, jX, jX2)).n0(h.i).d(new i(jX, jX2, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object K(@NotNull Continuation<? super InsightNetData> continuation) {
        InsightRepository$querySignsData$1 insightRepository$querySignsData$1;
        if (continuation instanceof InsightRepository$querySignsData$1) {
            insightRepository$querySignsData$1 = (InsightRepository$querySignsData$1) continuation;
            int i2 = insightRepository$querySignsData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                insightRepository$querySignsData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                insightRepository$querySignsData$1 = new InsightRepository$querySignsData$1(this, continuation);
            }
        }
        Object objB = insightRepository$querySignsData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = insightRepository$querySignsData$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objB);
                f2b.o("InsightRepository", "querySignsData");
                HashMap map = new HashMap();
                Context contextA = v9k.a();
                IUnitsService iUnitsService = (IUnitsService) u1.c().g(IUnitsService.class);
                Intrinsics.checkNotNull(contextA);
                TemperatureUnit temperatureUnitX1 = iUnitsService.X1(contextA);
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                map.put("date", String.valueOf(z45.r(localDateNow)));
                map.put("tempUnit", temperatureUnitX1 == TemperatureUnit.FAHRENHEIT ? "Fahrenheit" : "Celsius");
                map.put("lang", bra.d());
                f2b.o("InsightRepository", "querySignsData params:" + map);
                l8a l8aVar = (l8a) k3h.b(l8a.class);
                insightRepository$querySignsData$1.L$0 = SpillingKt.nullOutSpilledVariable(map);
                insightRepository$querySignsData$1.L$1 = SpillingKt.nullOutSpilledVariable(contextA);
                insightRepository$querySignsData$1.L$2 = SpillingKt.nullOutSpilledVariable(temperatureUnitX1);
                insightRepository$querySignsData$1.label = 1;
                objB = l8aVar.b(map, insightRepository$querySignsData$1);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
            }
            BaseResponse baseResponse = (BaseResponse) objB;
            f2b.o("InsightRepository", "querySignsData net response:" + baseResponse);
            if (baseResponse.isSuccess() && baseResponse.getBody() != null) {
                SignsBean signsBean = (SignsBean) baseResponse.getBody();
                if (signsBean != null && !signsBean.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (SignsBeanItem signsBeanItem : signsBean) {
                        if (x().j(signsBeanItem.getType())) {
                            DevSignsData devSignsDataD = y().d(signsBeanItem);
                            if (devSignsDataD != null) {
                                arrayList.add(devSignsDataD);
                            }
                        } else if (x().f(signsBeanItem.getType())) {
                            DevSignsData devSignsDataD2 = y().d(signsBeanItem);
                            if (devSignsDataD2 != null) {
                                arrayList2.add(devSignsDataD2);
                            }
                        } else {
                            f2b.g("InsightRepository", "querySignsData errorType:" + signsBeanItem.getType());
                        }
                    }
                    return new InsightNetData(arrayList, arrayList2);
                }
                return new InsightNetData(CollectionsKt.emptyList(), CollectionsKt.emptyList());
            }
            f2b.o("InsightRepository", "querySignsData " + baseResponse.getErrorCode() + ", body:" + baseResponse.getBody());
            return new InsightNetData(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        } catch (Exception e) {
            f2b.g("InsightRepository", "querySignsData error:" + e.getMessage());
            return new InsightNetData(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object L(String str, Continuation<? super List<? extends SleepIndex>> continuation) {
        InsightRepository$querySleepIndexes$1 insightRepository$querySleepIndexes$1;
        if (continuation instanceof InsightRepository$querySleepIndexes$1) {
            insightRepository$querySleepIndexes$1 = (InsightRepository$querySleepIndexes$1) continuation;
            int i2 = insightRepository$querySleepIndexes$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                insightRepository$querySleepIndexes$1.label = i2 - Integer.MIN_VALUE;
            } else {
                insightRepository$querySleepIndexes$1 = new InsightRepository$querySleepIndexes$1(this, continuation);
            }
        }
        Object objC = insightRepository$querySleepIndexes$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = insightRepository$querySleepIndexes$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("InsightRepository", "querySleepIndexes");
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            dataReadOption.setStartTime(z45.x(localDateNow));
            LocalDate localDateNow2 = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
            dataReadOption.setEndTime(z45.q(localDateNow2));
            dataReadOption.setDataTable(1049);
            dataReadOption.setGroupUnitType(4);
            dataReadOption.setSortOrder(0);
            wv8 wv8Var = wv8.a;
            if (wv8Var.d(dataReadOption.getEndTime()) >= wv8Var.d(System.currentTimeMillis())) {
                dataReadOption.setIsParse(2);
            }
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            insightRepository$querySleepIndexes$1.L$0 = str;
            insightRepository$querySleepIndexes$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            insightRepository$querySleepIndexes$1.label = 1;
            objC = qeh.c(sportHealthData, insightRepository$querySleepIndexes$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) insightRepository$querySleepIndexes$1.L$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        ArrayList arrayList = new ArrayList();
        if (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) {
            f2b.g("InsightRepository", "querySleepIndexes error:" + commonBackBean.getErrorCode() + ", obj null:" + (commonBackBean.getObj() == null));
            return arrayList;
        }
        Object obj = commonBackBean.getObj();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.SleepIndex>");
        ArrayList<SleepIndex> arrayList2 = new ArrayList();
        for (Object obj2 : (List) obj) {
            if (Intrinsics.areEqual(((SleepIndex) obj2).getDeviceUniqueId(), str)) {
                arrayList2.add(obj2);
            }
        }
        f2b.o("InsightRepository", "updateDbSleepHrWarnField result size:" + arrayList2.size());
        for (SleepIndex sleepIndex : arrayList2) {
        }
        Boxing.boxBoolean(arrayList.addAll(arrayList2));
        return arrayList;
    }

    @SuppressLint({"CheckResult"})
    @Nullable
    public final Object M(@NotNull Continuation<? super DevSnoreData> continuation) {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        RelativeDateRange relativeDateRangeZ = z45.z(localDateNow);
        long jX = z45.x(relativeDateRangeZ.h());
        long jX2 = z45.x(relativeDateRangeZ.g());
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        C().b(jX, jX2).e0(new j(jX, jX2)).n0(new k(jX, jX2)).d(new l(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final DevScoreData S(abj scoreComparedBean) {
        List<Integer> list;
        LocalDate localDate;
        LocalDate localDate2;
        LocalDate localDateT = z45.t(scoreComparedBean.getBeforeChartLowestVisibleTime());
        LocalDate localDateT2 = z45.t(scoreComparedBean.getBeforeChartHighestVisibleTime());
        List<Integer> listF = scoreComparedBean.f();
        LocalDate localDateT3 = z45.t(scoreComparedBean.getAfterChartLowestVisibleTime());
        LocalDate localDateT4 = z45.t(scoreComparedBean.getAfterChartHighestVisibleTime());
        List<Integer> listB = scoreComparedBean.b();
        ArrayList arrayList = new ArrayList();
        if (z45.d(localDateT, localDateT2) <= listF.size()) {
            List<Integer> list2 = listF;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int iIntValue = ((Number) obj).intValue();
                LocalDate localDate3 = localDateT3;
                LocalDate localDatePlusDays = localDateT.plusDays(i2);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                arrayList2.add(new DevSingleScore(z45.x(localDatePlusDays), iIntValue));
                listF = listF;
                i2 = i3;
                localDateT3 = localDate3;
                localDateT4 = localDateT4;
            }
            list = listF;
            localDate = localDateT3;
            localDate2 = localDateT4;
            arrayList.addAll(arrayList2);
        } else {
            list = listF;
            localDate = localDateT3;
            localDate2 = localDateT4;
            f2b.g("InsightRepository", "transDbScoreToDev before error, " + localDateT + "-" + localDateT2 + ", size:" + list.size());
        }
        LocalDate localDate4 = localDate;
        LocalDate localDate5 = localDate2;
        if (z45.d(localDate4, localDate5) <= listB.size()) {
            List<Integer> list3 = listB;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            int i4 = 0;
            for (Object obj2 : list3) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int iIntValue2 = ((Number) obj2).intValue();
                LocalDate localDatePlusDays2 = localDate4.plusDays(i4);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
                arrayList3.add(new DevSingleScore(z45.x(localDatePlusDays2), iIntValue2));
                i4 = i5;
            }
            arrayList.addAll(arrayList3);
        } else {
            f2b.g("InsightRepository", "transDbScoreToDev before error, " + localDateT + "-" + localDateT2 + ", size:" + list.size());
        }
        f2b.o("InsightRepository", "transDbScoreToDev " + localDateT + "-" + localDateT2 + Consistents.CONTACT_DOS + localDate4 + "-" + localDate5 + ",beforeSize:" + list.size() + ",afterSize:" + listB.size());
        final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.qba
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return Boolean.valueOf(InsightRepository.T((InsightRepository.DevSingleScore) obj3));
            }
        };
        arrayList.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.rba
            @Override // java.util.function.Predicate
            public final boolean test(Object obj3) {
                return InsightRepository.U(function1, obj3);
            }
        });
        return new DevScoreData(CollectionsKt.toList(arrayList), scoreComparedBean.getBeforeSleepAverageScore(), scoreComparedBean.getAfterSleepAverageScore());
    }

    public final Object V(List<? extends SleepIndex> list, Continuation<? super Unit> continuation) {
        if (list.isEmpty()) {
            return Unit.INSTANCE;
        }
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1049);
        dataInsertOption.setDatas(list);
        ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
        Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
        Object objC = qeh.c(ocdVarInsertSportHealthData, continuation);
        if (objC == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objC;
        }
        return Unit.INSTANCE;
    }

    public final void u(@NotNull String code, boolean result) {
        Intrinsics.checkNotNullParameter(code, "code");
        f2b.o("InsightRepository", "commitFeedback " + code + Consistents.SPLIT_DOS + result);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), this.exceptionHandler, null, new InsightRepository$commitFeedback$1(code, result, null), 2, null);
    }

    public final int w(String data) {
        LocalDate localDate = LocalDate.parse(data, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        int year = localDate.getYear();
        int monthValue = localDate.getMonthValue();
        int dayOfMonth = localDate.getDayOfMonth();
        LocalDate localDateNow = LocalDate.now();
        int year2 = localDateNow.getYear();
        int monthValue2 = localDateNow.getMonthValue();
        int i2 = year2 - year;
        return monthValue2 <= monthValue ? (monthValue2 != monthValue || localDateNow.getDayOfMonth() < dayOfMonth) ? i2 - 1 : i2 : i2;
    }

    public final s8a x() {
        return (s8a) this.dataChecker.getValue();
    }

    public final vaa y() {
        return (vaa) this.insightNetHelper.getValue();
    }

    public final dgj z() {
        return (dgj) this.scoreTransform.getValue();
    }
}
