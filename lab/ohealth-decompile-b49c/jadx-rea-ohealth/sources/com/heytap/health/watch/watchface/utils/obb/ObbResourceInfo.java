package com.heytap.health.watch.watchface.utils.obb;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watch/watchface/utils/obb/ObbResourceInfo;", "", "fileName", "", "fileUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFileName", "()Ljava/lang/String;", "getFileUrl", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "watchface_common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ObbResourceInfo {

    @SerializedName("fileName")
    @NotNull
    private final String fileName;

    @SerializedName("fileUrl")
    @NotNull
    private final String fileUrl;

    public ObbResourceInfo(@NotNull String fileName, @NotNull String fileUrl) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        this.fileName = fileName;
        this.fileUrl = fileUrl;
    }

    public static /* synthetic */ ObbResourceInfo copy$default(ObbResourceInfo obbResourceInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = obbResourceInfo.fileName;
        }
        if ((i & 2) != 0) {
            str2 = obbResourceInfo.fileUrl;
        }
        return obbResourceInfo.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    @NotNull
    public final ObbResourceInfo copy(@NotNull String fileName, @NotNull String fileUrl) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        return new ObbResourceInfo(fileName, fileUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ObbResourceInfo)) {
            return false;
        }
        ObbResourceInfo obbResourceInfo = (ObbResourceInfo) other;
        return Intrinsics.areEqual(this.fileName, obbResourceInfo.fileName) && Intrinsics.areEqual(this.fileUrl, obbResourceInfo.fileUrl);
    }

    @NotNull
    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    public final String getFileUrl() {
        return this.fileUrl;
    }

    public int hashCode() {
        return (this.fileName.hashCode() * 31) + this.fileUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "ObbResourceInfo(fileName=" + this.fileName + ", fileUrl=" + this.fileUrl + ")";
    }
}
