package com.heytap.health.watchface.business.creation.category.template.install;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014¨\u0006!"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallRecordParams;", "Ljava/io/Serializable;", "packageName", "", "resPath", "previewPath", "configData", "type", "", "isLinkageTemplate", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "getPackageName", "()Ljava/lang/String;", "getResPath", "getPreviewPath", "getConfigData", "getType", "()I", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TemplateInstallRecordParams implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String configData;
    private final boolean isLinkageTemplate;

    @NotNull
    private final String packageName;

    @NotNull
    private final String previewPath;

    @NotNull
    private final String resPath;
    private final int type;

    public TemplateInstallRecordParams(@NotNull String packageName, @NotNull String resPath, @NotNull String previewPath, @NotNull String configData, int i, boolean z) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        Intrinsics.checkNotNullParameter(previewPath, "previewPath");
        Intrinsics.checkNotNullParameter(configData, "configData");
        this.packageName = packageName;
        this.resPath = resPath;
        this.previewPath = previewPath;
        this.configData = configData;
        this.type = i;
        this.isLinkageTemplate = z;
    }

    public static /* synthetic */ TemplateInstallRecordParams copy$default(TemplateInstallRecordParams templateInstallRecordParams, String str, String str2, String str3, String str4, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = templateInstallRecordParams.packageName;
        }
        if ((i2 & 2) != 0) {
            str2 = templateInstallRecordParams.resPath;
        }
        if ((i2 & 4) != 0) {
            str3 = templateInstallRecordParams.previewPath;
        }
        if ((i2 & 8) != 0) {
            str4 = templateInstallRecordParams.configData;
        }
        if ((i2 & 16) != 0) {
            i = templateInstallRecordParams.type;
        }
        if ((i2 & 32) != 0) {
            z = templateInstallRecordParams.isLinkageTemplate;
        }
        int i3 = i;
        boolean z2 = z;
        return templateInstallRecordParams.copy(str, str2, str3, str4, i3, z2);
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

    /* renamed from: component6, reason: from getter */
    public final boolean getIsLinkageTemplate() {
        return this.isLinkageTemplate;
    }

    @NotNull
    public final TemplateInstallRecordParams copy(@NotNull String packageName, @NotNull String resPath, @NotNull String previewPath, @NotNull String configData, int type, boolean isLinkageTemplate) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        Intrinsics.checkNotNullParameter(previewPath, "previewPath");
        Intrinsics.checkNotNullParameter(configData, "configData");
        return new TemplateInstallRecordParams(packageName, resPath, previewPath, configData, type, isLinkageTemplate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateInstallRecordParams)) {
            return false;
        }
        TemplateInstallRecordParams templateInstallRecordParams = (TemplateInstallRecordParams) other;
        return Intrinsics.areEqual(this.packageName, templateInstallRecordParams.packageName) && Intrinsics.areEqual(this.resPath, templateInstallRecordParams.resPath) && Intrinsics.areEqual(this.previewPath, templateInstallRecordParams.previewPath) && Intrinsics.areEqual(this.configData, templateInstallRecordParams.configData) && this.type == templateInstallRecordParams.type && this.isLinkageTemplate == templateInstallRecordParams.isLinkageTemplate;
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
        return (((((((((this.packageName.hashCode() * 31) + this.resPath.hashCode()) * 31) + this.previewPath.hashCode()) * 31) + this.configData.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + Boolean.hashCode(this.isLinkageTemplate);
    }

    public final boolean isLinkageTemplate() {
        return this.isLinkageTemplate;
    }

    @NotNull
    public String toString() {
        return "TemplateInstallRecordParams(packageName=" + this.packageName + ", resPath=" + this.resPath + ", previewPath=" + this.previewPath + ", configData=" + this.configData + ", type=" + this.type + ", isLinkageTemplate=" + this.isLinkageTemplate + ")";
    }

    public /* synthetic */ TemplateInstallRecordParams(String str, String str2, String str3, String str4, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i, (i2 & 32) != 0 ? false : z);
    }
}
