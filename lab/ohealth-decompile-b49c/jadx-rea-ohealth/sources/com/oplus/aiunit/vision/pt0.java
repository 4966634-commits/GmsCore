package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.snore.SnoreEnvNoise;
import com.heytap.databaseengine.model.snore.SnoreFeature;
import com.heytap.databaseengine.model.snore.SnoreOsaModel;
import com.heytap.databaseengine.model.snore.SnoreOsaSummarize;
import com.heytap.health.osahssdkself.OsahsProxy;
import com.heytap.health.osahssdkself.SnoreListener;
import com.heytap.health.osahssdkself.bean.OsaDetailsBean;
import com.heytap.health.osahssdkself.bean.OsaSummaryBean;
import com.heytap.health.osahssdkself.bean.SnoreDetailsBean;
import com.heytap.health.osahssdkself.bean.SnoreInfoBean;
import com.oplus.aiunit.vision.qs0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.ToLongFunction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0017\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002-1B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0010J\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010\u0003R\u0016\u0010/\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010.R\u0016\u0010=\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010.R\u0018\u0010@\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010?R\u0016\u0010B\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010AR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020C0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010DR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010DR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020G0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00109R\u0016\u0010O\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010A¨\u0006P"}, d2 = {"Lcom/oplus/aiunit/vision/pt0;", "", "<init>", "()V", "", "k", "Ljava/lang/Runnable;", "alarmCallBack", "w", "(Ljava/lang/Runnable;)V", "", "z", "()Z", "Lcom/oplus/aiunit/vision/ocd;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/oplus/aiunit/vision/ocd;", "n", "", "j", "()J", "o", "Lcom/heytap/health/osahssdkself/bean/SnoreInfoBean;", "snoreInfoBean", TtmlNode.TAG_P, "(Lcom/heytap/health/osahssdkself/bean/SnoreInfoBean;)V", "Lcom/heytap/health/osahssdkself/bean/OsaSummaryBean;", "osaSummaryBean", "q", "(Lcom/heytap/health/osahssdkself/bean/OsaSummaryBean;)V", "f", "r", "", "Lcom/heytap/databaseengine/model/snore/SnoreEnvNoise;", CmcdData.STREAMING_FORMAT_SS, "()Ljava/util/List;", "v", "y", "g", "", "shortArray", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([S)V", "x", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "isNeedInit", "Lcom/oplus/aiunit/vision/qs0;", "b", "Lcom/oplus/aiunit/vision/qs0;", "audioRecordManager", "Lcom/oplus/aiunit/vision/e00;", "c", "Lcom/oplus/aiunit/vision/e00;", "mSleepAlarmScheduler", "d", "J", "mAlarmTimeInterval", "e", "isUnprocessed", "initSDK", "Lcom/heytap/health/osahssdkself/OsahsProxy;", "Lcom/heytap/health/osahssdkself/OsahsProxy;", "osaProxy", "I", "lastSnoreTime", "Lcom/heytap/databaseengine/model/snore/SnoreFeature;", "Ljava/util/List;", "mDbSnoreBeanList", "mDbSnoreEnvNoiseList", "Lcom/heytap/databaseengine/model/snore/SnoreOsaModel;", "mSnoreOsaModelList", "Lcom/heytap/databaseengine/model/snore/SnoreOsaSummarize;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/databaseengine/model/snore/SnoreOsaSummarize;", "mSnoreOsaSummarize", CmcdData.OBJECT_TYPE_MANIFEST, "endRecordTime", "dataLogArrayIndex", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAudioSnoreControl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioSnoreControl.kt\ncom/heytap/health/sleep/day/AudioSnoreControl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,509:1\n1869#2,2:510\n1869#2,2:512\n1869#2,2:514\n13486#3,2:516\n*S KotlinDebug\n*F\n+ 1 AudioSnoreControl.kt\ncom/heytap/health/sleep/day/AudioSnoreControl\n*L\n350#1:510,2\n356#1:512,2\n375#1:514,2\n465#1:516,2\n*E\n"})
/* loaded from: classes11.dex */
public final class pt0 {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int p = 8;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public qs0 audioRecordManager;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public e00 mSleepAlarmScheduler;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean initSDK;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public OsahsProxy osaProxy;

    /* renamed from: h, reason: from kotlin metadata */
    public int lastSnoreTime;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public SnoreOsaSummarize mSnoreOsaSummarize;

    /* renamed from: m, reason: from kotlin metadata */
    public long endRecordTime;

