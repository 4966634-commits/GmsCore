package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateExportMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B¾\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012)\b\u0002\u0010\u0010\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010 R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b)\u0010 R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010 R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010 R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b0\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R8\u0010\u0010\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b(\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b*\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b6\u0010;\u001a\u0004\b1\u0010<R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010'\u001a\u0004\b&\u0010 R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b-\u0010>\u001a\u0004\b.\u0010?R\u0017\u0010\u0018\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b/\u0010>\u001a\u0004\b@\u0010?R\u0017\u0010\u0019\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b@\u0010>\u001a\u0004\b+\u0010?R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b,\u0010CR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u0010'\u001a\u0004\b=\u0010 ¨\u0006E"}, d2 = {"Lcom/oplus/aiunit/vision/cm0;", "", "", "pkgName", "previewFilePath", "editFilePath", "templateRootDirPath", "templateTempDirPath", "outputDirPath", "Lcom/oplus/aiunit/vision/uqa;", "watchFaceName", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "dataSourceId", "", "providerIdResolver", "Lcom/oplus/aiunit/vision/iae;", "patch", "Lcom/oplus/aiunit/vision/kym;", "packEditorProvider", "configFileName", "", "mirrorCoverToImageRoot", "wristFreeScreenOn", "excludeLanguageWatchFaceNameJson", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "exportMode", "targetDeviceMac", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/uqa;Lkotlin/jvm/functions/Function1;Lcom/oplus/aiunit/vision/iae;Lcom/oplus/aiunit/vision/kym;Ljava/lang/String;ZZZLcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "b", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", "d", CmcdData.STREAM_TYPE_LIVE, "e", CmcdData.OBJECT_TYPE_MANIFEST, "f", "g", "Lcom/oplus/aiunit/vision/uqa;", "getWatchFaceName", "()Lcom/oplus/aiunit/vision/uqa;", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "Lcom/oplus/aiunit/vision/iae;", "getPatch", "()Lcom/oplus/aiunit/vision/iae;", "Lcom/oplus/aiunit/vision/kym;", "()Lcom/oplus/aiunit/vision/kym;", "k", "Z", "()Z", "n", "o", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", TtmlNode.TAG_P, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.cm0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ApplyEnv {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pkgName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String previewFilePath;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String editFilePath;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String templateRootDirPath;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String templateTempDirPath;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String outputDirPath;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final LangDesc watchFaceName;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Function1<String, Integer> providerIdResolver;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Patch patch;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final kym packEditorProvider;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String configFileName;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean mirrorCoverToImageRoot;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean wristFreeScreenOn;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean excludeLanguageWatchFaceNameJson;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateExportMode exportMode;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @Nullable
    public final String targetDeviceMac;

    /* JADX WARN: Multi-variable type inference failed */
    public ApplyEnv(@NotNull String pkgName, @NotNull String previewFilePath, @NotNull String editFilePath, @NotNull String templateRootDirPath, @NotNull String templateTempDirPath, @NotNull String outputDirPath, @NotNull LangDesc watchFaceName, @Nullable Function1<? super String, Integer> function1, @NotNull Patch patch, @Nullable kym kymVar, @NotNull String configFileName, boolean z, boolean z2, boolean z3, @NotNull TemplateExportMode exportMode, @Nullable String str) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(previewFilePath, "previewFilePath");
        Intrinsics.checkNotNullParameter(editFilePath, "editFilePath");
        Intrinsics.checkNotNullParameter(templateRootDirPath, "templateRootDirPath");
        Intrinsics.checkNotNullParameter(templateTempDirPath, "templateTempDirPath");
        Intrinsics.checkNotNullParameter(outputDirPath, "outputDirPath");
        Intrinsics.checkNotNullParameter(watchFaceName, "watchFaceName");
        Intrinsics.checkNotNullParameter(patch, "patch");
        Intrinsics.checkNotNullParameter(configFileName, "configFileName");
        Intrinsics.checkNotNullParameter(exportMode, "exportMode");
        this.pkgName = pkgName;
        this.previewFilePath = previewFilePath;
        this.editFilePath = editFilePath;
        this.templateRootDirPath = templateRootDirPath;
        this.templateTempDirPath = templateTempDirPath;
        this.outputDirPath = outputDirPath;
        this.watchFaceName = watchFaceName;
        this.providerIdResolver = function1;
        this.patch = patch;
        this.packEditorProvider = kymVar;
        this.configFileName = configFileName;
        this.mirrorCoverToImageRoot = z;
        this.wristFreeScreenOn = z2;
        this.excludeLanguageWatchFaceNameJson = z3;
        this.exportMode = exportMode;
        this.targetDeviceMac = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getConfigFileName() {
        return this.configFileName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEditFilePath() {
        return this.editFilePath;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getExcludeLanguageWatchFaceNameJson() {
        return this.excludeLanguageWatchFaceNameJson;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TemplateExportMode getExportMode() {
        return this.exportMode;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getMirrorCoverToImageRoot() {
        return this.mirrorCoverToImageRoot;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyEnv)) {
            return false;
        }
        ApplyEnv applyEnv = (ApplyEnv) other;
        return Intrinsics.areEqual(this.pkgName, applyEnv.pkgName) && Intrinsics.areEqual(this.previewFilePath, applyEnv.previewFilePath) && Intrinsics.areEqual(this.editFilePath, applyEnv.editFilePath) && Intrinsics.areEqual(this.templateRootDirPath, applyEnv.templateRootDirPath) && Intrinsics.areEqual(this.templateTempDirPath, applyEnv.templateTempDirPath) && Intrinsics.areEqual(this.outputDirPath, applyEnv.outputDirPath) && Intrinsics.areEqual(this.watchFaceName, applyEnv.watchFaceName) && Intrinsics.areEqual(this.providerIdResolver, applyEnv.providerIdResolver) && Intrinsics.areEqual(this.patch, applyEnv.patch) && Intrinsics.areEqual(this.packEditorProvider, applyEnv.packEditorProvider) && Intrinsics.areEqual(this.configFileName, applyEnv.configFileName) && this.mirrorCoverToImageRoot == applyEnv.mirrorCoverToImageRoot && this.wristFreeScreenOn == applyEnv.wristFreeScreenOn && this.excludeLanguageWatchFaceNameJson == applyEnv.excludeLanguageWatchFaceNameJson && this.exportMode == applyEnv.exportMode && Intrinsics.areEqual(this.targetDeviceMac, applyEnv.targetDeviceMac);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getOutputDirPath() {
        return this.outputDirPath;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final kym getPackEditorProvider() {
        return this.packEditorProvider;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getPkgName() {
        return this.pkgName;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.pkgName.hashCode() * 31) + this.previewFilePath.hashCode()) * 31) + this.editFilePath.hashCode()) * 31) + this.templateRootDirPath.hashCode()) * 31) + this.templateTempDirPath.hashCode()) * 31) + this.outputDirPath.hashCode()) * 31) + this.watchFaceName.hashCode()) * 31;
        Function1<String, Integer> function1 = this.providerIdResolver;
        int iHashCode2 = (((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + this.patch.hashCode()) * 31;
        kym kymVar = this.packEditorProvider;
        int iHashCode3 = (((((((((((iHashCode2 + (kymVar == null ? 0 : kymVar.hashCode())) * 31) + this.configFileName.hashCode()) * 31) + Boolean.hashCode(this.mirrorCoverToImageRoot)) * 31) + Boolean.hashCode(this.wristFreeScreenOn)) * 31) + Boolean.hashCode(this.excludeLanguageWatchFaceNameJson)) * 31) + this.exportMode.hashCode()) * 31;
        String str = this.targetDeviceMac;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getPreviewFilePath() {
        return this.previewFilePath;
    }

    @Nullable
    public final Function1<String, Integer> j() {
        return this.providerIdResolver;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final String getTargetDeviceMac() {
        return this.targetDeviceMac;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getTemplateRootDirPath() {
        return this.templateRootDirPath;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getTemplateTempDirPath() {
        return this.templateTempDirPath;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getWristFreeScreenOn() {
        return this.wristFreeScreenOn;
    }

    @NotNull
    public String toString() {
        return "ApplyEnv(pkgName=" + this.pkgName + ", previewFilePath=" + this.previewFilePath + ", editFilePath=" + this.editFilePath + ", templateRootDirPath=" + this.templateRootDirPath + ", templateTempDirPath=" + this.templateTempDirPath + ", outputDirPath=" + this.outputDirPath + ", watchFaceName=" + this.watchFaceName + ", providerIdResolver=" + this.providerIdResolver + ", patch=" + this.patch + ", packEditorProvider=" + this.packEditorProvider + ", configFileName=" + this.configFileName + ", mirrorCoverToImageRoot=" + this.mirrorCoverToImageRoot + ", wristFreeScreenOn=" + this.wristFreeScreenOn + ", excludeLanguageWatchFaceNameJson=" + this.excludeLanguageWatchFaceNameJson + ", exportMode=" + this.exportMode + ", targetDeviceMac=" + this.targetDeviceMac + ")";
    }

    public /* synthetic */ ApplyEnv(String str, String str2, String str3, String str4, String str5, String str6, LangDesc langDesc, Function1 function1, Patch patch, kym kymVar, String str7, boolean z, boolean z2, boolean z3, TemplateExportMode templateExportMode, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, langDesc, (i & 128) != 0 ? null : function1, (i & 256) != 0 ? Patch.INSTANCE.a() : patch, (i & 512) != 0 ? null : kymVar, (i & 1024) != 0 ? "template.json" : str7, (i & 2048) != 0 ? true : z, (i & 4096) != 0 ? false : z2, (i & 8192) != 0 ? false : z3, (i & 16384) != 0 ? TemplateExportMode.APPLY : templateExportMode, (i & 32768) != 0 ? null : str8);
    }
}
