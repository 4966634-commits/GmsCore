package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003Jy\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\u0003HÖ\u0001J\t\u0010F\u001a\u00020GHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u0010\u0018R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u0010\u0018¨\u0006H"}, d2 = {"Lcom/heytap/sports/recommend/bean/AnalyzeParam;", "", "analysisType", "", "todaySportCommentType", "sportData", "Lcom/heytap/sports/recommend/bean/SportData;", "environment", "Lcom/heytap/sports/recommend/bean/Environment;", "vitalSignsData", "Lcom/heytap/sports/recommend/bean/VitalSignsData;", "fatmaxData", "Lcom/heytap/sports/recommend/bean/FatmaxData;", "sleepData", "Lcom/heytap/sports/recommend/bean/SleepData;", "healthArchiveData", "Lcom/heytap/sports/recommend/bean/HealthArchives;", "dataUpdateTime", "version", "<init>", "(IILcom/heytap/sports/recommend/bean/SportData;Lcom/heytap/sports/recommend/bean/Environment;Lcom/heytap/sports/recommend/bean/VitalSignsData;Lcom/heytap/sports/recommend/bean/FatmaxData;Lcom/heytap/sports/recommend/bean/SleepData;Lcom/heytap/sports/recommend/bean/HealthArchives;II)V", "getAnalysisType", "()I", "setAnalysisType", "(I)V", "getTodaySportCommentType", "setTodaySportCommentType", "getSportData", "()Lcom/heytap/sports/recommend/bean/SportData;", "setSportData", "(Lcom/heytap/sports/recommend/bean/SportData;)V", "getEnvironment", "()Lcom/heytap/sports/recommend/bean/Environment;", "setEnvironment", "(Lcom/heytap/sports/recommend/bean/Environment;)V", "getVitalSignsData", "()Lcom/heytap/sports/recommend/bean/VitalSignsData;", "setVitalSignsData", "(Lcom/heytap/sports/recommend/bean/VitalSignsData;)V", "getFatmaxData", "()Lcom/heytap/sports/recommend/bean/FatmaxData;", "setFatmaxData", "(Lcom/heytap/sports/recommend/bean/FatmaxData;)V", "getSleepData", "()Lcom/heytap/sports/recommend/bean/SleepData;", "setSleepData", "(Lcom/heytap/sports/recommend/bean/SleepData;)V", "getHealthArchiveData", "()Lcom/heytap/sports/recommend/bean/HealthArchives;", "setHealthArchiveData", "(Lcom/heytap/sports/recommend/bean/HealthArchives;)V", "getDataUpdateTime", "setDataUpdateTime", "getVersion", "setVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class AnalyzeParam {
    public static final int $stable = 8;
    private int analysisType;
    private int dataUpdateTime;

    @Nullable
    private Environment environment;

    @Nullable
    private FatmaxData fatmaxData;

    @Nullable
    private HealthArchives healthArchiveData;

    @Nullable
    private SleepData sleepData;

    @Nullable
    private SportData sportData;
    private int todaySportCommentType;
    private int version;

    @Nullable
    private VitalSignsData vitalSignsData;

    public AnalyzeParam() {
        this(0, 0, null, null, null, null, null, null, 0, 0, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public static /* synthetic */ AnalyzeParam copy$default(AnalyzeParam analyzeParam, int i, int i2, SportData sportData, Environment environment, VitalSignsData vitalSignsData, FatmaxData fatmaxData, SleepData sleepData, HealthArchives healthArchives, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = analyzeParam.analysisType;
        }
        if ((i5 & 2) != 0) {
            i2 = analyzeParam.todaySportCommentType;
        }
        if ((i5 & 4) != 0) {
            sportData = analyzeParam.sportData;
        }
        if ((i5 & 8) != 0) {
            environment = analyzeParam.environment;
        }
        if ((i5 & 16) != 0) {
            vitalSignsData = analyzeParam.vitalSignsData;
        }
        if ((i5 & 32) != 0) {
            fatmaxData = analyzeParam.fatmaxData;
        }
        if ((i5 & 64) != 0) {
            sleepData = analyzeParam.sleepData;
        }
        if ((i5 & 128) != 0) {
            healthArchives = analyzeParam.healthArchiveData;
        }
        if ((i5 & 256) != 0) {
            i3 = analyzeParam.dataUpdateTime;
        }
        if ((i5 & 512) != 0) {
            i4 = analyzeParam.version;
        }
        int i6 = i3;
        int i7 = i4;
        SleepData sleepData2 = sleepData;
        HealthArchives healthArchives2 = healthArchives;
        VitalSignsData vitalSignsData2 = vitalSignsData;
        FatmaxData fatmaxData2 = fatmaxData;
        return analyzeParam.copy(i, i2, sportData, environment, vitalSignsData2, fatmaxData2, sleepData2, healthArchives2, i6, i7);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAnalysisType() {
        return this.analysisType;
    }

    /* renamed from: component10, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTodaySportCommentType() {
        return this.todaySportCommentType;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final SportData getSportData() {
        return this.sportData;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final VitalSignsData getVitalSignsData() {
        return this.vitalSignsData;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final FatmaxData getFatmaxData() {
        return this.fatmaxData;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final SleepData getSleepData() {
        return this.sleepData;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final HealthArchives getHealthArchiveData() {
        return this.healthArchiveData;
    }

    /* renamed from: component9, reason: from getter */
    public final int getDataUpdateTime() {
        return this.dataUpdateTime;
    }

    @NotNull
    public final AnalyzeParam copy(int analysisType, int todaySportCommentType, @Nullable SportData sportData, @Nullable Environment environment, @Nullable VitalSignsData vitalSignsData, @Nullable FatmaxData fatmaxData, @Nullable SleepData sleepData, @Nullable HealthArchives healthArchiveData, int dataUpdateTime, int version) {
        return new AnalyzeParam(analysisType, todaySportCommentType, sportData, environment, vitalSignsData, fatmaxData, sleepData, healthArchiveData, dataUpdateTime, version);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyzeParam)) {
            return false;
        }
        AnalyzeParam analyzeParam = (AnalyzeParam) other;
        return this.analysisType == analyzeParam.analysisType && this.todaySportCommentType == analyzeParam.todaySportCommentType && Intrinsics.areEqual(this.sportData, analyzeParam.sportData) && Intrinsics.areEqual(this.environment, analyzeParam.environment) && Intrinsics.areEqual(this.vitalSignsData, analyzeParam.vitalSignsData) && Intrinsics.areEqual(this.fatmaxData, analyzeParam.fatmaxData) && Intrinsics.areEqual(this.sleepData, analyzeParam.sleepData) && Intrinsics.areEqual(this.healthArchiveData, analyzeParam.healthArchiveData) && this.dataUpdateTime == analyzeParam.dataUpdateTime && this.version == analyzeParam.version;
    }

    public final int getAnalysisType() {
        return this.analysisType;
    }

    public final int getDataUpdateTime() {
        return this.dataUpdateTime;
    }

    @Nullable
    public final Environment getEnvironment() {
        return this.environment;
    }

    @Nullable
    public final FatmaxData getFatmaxData() {
        return this.fatmaxData;
    }

    @Nullable
    public final HealthArchives getHealthArchiveData() {
        return this.healthArchiveData;
    }

    @Nullable
    public final SleepData getSleepData() {
        return this.sleepData;
    }

    @Nullable
    public final SportData getSportData() {
        return this.sportData;
    }

    public final int getTodaySportCommentType() {
        return this.todaySportCommentType;
    }

    public final int getVersion() {
        return this.version;
    }

    @Nullable
    public final VitalSignsData getVitalSignsData() {
        return this.vitalSignsData;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.analysisType) * 31) + Integer.hashCode(this.todaySportCommentType)) * 31;
        SportData sportData = this.sportData;
        int iHashCode2 = (iHashCode + (sportData == null ? 0 : sportData.hashCode())) * 31;
        Environment environment = this.environment;
        int iHashCode3 = (iHashCode2 + (environment == null ? 0 : environment.hashCode())) * 31;
        VitalSignsData vitalSignsData = this.vitalSignsData;
        int iHashCode4 = (iHashCode3 + (vitalSignsData == null ? 0 : vitalSignsData.hashCode())) * 31;
        FatmaxData fatmaxData = this.fatmaxData;
        int iHashCode5 = (iHashCode4 + (fatmaxData == null ? 0 : fatmaxData.hashCode())) * 31;
        SleepData sleepData = this.sleepData;
        int iHashCode6 = (iHashCode5 + (sleepData == null ? 0 : sleepData.hashCode())) * 31;
        HealthArchives healthArchives = this.healthArchiveData;
        return ((((iHashCode6 + (healthArchives != null ? healthArchives.hashCode() : 0)) * 31) + Integer.hashCode(this.dataUpdateTime)) * 31) + Integer.hashCode(this.version);
    }

    public final void setAnalysisType(int i) {
        this.analysisType = i;
    }

    public final void setDataUpdateTime(int i) {
        this.dataUpdateTime = i;
    }

    public final void setEnvironment(@Nullable Environment environment) {
        this.environment = environment;
    }

    public final void setFatmaxData(@Nullable FatmaxData fatmaxData) {
        this.fatmaxData = fatmaxData;
    }

    public final void setHealthArchiveData(@Nullable HealthArchives healthArchives) {
        this.healthArchiveData = healthArchives;
    }

    public final void setSleepData(@Nullable SleepData sleepData) {
        this.sleepData = sleepData;
    }

    public final void setSportData(@Nullable SportData sportData) {
        this.sportData = sportData;
    }

    public final void setTodaySportCommentType(int i) {
        this.todaySportCommentType = i;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public final void setVitalSignsData(@Nullable VitalSignsData vitalSignsData) {
        this.vitalSignsData = vitalSignsData;
    }

    @NotNull
    public String toString() {
        return "AnalyzeParam(analysisType=" + this.analysisType + ", todaySportCommentType=" + this.todaySportCommentType + ", sportData=" + this.sportData + ", environment=" + this.environment + ", vitalSignsData=" + this.vitalSignsData + ", fatmaxData=" + this.fatmaxData + ", sleepData=" + this.sleepData + ", healthArchiveData=" + this.healthArchiveData + ", dataUpdateTime=" + this.dataUpdateTime + ", version=" + this.version + ")";
    }

    public AnalyzeParam(int i, int i2, @Nullable SportData sportData, @Nullable Environment environment, @Nullable VitalSignsData vitalSignsData, @Nullable FatmaxData fatmaxData, @Nullable SleepData sleepData, @Nullable HealthArchives healthArchives, int i3, int i4) {
        this.analysisType = i;
        this.todaySportCommentType = i2;
        this.sportData = sportData;
        this.environment = environment;
        this.vitalSignsData = vitalSignsData;
        this.fatmaxData = fatmaxData;
        this.sleepData = sleepData;
        this.healthArchiveData = healthArchives;
        this.dataUpdateTime = i3;
        this.version = i4;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ AnalyzeParam(int r3, int r4, com.heytap.sports.recommend.bean.SportData r5, com.heytap.sports.recommend.bean.Environment r6, com.heytap.sports.recommend.bean.VitalSignsData r7, com.heytap.sports.recommend.bean.FatmaxData r8, com.heytap.sports.recommend.bean.SleepData r9, com.heytap.sports.recommend.bean.HealthArchives r10, int r11, int r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
        /*
            r2 = this;
            r14 = r13 & 1
            if (r14 == 0) goto L5
            r3 = 1
        L5:
            r14 = r13 & 2
            r0 = 0
            if (r14 == 0) goto Lb
            r4 = r0
        Lb:
            r14 = r13 & 4
            r1 = 0
            if (r14 == 0) goto L11
            r5 = r1
        L11:
            r14 = r13 & 8
            if (r14 == 0) goto L16
            r6 = r1
        L16:
            r14 = r13 & 16
            if (r14 == 0) goto L1b
            r7 = r1
        L1b:
            r14 = r13 & 32
            if (r14 == 0) goto L20
            r8 = r1
        L20:
            r14 = r13 & 64
            if (r14 == 0) goto L25
            r9 = r1
        L25:
            r14 = r13 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L2a
            r10 = r1
        L2a:
            r14 = r13 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L2f
            r11 = r0
        L2f:
            r13 = r13 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L3f
            r14 = r0
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            goto L4a
        L3f:
            r14 = r12
            r13 = r11
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r4 = r2
        L4a:
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.sports.recommend.bean.AnalyzeParam.<init>(int, int, com.heytap.sports.recommend.bean.SportData, com.heytap.sports.recommend.bean.Environment, com.heytap.sports.recommend.bean.VitalSignsData, com.heytap.sports.recommend.bean.FatmaxData, com.heytap.sports.recommend.bean.SleepData, com.heytap.sports.recommend.bean.HealthArchives, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
