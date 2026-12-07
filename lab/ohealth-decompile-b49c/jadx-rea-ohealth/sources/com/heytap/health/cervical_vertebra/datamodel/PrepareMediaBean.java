package com.heytap.health.cervical_vertebra.datamodel;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/cervical_vertebra/datamodel/PrepareMediaBean;", "", "actionVideo", "Lcom/heytap/health/cervical_vertebra/datamodel/DownloadBean;", "actionAudio", "successAudio", "startTimeMillis", "", "<init>", "(Lcom/heytap/health/cervical_vertebra/datamodel/DownloadBean;Lcom/heytap/health/cervical_vertebra/datamodel/DownloadBean;Lcom/heytap/health/cervical_vertebra/datamodel/DownloadBean;J)V", "getActionVideo", "()Lcom/heytap/health/cervical_vertebra/datamodel/DownloadBean;", "getActionAudio", "getSuccessAudio", "getStartTimeMillis", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class PrepareMediaBean {

    @NotNull
    private final DownloadBean actionAudio;

    @NotNull
    private final DownloadBean actionVideo;
    private final long startTimeMillis;

    @NotNull
    private final DownloadBean successAudio;

    public PrepareMediaBean(@NotNull DownloadBean actionVideo, @NotNull DownloadBean actionAudio, @NotNull DownloadBean successAudio, long j) {
        Intrinsics.checkNotNullParameter(actionVideo, "actionVideo");
        Intrinsics.checkNotNullParameter(actionAudio, "actionAudio");
        Intrinsics.checkNotNullParameter(successAudio, "successAudio");
        this.actionVideo = actionVideo;
        this.actionAudio = actionAudio;
        this.successAudio = successAudio;
        this.startTimeMillis = j;
    }

    public static /* synthetic */ PrepareMediaBean copy$default(PrepareMediaBean prepareMediaBean, DownloadBean downloadBean, DownloadBean downloadBean2, DownloadBean downloadBean3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            downloadBean = prepareMediaBean.actionVideo;
        }
        if ((i & 2) != 0) {
            downloadBean2 = prepareMediaBean.actionAudio;
        }
        if ((i & 4) != 0) {
            downloadBean3 = prepareMediaBean.successAudio;
        }
        if ((i & 8) != 0) {
            j = prepareMediaBean.startTimeMillis;
        }
        DownloadBean downloadBean4 = downloadBean3;
        return prepareMediaBean.copy(downloadBean, downloadBean2, downloadBean4, j);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DownloadBean getActionVideo() {
        return this.actionVideo;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DownloadBean getActionAudio() {
        return this.actionAudio;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final DownloadBean getSuccessAudio() {
        return this.successAudio;
    }

    /* renamed from: component4, reason: from getter */
    public final long getStartTimeMillis() {
        return this.startTimeMillis;
    }

    @NotNull
    public final PrepareMediaBean copy(@NotNull DownloadBean actionVideo, @NotNull DownloadBean actionAudio, @NotNull DownloadBean successAudio, long startTimeMillis) {
        Intrinsics.checkNotNullParameter(actionVideo, "actionVideo");
        Intrinsics.checkNotNullParameter(actionAudio, "actionAudio");
        Intrinsics.checkNotNullParameter(successAudio, "successAudio");
        return new PrepareMediaBean(actionVideo, actionAudio, successAudio, startTimeMillis);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareMediaBean)) {
            return false;
        }
        PrepareMediaBean prepareMediaBean = (PrepareMediaBean) other;
        return Intrinsics.areEqual(this.actionVideo, prepareMediaBean.actionVideo) && Intrinsics.areEqual(this.actionAudio, prepareMediaBean.actionAudio) && Intrinsics.areEqual(this.successAudio, prepareMediaBean.successAudio) && this.startTimeMillis == prepareMediaBean.startTimeMillis;
    }

    @NotNull
    public final DownloadBean getActionAudio() {
        return this.actionAudio;
    }

    @NotNull
    public final DownloadBean getActionVideo() {
        return this.actionVideo;
    }

    public final long getStartTimeMillis() {
        return this.startTimeMillis;
    }

    @NotNull
    public final DownloadBean getSuccessAudio() {
        return this.successAudio;
    }

    public int hashCode() {
        return (((((this.actionVideo.hashCode() * 31) + this.actionAudio.hashCode()) * 31) + this.successAudio.hashCode()) * 31) + Long.hashCode(this.startTimeMillis);
    }

    @NotNull
    public String toString() {
        return "PrepareMediaBean(actionVideo=" + this.actionVideo + ", actionAudio=" + this.actionAudio + ", successAudio=" + this.successAudio + ", startTimeMillis=" + this.startTimeMillis + ")";
    }
}
