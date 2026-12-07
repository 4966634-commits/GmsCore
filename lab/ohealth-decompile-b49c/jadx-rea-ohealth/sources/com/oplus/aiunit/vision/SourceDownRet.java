package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/cuj;", "", "", "isDataValid", "", "tempConfigFile", "Lcom/oplus/aiunit/vision/hr3;", "updateConfig", "<init>", "(ZLjava/lang/String;Lcom/oplus/aiunit/vision/hr3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "Ljava/lang/String;", "Lcom/oplus/aiunit/vision/hr3;", "()Lcom/oplus/aiunit/vision/hr3;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.cuj, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class SourceDownRet {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isDataValid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String tempConfigFile;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final ConfigData updateConfig;

    public SourceDownRet() {
        this(false, null, null, 7, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getTempConfigFile() {
        return this.tempConfigFile;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final ConfigData getUpdateConfig() {
        return this.updateConfig;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceDownRet)) {
            return false;
        }
        SourceDownRet sourceDownRet = (SourceDownRet) other;
        return this.isDataValid == sourceDownRet.isDataValid && Intrinsics.areEqual(this.tempConfigFile, sourceDownRet.tempConfigFile) && Intrinsics.areEqual(this.updateConfig, sourceDownRet.updateConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.isDataValid;
        ?? r02 = z;
        if (z) {
            r02 = 1;
        }
        int i = r02 * 31;
        String str = this.tempConfigFile;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        ConfigData configData = this.updateConfig;
        return iHashCode + (configData != null ? configData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SourceDownRet(isDataValid=" + this.isDataValid + ", tempConfigFile=" + this.tempConfigFile + ", updateConfig=" + this.updateConfig + ")";
    }

    public SourceDownRet(boolean z, @Nullable String str, @Nullable ConfigData configData) {
        this.isDataValid = z;
        this.tempConfigFile = str;
        this.updateConfig = configData;
    }

    public /* synthetic */ SourceDownRet(boolean z, String str, ConfigData configData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : configData);
    }
}
