package com.oplus.aiunit.livephotomatting.request;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.od1;
import java.util.List;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class LivephotoMattingRequest extends od1 {

    @Nullable
    private String bucketName;

    @Nullable
    private Integer coverFrameIndex;

    @Nullable
    private String coverObjId;

    @Nullable
    private String coverUri;

    @Nullable
    private List<String> imageBackUriList;

    @Nullable
    private String maskType;

    @Nullable
    private String maskUri;

    @Nullable
    private String sessionId;

    @Nullable
    private String srcType;

    @Nullable
    private String videoBackUri;

    @Nullable
    private String videoBucketName;

    @Nullable
    private String videoObjId;

    @Nullable
    private String videoUri;

    @Nullable
    public final String getBucketName() {
        return this.bucketName;
    }

    @Nullable
    public final Integer getCoverFrameIndex() {
        return this.coverFrameIndex;
    }

    @Nullable
    public final String getCoverObjId() {
        return this.coverObjId;
    }

    @Nullable
    public final String getCoverUri() {
        return this.coverUri;
    }

    @Nullable
    public final List<String> getImageBackUriList() {
        return this.imageBackUriList;
    }

    @Nullable
    public final String getMaskType() {
        return this.maskType;
    }

    @Nullable
    public final String getMaskUri() {
        return this.maskUri;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    public final String getSrcType() {
        return this.srcType;
    }

    @Nullable
    public final String getVideoBackUri() {
        return this.videoBackUri;
    }

    @Nullable
    public final String getVideoBucketName() {
        return this.videoBucketName;
    }

    @Nullable
    public final String getVideoObjId() {
        return this.videoObjId;
    }

    @Nullable
    public final String getVideoUri() {
        return this.videoUri;
    }

    public final void setBucketName(@Nullable String str) {
        this.bucketName = str;
    }

    public final void setCoverFrameIndex(@Nullable Integer num) {
        this.coverFrameIndex = num;
    }

    public final void setCoverObjId(@Nullable String str) {
        this.coverObjId = str;
    }

    public final void setCoverUri(@Nullable String str) {
        this.coverUri = str;
    }

    public final void setImageBackUriList(@Nullable List<String> list) {
        this.imageBackUriList = list;
    }

    public final void setMaskType(@Nullable String str) {
        this.maskType = str;
    }

    public final void setMaskUri(@Nullable String str) {
        this.maskUri = str;
    }

    public final void setSessionId(@Nullable String str) {
        this.sessionId = str;
    }

    public final void setSrcType(@Nullable String str) {
        this.srcType = str;
    }

    public final void setVideoBackUri(@Nullable String str) {
        this.videoBackUri = str;
    }

    public final void setVideoBucketName(@Nullable String str) {
        this.videoBucketName = str;
    }

    public final void setVideoObjId(@Nullable String str) {
        this.videoObjId = str;
    }

    public final void setVideoUri(@Nullable String str) {
        this.videoUri = str;
    }
}
