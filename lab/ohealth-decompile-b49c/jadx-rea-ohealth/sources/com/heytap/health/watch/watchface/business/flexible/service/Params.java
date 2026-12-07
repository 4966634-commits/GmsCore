package com.heytap.health.watch.watchface.business.flexible.service;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0019\u001a\u00020\u0003H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J;\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleRecordParams;", "Ljava/io/Serializable;", "packageName", "", "resPath", "previewPath", "configData", "type", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getPackageName", "()Ljava/lang/String;", "setPackageName", "(Ljava/lang/String;)V", "getResPath", "setResPath", "getPreviewPath", "setPreviewPath", "getConfigData", "setConfigData", "getType", "()I", "setType", "(I)V", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watch.watchface.business.flexible.service.FlexibleRecordParams, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class Params implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private String configData;

    @NotNull
    private String packageName;

    @NotNull
    private String previewPath;

    @NotNull
    private String resPath;
    private int type;

    public Params(@NotNull String packageName, @NotNull String resPath, @NotNull String previewPath, @NotNull String configData, int i) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        Intrinsics.checkNotNullParameter(previewPath, "previewPath");
        Intrinsics.checkNotNullParameter(configData, "configData");
        this.packageName = packageName;
        this.resPath = resPath;
        this.previewPath = previewPath;
        this.configData = configData;
        this.type = i;
    }

    public static /* synthetic */ Params copy$default(Params params, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = params.packageName;
        }
        if ((i2 & 2) != 0) {
            str2 = params.resPath;
        }
        if ((i2 & 4) != 0) {
            str3 = params.previewPath;
        }
        if ((i2 & 8) != 0) {
            str4 = params.configData;
        }
        if ((i2 & 16) != 0) {
            i = params.type;
        }
        int i3 = i;
        String str5 = str3;
        return params.copy(str, str2, str5, str4, i3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getResPath() {
        return this.resPath;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPreviewPath() {
        return this.previewPath;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getConfigData() {
        return this.configData;
    }

    /* renamed from: component5, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    public final Params copy(@NotNull String packageName, @NotNull String resPath, @NotNull String previewPath, @NotNull String configData, int type) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        Intrinsics.checkNotNullParameter(previewPath, "previewPath");
        Intrinsics.checkNotNullParameter(configData, "configData");
        return new Params(packageName, resPath, previewPath, configData, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Params)) {
            return false;
        }
        Params params = (Params) other;
        return Intrinsics.areEqual(this.packageName, params.packageName) && Intrinsics.areEqual(this.resPath, params.resPath) && Intrinsics.areEqual(this.previewPath, params.previewPath) && Intrinsics.areEqual(this.configData, params.configData) && this.type == params.type;
    }

    @NotNull
    public final String getConfigData() {
        return this.configData;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    public final String getPreviewPath() {
        return this.previewPath;
    }

    @NotNull
    public final String getResPath() {
        return this.resPath;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((this.packageName.hashCode() * 31) + this.resPath.hashCode()) * 31) + this.previewPath.hashCode()) * 31) + this.configData.hashCode()) * 31) + Integer.hashCode(this.type);
    }

    public final void setConfigData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.configData = str;
    }

    public final void setPackageName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageName = str;
    }

    public final void setPreviewPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previewPath = str;
    }

    public final void setResPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resPath = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @NotNull
    public String toString() {
        return "Params(packageName='" + this.packageName + "', resPath='" + this.resPath + "', previewPath='" + this.previewPath + "', configData='" + this.configData + "')";
    }
}
