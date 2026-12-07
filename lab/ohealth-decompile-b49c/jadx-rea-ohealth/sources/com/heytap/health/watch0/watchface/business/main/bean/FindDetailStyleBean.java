package com.heytap.health.watch0.watchface.business.main.bean;

/* loaded from: classes2.dex */
public class FindDetailStyleBean {
    private boolean mIsPreview;
    private boolean mIsVideo;
    private String mStyleImgUrl;
    private String mVideoUrl;

    public String getStyleImgUrl() {
        return this.mStyleImgUrl;
    }

    public String getVideoUrl() {
        return this.mVideoUrl;
    }

    public boolean isPreview() {
        return this.mIsPreview;
    }

    public boolean isVideo() {
        return this.mIsVideo;
    }

    public void setIsPreview(boolean z) {
        this.mIsPreview = z;
    }

    public void setIsVideo(boolean z) {
        this.mIsVideo = z;
    }

    public void setStyleImgUrl(String str) {
        this.mStyleImgUrl = str;
    }

    public void setVideoUrl(String str) {
        this.mVideoUrl = str;
    }
}
