package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b#\u0010\u0010¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/r6l;", "", "Landroid/graphics/Bitmap;", "mattedBitmap", "", "mattedImagePath", "", "sourceImageWidth", "sourceImageHeight", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "strokeParams", "outputDirPath", "widgetId", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;IILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "Ljava/lang/String;", "c", "I", "e", "d", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "f", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "g", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.r6l, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class StaticStrokeRenderRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap mattedBitmap;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String mattedImagePath;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int sourceImageWidth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int sourceImageHeight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateStrokeParams strokeParams;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String outputDirPath;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String widgetId;

    public StaticStrokeRenderRequest(@NotNull Bitmap mattedBitmap, @Nullable String str, int i, int i2, @NotNull TemplateStrokeParams strokeParams, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(mattedBitmap, "mattedBitmap");
        Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
        this.mattedBitmap = mattedBitmap;
        this.mattedImagePath = str;
        this.sourceImageWidth = i;
        this.sourceImageHeight = i2;
        this.strokeParams = strokeParams;
        this.outputDirPath = str2;
        this.widgetId = str3;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Bitmap getMattedBitmap() {
        return this.mattedBitmap;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getMattedImagePath() {
        return this.mattedImagePath;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getOutputDirPath() {
        return this.outputDirPath;
    }

    /* renamed from: d, reason: from getter */
    public final int getSourceImageHeight() {
        return this.sourceImageHeight;
    }

    /* renamed from: e, reason: from getter */
    public final int getSourceImageWidth() {
        return this.sourceImageWidth;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StaticStrokeRenderRequest)) {
            return false;
        }
        StaticStrokeRenderRequest staticStrokeRenderRequest = (StaticStrokeRenderRequest) other;
        return Intrinsics.areEqual(this.mattedBitmap, staticStrokeRenderRequest.mattedBitmap) && Intrinsics.areEqual(this.mattedImagePath, staticStrokeRenderRequest.mattedImagePath) && this.sourceImageWidth == staticStrokeRenderRequest.sourceImageWidth && this.sourceImageHeight == staticStrokeRenderRequest.sourceImageHeight && Intrinsics.areEqual(this.strokeParams, staticStrokeRenderRequest.strokeParams) && Intrinsics.areEqual(this.outputDirPath, staticStrokeRenderRequest.outputDirPath) && Intrinsics.areEqual(this.widgetId, staticStrokeRenderRequest.widgetId);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TemplateStrokeParams getStrokeParams() {
        return this.strokeParams;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        int iHashCode = this.mattedBitmap.hashCode() * 31;
        String str = this.mattedImagePath;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.sourceImageWidth)) * 31) + Integer.hashCode(this.sourceImageHeight)) * 31) + this.strokeParams.hashCode()) * 31;
        String str2 = this.outputDirPath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.widgetId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StaticStrokeRenderRequest(mattedBitmap=" + this.mattedBitmap + ", mattedImagePath=" + this.mattedImagePath + ", sourceImageWidth=" + this.sourceImageWidth + ", sourceImageHeight=" + this.sourceImageHeight + ", strokeParams=" + this.strokeParams + ", outputDirPath=" + this.outputDirPath + ", widgetId=" + this.widgetId + ")";
    }
}
