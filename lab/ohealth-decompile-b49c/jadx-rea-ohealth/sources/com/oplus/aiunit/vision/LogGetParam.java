package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b\u001e\u0010$R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00108\u0006¢\u0006\f\n\u0004\b(\u0010-\u001a\u0004\b%\u0010.¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/f1b;", "Lcom/oplus/aiunit/vision/fxg;", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "fbOption", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/devicelog/feedback/a;", "feedbackStage", "", "deviceLogGetProgress", "fileUploadProgress", "", "", "reqFileNames", "", "Ljava/io/File;", "logFiles", "", "fileKeys", "<init>", "(Lcom/heytap/health/devicelog/feedback/FeedbackOption;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Ljava/util/Set;Ljava/util/List;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "b", "()Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "Landroidx/lifecycle/MutableLiveData;", "c", "()Landroidx/lifecycle/MutableLiveData;", "d", "e", "Ljava/util/Set;", "g", "()Ljava/util/Set;", "f", "Ljava/util/List;", "()Ljava/util/List;", "Ljava/util/Map;", "()Ljava/util/Map;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.f1b, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class LogGetParam implements fxg {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FeedbackOption fbOption;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final MutableLiveData<com.heytap.health.devicelog.feedback.a> feedbackStage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final MutableLiveData<Float> deviceLogGetProgress;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final MutableLiveData<Float> fileUploadProgress;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<String> reqFileNames;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<File> logFiles;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> fileKeys;

    public LogGetParam(@NotNull FeedbackOption fbOption, @Nullable MutableLiveData<com.heytap.health.devicelog.feedback.a> mutableLiveData, @Nullable MutableLiveData<Float> mutableLiveData2, @Nullable MutableLiveData<Float> mutableLiveData3, @NotNull Set<String> reqFileNames, @NotNull List<File> logFiles, @NotNull Map<String, String> fileKeys) {
        Intrinsics.checkNotNullParameter(fbOption, "fbOption");
        Intrinsics.checkNotNullParameter(reqFileNames, "reqFileNames");
        Intrinsics.checkNotNullParameter(logFiles, "logFiles");
        Intrinsics.checkNotNullParameter(fileKeys, "fileKeys");
        this.fbOption = fbOption;
        this.feedbackStage = mutableLiveData;
        this.deviceLogGetProgress = mutableLiveData2;
        this.fileUploadProgress = mutableLiveData3;
        this.reqFileNames = reqFileNames;
        this.logFiles = logFiles;
        this.fileKeys = fileKeys;
    }

    @Nullable
    public final MutableLiveData<Float> a() {
        return this.deviceLogGetProgress;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FeedbackOption getFbOption() {
        return this.fbOption;
    }

    @Nullable
    public final MutableLiveData<com.heytap.health.devicelog.feedback.a> c() {
        return this.feedbackStage;
    }

    @NotNull
    public final Map<String, String> d() {
        return this.fileKeys;
    }

    @Nullable
    public final MutableLiveData<Float> e() {
        return this.fileUploadProgress;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogGetParam)) {
            return false;
        }
        LogGetParam logGetParam = (LogGetParam) other;
        return Intrinsics.areEqual(this.fbOption, logGetParam.fbOption) && Intrinsics.areEqual(this.feedbackStage, logGetParam.feedbackStage) && Intrinsics.areEqual(this.deviceLogGetProgress, logGetParam.deviceLogGetProgress) && Intrinsics.areEqual(this.fileUploadProgress, logGetParam.fileUploadProgress) && Intrinsics.areEqual(this.reqFileNames, logGetParam.reqFileNames) && Intrinsics.areEqual(this.logFiles, logGetParam.logFiles) && Intrinsics.areEqual(this.fileKeys, logGetParam.fileKeys);
    }

    @NotNull
    public final List<File> f() {
        return this.logFiles;
    }

    @NotNull
    public final Set<String> g() {
        return this.reqFileNames;
    }

    public int hashCode() {
        int iHashCode = this.fbOption.hashCode() * 31;
        MutableLiveData<com.heytap.health.devicelog.feedback.a> mutableLiveData = this.feedbackStage;
        int iHashCode2 = (iHashCode + (mutableLiveData == null ? 0 : mutableLiveData.hashCode())) * 31;
        MutableLiveData<Float> mutableLiveData2 = this.deviceLogGetProgress;
        int iHashCode3 = (iHashCode2 + (mutableLiveData2 == null ? 0 : mutableLiveData2.hashCode())) * 31;
        MutableLiveData<Float> mutableLiveData3 = this.fileUploadProgress;
        return ((((((iHashCode3 + (mutableLiveData3 != null ? mutableLiveData3.hashCode() : 0)) * 31) + this.reqFileNames.hashCode()) * 31) + this.logFiles.hashCode()) * 31) + this.fileKeys.hashCode();
    }

    @NotNull
    public String toString() {
        return "LogGetParam(fbOption=" + this.fbOption + ", feedbackStage=" + this.feedbackStage + ", deviceLogGetProgress=" + this.deviceLogGetProgress + ", fileUploadProgress=" + this.fileUploadProgress + ", reqFileNames=" + this.reqFileNames + ", logFiles=" + this.logFiles + ", fileKeys=" + this.fileKeys + ")";
    }

    public /* synthetic */ LogGetParam(FeedbackOption feedbackOption, MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, MutableLiveData mutableLiveData3, Set set, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(feedbackOption, (i & 2) != 0 ? null : mutableLiveData, (i & 4) != 0 ? null : mutableLiveData2, (i & 8) != 0 ? null : mutableLiveData3, (i & 16) != 0 ? new LinkedHashSet() : set, (i & 32) != 0 ? new ArrayList() : list, (i & 64) != 0 ? new LinkedHashMap() : map);
    }
}
