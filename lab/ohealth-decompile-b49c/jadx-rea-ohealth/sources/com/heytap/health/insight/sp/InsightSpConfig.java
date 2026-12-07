package com.heytap.health.insight.sp;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b*\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001e\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001e\u0010\"\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001e\u0010%\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012R\u001e\u0010(\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR\u001e\u0010+\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010\u0012R\u001e\u0010.\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001eR\u001e\u00101\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0010\"\u0004\b3\u0010\u0012R\u001e\u00104\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010\u001eR\u001e\u00107\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0010\"\u0004\b9\u0010\u0012R\u001e\u0010:\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001c\"\u0004\b<\u0010\u001eR\u001e\u0010=\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R\u0016\u0010@\u001a\u00020\u00058\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0016\u0010B\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0010¨\u0006D"}, d2 = {"Lcom/heytap/health/insight/sp/InsightSpConfig;", "", "<init>", "()V", "singleDimenNotifyFreq", "", "getSingleDimenNotifyFreq", "()Ljava/lang/String;", "setSingleDimenNotifyFreq", "(Ljava/lang/String;)V", "crossAnaNotifyFreq", "getCrossAnaNotifyFreq", "setCrossAnaNotifyFreq", "crossAnaLastModifiedTime", "", "getCrossAnaLastModifiedTime", "()J", "setCrossAnaLastModifiedTime", "(J)V", "signsLastModifiedTime", "getSignsLastModifiedTime", "setSignsLastModifiedTime", "signsFeverUnBase", "getSignsFeverUnBase", "setSignsFeverUnBase", "stepLastShow", "", "getStepLastShow", "()I", "setStepLastShow", "(I)V", "stepLastShowTime", "getStepLastShowTime", "setStepLastShowTime", "calorieLastShow", "getCalorieLastShow", "setCalorieLastShow", "calorieLastShowTime", "getCalorieLastShowTime", "setCalorieLastShowTime", "sleepLastShow", "getSleepLastShow", "setSleepLastShow", "sleepLastShowTime", "getSleepLastShowTime", "setSleepLastShowTime", "snoreLastShow", "getSnoreLastShow", "setSnoreLastShow", "snoreLastShowTime", "getSnoreLastShowTime", "setSnoreLastShowTime", "hrLastShow", "getHrLastShow", "setHrLastShow", "hrLastShowTime", "getHrLastShowTime", "setHrLastShowTime", "hrvLastShow", "getHrvLastShow", "setHrvLastShow", "hrvLastShowTime", "getHrvLastShowTime", "setHrvLastShowTime", "insightFeedback", "getInsightFeedback", "bedTime", "getBedTime", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightSpConfig {
    public static final int $stable = 8;
    private long crossAnaLastModifiedTime;
    private long signsLastModifiedTime;

    @NotNull
    private String singleDimenNotifyFreq = "";

    @NotNull
    private String crossAnaNotifyFreq = "";

    @NotNull
    private String signsFeverUnBase = "";
    private int stepLastShow = -1;
    private long stepLastShowTime = -1;
    private int calorieLastShow = -1;
    private long calorieLastShowTime = -1;
    private int sleepLastShow = -1;
    private long sleepLastShowTime = -1;
    private int snoreLastShow = -1;
    private long snoreLastShowTime = -1;
    private int hrLastShow = -1;
    private long hrLastShowTime = -1;
    private int hrvLastShow = -1;
    private long hrvLastShowTime = -1;

    @NotNull
    private final String insightFeedback = "";
    private final long bedTime = -1;

    public final long getBedTime() {
        return this.bedTime;
    }

    public final int getCalorieLastShow() {
        return this.calorieLastShow;
    }

    public final long getCalorieLastShowTime() {
        return this.calorieLastShowTime;
    }

    public final long getCrossAnaLastModifiedTime() {
        return this.crossAnaLastModifiedTime;
    }

    @NotNull
    public final String getCrossAnaNotifyFreq() {
        return this.crossAnaNotifyFreq;
    }

    public final int getHrLastShow() {
        return this.hrLastShow;
    }

    public final long getHrLastShowTime() {
        return this.hrLastShowTime;
    }

    public final int getHrvLastShow() {
        return this.hrvLastShow;
    }

    public final long getHrvLastShowTime() {
        return this.hrvLastShowTime;
    }

    @NotNull
    public final String getInsightFeedback() {
        return this.insightFeedback;
    }

    @NotNull
    public final String getSignsFeverUnBase() {
        return this.signsFeverUnBase;
    }

    public final long getSignsLastModifiedTime() {
        return this.signsLastModifiedTime;
    }

    @NotNull
    public final String getSingleDimenNotifyFreq() {
        return this.singleDimenNotifyFreq;
    }

    public final int getSleepLastShow() {
        return this.sleepLastShow;
    }

    public final long getSleepLastShowTime() {
        return this.sleepLastShowTime;
    }

    public final int getSnoreLastShow() {
        return this.snoreLastShow;
    }

    public final long getSnoreLastShowTime() {
        return this.snoreLastShowTime;
    }

    public final int getStepLastShow() {
        return this.stepLastShow;
    }

    public final long getStepLastShowTime() {
        return this.stepLastShowTime;
    }

    public final void setCalorieLastShow(int i) {
        this.calorieLastShow = i;
    }

    public final void setCalorieLastShowTime(long j) {
        this.calorieLastShowTime = j;
    }

    public final void setCrossAnaLastModifiedTime(long j) {
        this.crossAnaLastModifiedTime = j;
    }

    public final void setCrossAnaNotifyFreq(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.crossAnaNotifyFreq = str;
    }

    public final void setHrLastShow(int i) {
        this.hrLastShow = i;
    }

    public final void setHrLastShowTime(long j) {
        this.hrLastShowTime = j;
    }

    public final void setHrvLastShow(int i) {
        this.hrvLastShow = i;
    }

    public final void setHrvLastShowTime(long j) {
        this.hrvLastShowTime = j;
    }

    public final void setSignsFeverUnBase(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.signsFeverUnBase = str;
    }

    public final void setSignsLastModifiedTime(long j) {
        this.signsLastModifiedTime = j;
    }

    public final void setSingleDimenNotifyFreq(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.singleDimenNotifyFreq = str;
    }

    public final void setSleepLastShow(int i) {
        this.sleepLastShow = i;
    }

    public final void setSleepLastShowTime(long j) {
        this.sleepLastShowTime = j;
    }

    public final void setSnoreLastShow(int i) {
        this.snoreLastShow = i;
    }

    public final void setSnoreLastShowTime(long j) {
        this.snoreLastShowTime = j;
    }

    public final void setStepLastShow(int i) {
        this.stepLastShow = i;
    }

    public final void setStepLastShowTime(long j) {
        this.stepLastShowTime = j;
    }
}
