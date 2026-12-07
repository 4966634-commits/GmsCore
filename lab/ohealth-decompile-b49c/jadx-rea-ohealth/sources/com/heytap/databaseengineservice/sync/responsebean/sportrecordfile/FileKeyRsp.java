package com.heytap.databaseengineservice.sync.responsebean.sportrecordfile;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/sportrecordfile/FileKeyRsp;", "", "<init>", "()V", "encryptKeyEnc", "", "getEncryptKeyEnc", "()Ljava/lang/String;", "setEncryptKeyEnc", "(Ljava/lang/String;)V", "encryptKeyId", "getEncryptKeyId", "setEncryptKeyId", "expireIn", "", "getExpireIn", "()J", "setExpireIn", "(J)V", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class FileKeyRsp {

    @Nullable
    private String encryptKeyEnc;

    @Nullable
    private String encryptKeyId;
    private long expireIn;

    @Nullable
    public final String getEncryptKeyEnc() {
        return this.encryptKeyEnc;
    }

    @Nullable
    public final String getEncryptKeyId() {
        return this.encryptKeyId;
    }

    public final long getExpireIn() {
        return this.expireIn;
    }

    public final void setEncryptKeyEnc(@Nullable String str) {
        this.encryptKeyEnc = str;
    }

    public final void setEncryptKeyId(@Nullable String str) {
        this.encryptKeyId = str;
    }

    public final void setExpireIn(long j) {
        this.expireIn = j;
    }

    @NotNull
    public String toString() {
        return "FileKeyRsp(encryptKeyEnc=" + this.encryptKeyEnc + ", encryptKeyId=" + this.encryptKeyId + ", expireIn=" + this.expireIn + ")";
    }
}
