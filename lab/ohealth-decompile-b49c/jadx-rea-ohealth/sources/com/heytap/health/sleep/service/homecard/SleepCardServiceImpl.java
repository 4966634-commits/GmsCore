package com.heytap.health.sleep.service.homecard;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.insight.InsightService;
import com.heytap.health.health.insight.Sleep;
import com.heytap.health.health.insight.Snore;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.service.homecard.SleepCardServiceImpl;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.abj;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.brj;
import com.oplus.aiunit.vision.cgj;
import com.oplus.aiunit.vision.dgj;
import com.oplus.aiunit.vision.drj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g0j;
import com.oplus.aiunit.vision.ggj;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.lxi;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.npj;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.ofj;
import com.oplus.aiunit.vision.p6j;
import com.oplus.aiunit.vision.pki;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.qfj;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.z2b;
import com.oplus.aiunit.vision.zqj;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sleep/SleepCardServiceImpl")
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 a2\u00020\u0001:\u0003bcdB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0083@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0083@¢\u0006\u0004\b\u0015\u0010\u0013J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J)\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J3\u0010-\u001a\u00020(2\u0006\u0010%\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010,\u001a\u00020(H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u0004\u0018\u00010&2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00105\u001a\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010T\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010SR\u0016\u0010X\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010SR\u0016\u0010Z\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010SR\u0016\u0010\\\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010SR\u0016\u0010^\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010SR\u0016\u0010`\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010S¨\u0006e"}, d2 = {"Lcom/heytap/health/sleep/service/homecard/SleepCardServiceImpl;", "Lcom/heytap/health/sleep/service/homecard/SleepCardService;", "<init>", "()V", "Landroid/content/Context;", "context", "", "startTime", "endTime", "", "Lcom/oplus/aiunit/vision/pki;", "o1", "(Landroid/content/Context;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W2", "", "init", "(Landroid/content/Context;)V", "Lcom/heytap/health/sleep/service/homecard/SleepCardServiceImpl$b;", "G4", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/sleep/service/homecard/SleepCardServiceImpl$c;", "O4", "Lcom/oplus/aiunit/vision/zqj;", "snoreWeekBean", "Lcom/oplus/aiunit/vision/npj;", "x4", "(Lcom/oplus/aiunit/vision/zqj;JJ)Lcom/oplus/aiunit/vision/npj;", "sleepHomeCardData", "z4", "(Lcom/heytap/health/sleep/service/homecard/SleepCardServiceImpl$b;)V", "snoreHomeCardData", "A4", "(Lcom/heytap/health/sleep/service/homecard/SleepCardServiceImpl$c;)V", "", "score", "y4", "(I)I", "type", "", "whetherUp", "", "E4", "(ILandroid/content/Context;Z)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/z2b;", "fillValue", "C4", "(Lcom/oplus/aiunit/vision/z2b;Landroid/content/Context;ZLjava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/p6j;", "sleepLawBean", "Z4", "(Lcom/oplus/aiunit/vision/p6j;)Ljava/lang/Boolean;", "Lcom/heytap/health/health/insight/InsightService;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "B4", "()Lcom/heytap/health/health/insight/InsightService;", "insightService", "Lcom/oplus/aiunit/vision/cgj;", "j", "Lcom/oplus/aiunit/vision/cgj;", "sleepWeekDataRepository", "Lcom/oplus/aiunit/vision/g0j;", "k", "N4", "()Lcom/oplus/aiunit/vision/g0j;", "sleepDayDataRepository", "Lcom/oplus/aiunit/vision/dgj;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/dgj;", "transform", "Lcom/oplus/aiunit/vision/ggj;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/ggj;", "sleepWeekLawTransform", "Lcom/oplus/aiunit/vision/brj;", "n", "Lcom/oplus/aiunit/vision/brj;", "snoreWeekRepository", "Lcom/oplus/aiunit/vision/drj;", "o", "Lcom/oplus/aiunit/vision/drj;", "snoreWeekTransform", TtmlNode.TAG_P, "Z", "showSleepScoreCard", "q", "showSleepTimeCard", "r", "showSleepLawCard", CmcdData.STREAMING_FORMAT_SS, "showSnoreRiskCard", "t", "showSnoreDbCard", "u", "showSnoreNumCard", "v", "showSnoreTimeCard", "w", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepCardServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepCardServiceImpl.kt\ncom/heytap/health/sleep/service/homecard/SleepCardServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,949:1\n1563#2:950\n1634#2,3:951\n774#2:954\n865#2,2:955\n774#2:957\n865#2,2:958\n774#2:960\n865#2,2:961\n774#2:963\n865#2,2:964\n774#2:966\n865#2,2:967\n774#2:969\n865#2,2:970\n*S KotlinDebug\n*F\n+ 1 SleepCardServiceImpl.kt\ncom/heytap/health/sleep/service/homecard/SleepCardServiceImpl\n*L\n188#1:950\n188#1:951,3\n418#1:954\n418#1:955,2\n421#1:957\n421#1:958,2\n454#1:960\n454#1:961,2\n457#1:963\n457#1:964,2\n460#1:966\n460#1:967,2\n462#1:969\n462#1:970,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepCardServiceImpl implements SleepCardService {
    public static final int x = 8;
    public static int y;
    public static int z;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final cgj sleepWeekDataRepository;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final brj snoreWeekRepository;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean showSleepScoreCard;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean showSleepTimeCard;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean showSleepLawCard;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean showSnoreRiskCard;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean showSnoreDbCard;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean showSnoreNumCard;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean showSnoreTimeCard;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy insightService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uvi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SleepCardServiceImpl.X4();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepDayDataRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bwi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SleepCardServiceImpl.Y4();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public dgj transform = new dgj();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public ggj sleepWeekLawTransform = new ggj();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final drj snoreWeekTransform = new drj();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/sleep/service/homecard/SleepCardServiceImpl$b;", "", "Lcom/oplus/aiunit/vision/lxi;", "sleepDataComparedBean", "Lcom/oplus/aiunit/vision/p6j;", "sleepLawBean", "<init>", "(Lcom/oplus/aiunit/vision/lxi;Lcom/oplus/aiunit/vision/p6j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/lxi;", "()Lcom/oplus/aiunit/vision/lxi;", "setSleepDataComparedBean", "(Lcom/oplus/aiunit/vision/lxi;)V", "b", "Lcom/oplus/aiunit/vision/p6j;", "()Lcom/oplus/aiunit/vision/p6j;", "setSleepLawBean", "(Lcom/oplus/aiunit/vision/p6j;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.service.homecard.SleepCardServiceImpl$b, reason: from toString */
    public static final /* data */ class SleepHomeCardData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public lxi sleepDataComparedBean;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public p6j sleepLawBean;

        public SleepHomeCardData(@NotNull lxi sleepDataComparedBean, @NotNull p6j sleepLawBean) {
            Intrinsics.checkNotNullParameter(sleepDataComparedBean, "sleepDataComparedBean");
            Intrinsics.checkNotNullParameter(sleepLawBean, "sleepLawBean");
            this.sleepDataComparedBean = sleepDataComparedBean;
            this.sleepLawBean = sleepLawBean;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final lxi getSleepDataComparedBean() {
            return this.sleepDataComparedBean;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final p6j getSleepLawBean() {
            return this.sleepLawBean;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SleepHomeCardData)) {
                return false;
            }
            SleepHomeCardData sleepHomeCardData = (SleepHomeCardData) other;
            return Intrinsics.areEqual(this.sleepDataComparedBean, sleepHomeCardData.sleepDataComparedBean) && Intrinsics.areEqual(this.sleepLawBean, sleepHomeCardData.sleepLawBean);
        }

        public int hashCode() {
            return (this.sleepDataComparedBean.hashCode() * 31) + this.sleepLawBean.hashCode();
        }

        @NotNull
        public String toString() {
            return "SleepHomeCardData(sleepDataComparedBean=" + this.sleepDataComparedBean + ", sleepLawBean=" + this.sleepLawBean + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u001f\u0010 R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010'\u001a\u0004\b!\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/heytap/health/sleep/service/homecard/SleepCardServiceImpl$c;", "", "", "borderStartTime", "borderEndTime", "", "averageLevel", "Lcom/oplus/aiunit/vision/zqj;", "snoreWeekBean", "Lcom/oplus/aiunit/vision/npj;", "snoreRangeControlBean", "<init>", "(JJILcom/oplus/aiunit/vision/zqj;Lcom/oplus/aiunit/vision/npj;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "setBorderStartTime", "(J)V", "b", "setBorderEndTime", "I", "setAverageLevel", "(I)V", "d", "Lcom/oplus/aiunit/vision/zqj;", "e", "()Lcom/oplus/aiunit/vision/zqj;", "setSnoreWeekBean", "(Lcom/oplus/aiunit/vision/zqj;)V", "Lcom/oplus/aiunit/vision/npj;", "()Lcom/oplus/aiunit/vision/npj;", "setSnoreRangeControlBean", "(Lcom/oplus/aiunit/vision/npj;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.service.homecard.SleepCardServiceImpl$c, reason: from toString */
    public static final /* data */ class SnoreHomeCardData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public long borderStartTime;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public long borderEndTime;

        /* renamed from: c, reason: from kotlin metadata */
        public int averageLevel;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public zqj snoreWeekBean;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public npj snoreRangeControlBean;

        public SnoreHomeCardData(long j, long j2, int i, @NotNull zqj snoreWeekBean, @NotNull npj snoreRangeControlBean) {
            Intrinsics.checkNotNullParameter(snoreWeekBean, "snoreWeekBean");
            Intrinsics.checkNotNullParameter(snoreRangeControlBean, "snoreRangeControlBean");
            this.borderStartTime = j;
            this.borderEndTime = j2;
            this.averageLevel = i;
            this.snoreWeekBean = snoreWeekBean;
            this.snoreRangeControlBean = snoreRangeControlBean;
        }

        /* renamed from: a, reason: from getter */
        public final int getAverageLevel() {
            return this.averageLevel;
        }

        /* renamed from: b, reason: from getter */
        public final long getBorderEndTime() {
            return this.borderEndTime;
        }

        /* renamed from: c, reason: from getter */
        public final long getBorderStartTime() {
            return this.borderStartTime;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final npj getSnoreRangeControlBean() {
            return this.snoreRangeControlBean;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final zqj getSnoreWeekBean() {
            return this.snoreWeekBean;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SnoreHomeCardData)) {
                return false;
            }
            SnoreHomeCardData snoreHomeCardData = (SnoreHomeCardData) other;
            return this.borderStartTime == snoreHomeCardData.borderStartTime && this.borderEndTime == snoreHomeCardData.borderEndTime && this.averageLevel == snoreHomeCardData.averageLevel && Intrinsics.areEqual(this.snoreWeekBean, snoreHomeCardData.snoreWeekBean) && Intrinsics.areEqual(this.snoreRangeControlBean, snoreHomeCardData.snoreRangeControlBean);
        }

        public int hashCode() {
            return (((((((Long.hashCode(this.borderStartTime) * 31) + Long.hashCode(this.borderEndTime)) * 31) + Integer.hashCode(this.averageLevel)) * 31) + this.snoreWeekBean.hashCode()) * 31) + this.snoreRangeControlBean.hashCode();
        }

        @NotNull
        public String toString() {
            return "SnoreHomeCardData(borderStartTime=" + this.borderStartTime + ", borderEndTime=" + this.borderEndTime + ", snoreWeekBean=" + this.snoreWeekBean + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T1, T2, R> implements mk1 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;
        public final /* synthetic */ long l;
        public final /* synthetic */ long m;

        public d(long j, long j2, long j3, long j4) {
            this.j = j;
            this.k = j2;
            this.l = j3;
            this.m = j4;
        }

        @Override // com.oplus.aiunit.vision.mk1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SleepHomeCardData apply(List<SleepDataStat> o1, List<SleepDayBean> o2) {
            Intrinsics.checkNotNullParameter(o1, "o1");
            Intrinsics.checkNotNullParameter(o2, "o2");
            return new SleepHomeCardData(SleepCardServiceImpl.this.transform.e(this.k, this.l, SleepCardServiceImpl.this.transform.b(this.j, this.k, this.l, o1).f()), SleepCardServiceImpl.this.sleepWeekLawTransform.c(this.j, this.m, this.k, this.l, o2));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSleepCardServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepCardServiceImpl.kt\ncom/heytap/health/sleep/service/homecard/SleepCardServiceImpl$getSnoreCardData$snoreHomeCardData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,949:1\n774#2:950\n865#2,2:951\n*S KotlinDebug\n*F\n+ 1 SleepCardServiceImpl.kt\ncom/heytap/health/sleep/service/homecard/SleepCardServiceImpl$getSnoreCardData$snoreHomeCardData$1\n*L\n366#1:950\n366#1:951,2\n*E\n"})
    public static final class e<T1, T2, R> implements mk1 {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;
        public final /* synthetic */ long l;

        public e(long j, long j2, long j3) {
            this.j = j;
            this.k = j2;
            this.l = j3;
        }

        @Override // com.oplus.aiunit.vision.mk1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SnoreHomeCardData apply(List<SleepDataStat> o1, List<OsaResultBean> o2) {
            Intrinsics.checkNotNullParameter(o1, "o1");
            Intrinsics.checkNotNullParameter(o2, "o2");
            kwi kwiVarA = SleepCardServiceImpl.this.transform.a(o1);
            zqj zqjVarB = SleepCardServiceImpl.this.snoreWeekTransform.b(this.j, this.k, o2);
            List<SnoreLevelData> listA = zqjVarB.a();
            long j = this.l;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                if (((SnoreLevelData) obj).getTimestamp() >= j) {
                    arrayList.add(obj);
                }
            }
            zqj zqjVar = new zqj();
            zqjVar.a().addAll(arrayList);
            zqjVar.c(zqjVarB.getIsEmpty());
            return new SnoreHomeCardData(kwiVarA.getChartStartTime(), kwiVarA.getChartEndTime(), SleepCardServiceImpl.this.snoreWeekTransform.c(0, zqjVar.a().size() - 1, zqjVar.a()), zqjVar, SleepCardServiceImpl.this.x4(zqjVarB, this.l, this.k));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SleepCardServiceImpl() {
        int i = 1;
        this.sleepWeekDataRepository = new cgj(null, i, 0 == true ? 1 : 0);
        this.snoreWeekRepository = new brj(0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
    }

    private final InsightService B4() {
        Object value = this.insightService.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InsightService) value;
    }

    public static /* synthetic */ String D4(SleepCardServiceImpl sleepCardServiceImpl, z2b z2bVar, Context context, boolean z2, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            str = "";
        }
        return sleepCardServiceImpl.C4(z2bVar, context, z2, str);
    }

    public static /* synthetic */ String F4(SleepCardServiceImpl sleepCardServiceImpl, int i, Context context, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        return sleepCardServiceImpl.E4(i, context, z2);
    }

    public static final void H4(SleepLawHomeCard sleepLawHomeCard, Context context, p6j p6jVar) {
        sleepLawHomeCard.f(context);
        sleepLawHomeCard.h(p6jVar);
    }

    public static final Unit I4(SleepCardServiceImpl sleepCardServiceImpl) {
        sleepCardServiceImpl.B4().T2(Sleep.SLEEP_SCORE_WEEK);
        return Unit.INSTANCE;
    }

    public static final void J4(SleepScoreHomeCard sleepScoreHomeCard, Context context, abj abjVar) {
        sleepScoreHomeCard.c(context);
        sleepScoreHomeCard.e(abjVar);
    }

    public static final Unit K4(SleepCardServiceImpl sleepCardServiceImpl) {
        sleepCardServiceImpl.B4().T2(Sleep.SLEEP_DURATION_WEEK);
        return Unit.INSTANCE;
    }

    public static final void L4(SleepTimeHomeCard sleepTimeHomeCard, Context context, qfj qfjVar) {
        sleepTimeHomeCard.d(context);
        sleepTimeHomeCard.f(qfjVar);
    }

    public static final Unit M4(SleepCardServiceImpl sleepCardServiceImpl) {
        sleepCardServiceImpl.B4().T2(Sleep.SLEEP_PATTERN_WEEK);
        return Unit.INSTANCE;
    }

    private final g0j N4() {
        return (g0j) this.sleepDayDataRepository.getValue();
    }

    public static final Unit P4(SleepCardServiceImpl sleepCardServiceImpl) {
        sleepCardServiceImpl.B4().T2(Snore.SNORE_RISK_WEEK);
        return Unit.INSTANCE;
    }

    public static final void Q4(SnoreRiskHomeCard snoreRiskHomeCard, Context context, SnoreHomeCardData snoreHomeCardData, long j) {
        snoreRiskHomeCard.f(context);
        zqj snoreWeekBean = snoreHomeCardData.getSnoreWeekBean();
        int averageLevel = snoreHomeCardData.getAverageLevel();
        long borderStartTime = snoreHomeCardData.getBorderStartTime();
        long borderEndTime = snoreHomeCardData.getBorderEndTime();
        wv8 wv8Var = wv8.a;
        snoreRiskHomeCard.k(snoreWeekBean, averageLevel, borderStartTime, borderEndTime, wv8Var.o(j), wv8Var.n(j));
    }

    public static final Unit R4(SleepCardServiceImpl sleepCardServiceImpl) {
        sleepCardServiceImpl.B4().T2(Snore.SNORE_DECIBEL_WEEK);
        return Unit.INSTANCE;
    }

    public static final void S4(SnoreDbHomeCard snoreDbHomeCard, Context context, SnoreHomeCardData snoreHomeCardData, long j) {
        snoreDbHomeCard.c(context);
        npj snoreRangeControlBean = snoreHomeCardData.getSnoreRangeControlBean();
        long borderStartTime = snoreHomeCardData.getBorderStartTime();
        long borderEndTime = snoreHomeCardData.getBorderEndTime();
        wv8 wv8Var = wv8.a;
        snoreDbHomeCard.e(snoreRangeControlBean, borderStartTime, borderEndTime, wv8Var.o(j), wv8Var.n(j));
    }

    public static final Unit T4(SleepCardServiceImpl sleepCardServiceImpl) {
        sleepCardServiceImpl.B4().T2(Snore.SNORE_DURATION_WEEK);
        return Unit.INSTANCE;
    }

    public static final void U4(SnoreTimeHomeCard snoreTimeHomeCard, Context context, SnoreHomeCardData snoreHomeCardData, long j) {
        snoreTimeHomeCard.c(context);
        npj snoreRangeControlBean = snoreHomeCardData.getSnoreRangeControlBean();
        long borderStartTime = snoreHomeCardData.getBorderStartTime();
        long borderEndTime = snoreHomeCardData.getBorderEndTime();
        wv8 wv8Var = wv8.a;
        snoreTimeHomeCard.e(snoreRangeControlBean, borderStartTime, borderEndTime, wv8Var.o(j), wv8Var.n(j));
    }

    public static final Unit V4(SleepCardServiceImpl sleepCardServiceImpl) {
        sleepCardServiceImpl.B4().T2(Snore.SNORE_TIMES_WEEK);
        return Unit.INSTANCE;
    }

    public static final void W4(SnoreNumHomeCard snoreNumHomeCard, Context context, SnoreHomeCardData snoreHomeCardData, long j) {
        snoreNumHomeCard.c(context);
        npj snoreRangeControlBean = snoreHomeCardData.getSnoreRangeControlBean();
        long borderStartTime = snoreHomeCardData.getBorderStartTime();
        long borderEndTime = snoreHomeCardData.getBorderEndTime();
        wv8 wv8Var = wv8.a;
        snoreNumHomeCard.e(snoreRangeControlBean, borderStartTime, borderEndTime, wv8Var.o(j), wv8Var.n(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InsightService X4() {
        return (InsightService) u1.c().g(InsightService.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0j Y4() {
        return new g0j();
    }

    public final void A4(SnoreHomeCardData snoreHomeCardData) {
        boolean isEmpty = snoreHomeCardData.getSnoreWeekBean().getIsEmpty();
        v2b.e("SleepCardServiceImpl", "averageLevel:" + snoreHomeCardData.getAverageLevel() + ",isEmpty:" + isEmpty);
        f2b.c("SleepCardServiceImpl", "averageLevel:" + snoreHomeCardData.getAverageLevel() + ",isEmpty:" + isEmpty);
        if (!isEmpty && (snoreHomeCardData.getAverageLevel() == 2 || snoreHomeCardData.getAverageLevel() == 3)) {
            this.showSnoreRiskCard = true;
        }
        List<SnoreLevelData> listA = snoreHomeCardData.getSnoreRangeControlBean().a();
        if (listA == null) {
            listA = new ArrayList<>();
        }
        if (listA.size() < 14) {
            f2b.o("SleepCardServiceImpl", "snoreDataList size error");
            return;
        }
        int size = listA.size();
        int i = 0;
        float f = 0.0f;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        float snoreSumTime = 0.0f;
        float snoreSumTime2 = 0.0f;
        float snoreSumNum = 0.0f;
        float snoreSumNum2 = 0.0f;
        float snoreMaxDb = 0.0f;
        float snoreMaxDb2 = 0.0f;
        while (i < size) {
            SnoreLevelData snoreLevelData = listA.get(i);
            float f2 = f;
            if (snoreLevelData.getSnoreSumTime() > f) {
                if (i < 0 || i >= 7) {
                    i3++;
                    snoreSumTime2 += snoreLevelData.getSnoreSumTime();
                } else {
                    i2++;
                    snoreSumTime += snoreLevelData.getSnoreSumTime();
                }
            }
            if (snoreLevelData.getSnoreSumNum() > f2) {
                if (i < 0 || i >= 7) {
                    i5++;
                    snoreSumNum2 += snoreLevelData.getSnoreSumNum();
                } else {
                    i4++;
                    snoreSumNum += snoreLevelData.getSnoreSumNum();
                }
            }
            if (snoreLevelData.getSnoreMaxDb() > f2) {
                if (i < 0 || i >= 7) {
                    i6++;
                    snoreMaxDb += snoreLevelData.getSnoreMaxDb();
                } else {
                    i7++;
                    snoreMaxDb2 += snoreLevelData.getSnoreMaxDb();
                }
            }
            i++;
            f = f2;
        }
        float f3 = f;
        if (i2 < 3 || i3 < 3) {
            f2b.o("SleepCardServiceImpl", "beforeSnoreDays or afterSnoreDays less than 3");
            f2b.o("SleepCardServiceImpl", "beforeSnoreDays:" + i2 + ",afterSnoreDays:" + i3);
            return;
        }
        float f4 = snoreSumTime / i2;
        float f5 = snoreSumTime2 / i3;
        v2b.e("SleepCardServiceImpl", "beforeSnoreAvgTime:" + f4 + ",afterSnoreAvgTime:" + f5);
        f2b.c("SleepCardServiceImpl", "beforeSnoreAvgTime:" + f4 + ",afterSnoreAvgTime:" + f5);
        if (Math.abs(f4 - f5) >= 30.0f) {
            this.showSnoreTimeCard = true;
        }
        float f6 = i4 == 0 ? f3 : snoreSumNum / i4;
        float f7 = i5 == 0 ? f3 : snoreSumNum2 / i5;
        v2b.e("SleepCardServiceImpl", "beforeSnoreAvgNum:" + f6 + ",afterSnoreAvgNum:" + f7);
        f2b.c("SleepCardServiceImpl", "beforeSnoreAvgNum:" + f6 + ",afterSnoreAvgNum:" + f7);
        if (Math.abs(f6 - f7) >= 100.0f) {
            this.showSnoreNumCard = true;
        }
        if (i7 == 0 || i6 == 0) {
            f2b.o("SleepCardServiceImpl", "AvgDbD divisor is 0");
            return;
        }
        float f8 = snoreMaxDb2 / i7;
        float f9 = snoreMaxDb / i6;
        v2b.e("SleepCardServiceImpl", "beforeSnoreAvgDb:" + f8 + ",afterSnoreAvgDb:" + f9);
        f2b.c("SleepCardServiceImpl", "beforeSnoreAvgDb:" + f8 + ",afterSnoreAvgDb:" + f9);
        if (Math.abs(f8 - f9) >= 10.0f) {
            this.showSnoreDbCard = true;
        }
    }

    public final String C4(z2b type, Context context, boolean whetherUp, String fillValue) {
        f2b.o("SleepCardServiceImpl", "type:" + type.getId() + ",whetherUp:" + whetherUp + ",fillValue:" + fillValue);
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.health_sleep_score_up_device_notify1), Integer.valueOf(R$string.health_sleep_score_up_device_notify2), Integer.valueOf(R$string.health_sleep_score_up_device_notify3)});
        List listListOf2 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.health_sleep_score_down_device_notify1), Integer.valueOf(R$string.health_sleep_score_down_device_notify2), Integer.valueOf(R$string.health_sleep_score_down_device_notify3)});
        List listListOf3 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.health_sleep_time_up_device_notify1), Integer.valueOf(R$string.health_sleep_time_up_device_notify2), Integer.valueOf(R$string.health_sleep_time_up_device_notify3)});
        List listListOf4 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.health_sleep_time_down_device_notify1), Integer.valueOf(R$string.health_sleep_time_down_device_notify2), Integer.valueOf(R$string.health_sleep_time_down_device_notify3)});
        List listListOf5 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.health_sleep_lab_up_device_notify1), Integer.valueOf(R$string.health_sleep_lab_up_device_notify2), Integer.valueOf(R$string.health_sleep_lab_up_device_notify3)});
        List listListOf6 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.health_sleep_lab_down_device_notify1), Integer.valueOf(R$string.health_sleep_lab_down_device_notify2), Integer.valueOf(R$string.health_sleep_lab_down_device_notify3)});
        List listListOf7 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.health_sleep_gosleep_up_device_notify1), Integer.valueOf(R$string.health_sleep_gosleep_up_device_notify2), Integer.valueOf(R$string.health_sleep_gosleep_up_device_notify3)});
        List listListOf8 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.health_sleep_gosleep_down_device_notify1), Integer.valueOf(R$string.health_sleep_gosleep_down_device_notify2), Integer.valueOf(R$string.health_sleep_gosleep_down_device_notify3)});
        int iNextInt = new Random().nextInt(3);
        if (type == Sleep.SLEEP_SCORE_WEEK) {
            if (whetherUp) {
                String string = context.getString(((Number) listListOf.get(iNextInt)).intValue(), fillValue);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = context.getString(((Number) listListOf2.get(iNextInt)).intValue(), fillValue);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (type == Sleep.SLEEP_DURATION_WEEK) {
            if (whetherUp) {
                String string3 = context.getString(((Number) listListOf3.get(iNextInt)).intValue(), fillValue);
                Intrinsics.checkNotNull(string3);
                return string3;
            }
            String string4 = context.getString(((Number) listListOf4.get(iNextInt)).intValue(), fillValue);
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        if (type != Sleep.SLEEP_PATTERN_WEEK) {
            if (type != Snore.SNORE_RISK_WEEK) {
                return "";
            }
            String string5 = context.getString(R$string.health_sleep_snore_device_notify);
            Intrinsics.checkNotNull(string5);
            return string5;
        }
        if (whetherUp) {
            if (fillValue.length() > 0) {
                String string6 = context.getString(((Number) listListOf7.get(iNextInt)).intValue(), fillValue);
                Intrinsics.checkNotNull(string6);
                return string6;
            }
            String string7 = context.getString(((Number) listListOf5.get(iNextInt)).intValue());
            Intrinsics.checkNotNull(string7);
            return string7;
        }
        if (fillValue.length() > 0) {
            String string8 = context.getString(((Number) listListOf8.get(iNextInt)).intValue(), fillValue);
            Intrinsics.checkNotNull(string8);
            return string8;
        }
        String string9 = context.getString(((Number) listListOf6.get(iNextInt)).intValue());
        Intrinsics.checkNotNull(string9);
        return string9;
    }

    public final String E4(int type, Context context, boolean whetherUp) {
        f2b.o("SleepCardServiceImpl", "type:" + type + ",whetherUp:" + whetherUp);
        if (type == Sleep.SLEEP_SCORE_WEEK.getId()) {
            if (whetherUp) {
                String string = context.getString(R$string.health_sleep_score_up_device_title);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = context.getString(R$string.health_sleep_score_down_device_title);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (type == Sleep.SLEEP_DURATION_WEEK.getId()) {
            if (whetherUp) {
                String string3 = context.getString(R$string.health_sleep_time_up_device_title);
                Intrinsics.checkNotNull(string3);
                return string3;
            }
            String string4 = context.getString(R$string.health_sleep_time_down_device_title);
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        if (type == Sleep.SLEEP_PATTERN_WEEK.getId()) {
            if (whetherUp) {
                String string5 = context.getString(R$string.health_sleep_lab_up_device_title);
                Intrinsics.checkNotNull(string5);
                return string5;
            }
            String string6 = context.getString(R$string.health_sleep_lab_down_device_title);
            Intrinsics.checkNotNull(string6);
            return string6;
        }
        if (type != 91) {
            if (type != Snore.SNORE_RISK_WEEK.getId()) {
                return "";
            }
            String string7 = context.getString(R$string.health_sleep_snore_device_title);
            Intrinsics.checkNotNull(string7);
            return string7;
        }
        if (whetherUp) {
            String string8 = context.getString(R$string.health_sleep_gosleep_up_device_title);
            Intrinsics.checkNotNull(string8);
            return string8;
        }
        String string9 = context.getString(R$string.health_sleep_gosleep_down_device_title);
        Intrinsics.checkNotNull(string9);
        return string9;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @SuppressLint({"CheckResult"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G4(long j, long j2, Continuation<? super SleepHomeCardData> continuation) {
        SleepCardServiceImpl$getSleepCardData$1 sleepCardServiceImpl$getSleepCardData$1;
        if (continuation instanceof SleepCardServiceImpl$getSleepCardData$1) {
            sleepCardServiceImpl$getSleepCardData$1 = (SleepCardServiceImpl$getSleepCardData$1) continuation;
            int i = sleepCardServiceImpl$getSleepCardData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepCardServiceImpl$getSleepCardData$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepCardServiceImpl$getSleepCardData$1 = new SleepCardServiceImpl$getSleepCardData$1(this, continuation);
            }
        }
        SleepCardServiceImpl$getSleepCardData$1 sleepCardServiceImpl$getSleepCardData$12 = sleepCardServiceImpl$getSleepCardData$1;
        Object objC = sleepCardServiceImpl$getSleepCardData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepCardServiceImpl$getSleepCardData$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("SleepCardServiceImpl", "getSleepCardData: startTime:" + j + ",endTime:" + j2 + Consistents.CONTACT_DOS);
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdSystemDefault).toLocalDate().minusDays(7L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), zoneIdSystemDefault).toLocalDate().minusDays(7L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            wv8 wv8Var = wv8.a;
            long jN = wv8Var.n(epochMilli);
            long jN2 = wv8Var.n(j2);
            f2b.c("SleepCardServiceImpl", "getSleepCardData: beforeSleepStartTime:" + jN + ",curSleepEndTime:" + jN2 + Consistents.CONTACT_DOS);
            ocd<List<SleepDataStat>> ocdVarA = this.sleepWeekDataRepository.a(4, epochMilli, j2, 0);
            ocd<List<SleepDayBean>> ocdVarD0 = N4().d0(jN, jN2, 0, false);
            ocd ocdVarW0 = ocd.W0(ocdVarA, ocdVarD0, new d(epochMilli, j, j2, epochMilli2));
            Intrinsics.checkNotNullExpressionValue(ocdVarW0, "zip(...)");
            sleepCardServiceImpl$getSleepCardData$12.L$0 = SpillingKt.nullOutSpilledVariable(zoneIdSystemDefault);
            sleepCardServiceImpl$getSleepCardData$12.L$1 = SpillingKt.nullOutSpilledVariable(ocdVarA);
            sleepCardServiceImpl$getSleepCardData$12.L$2 = SpillingKt.nullOutSpilledVariable(ocdVarD0);
            sleepCardServiceImpl$getSleepCardData$12.J$0 = j;
            sleepCardServiceImpl$getSleepCardData$12.J$1 = j2;
            sleepCardServiceImpl$getSleepCardData$12.J$2 = epochMilli;
            sleepCardServiceImpl$getSleepCardData$12.J$3 = epochMilli2;
            sleepCardServiceImpl$getSleepCardData$12.J$4 = jN;
            sleepCardServiceImpl$getSleepCardData$12.J$5 = jN2;
            sleepCardServiceImpl$getSleepCardData$12.label = 1;
            objC = qeh.c(ocdVarW0, sleepCardServiceImpl$getSleepCardData$12);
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
        return (SleepHomeCardData) objC;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @SuppressLint({"CheckResult"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O4(long j, long j2, Continuation<? super SnoreHomeCardData> continuation) {
        SleepCardServiceImpl$getSnoreCardData$1 sleepCardServiceImpl$getSnoreCardData$1;
        if (continuation instanceof SleepCardServiceImpl$getSnoreCardData$1) {
            sleepCardServiceImpl$getSnoreCardData$1 = (SleepCardServiceImpl$getSnoreCardData$1) continuation;
            int i = sleepCardServiceImpl$getSnoreCardData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepCardServiceImpl$getSnoreCardData$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepCardServiceImpl$getSnoreCardData$1 = new SleepCardServiceImpl$getSnoreCardData$1(this, continuation);
            }
        }
        SleepCardServiceImpl$getSnoreCardData$1 sleepCardServiceImpl$getSnoreCardData$12 = sleepCardServiceImpl$getSnoreCardData$1;
        Object objC = sleepCardServiceImpl$getSnoreCardData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepCardServiceImpl$getSnoreCardData$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("SleepCardServiceImpl", "getSnoreCardData: startTime:" + j + ",endTime:" + j2 + Consistents.CONTACT_DOS);
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), zoneIdSystemDefault).minusDays(13L).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            ocd<List<SleepDataStat>> ocdVarA = this.sleepWeekDataRepository.a(4, SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME, wv8.a.n(System.currentTimeMillis()), 0);
            ocd<List<OsaResultBean>> ocdVarB = this.snoreWeekRepository.b(epochMilli, j2);
            ocd ocdVarW0 = ocd.W0(ocdVarA, ocdVarB, new e(epochMilli, j2, j));
            Intrinsics.checkNotNullExpressionValue(ocdVarW0, "zip(...)");
            sleepCardServiceImpl$getSnoreCardData$12.L$0 = SpillingKt.nullOutSpilledVariable(zoneIdSystemDefault);
            sleepCardServiceImpl$getSnoreCardData$12.L$1 = SpillingKt.nullOutSpilledVariable(ocdVarA);
            sleepCardServiceImpl$getSnoreCardData$12.L$2 = SpillingKt.nullOutSpilledVariable(ocdVarB);
            sleepCardServiceImpl$getSnoreCardData$12.J$0 = j;
            sleepCardServiceImpl$getSnoreCardData$12.J$1 = j2;
            sleepCardServiceImpl$getSnoreCardData$12.J$2 = epochMilli;
            sleepCardServiceImpl$getSnoreCardData$12.label = 1;
            objC = qeh.c(ocdVarW0, sleepCardServiceImpl$getSnoreCardData$12);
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
        return (SnoreHomeCardData) objC;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.heytap.health.sleep.service.homecard.SleepCardService
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object W2(@NotNull Context context, long j, long j2, @NotNull Continuation<? super List<pki>> continuation) {
        SleepCardServiceImpl$getSnoreCardList$1 sleepCardServiceImpl$getSnoreCardList$1;
        final SleepCardServiceImpl sleepCardServiceImpl;
        long j3;
        final Context context2;
        List list;
        final SleepCardServiceImpl sleepCardServiceImpl2;
        final SnoreHomeCardData snoreHomeCardData;
        long j4;
        final long j5;
        final SnoreHomeCardData snoreHomeCardData2;
        if (continuation instanceof SleepCardServiceImpl$getSnoreCardList$1) {
            sleepCardServiceImpl$getSnoreCardList$1 = (SleepCardServiceImpl$getSnoreCardList$1) continuation;
            int i = sleepCardServiceImpl$getSnoreCardList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepCardServiceImpl$getSnoreCardList$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepCardServiceImpl$getSnoreCardList$1 = new SleepCardServiceImpl$getSnoreCardList$1(this, continuation);
            }
        }
        SleepCardServiceImpl$getSnoreCardList$1 sleepCardServiceImpl$getSnoreCardList$12 = sleepCardServiceImpl$getSnoreCardList$1;
        Object obj = sleepCardServiceImpl$getSnoreCardList$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepCardServiceImpl$getSnoreCardList$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.showSnoreRiskCard = false;
            this.showSnoreDbCard = false;
            this.showSnoreNumCard = false;
            this.showSnoreTimeCard = false;
            cgj cgjVar = this.sleepWeekDataRepository;
            String ssoid = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            cgjVar.c(ssoid);
            brj brjVar = this.snoreWeekRepository;
            String ssoid2 = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid2, "getSsoid(...)");
            brjVar.c(ssoid2);
            ArrayList arrayList = new ArrayList();
            sleepCardServiceImpl$getSnoreCardList$12.L$0 = context;
            sleepCardServiceImpl$getSnoreCardList$12.L$1 = arrayList;
            sleepCardServiceImpl$getSnoreCardList$12.J$0 = j;
            sleepCardServiceImpl$getSnoreCardList$12.J$1 = j2;
            sleepCardServiceImpl$getSnoreCardList$12.label = 1;
            sleepCardServiceImpl = this;
            Object objO4 = sleepCardServiceImpl.O4(j, j2, sleepCardServiceImpl$getSnoreCardList$12);
            if (objO4 == coroutine_suspended) {
                return coroutine_suspended;
            }
            j3 = j;
            context2 = context;
            list = arrayList;
            obj = objO4;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j6 = sleepCardServiceImpl$getSnoreCardList$12.J$0;
            list = (List) sleepCardServiceImpl$getSnoreCardList$12.L$1;
            Context context3 = (Context) sleepCardServiceImpl$getSnoreCardList$12.L$0;
            ResultKt.throwOnFailure(obj);
            sleepCardServiceImpl = this;
            j3 = j6;
            context2 = context3;
        }
        SnoreHomeCardData snoreHomeCardData3 = (SnoreHomeCardData) obj;
        sleepCardServiceImpl.A4(snoreHomeCardData3);
        if (sleepCardServiceImpl.showSnoreRiskCard) {
            snoreHomeCardData = snoreHomeCardData3;
            final Context context4 = context2;
            final SnoreRiskHomeCard snoreRiskHomeCard = new SnoreRiskHomeCard(context4);
            snoreRiskHomeCard.setOnCardClick(new Function0() { // from class: com.oplus.aiunit.vision.cwi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SleepCardServiceImpl.P4(this.i);
                }
            });
            final long j7 = j3;
            Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.dwi
                @Override // java.lang.Runnable
                public final void run() {
                    SleepCardServiceImpl.Q4(snoreRiskHomeCard, context4, snoreHomeCardData, j7);
                }
            };
            context2 = context4;
            j4 = j7;
            ThreadUtils.doInUiThread(runnable);
            Snore snore = Snore.SNORE_RISK_WEEK;
            sleepCardServiceImpl2 = sleepCardServiceImpl;
            list.add(new pki(snore, snoreRiskHomeCard, F4(sleepCardServiceImpl, snore.getId(), context2, false, 4, null), D4(sleepCardServiceImpl, snore, context2, false, null, 12, null)));
        } else {
            sleepCardServiceImpl2 = sleepCardServiceImpl;
            snoreHomeCardData = snoreHomeCardData3;
            j4 = j3;
        }
        if (sleepCardServiceImpl2.showSnoreDbCard) {
            final SnoreDbHomeCard snoreDbHomeCard = new SnoreDbHomeCard(context2);
            snoreDbHomeCard.setOnCardClick(new Function0() { // from class: com.oplus.aiunit.vision.ewi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SleepCardServiceImpl.R4(this.i);
                }
            });
            j5 = j4;
            snoreHomeCardData2 = snoreHomeCardData;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fwi
                @Override // java.lang.Runnable
                public final void run() {
                    SleepCardServiceImpl.S4(snoreDbHomeCard, context2, snoreHomeCardData2, j5);
                }
            });
            list.add(new pki(Snore.SNORE_DECIBEL_WEEK, snoreDbHomeCard, "", ""));
        } else {
            j5 = j4;
            snoreHomeCardData2 = snoreHomeCardData;
        }
        if (sleepCardServiceImpl2.showSnoreTimeCard) {
            final SnoreTimeHomeCard snoreTimeHomeCard = new SnoreTimeHomeCard(context2);
            snoreTimeHomeCard.setOnCardClick(new Function0() { // from class: com.oplus.aiunit.vision.gwi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SleepCardServiceImpl.T4(this.i);
                }
            });
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.hwi
                @Override // java.lang.Runnable
                public final void run() {
                    SleepCardServiceImpl.U4(snoreTimeHomeCard, context2, snoreHomeCardData2, j5);
                }
            });
            list.add(new pki(Snore.SNORE_DURATION_WEEK, snoreTimeHomeCard, "", ""));
        }
        if (sleepCardServiceImpl2.showSnoreNumCard) {
            final SnoreNumHomeCard snoreNumHomeCard = new SnoreNumHomeCard(context2);
            snoreNumHomeCard.setOnCardClick(new Function0() { // from class: com.oplus.aiunit.vision.iwi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SleepCardServiceImpl.V4(this.i);
                }
            });
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.jwi
                @Override // java.lang.Runnable
                public final void run() {
                    SleepCardServiceImpl.W4(snoreNumHomeCard, context2, snoreHomeCardData2, j5);
                }
            });
            list.add(new pki(Snore.SNORE_TIMES_WEEK, snoreNumHomeCard, "", ""));
        }
        return list;
    }

    public final Boolean Z4(p6j sleepLawBean) {
        int iY4 = y4(sleepLawBean.getBeforeScore());
        int iY42 = y4(sleepLawBean.getScore());
        if (iY4 == 0 && iY42 >= 3) {
            return Boolean.TRUE;
        }
        if (iY4 == 0 && iY42 >= 1) {
            return Boolean.FALSE;
        }
        if (Math.abs(iY4 - iY42) >= 2) {
            return Boolean.valueOf(iY42 > iY4);
        }
        return null;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.heytap.health.sleep.service.homecard.SleepCardServiceImpl] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.util.List] */
    @Override // com.heytap.health.sleep.service.homecard.SleepCardService
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o1(@NotNull final Context context, long j, long j2, @NotNull Continuation<? super List<pki>> continuation) {
        SleepCardServiceImpl$getSleepCardList$1 sleepCardServiceImpl$getSleepCardList$1;
        ArrayList arrayList;
        Object objG4;
        String strC;
        if (continuation instanceof SleepCardServiceImpl$getSleepCardList$1) {
            sleepCardServiceImpl$getSleepCardList$1 = (SleepCardServiceImpl$getSleepCardList$1) continuation;
            int i = sleepCardServiceImpl$getSleepCardList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepCardServiceImpl$getSleepCardList$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepCardServiceImpl$getSleepCardList$1 = new SleepCardServiceImpl$getSleepCardList$1(this, continuation);
            }
        }
        Object obj = sleepCardServiceImpl$getSleepCardList$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepCardServiceImpl$getSleepCardList$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("SleepCardServiceImpl", "getSleepCardList startTime:" + j + ", endTime:" + j2);
            this.showSleepScoreCard = false;
            this.showSleepTimeCard = false;
            this.showSleepLawCard = false;
            cgj cgjVar = this.sleepWeekDataRepository;
            String ssoid = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            cgjVar.c(ssoid);
            arrayList = new ArrayList();
            sleepCardServiceImpl$getSleepCardList$1.L$0 = context;
            sleepCardServiceImpl$getSleepCardList$1.L$1 = arrayList;
            sleepCardServiceImpl$getSleepCardList$1.J$0 = j;
            sleepCardServiceImpl$getSleepCardList$1.J$1 = j2;
            sleepCardServiceImpl$getSleepCardList$1.label = 1;
            objG4 = G4(j, j2, sleepCardServiceImpl$getSleepCardList$1);
            if (objG4 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r13 = (List) sleepCardServiceImpl$getSleepCardList$1.L$1;
            Context context2 = (Context) sleepCardServiceImpl$getSleepCardList$1.L$0;
            ResultKt.throwOnFailure(obj);
            arrayList = r13;
            context = context2;
            objG4 = obj;
        }
        SleepHomeCardData sleepHomeCardData = (SleepHomeCardData) objG4;
        z4(sleepHomeCardData);
        if (this.showSleepScoreCard) {
            final SleepScoreHomeCard sleepScoreHomeCard = new SleepScoreHomeCard(context);
            sleepScoreHomeCard.setOnCardClick(new Function0() { // from class: com.oplus.aiunit.vision.vvi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SleepCardServiceImpl.I4(this.i);
                }
            });
            final abj sleepScoreComparedBean = sleepHomeCardData.getSleepDataComparedBean().getSleepScoreComparedBean();
            Intrinsics.checkNotNull(sleepScoreComparedBean);
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wvi
                @Override // java.lang.Runnable
                public final void run() {
                    SleepCardServiceImpl.J4(sleepScoreHomeCard, context, sleepScoreComparedBean);
                }
            });
            int beforeSleepAverageScore = sleepScoreComparedBean.getBeforeSleepAverageScore();
            int afterSleepAverageScore = sleepScoreComparedBean.getAfterSleepAverageScore();
            boolean z2 = beforeSleepAverageScore < afterSleepAverageScore;
            String strValueOf = String.valueOf(Math.abs(afterSleepAverageScore - beforeSleepAverageScore));
            Sleep sleep = Sleep.SLEEP_SCORE_WEEK;
            arrayList.add(new pki(sleep, sleepScoreHomeCard, E4(sleep.getId(), context, z2), C4(sleep, context, z2, strValueOf)));
        }
        if (this.showSleepTimeCard) {
            final SleepTimeHomeCard sleepTimeHomeCard = new SleepTimeHomeCard(context);
            sleepTimeHomeCard.setOnCardClick(new Function0() { // from class: com.oplus.aiunit.vision.xvi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SleepCardServiceImpl.K4(this.i);
                }
            });
            final qfj sleepTimeComparedBean = sleepHomeCardData.getSleepDataComparedBean().getSleepTimeComparedBean();
            Intrinsics.checkNotNull(sleepTimeComparedBean);
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.yvi
                @Override // java.lang.Runnable
                public final void run() {
                    SleepCardServiceImpl.L4(sleepTimeHomeCard, context, sleepTimeComparedBean);
                }
            });
            ofj afterSleepTimeData = sleepTimeComparedBean.getAfterSleepTimeData();
            int totalSleepAverageTime = afterSleepTimeData != null ? afterSleepTimeData.getTotalSleepAverageTime() : 0;
            ofj beforeSleepTimeData = sleepTimeComparedBean.getBeforeSleepTimeData();
            boolean z3 = (beforeSleepTimeData != null ? beforeSleepTimeData.getTotalSleepAverageTime() : 0) < totalSleepAverageTime;
            String strC2 = j55.c(Math.abs(totalSleepAverageTime - r3), false);
            Sleep sleep2 = Sleep.SLEEP_DURATION_WEEK;
            String strE4 = E4(sleep2.getId(), context, z3);
            Intrinsics.checkNotNull(strC2);
            arrayList.add(new pki(sleep2, sleepTimeHomeCard, strE4, C4(sleep2, context, z3, strC2)));
        }
        if (this.showSleepLawCard) {
            final SleepLawHomeCard sleepLawHomeCard = new SleepLawHomeCard(context);
            sleepLawHomeCard.setOnCardClick(new Function0() { // from class: com.oplus.aiunit.vision.zvi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SleepCardServiceImpl.M4(this.i);
                }
            });
            final p6j sleepLawBean = sleepHomeCardData.getSleepLawBean();
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.awi
                @Override // java.lang.Runnable
                public final void run() {
                    SleepCardServiceImpl.H4(sleepLawHomeCard, context, sleepLawBean);
                }
            });
            Boolean boolZ4 = Z4(sleepLawBean);
            if (boolZ4 == null) {
                Boolean boolBoxBoolean = Boxing.boxBoolean(sleepLawBean.getBeforeSleepInTime() > sleepLawBean.getCurSleepInTime());
                strC = j55.c(Math.abs(r3 - r1), false);
                Intrinsics.checkNotNullExpressionValue(strC, "formatDateTimeHourMinute(...)");
                boolZ4 = boolBoxBoolean;
            } else {
                strC = "";
            }
            String strE42 = strC.length() == 0 ? E4(Sleep.SLEEP_PATTERN_WEEK.getId(), context, boolZ4.booleanValue()) : E4(91, context, boolZ4.booleanValue());
            Sleep sleep3 = Sleep.SLEEP_PATTERN_WEEK;
            arrayList.add(new pki(sleep3, sleepLawHomeCard, strE42, C4(sleep3, context, boolZ4.booleanValue(), strC)));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((pki) it.next()).getDataType());
        }
        f2b.o("SleepCardServiceImpl", "getSleepCardList final back result:" + arrayList3);
        return arrayList;
    }

    public final npj x4(zqj snoreWeekBean, long startTime, long endTime) {
        npj npjVar = new npj();
        npjVar.p(startTime);
        npjVar.j(endTime);
        npjVar.m(LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().minusDays(7L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        npjVar.l(LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate().minusDays(7L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        npjVar.n(7);
        npjVar.o(13);
        npjVar.k(0);
        npjVar.i(snoreWeekBean.a());
        return npjVar;
    }

    public final int y4(int score) {
        if (score >= 90) {
            return 4;
        }
        if (score >= 80) {
            return 3;
        }
        if (score >= 60) {
            return 2;
        }
        return (score == 0 || score == -10000) ? 0 : 1;
    }

    public final void z4(SleepHomeCardData sleepHomeCardData) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int size;
        int size2;
        ofj afterSleepTimeData;
        ofj beforeSleepTimeData;
        List<SleepDataStat> listC;
        List<SleepDataStat> listI;
        List<SleepDataStat> listC2;
        List<SleepDataStat> listI2;
        List<Integer> listB;
        List<Integer> listF;
        abj sleepScoreComparedBean = sleepHomeCardData.getSleepDataComparedBean().getSleepScoreComparedBean();
        if (sleepScoreComparedBean == null || (listF = sleepScoreComparedBean.f()) == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            for (Object obj : listF) {
                if (((Number) obj).intValue() > 0) {
                    arrayList.add(obj);
                }
            }
        }
        if (sleepScoreComparedBean == null || (listB = sleepScoreComparedBean.b()) == null) {
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = new ArrayList();
            for (Object obj2 : listB) {
                if (((Number) obj2).intValue() > 0) {
                    arrayList2.add(obj2);
                }
            }
        }
        int totalSleepAverageTime = 0;
        int beforeSleepAverageScore = sleepScoreComparedBean != null ? sleepScoreComparedBean.getBeforeSleepAverageScore() : 0;
        int afterSleepAverageScore = sleepScoreComparedBean != null ? sleepScoreComparedBean.getAfterSleepAverageScore() : 0;
        v2b.e("SleepCardServiceImpl", "beforeScoreList size:" + arrayList.size() + ",afterScoreList size:" + arrayList2.size() + ",beforeAvgScore:" + beforeSleepAverageScore + ",afterAvgScore：" + afterSleepAverageScore);
        f2b.c("SleepCardServiceImpl", "beforeScoreList size:" + arrayList.size() + ",afterScoreList size:" + arrayList2.size() + ",beforeAvgScore:" + beforeSleepAverageScore + ",afterAvgScore：" + afterSleepAverageScore);
        if (arrayList.size() >= 3 && arrayList2.size() >= 3 && Math.abs(beforeSleepAverageScore - afterSleepAverageScore) >= 5) {
            this.showSleepScoreCard = true;
        }
        qfj sleepTimeComparedBean = sleepHomeCardData.getSleepDataComparedBean().getSleepTimeComparedBean();
        if (sleepTimeComparedBean == null || (listI2 = sleepTimeComparedBean.i()) == null) {
            arrayList3 = new ArrayList();
        } else {
            arrayList3 = new ArrayList();
            for (Object obj3 : listI2) {
                if (((SleepDataStat) obj3).getTotalSleepTime() >= 180) {
                    arrayList3.add(obj3);
                }
            }
        }
        if (sleepTimeComparedBean == null || (listC2 = sleepTimeComparedBean.c()) == null) {
            arrayList4 = new ArrayList();
        } else {
            arrayList4 = new ArrayList();
            for (Object obj4 : listC2) {
                if (((SleepDataStat) obj4).getTotalSleepTime() >= 180) {
                    arrayList4.add(obj4);
                }
            }
        }
        if (sleepTimeComparedBean == null || (listI = sleepTimeComparedBean.i()) == null) {
            size = 0;
        } else {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : listI) {
                if (((SleepDataStat) obj5).getTotalSleepTime() > 0) {
                    arrayList5.add(obj5);
                }
            }
            size = arrayList5.size();
        }
        if (sleepTimeComparedBean == null || (listC = sleepTimeComparedBean.c()) == null) {
            size2 = 0;
        } else {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj6 : listC) {
                if (((SleepDataStat) obj6).getTotalSleepTime() > 0) {
                    arrayList6.add(obj6);
                }
            }
            size2 = arrayList6.size();
        }
        int totalSleepAverageTime2 = (sleepTimeComparedBean == null || (beforeSleepTimeData = sleepTimeComparedBean.getBeforeSleepTimeData()) == null) ? 0 : beforeSleepTimeData.getTotalSleepAverageTime();
        if (sleepTimeComparedBean != null && (afterSleepTimeData = sleepTimeComparedBean.getAfterSleepTimeData()) != null) {
            totalSleepAverageTime = afterSleepTimeData.getTotalSleepAverageTime();
        }
        v2b.e("SleepCardServiceImpl", "beforeTimeList size:" + arrayList3.size() + ",afterTimeList size:" + arrayList4.size() + ",oBeforeTimeListSize:" + size + ",oAfterTimeListSize:" + size2 + ",beforeAvgTime:" + totalSleepAverageTime2 + "afterAvgTime:" + totalSleepAverageTime);
        ArrayList arrayList7 = arrayList3;
        f2b.c("SleepCardServiceImpl", "beforeTimeList size:" + arrayList3.size() + ",afterTimeList size:" + arrayList4.size() + ",oBeforeTimeListSize:" + size + ",oAfterTimeListSize:" + size2 + ",beforeAvgTime:" + totalSleepAverageTime2 + "afterAvgTime:" + totalSleepAverageTime);
        if (arrayList7.size() >= 3 && arrayList7.size() == size && arrayList4.size() >= 3 && arrayList4.size() == size2 && Math.abs(totalSleepAverageTime2 - totalSleepAverageTime) >= 30) {
            this.showSleepTimeCard = true;
        }
        p6j sleepLawBean = sleepHomeCardData.getSleepLawBean();
        int beforeSleepInTime = sleepLawBean.getBeforeSleepInTime();
        int curSleepInTime = sleepLawBean.getCurSleepInTime();
        int i = y;
        int iY4 = i > 0 ? y4(i) : y4(sleepLawBean.getBeforeScore());
        int i2 = z;
        int iY42 = i2 > 0 ? y4(i2) : y4(sleepLawBean.getScore());
        v2b.e("SleepCardServiceImpl", "beforeSleepInTime:" + beforeSleepInTime + ",afterSleepInTime:" + curSleepInTime + ",beforeScoreLevel:" + iY4 + ",afterScoreLevel：" + iY42);
        f2b.c("SleepCardServiceImpl", "beforeSleepInTime:" + beforeSleepInTime + ",afterSleepInTime:" + curSleepInTime + ",beforeScoreLevel:" + iY4 + ",afterScoreLevel：" + iY42);
        if (iY42 <= 0) {
            f2b.o("SleepCardServiceImpl", "afterScoreLevel is 0");
            return;
        }
        if (iY4 == 0) {
            this.showSleepLawCard = true;
        }
        if (Math.abs(iY4 - iY42) >= 2) {
            this.showSleepLawCard = true;
        }
        if (arrayList7.size() < 3 || arrayList4.size() < 3 || Math.abs(beforeSleepInTime - curSleepInTime) < 15) {
            return;
        }
        this.showSleepLawCard = true;
    }
}
