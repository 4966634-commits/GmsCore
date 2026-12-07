package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.bean;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomSettingBean;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/bean/VideoSettingBean;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/base/custom/WatchFaceCustomSettingBean;", "<init>", "()V", "", "videoPath", "Ljava/lang/String;", "getVideoPath", "()Ljava/lang/String;", "setVideoPath", "(Ljava/lang/String;)V", "", "playType", "I", "getPlayType", "()I", "setPlayType", "(I)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoSettingBean extends WatchFaceCustomSettingBean {
    public static final int REPEAT_TYPE_CYCLE = 1;
    public static final int REPEAT_TYPE_ONCE = 0;
    private int playType;

    @Nullable
    private String videoPath;
    public static final int $stable = 8;

    public final int getPlayType() {
        return this.playType;
    }

    @Nullable
    public final String getVideoPath() {
        return this.videoPath;
    }

    public final void setPlayType(int i) {
        this.playType = i;
    }

    public final void setVideoPath(@Nullable String str) {
        this.videoPath = str;
    }
}
