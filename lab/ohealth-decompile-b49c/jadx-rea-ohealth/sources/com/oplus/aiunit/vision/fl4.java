package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.viewmodel.CycleSettingViewModel;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/fl4;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class fl4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0015J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0015J\r\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u0015J\r\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u0015J\r\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u0015J\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001eJ\r\u0010!\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\u0015J\r\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010\u0015J\u001d\u0010%\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010(J\u0015\u0010*\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\n¢\u0006\u0004\b,\u0010\u0003J\u0015\u0010-\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u0013¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\n¢\u0006\u0004\b3\u0010\u0003J\u0017\u00104\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b4\u0010\u0012J\r\u00105\u001a\u00020\n¢\u0006\u0004\b5\u0010\u0003J\u0015\u00107\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u001c¢\u0006\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/fl4$a;", "", "<init>", "()V", "Lcom/heytap/health/menstrual/inter/MenstrualService;", "j", "()Lcom/heytap/health/menstrual/inter/MenstrualService;", "", "y", "()Z", "", "c", "C", "B", "w", "Lcom/heytap/health/menstrual/data/CycleSetting;", "cycleSetting", "x", "(Lcom/heytap/health/menstrual/data/CycleSetting;)Z", "", CmcdData.STREAMING_FORMAT_SS, "()I", "k", CmcdData.OBJECT_TYPE_MANIFEST, "f", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "e", "", "n", "()J", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "r", "g", "oldSetting", "newSetting", "v", "(Lcom/heytap/health/menstrual/data/CycleSetting;Lcom/heytap/health/menstrual/data/CycleSetting;)Z", "o", "()Lcom/heytap/health/menstrual/data/CycleSetting;", "q", "z", "(Lcom/heytap/health/menstrual/data/CycleSetting;)Lcom/heytap/health/menstrual/data/CycleSetting;", "d", ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/health/menstrual/data/CycleSetting;)V", "algorCycleDays", "algorPeriodDays", "D", "(II)V", "b", "t", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "dataModifiedTime", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Z", "", "TAG", "Ljava/lang/String;", "AUTO_END_APPEND_DAYS", "I", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCycleSettingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleSettingHelper.kt\ncom/heytap/health/menstrual_period/viewhelper/CycleSettingHelper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,437:1\n1#2:438\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.fl4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ boolean u(Companion companion, CycleSetting cycleSetting, int i, Object obj) {
            if ((i & 1) != 0) {
                cycleSetting = companion.q();
            }
            return companion.t(cycleSetting);
        }

        public final void A() {
            CycleSetting cycleSettingQ = q();
            if (t(cycleSettingQ) || x(cycleSettingQ)) {
                return;
            }
            long modifiedTime = cycleSettingQ.getModifiedTime();
            MenstrualService menstrualServiceJ = j();
            f2b.o("CycleSettingHelper", "reconcileLocalSettingWithClearWatermark clear stale local, modifiedTime=" + modifiedTime + ", clearDataTimestamp=" + (menstrualServiceJ != null ? Long.valueOf(menstrualServiceJ.r()) : null));
            b();
        }

        public final void B() {
            f2b.o("CycleSettingHelper", "resetMarkedSymptomToDefault");
            r0c.k0("");
        }

        public final void C() {
            f2b.o("CycleSettingHelper", "resetRemindSwitchToDefault");
            r0c.r0(true);
            new wyl().c();
            CycleDeviceApi.Y(new CycleDeviceApi(), null, 1, null);
        }

        public final void D(int algorCycleDays, int algorPeriodDays) {
            String ssoid = bm.a().getSsoid();
            f2b.o("CycleSettingHelper", "updateAlgoSettingData: algorCycleDays = " + algorCycleDays + ", algorPeriodDays = " + algorPeriodDays);
            r0c.U(algorCycleDays, ssoid);
            r0c.V(algorPeriodDays, ssoid);
        }

        public final void E(@NotNull CycleSetting cycleSetting) {
            Intrinsics.checkNotNullParameter(cycleSetting, "cycleSetting");
            if (!a(cycleSetting.getModifiedTime())) {
                long modifiedTime = cycleSetting.getModifiedTime();
                MenstrualService menstrualServiceJ = j();
                f2b.o("CycleSettingHelper", "updateSettingLocalValues skip, modifiedTime=" + modifiedTime + " <= clearDataTimestamp=" + (menstrualServiceJ != null ? Long.valueOf(menstrualServiceJ.r()) : null));
                return;
            }
            CycleSetting cycleSettingZ = z(cycleSetting);
            String ssoid = bm.a().getSsoid();
            f2b.o("CycleSettingHelper", "updateSettingLocalValues:" + cycleSettingZ + ", caller:" + jln.a());
            r0c.o0(cycleSettingZ.getPeriodDays(), ssoid);
            r0c.Y(cycleSettingZ.getCycleDays(), ssoid);
            r0c.b0(cycleSettingZ.getLatestDay(), ssoid);
            r0c.q0(cycleSettingZ.getModifiedTime(), ssoid);
            r0c.p0(cycleSettingZ.getCreateTime(), ssoid);
        }

        public final boolean a(long dataModifiedTime) {
            MenstrualService menstrualServiceJ = j();
            if (menstrualServiceJ == null) {
                f2b.g("CycleSettingHelper", "canSaveDataAfterClear menstrualService is null, skip clear watermark check");
                return true;
            }
            long jR = menstrualServiceJ.r();
            return jR <= 0 || dataModifiedTime > jR;
        }

        public final void b() {
            c();
            MenstrualService menstrualServiceJ = j();
            if (menstrualServiceJ == null) {
                f2b.g("CycleSettingHelper", "clearCycleSetting skip clearMenstrualCyclePredictiveData, menstrualService is null");
            } else {
                menstrualServiceJ.i0();
            }
        }

        public final void c() {
            String ssoid = bm.a().getSsoid();
            int value = CycleSettingViewModel.ValueType.UNSET.getValue();
            long j = value;
            f2b.o("CycleSettingHelper", "clearCycleSettingLocal");
            r0c.o0(value, ssoid);
            r0c.Y(value, ssoid);
            r0c.b0(j, ssoid);
            r0c.p0(j, ssoid);
            r0c.q0(j, ssoid);
            r0c.U(0, ssoid);
            r0c.V(0, ssoid);
            r0c.m0("");
            r0c.i0(false);
            C();
            B();
            MenstrualService menstrualServiceJ = j();
            if (menstrualServiceJ == null) {
                f2b.g("CycleSettingHelper", "clearCycleSettingLocal skip post setting LiveData, menstrualService is null");
            } else {
                menstrualServiceJ.b4().postValue(TuplesKt.to(5, 28));
            }
        }

        public final void d() {
            String ssoid = bm.a().getSsoid();
            if (n() <= 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                f2b.o("CycleSettingHelper", "ensureCreateTimeIfNeeded createTime=" + jCurrentTimeMillis);
                r0c.p0(jCurrentTimeMillis, ssoid);
            }
        }

        public final int e() {
            return r0c.a(bm.a().getSsoid(), 0);
        }

        public final int f() {
            return r0c.b(bm.a().getSsoid(), 0);
        }

        public final int g() {
            return s() + 8;
        }

        public final int h() {
            int iE = e();
            return (!y() || iE <= 0) ? l() : iE;
        }

        public final long i() {
            String ssoid = bm.a().getSsoid();
            String strN = bm.a().n();
            if (ssoid.equals(strN)) {
                return r0c.j(ssoid, CycleSettingViewModel.ValueType.UNSET.getValue());
            }
            CycleSettingViewModel.ValueType valueType = CycleSettingViewModel.ValueType.UNSET;
            long j = r0c.j(ssoid, valueType.getValue());
            long j2 = r0c.j(strN, valueType.getValue());
            if (j != valueType.getValue() || j2 <= 0) {
                return j;
            }
            r0c.b0(j2, ssoid);
            r0c.b0(valueType.getValue(), strN);
            return j2;
        }

        public final MenstrualService j() {
            Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
            MenstrualService menstrualService = objNavigation instanceof MenstrualService ? (MenstrualService) objNavigation : null;
            if (menstrualService == null) {
                f2b.g("CycleSettingHelper", "getMenstrualService navigation returned null");
            }
            return menstrualService;
        }

        public final int k() {
            int iF = f();
            return (!y() || iF <= 0) ? m() : iF;
        }

        public final int l() {
            String ssoid = bm.a().getSsoid();
            String strN = bm.a().n();
            if (ssoid.equals(strN)) {
                return r0c.f(ssoid, CycleSettingViewModel.ValueType.UNSET.getValue());
            }
            CycleSettingViewModel.ValueType valueType = CycleSettingViewModel.ValueType.UNSET;
            int iF = r0c.f(ssoid, valueType.getValue());
            int iF2 = r0c.f(strN, valueType.getValue());
            if (iF != -2 || iF2 <= 0) {
                return iF;
            }
            r0c.Y(iF2, ssoid);
            r0c.Y(-2, strN);
            return iF2;
        }

        public final int m() {
            String ssoid = bm.a().getSsoid();
            String strN = bm.a().n();
            if (ssoid.equals(strN)) {
                return r0c.C(ssoid, CycleSettingViewModel.ValueType.UNSET.getValue());
            }
            CycleSettingViewModel.ValueType valueType = CycleSettingViewModel.ValueType.UNSET;
            int iC = r0c.C(ssoid, valueType.getValue());
            int iC2 = r0c.C(strN, valueType.getValue());
            if (iC != -2 || iC2 <= 0) {
                return iC;
            }
            r0c.o0(iC2, ssoid);
            r0c.o0(-2, strN);
            return iC2;
        }

        public final long n() {
            String ssoid = bm.a().getSsoid();
            String strN = bm.a().n();
            if (ssoid.equals(strN)) {
                return r0c.D(ssoid, CycleSettingViewModel.ValueType.UNSET.getValue());
            }
            CycleSettingViewModel.ValueType valueType = CycleSettingViewModel.ValueType.UNSET;
            long jD = r0c.D(ssoid, valueType.getValue());
            long jD2 = r0c.D(strN, valueType.getValue());
            if (jD != valueType.getValue() || jD2 <= 0) {
                return jD;
            }
            r0c.p0(jD2, ssoid);
            r0c.p0(valueType.getValue(), strN);
            return jD2;
        }

        @NotNull
        public final CycleSetting o() {
            return new CycleSetting(k(), h(), i(), n(), p());
        }

        public final long p() {
            String ssoid = bm.a().getSsoid();
            String strN = bm.a().n();
            if (ssoid.equals(strN)) {
                return r0c.E(ssoid, CycleSettingViewModel.ValueType.UNSET.getValue());
            }
            CycleSettingViewModel.ValueType valueType = CycleSettingViewModel.ValueType.UNSET;
            long jE = r0c.E(ssoid, valueType.getValue());
            long jE2 = r0c.E(strN, valueType.getValue());
            if (jE != valueType.getValue() || jE2 <= 0) {
                return jE;
            }
            r0c.q0(jE2, ssoid);
            r0c.q0(valueType.getValue(), strN);
            return jE2;
        }

        @NotNull
        public final CycleSetting q() {
            return new CycleSetting(m(), l(), i(), n(), p());
        }

        public final int r() {
            int iH = h();
            if (iH <= 0) {
                return 28;
            }
            return iH;
        }

        public final int s() {
            int iK = k();
            if (iK <= 0) {
                return 5;
            }
            return iK;
        }

        public final boolean t(@NotNull CycleSetting cycleSetting) {
            Intrinsics.checkNotNullParameter(cycleSetting, "cycleSetting");
            if (x(cycleSetting)) {
                return false;
            }
            return a(cycleSetting.getModifiedTime());
        }

        public final boolean v(@NotNull CycleSetting oldSetting, @NotNull CycleSetting newSetting) {
            Intrinsics.checkNotNullParameter(oldSetting, "oldSetting");
            Intrinsics.checkNotNullParameter(newSetting, "newSetting");
            return oldSetting.getPeriodDays() == newSetting.getPeriodDays() && oldSetting.getLatestDay() == newSetting.getLatestDay() && oldSetting.getCycleDays() == newSetting.getCycleDays();
        }

        public final boolean w() {
            return x(q());
        }

        public final boolean x(@Nullable CycleSetting cycleSetting) {
            return cycleSetting == null || cycleSetting.getPeriodDays() <= 0 || cycleSetting.getCycleDays() <= 0 || cycleSetting.getModifiedTime() <= 0 || cycleSetting.getCreateTime() <= 0;
        }

        public final boolean y() {
            String currActiveMac = lo4.managerApi.getCurrActiveMac();
            if (currActiveMac.length() == 0) {
                f2b.o("CycleSettingHelper", "currConnectMac is null");
                return true;
            }
            boolean zF3 = ttb.a(currActiveMac).f3();
            f2b.o("CycleSettingHelper", "isSupportMenstrualAlgor=" + zF3);
            return zF3;
        }

        @NotNull
        public final CycleSetting z(@NotNull CycleSetting cycleSetting) {
            Intrinsics.checkNotNullParameter(cycleSetting, "cycleSetting");
            if (cycleSetting.getCreateTime() > 0) {
                return cycleSetting;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("CycleSettingHelper", "normalizeCycleSettingForCloudSync createTime " + cycleSetting.getCreateTime() + " -> " + jCurrentTimeMillis);
            return CycleSetting.copy$default(cycleSetting, 0, 0, 0L, jCurrentTimeMillis, 0L, 23, null);
        }

        public Companion() {
        }
    }
}
