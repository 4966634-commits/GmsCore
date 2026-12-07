package com.heytap.databaseengineservice.sync.responsebean.sportrecordfile;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00101\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR\u001a\u0010(\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR\u001a\u0010+\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010\u001eR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\t¨\u00062"}, d2 = {"Lcom/heytap/databaseengineservice/sync/responsebean/sportrecordfile/SyncFileSportRecordReq;", "", "<init>", "()V", "clientDataId", "", "getClientDataId", "()Ljava/lang/String;", "setClientDataId", "(Ljava/lang/String;)V", "deviceUniqueId", "getDeviceUniqueId", "setDeviceUniqueId", "deviceType", "getDeviceType", "setDeviceType", "startTimestamp", "", "getStartTimestamp", "()J", "setStartTimestamp", "(J)V", "endTimestamp", "getEndTimestamp", "setEndTimestamp", "sportMode", "", "getSportMode", "()I", "setSportMode", "(I)V", "data", "getData", "setData", "metaData", "getMetaData", "setMetaData", "source", "getSource", "setSource", "version", "getVersion", "setVersion", "display", "getDisplay", "setDisplay", "clientFileId", "getClientFileId", "setClientFileId", "toString", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SyncFileSportRecordReq {

    @Nullable
    private String clientDataId;

    @Nullable
    private String clientFileId;

    @Nullable
    private String data;

    @Nullable
    private String deviceType;

    @Nullable
    private String deviceUniqueId;
    private int display;

    @Nullable
    private String metaData;
    private int source;
    private int sportMode;
    private int version;
    private long startTimestamp = 1;
    private long endTimestamp = 1;

    @Nullable
    public final String getClientDataId() {
        return this.clientDataId;
    }

    @Nullable
    public final String getClientFileId() {
        return this.clientFileId;
    }

    @Nullable
    public final String getData() {
        return this.data;
    }

    @Nullable
    public final String getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getDeviceUniqueId() {
        return this.deviceUniqueId;
    }

    public final int getDisplay() {
        return this.display;
    }

    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    @Nullable
    public final String getMetaData() {
        return this.metaData;
    }

    public final int getSource() {
        return this.source;
    }

    public final int getSportMode() {
        return this.sportMode;
    }

    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final int getVersion() {
        return this.version;
    }

    public final void setClientDataId(@Nullable String str) {
        this.clientDataId = str;
    }

    public final void setClientFileId(@Nullable String str) {
        this.clientFileId = str;
    }

    public final void setData(@Nullable String str) {
        this.data = str;
    }

    public final void setDeviceType(@Nullable String str) {
        this.deviceType = str;
    }

    public final void setDeviceUniqueId(@Nullable String str) {
        this.deviceUniqueId = str;
    }

    public final void setDisplay(int i) {
        this.display = i;
    }

    public final void setEndTimestamp(long j) {
        this.endTimestamp = j;
    }

    public final void setMetaData(@Nullable String str) {
        this.metaData = str;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setSportMode(int i) {
        this.sportMode = i;
    }

    public final void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    @NotNull
    public String toString() {
        return "SyncFileSportRecordReq(clientDataId=" + this.clientDataId + ", deviceUniqueId=" + this.deviceUniqueId + ", deviceType=" + this.deviceType + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", sportMode=" + this.sportMode + ", data=" + this.data + ", metaData=" + this.metaData + ", source=" + this.source + ", version=" + this.version + ", display=" + this.display + ", clientFileId=" + this.clientFileId + ")";
    }
}
