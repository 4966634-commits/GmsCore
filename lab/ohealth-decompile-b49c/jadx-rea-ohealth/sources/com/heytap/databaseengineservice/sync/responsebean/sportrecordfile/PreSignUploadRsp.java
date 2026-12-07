package com.heytap.databaseengineservice.sync.responsebean.sportrecordfile;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\"\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000f¨\u0006#"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/sportrecordfile/PreSignUploadRsp;", "", "<init>", "()V", "bizType", "", "getBizType", "()I", "setBizType", "(I)V", "clientFileId", "", "getClientFileId", "()Ljava/lang/String;", "setClientFileId", "(Ljava/lang/String;)V", "ocsUrl", "getOcsUrl", "setOcsUrl", "expireIn", "", "getExpireIn", "()J", "setExpireIn", "(J)V", "modifiedTimestamp", "getModifiedTimestamp", "setModifiedTimestamp", "cloudFileName", "getCloudFileName", "setCloudFileName", "downFileUrl", "getDownFileUrl", "setDownFileUrl", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PreSignUploadRsp {
    private int bizType = 5;

    @Nullable
    private String clientFileId;

    @Nullable
    private String cloudFileName;

    @Nullable
    private String downFileUrl;
    private long expireIn;
    private long modifiedTimestamp;

    @Nullable
    private String ocsUrl;

    public final int getBizType() {
        return this.bizType;
    }

    @Nullable
    public final String getClientFileId() {
        return this.clientFileId;
    }

    @Nullable
    public final String getCloudFileName() {
        return this.cloudFileName;
    }

    @Nullable
    public final String getDownFileUrl() {
        return this.downFileUrl;
    }

    public final long getExpireIn() {
        return this.expireIn;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    @Nullable
    public final String getOcsUrl() {
        return this.ocsUrl;
    }

    public final void setBizType(int i) {
        this.bizType = i;
    }

    public final void setClientFileId(@Nullable String str) {
        this.clientFileId = str;
    }

    public final void setCloudFileName(@Nullable String str) {
        this.cloudFileName = str;
    }

    public final void setDownFileUrl(@Nullable String str) {
        this.downFileUrl = str;
    }

    public final void setExpireIn(long j) {
        this.expireIn = j;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setOcsUrl(@Nullable String str) {
        this.ocsUrl = str;
    }

    @NotNull
    public String toString() {
        return "PreSignUploadRsp(bizType=" + this.bizType + ", clientFileId=" + this.clientFileId + ", ocsUrl=" + this.ocsUrl + ", expireIn=" + this.expireIn + ", modifiedTimestamp=" + this.modifiedTimestamp + ", cloudFileName=" + this.cloudFileName + ", downFileUrl=" + this.downFileUrl + ")";
    }
}
