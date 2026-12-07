package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.EditMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\\\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b\u001f\u0010$R\u0011\u0010&\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b%\u0010\"¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/bsm;", "", "", "templateId", "configFileName", "packageName", "overrideRootDir", "configData", "", "fromNfcTouch", "Lcom/heytap/health/watchface/business/creation/category/template/preview/EditMode;", "editMode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/heytap/health/watchface/business/creation/category/template/preview/EditMode;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/heytap/health/watchface/business/creation/category/template/preview/EditMode;)Lcom/oplus/aiunit/vision/bsm;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "b", "d", "c", CmcdData.STREAMING_FORMAT_HLS, "g", "e", "f", "Z", "()Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/EditMode;", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/EditMode;", "j", "isReEdit", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.bsm, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateEditSessionContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String templateId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String configFileName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String packageName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String overrideRootDir;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String configData;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean fromNfcTouch;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final EditMode editMode;

    public TemplateEditSessionContext(@NotNull String templateId, @NotNull String configFileName, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z, @NotNull EditMode editMode) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(configFileName, "configFileName");
        Intrinsics.checkNotNullParameter(editMode, "editMode");
        this.templateId = templateId;
        this.configFileName = configFileName;
        this.packageName = str;
        this.overrideRootDir = str2;
        this.configData = str3;
        this.fromNfcTouch = z;
        this.editMode = editMode;
    }

    public static /* synthetic */ TemplateEditSessionContext b(TemplateEditSessionContext templateEditSessionContext, String str, String str2, String str3, String str4, String str5, boolean z, EditMode editMode, int i, Object obj) {
        if ((i & 1) != 0) {
            str = templateEditSessionContext.templateId;
        }
        if ((i & 2) != 0) {
            str2 = templateEditSessionContext.configFileName;
        }
        if ((i & 4) != 0) {
            str3 = templateEditSessionContext.packageName;
        }
        if ((i & 8) != 0) {
            str4 = templateEditSessionContext.overrideRootDir;
        }
        if ((i & 16) != 0) {
            str5 = templateEditSessionContext.configData;
        }
        if ((i & 32) != 0) {
            z = templateEditSessionContext.fromNfcTouch;
        }
        if ((i & 64) != 0) {
            editMode = templateEditSessionContext.editMode;
        }
        boolean z2 = z;
        EditMode editMode2 = editMode;
        String str6 = str5;
        String str7 = str3;
        return templateEditSessionContext.a(str, str2, str7, str4, str6, z2, editMode2);
    }

    @NotNull
    public final TemplateEditSessionContext a(@NotNull String templateId, @NotNull String configFileName, @Nullable String packageName, @Nullable String overrideRootDir, @Nullable String configData, boolean fromNfcTouch, @NotNull EditMode editMode) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(configFileName, "configFileName");
        Intrinsics.checkNotNullParameter(editMode, "editMode");
        return new TemplateEditSessionContext(templateId, configFileName, packageName, overrideRootDir, configData, fromNfcTouch, editMode);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getConfigData() {
        return this.configData;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getConfigFileName() {
        return this.configFileName;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EditMode getEditMode() {
        return this.editMode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateEditSessionContext)) {
            return false;
        }
        TemplateEditSessionContext templateEditSessionContext = (TemplateEditSessionContext) other;
        return Intrinsics.areEqual(this.templateId, templateEditSessionContext.templateId) && Intrinsics.areEqual(this.configFileName, templateEditSessionContext.configFileName) && Intrinsics.areEqual(this.packageName, templateEditSessionContext.packageName) && Intrinsics.areEqual(this.overrideRootDir, templateEditSessionContext.overrideRootDir) && Intrinsics.areEqual(this.configData, templateEditSessionContext.configData) && this.fromNfcTouch == templateEditSessionContext.fromNfcTouch && this.editMode == templateEditSessionContext.editMode;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getFromNfcTouch() {
        return this.fromNfcTouch;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final String getOverrideRootDir() {
        return this.overrideRootDir;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        int iHashCode = ((this.templateId.hashCode() * 31) + this.configFileName.hashCode()) * 31;
        String str = this.packageName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.overrideRootDir;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.configData;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.fromNfcTouch)) * 31) + this.editMode.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    public final boolean j() {
        return this.editMode == EditMode.REEDIT;
    }

    @NotNull
    public String toString() {
        return "TemplateEditSessionContext(templateId=" + this.templateId + ", configFileName=" + this.configFileName + ", packageName=" + this.packageName + ", overrideRootDir=" + this.overrideRootDir + ", configData=" + this.configData + ", fromNfcTouch=" + this.fromNfcTouch + ", editMode=" + this.editMode + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TemplateEditSessionContext(String str, String str2, String str3, String str4, String str5, boolean z, EditMode editMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str3 = (i & 4) != 0 ? null : str3;
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? false : z, (i & 64) != 0 ? (str3 == null || StringsKt.isBlank(str3)) ? EditMode.NEW : EditMode.REEDIT : editMode);
    }
}
