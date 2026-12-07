package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001f\u0010(R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u0018R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b9\u0010\u0018R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u0010\u0018R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b8\u0006¢\u0006\f\n\u0004\b<\u0010*\u001a\u0004\b=\u0010,¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/o3e;", "", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/x2n;", "state", "Lcom/oplus/aiunit/vision/cm0;", "env", "", "", "srcArray", "firstFrameArray", "fgFrameArray", "", "", "complicationMap", "timeStyleAssetsRelDir", "fontAssetRel", "weightAssetRel", "Lcom/oplus/aiunit/vision/l7n;", "textOverrides", "<init>", "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Lcom/oplus/aiunit/vision/cm0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/qnm;", "getTemplate", "()Lcom/oplus/aiunit/vision/qnm;", "b", "Lcom/oplus/aiunit/vision/x2n;", "()Lcom/oplus/aiunit/vision/x2n;", "c", "Lcom/oplus/aiunit/vision/cm0;", "()Lcom/oplus/aiunit/vision/cm0;", "d", "Ljava/util/List;", "getSrcArray", "()Ljava/util/List;", "e", "getFirstFrameArray", "f", "getFgFrameArray", "g", "Ljava/util/Map;", "getComplicationMap", "()Ljava/util/Map;", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/String;", "getTimeStyleAssetsRelDir", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getFontAssetRel", "j", "getWeightAssetRel", "k", "getTextOverrides", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.o3e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PackContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final qnm template;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateUiState state;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ApplyEnv env;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> srcArray;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> firstFrameArray;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> fgFrameArray;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<Integer, Integer> complicationMap;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String timeStyleAssetsRelDir;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fontAssetRel;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String weightAssetRel;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TextOverride> textOverrides;

    public PackContext(@NotNull qnm template, @NotNull TemplateUiState state, @NotNull ApplyEnv env, @NotNull List<String> srcArray, @NotNull List<String> firstFrameArray, @NotNull List<String> fgFrameArray, @NotNull Map<Integer, Integer> complicationMap, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull List<TextOverride> textOverrides) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(srcArray, "srcArray");
        Intrinsics.checkNotNullParameter(firstFrameArray, "firstFrameArray");
        Intrinsics.checkNotNullParameter(fgFrameArray, "fgFrameArray");
        Intrinsics.checkNotNullParameter(complicationMap, "complicationMap");
        Intrinsics.checkNotNullParameter(textOverrides, "textOverrides");
        this.template = template;
        this.state = state;
        this.env = env;
        this.srcArray = srcArray;
        this.firstFrameArray = firstFrameArray;
        this.fgFrameArray = fgFrameArray;
        this.complicationMap = complicationMap;
        this.timeStyleAssetsRelDir = str;
        this.fontAssetRel = str2;
        this.weightAssetRel = str3;
        this.textOverrides = textOverrides;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ApplyEnv getEnv() {
        return this.env;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TemplateUiState getState() {
        return this.state;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackContext)) {
            return false;
        }
        PackContext packContext = (PackContext) other;
        return Intrinsics.areEqual(this.template, packContext.template) && Intrinsics.areEqual(this.state, packContext.state) && Intrinsics.areEqual(this.env, packContext.env) && Intrinsics.areEqual(this.srcArray, packContext.srcArray) && Intrinsics.areEqual(this.firstFrameArray, packContext.firstFrameArray) && Intrinsics.areEqual(this.fgFrameArray, packContext.fgFrameArray) && Intrinsics.areEqual(this.complicationMap, packContext.complicationMap) && Intrinsics.areEqual(this.timeStyleAssetsRelDir, packContext.timeStyleAssetsRelDir) && Intrinsics.areEqual(this.fontAssetRel, packContext.fontAssetRel) && Intrinsics.areEqual(this.weightAssetRel, packContext.weightAssetRel) && Intrinsics.areEqual(this.textOverrides, packContext.textOverrides);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.template.hashCode() * 31) + this.state.hashCode()) * 31) + this.env.hashCode()) * 31) + this.srcArray.hashCode()) * 31) + this.firstFrameArray.hashCode()) * 31) + this.fgFrameArray.hashCode()) * 31) + this.complicationMap.hashCode()) * 31;
        String str = this.timeStyleAssetsRelDir;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fontAssetRel;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.weightAssetRel;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.textOverrides.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackContext(template=" + this.template + ", state=" + this.state + ", env=" + this.env + ", srcArray=" + this.srcArray + ", firstFrameArray=" + this.firstFrameArray + ", fgFrameArray=" + this.fgFrameArray + ", complicationMap=" + this.complicationMap + ", timeStyleAssetsRelDir=" + this.timeStyleAssetsRelDir + ", fontAssetRel=" + this.fontAssetRel + ", weightAssetRel=" + this.weightAssetRel + ", textOverrides=" + this.textOverrides + ")";
    }
}
