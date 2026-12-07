package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.DeviceProfile;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.facekit.converter.context.pool.FontPool;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b#\b\u0080\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001cJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001cR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010\u001cR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u00109\u001a\u0004\b-\u0010:R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b1\u0010;\u001a\u0004\b5\u0010<R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b0\u0010?R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b3\u0010@\u001a\u0004\b$\u0010AR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u001b\u0010B\u001a\u0004\b=\u0010C¨\u0006D"}, d2 = {"Lcom/oplus/aiunit/vision/ix6;", "", "Lcom/heytap/facekit/converter/context/DeviceProfile;", "deviceProfile", "Lcom/heytap/facekit/converter/context/EncodingMode;", "encodingMode", "", "packageResourceRoot", "", "styleIndex", "styleNum", "Lcom/oplus/aiunit/vision/npp;", "widgetIndex", "Lcom/oplus/aiunit/vision/l5h;", "rootConfigInput", "Lcom/heytap/facekit/converter/context/pool/FontPool;", "fontPool", "Lcom/oplus/aiunit/vision/npl;", "stringPool", "Lcom/oplus/aiunit/vision/g3a;", "imagePool", "Lcom/oplus/aiunit/vision/te0;", "animationBlobPool", "Lcom/oplus/aiunit/vision/jpp;", "widgetCustomColor", "<init>", "(Lcom/heytap/facekit/converter/context/DeviceProfile;Lcom/heytap/facekit/converter/context/EncodingMode;Ljava/lang/String;IILcom/oplus/aiunit/vision/npp;Lcom/oplus/aiunit/vision/l5h;Lcom/heytap/facekit/converter/context/pool/FontPool;Lcom/oplus/aiunit/vision/npl;Lcom/oplus/aiunit/vision/g3a;Lcom/oplus/aiunit/vision/te0;Lcom/oplus/aiunit/vision/jpp;)V", CmcdData.STREAM_TYPE_LIVE, "()I", "toString", "()Ljava/lang/String;", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/facekit/converter/context/DeviceProfile;", "b", "()Lcom/heytap/facekit/converter/context/DeviceProfile;", "Lcom/heytap/facekit/converter/context/EncodingMode;", "c", "()Lcom/heytap/facekit/converter/context/EncodingMode;", "Ljava/lang/String;", "f", "d", "I", CmcdData.STREAMING_FORMAT_HLS, "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/npp;", "k", "()Lcom/oplus/aiunit/vision/npp;", "g", "Lcom/oplus/aiunit/vision/l5h;", "getRootConfigInput", "()Lcom/oplus/aiunit/vision/l5h;", "Lcom/heytap/facekit/converter/context/pool/FontPool;", "()Lcom/heytap/facekit/converter/context/pool/FontPool;", "Lcom/oplus/aiunit/vision/npl;", "()Lcom/oplus/aiunit/vision/npl;", "j", "Lcom/oplus/aiunit/vision/g3a;", "()Lcom/oplus/aiunit/vision/g3a;", "Lcom/oplus/aiunit/vision/te0;", "()Lcom/oplus/aiunit/vision/te0;", "Lcom/oplus/aiunit/vision/jpp;", "()Lcom/oplus/aiunit/vision/jpp;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ix6, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EncodingContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DeviceProfile deviceProfile;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EncodingMode encodingMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageResourceRoot;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int styleIndex;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int styleNum;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final npp widgetIndex;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final RootConfigInput rootConfigInput;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final FontPool fontPool;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final npl stringPool;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final g3a imagePool;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final te0 animationBlobPool;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final WidgetCustomColorSpec widgetCustomColor;

    public EncodingContext(@NotNull DeviceProfile deviceProfile, @NotNull EncodingMode encodingMode, @NotNull String packageResourceRoot, int i, int i2, @NotNull npp widgetIndex, @NotNull RootConfigInput rootConfigInput, @NotNull FontPool fontPool, @NotNull npl stringPool, @NotNull g3a imagePool, @NotNull te0 animationBlobPool, @Nullable WidgetCustomColorSpec widgetCustomColorSpec) {
        Intrinsics.checkNotNullParameter(deviceProfile, "deviceProfile");
        Intrinsics.checkNotNullParameter(encodingMode, "encodingMode");
        Intrinsics.checkNotNullParameter(packageResourceRoot, "packageResourceRoot");
        Intrinsics.checkNotNullParameter(widgetIndex, "widgetIndex");
        Intrinsics.checkNotNullParameter(rootConfigInput, "rootConfigInput");
        Intrinsics.checkNotNullParameter(fontPool, "fontPool");
        Intrinsics.checkNotNullParameter(stringPool, "stringPool");
        Intrinsics.checkNotNullParameter(imagePool, "imagePool");
        Intrinsics.checkNotNullParameter(animationBlobPool, "animationBlobPool");
        this.deviceProfile = deviceProfile;
        this.encodingMode = encodingMode;
        this.packageResourceRoot = packageResourceRoot;
        this.styleIndex = i;
        this.styleNum = i2;
        this.widgetIndex = widgetIndex;
        this.rootConfigInput = rootConfigInput;
        this.fontPool = fontPool;
        this.stringPool = stringPool;
        this.imagePool = imagePool;
        this.animationBlobPool = animationBlobPool;
        this.widgetCustomColor = widgetCustomColorSpec;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final te0 getAnimationBlobPool() {
        return this.animationBlobPool;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DeviceProfile getDeviceProfile() {
        return this.deviceProfile;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EncodingMode getEncodingMode() {
        return this.encodingMode;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final FontPool getFontPool() {
        return this.fontPool;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final g3a getImagePool() {
        return this.imagePool;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EncodingContext)) {
            return false;
        }
        EncodingContext encodingContext = (EncodingContext) other;
        return this.deviceProfile == encodingContext.deviceProfile && this.encodingMode == encodingContext.encodingMode && Intrinsics.areEqual(this.packageResourceRoot, encodingContext.packageResourceRoot) && this.styleIndex == encodingContext.styleIndex && this.styleNum == encodingContext.styleNum && Intrinsics.areEqual(this.widgetIndex, encodingContext.widgetIndex) && Intrinsics.areEqual(this.rootConfigInput, encodingContext.rootConfigInput) && Intrinsics.areEqual(this.fontPool, encodingContext.fontPool) && Intrinsics.areEqual(this.stringPool, encodingContext.stringPool) && Intrinsics.areEqual(this.imagePool, encodingContext.imagePool) && Intrinsics.areEqual(this.animationBlobPool, encodingContext.animationBlobPool) && Intrinsics.areEqual(this.widgetCustomColor, encodingContext.widgetCustomColor);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPackageResourceRoot() {
        return this.packageResourceRoot;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final npl getStringPool() {
        return this.stringPool;
    }

    /* renamed from: h, reason: from getter */
    public final int getStyleIndex() {
        return this.styleIndex;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.deviceProfile.hashCode() * 31) + this.encodingMode.hashCode()) * 31) + this.packageResourceRoot.hashCode()) * 31) + Integer.hashCode(this.styleIndex)) * 31) + Integer.hashCode(this.styleNum)) * 31) + this.widgetIndex.hashCode()) * 31) + this.rootConfigInput.hashCode()) * 31) + this.fontPool.hashCode()) * 31) + this.stringPool.hashCode()) * 31) + this.imagePool.hashCode()) * 31) + this.animationBlobPool.hashCode()) * 31;
        WidgetCustomColorSpec widgetCustomColorSpec = this.widgetCustomColor;
        return iHashCode + (widgetCustomColorSpec == null ? 0 : widgetCustomColorSpec.hashCode());
    }

    /* renamed from: i, reason: from getter */
    public final int getStyleNum() {
        return this.styleNum;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final WidgetCustomColorSpec getWidgetCustomColor() {
        return this.widgetCustomColor;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final npp getWidgetIndex() {
        return this.widgetIndex;
    }

    public final int l() {
        return this.widgetIndex.a();
    }

    @NotNull
    public String toString() {
        return "EncodingContext(deviceProfile=" + this.deviceProfile + ", encodingMode=" + this.encodingMode + ", packageResourceRoot=" + this.packageResourceRoot + ", styleIndex=" + this.styleIndex + ", styleNum=" + this.styleNum + ", widgetIndex=" + this.widgetIndex + ", rootConfigInput=" + this.rootConfigInput + ", fontPool=" + this.fontPool + ", stringPool=" + this.stringPool + ", imagePool=" + this.imagePool + ", animationBlobPool=" + this.animationBlobPool + ", widgetCustomColor=" + this.widgetCustomColor + ")";
    }

    public /* synthetic */ EncodingContext(DeviceProfile deviceProfile, EncodingMode encodingMode, String str, int i, int i2, npp nppVar, RootConfigInput l5hVar, FontPool fontPool, npl nplVar, g3a g3aVar, te0 te0Var, WidgetCustomColorSpec widgetCustomColorSpec, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(deviceProfile, encodingMode, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 1 : i2, (i3 & 32) != 0 ? new npp(0) : nppVar, (i3 & 64) != 0 ? new RootConfigInput(null, 0, null, 0, null, 31, null) : l5hVar, (i3 & 128) != 0 ? new FontPool() : fontPool, (i3 & 256) != 0 ? new npl() : nplVar, (i3 & 512) != 0 ? new g3a(null, null, null, 7, null) : g3aVar, (i3 & 1024) != 0 ? new te0() : te0Var, (i3 & 2048) != 0 ? null : widgetCustomColorSpec);
    }
}