    /* renamed from: n, reason: from kotlin metadata */
    public int dataLogArrayIndex;

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isNeedInit = true;

    /* renamed from: d, reason: from kotlin metadata */
    public final long mAlarmTimeInterval = 36000000;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isUnprocessed = vx5.a();

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<SnoreFeature> mDbSnoreBeanList = new ArrayList();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<SnoreEnvNoise> mDbSnoreEnvNoiseList = new ArrayList();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<SnoreOsaModel> mSnoreOsaModelList = new ArrayList();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/pt0$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/pt0;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/pt0;", "", "TAG", "Ljava/lang/String;", "", "MIN_VALID_AUDIO_TIME", "J", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pt0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final pt0 a() {
            return b.a.a();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/pt0$b;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/pt0;", "b", "Lcom/oplus/aiunit/vision/pt0;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/pt0;", "sSingle", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        @NotNull
        public static final b a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final pt0 sSingle = new pt0();

        @NotNull
        public final pt0 a() {
            return sSingle;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T1, T2, T3, T4, R> implements i98 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.i98
        public /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
            return b(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), ((Boolean) obj4).booleanValue());
        }

        public final Integer b(boolean z, boolean z2, boolean z3, boolean z4) {
            f2b.o("AudioSnoreControl", "zip upload:" + z + "/" + z2 + "/" + z3 + "/" + z4);
            pt0.this.v();
            return (z && z2 && z3) ? 0 : -2;
        }
    }

    public static final void l(pt0 pt0Var, SnoreInfoBean snoreInfoBean) {
        Intrinsics.checkNotNull(snoreInfoBean);
        pt0Var.p(snoreInfoBean);
    }

    public static final void m(pt0 pt0Var, short[] sArr) {
        synchronized (pt0.class) {
            try {
                if (pt0Var.initSDK && pt0Var.osaProxy != null) {
                    Intrinsics.checkNotNull(sArr);
                    pt0Var.i(sArr);
                    if (pt0Var.isUnprocessed) {
                        OsahsProxy osahsProxy = pt0Var.osaProxy;
                        Intrinsics.checkNotNull(osahsProxy);
                        osahsProxy.addDataUnprocess(sArr);
                    } else {
                        OsahsProxy osahsProxy2 = pt0Var.osaProxy;
                        Intrinsics.checkNotNull(osahsProxy2);
                        osahsProxy2.addData(sArr);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final long t(SnoreEnvNoise obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return obj.getDataTimestamp();
    }

    public static final long u(Function1 function1, Object obj) {
        return ((Number) function1.invoke(obj)).longValue();
    }

    @NotNull
    public final ocd<Integer> A() {
        ocd<Integer> ocdVarF;
        synchronized (pt0.class) {
            qs0 qs0Var = this.audioRecordManager;
            Intrinsics.checkNotNull(qs0Var);
            qs0Var.t();
            this.initSDK = false;
            OsahsProxy osahsProxy = this.osaProxy;
            Intrinsics.checkNotNull(osahsProxy);
            OsaSummaryBean osaSummaryBeanSummarySDK = osahsProxy.summarySDK();
            if (osaSummaryBeanSummarySDK == null) {
                osaSummaryBeanSummarySDK = null;
            }
            q(osaSummaryBeanSummarySDK);
            this.endRecordTime = System.currentTimeMillis();
            g();
            OsahsProxy osahsProxy2 = this.osaProxy;
            Intrinsics.checkNotNull(osahsProxy2);
            osahsProxy2.deinitSDK();
            ocdVarF = f();
        }
        return ocdVarF;
    }

    public final ocd<Integer> f() {
        qs0 qs0Var = this.audioRecordManager;
        Intrinsics.checkNotNull(qs0Var);
        f2b.o("AudioSnoreControl", "audioDataProcess:" + qs0Var.o());
        long j = this.endRecordTime;
        qs0 qs0Var2 = this.audioRecordManager;
        Intrinsics.checkNotNull(qs0Var2);
        long jO = j - qs0Var2.o();
        if (jO < 3600000) {
            f2b.o("AudioSnoreControl", "The recording time is too short:" + jO);
            qs0 qs0Var3 = this.audioRecordManager;
            Intrinsics.checkNotNull(qs0Var3);
            qs0Var3.k();
            v();
            ocd<Integer> ocdVarD0 = ocd.d0(-1);
            Intrinsics.checkNotNullExpressionValue(ocdVarD0, "just(...)");
            return ocdVarD0;
        }
        g0j g0jVar = new g0j();
        r();
        List<SnoreEnvNoise> listS = s();
        f2b.o("AudioSnoreControl", "feature size:" + this.mDbSnoreBeanList.size() + ", envNoiseList size:" + this.mDbSnoreEnvNoiseList.size() + " ,minute envNoiseList size:" + listS.size());
        ocd<Integer> ocdVarD02 = ocd.Y0(g0jVar.j1(this.mDbSnoreBeanList), g0jVar.i1(listS), g0jVar.k1(this.mSnoreOsaModelList), g0jVar.l1(this.mSnoreOsaSummarize), new c()).D0(pz8.a());
        Intrinsics.checkNotNullExpressionValue(ocdVarD02, "subscribeOn(...)");
        return ocdVarD02;
    }

    public final void g() {
        e00 e00Var = this.mSleepAlarmScheduler;
        if (e00Var == null || !e00Var.h()) {
            return;
        }
        f2b.o("AudioSnoreControl", "cancel alarmManager");
        e00Var.m();
    }

    public final void h() {
        f2b.o("AudioSnoreControl", CervicalMucusRecord.Appearance.CLEAR);
        this.isNeedInit = true;
        v();
        this.osaProxy = null;
        qs0 qs0Var = this.audioRecordManager;
        if (qs0Var != null) {
            qs0Var.r(null);
        }
        this.audioRecordManager = null;
        this.mSleepAlarmScheduler = null;
    }

    public final void i(short[] shortArray) {
        if (this.dataLogArrayIndex % 300 == 0) {
            short s = -100000;
            short s2 = -100000;
            for (short s3 : shortArray) {
                if (s == -100000 || s3 < s) {
                    s = s3;
                }
                if (s3 > s2) {
                    s2 = s3;
                }
            }
            f2b.o("AudioSnoreControl", "dataLog minValue:" + ((int) s) + " , maxValue:" + ((int) s2) + " ,dataLogArrayIndex:" + this.dataLogArrayIndex);
        }
        this.dataLogArrayIndex++;
    }

    public final long j() {
        if (!n()) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        qs0 qs0Var = this.audioRecordManager;
        Intrinsics.checkNotNull(qs0Var);
        return jCurrentTimeMillis - qs0Var.o();
    }

    public final void k() {
        if (!this.isNeedInit) {
            f2b.o("AudioSnoreControl", "not need init");
            return;
        }
        this.isNeedInit = false;
        OsahsProxy osahsProxy = new OsahsProxy();
        this.osaProxy = osahsProxy;
        Intrinsics.checkNotNull(osahsProxy);
        osahsProxy.setSnoreListener(new SnoreListener() { // from class: com.oplus.aiunit.vision.lt0
            @Override // com.heytap.health.osahssdkself.SnoreListener
            public final void snoreAppeared(SnoreInfoBean snoreInfoBean) {
                pt0.l(this.a, snoreInfoBean);
            }
        });
        this.mSleepAlarmScheduler = new e00(jf8.a(), "AudioSnoreControl", this.mAlarmTimeInterval, 0);
        qs0 qs0VarN = qs0.n();
        this.audioRecordManager = qs0VarN;
        Intrinsics.checkNotNull(qs0VarN);
        qs0VarN.r(new qs0.d() { // from class: com.oplus.aiunit.vision.mt0
            @Override // com.oplus.aiunit.vision.qs0.d
            public final void a(short[] sArr) {
                pt0.m(this.a, sArr);
            }
        });
        f2b.o("AudioSnoreControl", "init:" + hashCode());
    }

    public final boolean n() {
        qs0 qs0Var = this.audioRecordManager;
        if (qs0Var == null) {
            return false;
        }
        Intrinsics.checkNotNull(qs0Var);
        boolean zQ = qs0Var.q();
        qs0 qs0Var2 = this.audioRecordManager;
        Intrinsics.checkNotNull(qs0Var2);
        f2b.o("AudioSnoreControl", "isRecording:" + zQ + " ," + qs0Var2.hashCode());
        qs0 qs0Var3 = this.audioRecordManager;
        Intrinsics.checkNotNull(qs0Var3);
        return qs0Var3.q();
    }

    public final void o() {
        if (n()) {
            return;
        }
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(SnoreInfoBean snoreInfoBean) {
        OsaDetailsBean osaDetailsBean;
        SnoreDetailsBean[] snoreDetailsBeanArr = snoreInfoBean.snoreDetailsBeanArray;
        int i = snoreInfoBean.snoreNum;
        for (int i2 = 0; i2 < i; i2++) {
            SnoreDetailsBean snoreDetailsBean = snoreDetailsBeanArr[i2];
            int i3 = snoreDetailsBean.snoreStartTime;
            int i4 = snoreDetailsBean.snoreEndTime;
            int i5 = this.lastSnoreTime;
            if (i3 > i5) {
                float[] fArr = snoreDetailsBean.snoreFeatureArray;
                if (i3 <= 0 || i4 <= 0) {
                    f2b.o("AudioSnoreControl", "algorithm results are abnormal!");
                } else {
                    Intrinsics.checkNotNull(fArr);
                    if (fArr.length != 0) {
                        ArrayList arrayList = new ArrayList();
                        for (float f : fArr) {
                            arrayList.add(Float.valueOf(f));
                        }
                        x();
                        List<SnoreFeature> list = this.mDbSnoreBeanList;
                        SnoreFeature snoreFeature = new SnoreFeature();
                        snoreFeature.setDeviceUniqueId(xim.k());
                        snoreFeature.setSsoid(bm.a().getSsoid());
                        qs0 qs0Var = this.audioRecordManager;
                        Intrinsics.checkNotNull(qs0Var);
                        snoreFeature.setSnoreStartTimestamp(qs0Var.o() + i3);
                        qs0 qs0Var2 = this.audioRecordManager;
                        Intrinsics.checkNotNull(qs0Var2);
                        snoreFeature.setSnoreEndTimestamp(qs0Var2.o() + i4);
                        snoreFeature.setFeatures(arrayList);
                        list.add(snoreFeature);
                        this.lastSnoreTime = i3;
                    }
                }
            } else {
                f2b.o("AudioSnoreControl", "Snoring monitoring exception:" + i5 + "/" + i3);
            }
        }
        if (snoreInfoBean.environmentNoise > 0) {
            SnoreEnvNoise snoreEnvNoise = new SnoreEnvNoise();
            snoreEnvNoise.setDataTimestamp(System.currentTimeMillis());
            snoreEnvNoise.setValue(Integer.valueOf(snoreInfoBean.environmentNoise));
            snoreEnvNoise.setDeviceUniqueId(xim.k());
            if (this.mDbSnoreEnvNoiseList.size() % 10 == 0) {
                f2b.o("AudioSnoreControl", "environmentNoise dataTimestamp：" + snoreEnvNoise.getDataTimestamp() + "value:" + snoreEnvNoise.getValue());
            }
            this.mDbSnoreEnvNoiseList.add(snoreEnvNoise);
        }
        if (snoreInfoBean.osaModelUpdateFlag != 1 || (osaDetailsBean = snoreInfoBean.osaDetailsBean) == null) {
            return;
        }
        SnoreOsaModel snoreOsaModel = new SnoreOsaModel();
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        snoreOsaModel.setSsoid(ssoid);
        String strK = xim.k();
        Intrinsics.checkNotNullExpressionValue(strK, "getDataClient(...)");
        snoreOsaModel.setDataClient(strK);
        snoreOsaModel.setDataCreatedTimestamp(System.currentTimeMillis());
        snoreOsaModel.setTotalSignalLen(osaDetailsBean.totalSignalLen);
        snoreOsaModel.setCurFrameSnoreNum(osaDetailsBean.curFrameSnoreNum);
        snoreOsaModel.setLastFrameSnoreNum(osaDetailsBean.lastFrameSnoreNum);
        ArrayList arrayList2 = new ArrayList();
        for (float f2 : osaDetailsBean.osaModelFeatureArray) {
            arrayList2.add(Float.valueOf(f2));
        }
        snoreOsaModel.setFeatures(arrayList2);
        this.mSnoreOsaModelList.add(snoreOsaModel);
    }

    public final void q(OsaSummaryBean osaSummaryBean) {
        if (osaSummaryBean == null) {
            f2b.o("AudioSnoreControl", "osaSummaryBean is null");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (float f : osaSummaryBean.snoreFeats) {
            arrayList.add(Float.valueOf(f));
        }
        SnoreOsaSummarize snoreOsaSummarize = new SnoreOsaSummarize();
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        snoreOsaSummarize.setSsoid(ssoid);
        String strK = xim.k();
        Intrinsics.checkNotNullExpressionValue(strK, "getDataClient(...)");
        snoreOsaSummarize.setDataClient(strK);
        snoreOsaSummarize.setDataCreatedTimestamp(System.currentTimeMillis());
        snoreOsaSummarize.setResultCode(osaSummaryBean.resultCode);
        snoreOsaSummarize.setAi(osaSummaryBean.AI);
        snoreOsaSummarize.setRei(osaSummaryBean.REI);
        snoreOsaSummarize.setSnoreNum(osaSummaryBean.snoreNum);
        snoreOsaSummarize.setValidSignalLen(osaSummaryBean.validSignalLen);
        snoreOsaSummarize.setSnoreFreq(osaSummaryBean.snoreFreq);
        snoreOsaSummarize.setTotalSignalLen(osaSummaryBean.totalSignalLen);
        snoreOsaSummarize.setMeanRespRate(osaSummaryBean.meanRespRate);
        snoreOsaSummarize.setSnoreFeats(arrayList);
        snoreOsaSummarize.setSilencedRatio((int) (osaSummaryBean.silencedRatio * 10.0f));
        snoreOsaSummarize.setSilencedTime(osaSummaryBean.silencedTime);
        snoreOsaSummarize.setAudioStates(osaSummaryBean.audioStates);
        this.mSnoreOsaSummarize = snoreOsaSummarize;
    }

    public final void r() {
        qs0 qs0Var = this.audioRecordManager;
        Intrinsics.checkNotNull(qs0Var);
        long jO = qs0Var.o();
        if (this.mDbSnoreBeanList.isEmpty()) {
            List<SnoreFeature> list = this.mDbSnoreBeanList;
            SnoreFeature snoreFeature = new SnoreFeature();
            snoreFeature.setDeviceUniqueId(xim.k());
            snoreFeature.setSsoid(bm.a().getSsoid());
            snoreFeature.setRecordStartTimestamp(Long.valueOf(jO));
            snoreFeature.setRecordEndTimestamp(Long.valueOf(this.endRecordTime));
            snoreFeature.setSnoreStartTimestamp(jO);
            snoreFeature.setSnoreEndTimestamp(jO);
            list.add(snoreFeature);
        } else {
            for (SnoreFeature snoreFeature2 : this.mDbSnoreBeanList) {
                snoreFeature2.setRecordStartTimestamp(Long.valueOf(jO));
                snoreFeature2.setRecordEndTimestamp(Long.valueOf(this.endRecordTime));
            }
        }
        for (SnoreOsaModel snoreOsaModel : this.mSnoreOsaModelList) {
            snoreOsaModel.setRecordStartTimestamp(jO);
            snoreOsaModel.setRecordEndTimestamp(this.endRecordTime);
        }
        SnoreOsaSummarize snoreOsaSummarize = this.mSnoreOsaSummarize;
        if (snoreOsaSummarize != null) {
            snoreOsaSummarize.setRecordStartTimestamp(jO);
            snoreOsaSummarize.setRecordEndTimestamp(this.endRecordTime);
        }
    }

    public final List<SnoreEnvNoise> s() {
        HashMap map = new HashMap(1440);
        for (SnoreEnvNoise snoreEnvNoise : this.mDbSnoreEnvNoiseList) {
            int dataTimestamp = (int) ((snoreEnvNoise.getDataTimestamp() / 1000) / 60);
            if (map.containsKey(Integer.valueOf(dataTimestamp))) {
                Object obj = map.get(Integer.valueOf(dataTimestamp));
                Intrinsics.checkNotNull(obj);
                ((List) obj).add(snoreEnvNoise);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(snoreEnvNoise);
                map.put(Integer.valueOf(dataTimestamp), arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            long jIntValue = 0;
            while (((List) entry.getValue()).iterator().hasNext()) {
                jIntValue += ((SnoreEnvNoise) r4.next()).getValue().intValue();
            }
            int size = (int) (jIntValue / r2.size());
            SnoreEnvNoise snoreEnvNoise2 = new SnoreEnvNoise();
            snoreEnvNoise2.setSsoid(bm.a().getSsoid());
            snoreEnvNoise2.setDeviceUniqueId(xim.k());
            qs0 qs0Var = this.audioRecordManager;
            Intrinsics.checkNotNull(qs0Var);
            snoreEnvNoise2.setRecordStartTimestamp(Long.valueOf(qs0Var.o()));
            snoreEnvNoise2.setRecordEndTimestamp(Long.valueOf(this.endRecordTime));
            snoreEnvNoise2.setDataTimestamp(iIntValue * 60000);
            snoreEnvNoise2.setValue(Integer.valueOf(size));
            arrayList2.add(snoreEnvNoise2);
        }
        if (!arrayList2.isEmpty()) {
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.nt0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Long.valueOf(pt0.t((SnoreEnvNoise) obj2));
                }
            };
            Collections.sort(arrayList2, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.ot0
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj2) {
                    return pt0.u(function1, obj2);
                }
            }));
        }
        return arrayList2;
    }

    public final void v() {
        this.mDbSnoreBeanList.clear();
        this.mDbSnoreEnvNoiseList.clear();
        this.mSnoreOsaModelList.clear();
        this.mSnoreOsaSummarize = null;
    }

    public final void w(@NotNull Runnable alarmCallBack) {
        Intrinsics.checkNotNullParameter(alarmCallBack, "alarmCallBack");
        qs0 qs0Var = this.audioRecordManager;
        Intrinsics.checkNotNull(qs0Var);
        f2b.o("AudioSnoreControl", "setAlarmCallBack:" + qs0Var.o());
        e00 e00Var = this.mSleepAlarmScheduler;
        Intrinsics.checkNotNull(e00Var);
        if (e00Var.h()) {
            f2b.o("AudioSnoreControl", "alarm is starting that stop last scheduler");
            e00 e00Var2 = this.mSleepAlarmScheduler;
            Intrinsics.checkNotNull(e00Var2);
            e00Var2.m();
        }
        e00 e00Var3 = this.mSleepAlarmScheduler;
        Intrinsics.checkNotNull(e00Var3);
        e00Var3.j(alarmCallBack);
        qs0 qs0Var2 = this.audioRecordManager;
        Intrinsics.checkNotNull(qs0Var2);
        if (qs0Var2.q()) {
            qs0 qs0Var3 = this.audioRecordManager;
            Intrinsics.checkNotNull(qs0Var3);
            long jO = (qs0Var3.o() + this.mAlarmTimeInterval) - System.currentTimeMillis();
            f2b.o("AudioSnoreControl", "timeLeft:" + jO);
            if (jO <= 10000) {
                alarmCallBack.run();
                return;
            }
            e00 e00Var4 = this.mSleepAlarmScheduler;
            Intrinsics.checkNotNull(e00Var4);
            e00Var4.e(jO);
            e00 e00Var5 = this.mSleepAlarmScheduler;
            Intrinsics.checkNotNull(e00Var5);
            e00Var5.l();
        }
    }

    public final void x() {
        if (this.mDbSnoreBeanList.size() <= 0 || this.mDbSnoreBeanList.size() % 30 != 0) {
            return;
        }
        SnoreFeature snoreFeature = this.mDbSnoreBeanList.get(r8.size() - 1);
        if (snoreFeature.getFeatures() == null) {
            f2b.o("AudioSnoreControl", "snoreFeature:" + snoreFeature.getSnoreStartTimestamp() + " ," + snoreFeature.getSnoreEndTimestamp());
            return;
        }
        f2b.o("AudioSnoreControl", "snoreFeature:" + snoreFeature.getSnoreStartTimestamp() + " ," + snoreFeature.getSnoreEndTimestamp() + " ,features:" + snoreFeature.getFeatures());
    }

    public final void y() {
        f2b.o("AudioSnoreControl", "startAlarm");
        e00 e00Var = this.mSleepAlarmScheduler;
        if (e00Var != null) {
            e00Var.e(this.mAlarmTimeInterval);
            if (e00Var.h()) {
                f2b.o("AudioSnoreControl", "alarm is starting that stop last scheduler");
                e00Var.m();
            }
            e00Var.l();
        }
    }

    public final boolean z() {
        synchronized (pt0.class) {
            qkg.a();
            OsahsProxy osahsProxy = this.osaProxy;
            Intrinsics.checkNotNull(osahsProxy);
            if (!osahsProxy.initSDK()) {
                return false;
            }
            this.initSDK = true;
            this.lastSnoreTime = 0;
            this.dataLogArrayIndex = 0;
            v();
            qs0 qs0Var = this.audioRecordManager;
            Intrinsics.checkNotNull(qs0Var);
            if (qs0Var.s()) {
                y();
                return true;
            }
            this.initSDK = false;
            OsahsProxy osahsProxy2 = this.osaProxy;
            Intrinsics.checkNotNull(osahsProxy2);
            osahsProxy2.deinitSDK();
            return false;
        }
    }
}
