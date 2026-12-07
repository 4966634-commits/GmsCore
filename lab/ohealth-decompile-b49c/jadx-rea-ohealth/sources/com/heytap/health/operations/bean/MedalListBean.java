package com.heytap.health.operations.bean;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class MedalListBean implements Serializable {
    public static final int ACKSTATUS_ACK = 1;
    public static final int ACKSTATUS_NONE = 0;
    public static final int DISPLAY = 1;
    public static final int FLAGAPP = 0;
    public static final int FLAGCLOUD = 1;
    public static final int GETMEDAL = 1;
    public static final int NOGETMEDAL = 0;
    public static final int ONLINE = 1;
    private int ackStatus;
    private String breakRecordContent;
    private int breakRecordTimes;
    private String code;
    private String content;
    private int display;
    private int flag;
    private String grayImageUrl;
    private String imageUrl;
    private String name;
    private int obtainStatus;
    private long obtainTime;
    private long recordDuration;
    private String remark;
    private int sort;
    private int status;
    private String unattainedContent;
    private String videoLoaclUri;
    private String videoUrl;

    public int getAckStatus() {
        return this.ackStatus;
    }

    public long getAcquisitionDate() {
        return this.obtainTime;
    }

    public String getBreakRecordContent() {
        return this.breakRecordContent;
    }

    public int getBreakRecordTimes() {
        return this.breakRecordTimes;
    }

    public String getCode() {
        return this.code;
    }

    public String getContent() {
        return this.content;
    }

    public int getDisplay() {
        return this.display;
    }

    public int getFlag() {
        return this.flag;
    }

    public int getGetResult() {
        return this.obtainStatus;
    }

    public String getGrayImageUrl() {
        return this.grayImageUrl;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getName() {
        return this.name;
    }

    public long getRecordDuration() {
        return this.recordDuration;
    }

    public String getRemark() {
        return this.remark;
    }

    public int getSort() {
        return this.sort;
    }

    public int getStatus() {
        return this.status;
    }

    public String getUnattainedContent() {
        return this.unattainedContent;
    }

    public String getVideoLoaclUri() {
        return this.videoLoaclUri;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public boolean homeNeedRedDot() {
        return getAckStatus() == 0 && getGetResult() == 1;
    }

    public void setAckStatus(int i) {
        this.ackStatus = i;
    }

    public void setAcquisitionDate(long j) {
        this.obtainTime = j;
    }

    public void setBreakRecordContent(String str) {
        this.breakRecordContent = str;
    }

    public void setBreakRecordTimes(int i) {
        this.breakRecordTimes = i;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDisplay(int i) {
        this.display = i;
    }

    public void setFlag(int i) {
        this.flag = i;
    }

    public void setGetResult(int i) {
        this.obtainStatus = i;
        if (i != 1 || this.display == 1) {
            return;
        }
        this.display = 1;
    }

    public void setGrayImageUrl(String str) {
        this.grayImageUrl = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRecordDuration(long j) {
        this.recordDuration = j;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setUnattainedContent(String str) {
        this.unattainedContent = str;
    }

    public void setVideoLoaclUri(String str) {
        this.videoLoaclUri = str;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public String toString() {
        return "MedalListBean{code='" + this.code + "', name='" + this.name + "', imageUrl='" + this.imageUrl + "', grayImageUrl='" + this.grayImageUrl + "', videoUrl='" + this.videoUrl + "', obtainStatus=" + this.obtainStatus + ", obtainTime=" + this.obtainTime + ", unattainedContent='" + this.unattainedContent + "', content='" + this.content + "', breakRecordContent='" + this.breakRecordContent + "', remark='" + this.remark + "', flag=" + this.flag + ", videoLoaclUri='" + this.videoLoaclUri + "', sort=" + this.sort + ", status=" + this.status + ", display=" + this.display + ", ackStatus=" + this.ackStatus + ", breakRecordTimes=" + this.breakRecordTimes + ", recordDuration=" + this.recordDuration + AbstractJsonLexerKt.END_OBJ;
    }
}
