package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/tsc;", "", "", "outResPath", "packageName", "wfUniqueId", "wfVersion", "previewPath", "", Constant.FILE_SIZE, "Lcom/oplus/aiunit/vision/oca;", "installTaskEventHandler", "deepLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/oplus/aiunit/vision/oca;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "d", "b", "e", "c", "g", CmcdData.STREAMING_FORMAT_HLS, "f", "I", "Lcom/oplus/aiunit/vision/oca;", "()Lcom/oplus/aiunit/vision/oca;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.tsc, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class NfcPackResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String outResPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String wfUniqueId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String wfVersion;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String previewPath;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int fileSize;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final oca installTaskEventHandler;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deepLink;

    public NfcPackResult(@NotNull String outResPath, @NotNull String packageName, @NotNull String wfUniqueId, @NotNull String wfVersion, @NotNull String previewPath, int i, @NotNull oca installTaskEventHandler, @NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(outResPath, "outResPath");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(wfUniqueId, "wfUniqueId");
        Intrinsics.checkNotNullParameter(wfVersion, "wfVersion");
        Intrinsics.checkNotNullParameter(previewPath, "previewPath");
        Intrinsics.checkNotNullParameter(installTaskEventHandler, "installTaskEventHandler");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        this.outResPath = outResPath;
        this.packageName = packageName;
        this.wfUniqueId = wfUniqueId;
        this.wfVersion = wfVersion;
        this.previewPath = previewPath;
        this.fileSize = i;
        this.installTaskEventHandler = installTaskEventHandler;
        this.deepLink = deepLink;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    /* renamed from: b, reason: from getter */
    public final int getFileSize() {
        return this.fileSize;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final oca getInstallTaskEventHandler() {
        return this.installTaskEventHandler;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getOutResPath() {
        return this.outResPath;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NfcPackResult)) {
            return false;
        }
        NfcPackResult nfcPackResult = (NfcPackResult) other;
        return Intrinsics.areEqual(this.outResPath, nfcPackResult.outResPath) && Intrinsics.areEqual(this.packageName, nfcPackResult.packageName) && Intrinsics.areEqual(this.wfUniqueId, nfcPackResult.wfUniqueId) && Intrinsics.areEqual(this.wfVersion, nfcPackResult.wfVersion) && Intrinsics.areEqual(this.previewPath, nfcPackResult.previewPath) && this.fileSize == nfcPackResult.fileSize && Intrinsics.areEqual(this.installTaskEventHandler, nfcPackResult.installTaskEventHandler) && Intrinsics.areEqual(this.deepLink, nfcPackResult.deepLink);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPreviewPath() {
        return this.previewPath;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getWfUniqueId() {
        return this.wfUniqueId;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getWfVersion() {
        return this.wfVersion;
    }

    public int hashCode() {
        return (((((((((((((this.outResPath.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.wfUniqueId.hashCode()) * 31) + this.wfVersion.hashCode()) * 31) + this.previewPath.hashCode()) * 31) + Integer.hashCode(this.fileSize)) * 31) + this.installTaskEventHandler.hashCode()) * 31) + this.deepLink.hashCode();
    }

    @NotNull
    public String toString() {
        return "NfcPackResult(outResPath=" + this.outResPath + ", packageName=" + this.packageName + ", wfUniqueId=" + this.wfUniqueId + ", wfVersion=" + this.wfVersion + ", previewPath=" + this.previewPath + ", fileSize=" + this.fileSize + ", installTaskEventHandler=" + this.installTaskEventHandler + ", deepLink=" + this.deepLink + ")";
    }
}
