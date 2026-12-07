package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.FaceQuadrant;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model.TimeSide;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0001\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\"\u001a\u0004\b-\u0010$R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b)\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b'\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b/\u00104R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b.\u00107R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u00108\u001a\u0004\b;\u0010:R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u00108\u001a\u0004\b5\u0010:R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u00108\u001a\u0004\b2\u0010:¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/phj;", "", "", "scale", "offsetX", "offsetY", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "timeSide", "displayW", "displayH", "Landroid/graphics/RectF;", "displayAreaRect", "Landroid/graphics/Rect;", "faceRect", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/FaceQuadrant;", "faceQuadrant", "subjectCenterX", "subjectCenterY", "minScale", "maxScale", "<init>", "(FFFLcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;FFLandroid/graphics/RectF;Landroid/graphics/Rect;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/FaceQuadrant;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFFLcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;FFLandroid/graphics/RectF;Landroid/graphics/Rect;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/FaceQuadrant;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Lcom/oplus/aiunit/vision/phj;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", UserInfo.SEX_FEMALE, CmcdData.STREAM_TYPE_LIVE, "()F", "b", "j", "c", "k", "d", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "o", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/TimeSide;", "e", "f", "g", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", CmcdData.STREAMING_FORMAT_HLS, "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/FaceQuadrant;", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/FaceQuadrant;", "Ljava/lang/Float;", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/Float;", "n", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.phj, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SmartTransform {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float scale;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float offsetX;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float offsetY;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeSide timeSide;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float displayW;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float displayH;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final RectF displayAreaRect;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Rect faceRect;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final FaceQuadrant faceQuadrant;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float subjectCenterX;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float subjectCenterY;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float minScale;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float maxScale;

    public SmartTransform(float f, float f2, float f3, @NotNull TimeSide timeSide, float f4, float f5, @Nullable RectF rectF, @Nullable Rect rect, @Nullable FaceQuadrant faceQuadrant, @Nullable Float f6, @Nullable Float f7, @Nullable Float f8, @Nullable Float f9) {
        Intrinsics.checkNotNullParameter(timeSide, "timeSide");
        this.scale = f;
        this.offsetX = f2;
        this.offsetY = f3;
        this.timeSide = timeSide;
        this.displayW = f4;
        this.displayH = f5;
        this.displayAreaRect = rectF;
        this.faceRect = rect;
        this.faceQuadrant = faceQuadrant;
        this.subjectCenterX = f6;
        this.subjectCenterY = f7;
        this.minScale = f8;
        this.maxScale = f9;
    }

    public static /* synthetic */ SmartTransform b(SmartTransform smartTransform, float f, float f2, float f3, TimeSide timeSide, float f4, float f5, RectF rectF, Rect rect, FaceQuadrant faceQuadrant, Float f6, Float f7, Float f8, Float f9, int i, Object obj) {
        if ((i & 1) != 0) {
            f = smartTransform.scale;
        }
        return smartTransform.a(f, (i & 2) != 0 ? smartTransform.offsetX : f2, (i & 4) != 0 ? smartTransform.offsetY : f3, (i & 8) != 0 ? smartTransform.timeSide : timeSide, (i & 16) != 0 ? smartTransform.displayW : f4, (i & 32) != 0 ? smartTransform.displayH : f5, (i & 64) != 0 ? smartTransform.displayAreaRect : rectF, (i & 128) != 0 ? smartTransform.faceRect : rect, (i & 256) != 0 ? smartTransform.faceQuadrant : faceQuadrant, (i & 512) != 0 ? smartTransform.subjectCenterX : f6, (i & 1024) != 0 ? smartTransform.subjectCenterY : f7, (i & 2048) != 0 ? smartTransform.minScale : f8, (i & 4096) != 0 ? smartTransform.maxScale : f9);
    }

    @NotNull
    public final SmartTransform a(float scale, float offsetX, float offsetY, @NotNull TimeSide timeSide, float displayW, float displayH, @Nullable RectF displayAreaRect, @Nullable Rect faceRect, @Nullable FaceQuadrant faceQuadrant, @Nullable Float subjectCenterX, @Nullable Float subjectCenterY, @Nullable Float minScale, @Nullable Float maxScale) {
        Intrinsics.checkNotNullParameter(timeSide, "timeSide");
        return new SmartTransform(scale, offsetX, offsetY, timeSide, displayW, displayH, displayAreaRect, faceRect, faceQuadrant, subjectCenterX, subjectCenterY, minScale, maxScale);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final RectF getDisplayAreaRect() {
        return this.displayAreaRect;
    }

    /* renamed from: d, reason: from getter */
    public final float getDisplayH() {
        return this.displayH;
    }

    /* renamed from: e, reason: from getter */
    public final float getDisplayW() {
        return this.displayW;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartTransform)) {
            return false;
        }
        SmartTransform smartTransform = (SmartTransform) other;
        return Float.compare(this.scale, smartTransform.scale) == 0 && Float.compare(this.offsetX, smartTransform.offsetX) == 0 && Float.compare(this.offsetY, smartTransform.offsetY) == 0 && this.timeSide == smartTransform.timeSide && Float.compare(this.displayW, smartTransform.displayW) == 0 && Float.compare(this.displayH, smartTransform.displayH) == 0 && Intrinsics.areEqual(this.displayAreaRect, smartTransform.displayAreaRect) && Intrinsics.areEqual(this.faceRect, smartTransform.faceRect) && this.faceQuadrant == smartTransform.faceQuadrant && Intrinsics.areEqual((Object) this.subjectCenterX, (Object) smartTransform.subjectCenterX) && Intrinsics.areEqual((Object) this.subjectCenterY, (Object) smartTransform.subjectCenterY) && Intrinsics.areEqual((Object) this.minScale, (Object) smartTransform.minScale) && Intrinsics.areEqual((Object) this.maxScale, (Object) smartTransform.maxScale);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final FaceQuadrant getFaceQuadrant() {
        return this.faceQuadrant;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Rect getFaceRect() {
        return this.faceRect;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final Float getMaxScale() {
        return this.maxScale;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Float.hashCode(this.scale) * 31) + Float.hashCode(this.offsetX)) * 31) + Float.hashCode(this.offsetY)) * 31) + this.timeSide.hashCode()) * 31) + Float.hashCode(this.displayW)) * 31) + Float.hashCode(this.displayH)) * 31;
        RectF rectF = this.displayAreaRect;
        int iHashCode2 = (iHashCode + (rectF == null ? 0 : rectF.hashCode())) * 31;
        Rect rect = this.faceRect;
        int iHashCode3 = (iHashCode2 + (rect == null ? 0 : rect.hashCode())) * 31;
        FaceQuadrant faceQuadrant = this.faceQuadrant;
        int iHashCode4 = (iHashCode3 + (faceQuadrant == null ? 0 : faceQuadrant.hashCode())) * 31;
        Float f = this.subjectCenterX;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.subjectCenterY;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.minScale;
        int iHashCode7 = (iHashCode6 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.maxScale;
        return iHashCode7 + (f4 != null ? f4.hashCode() : 0);
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final Float getMinScale() {
        return this.minScale;
    }

    /* renamed from: j, reason: from getter */
    public final float getOffsetX() {
        return this.offsetX;
    }

    /* renamed from: k, reason: from getter */
    public final float getOffsetY() {
        return this.offsetY;
    }

    /* renamed from: l, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    @Nullable
    /* renamed from: m, reason: from getter */
    public final Float getSubjectCenterX() {
        return this.subjectCenterX;
    }

    @Nullable
    /* renamed from: n, reason: from getter */
    public final Float getSubjectCenterY() {
        return this.subjectCenterY;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final TimeSide getTimeSide() {
        return this.timeSide;
    }

    @NotNull
    public String toString() {
        return "SmartTransform(scale=" + this.scale + ", offsetX=" + this.offsetX + ", offsetY=" + this.offsetY + ", timeSide=" + this.timeSide + ", displayW=" + this.displayW + ", displayH=" + this.displayH + ", displayAreaRect=" + this.displayAreaRect + ", faceRect=" + this.faceRect + ", faceQuadrant=" + this.faceQuadrant + ", subjectCenterX=" + this.subjectCenterX + ", subjectCenterY=" + this.subjectCenterY + ", minScale=" + this.minScale + ", maxScale=" + this.maxScale + ")";
    }

    public /* synthetic */ SmartTransform(float f, float f2, float f3, TimeSide timeSide, float f4, float f5, RectF rectF, Rect rect, FaceQuadrant faceQuadrant, Float f6, Float f7, Float f8, Float f9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, timeSide, f4, f5, (i & 64) != 0 ? null : rectF, (i & 128) != 0 ? null : rect, (i & 256) != 0 ? null : faceQuadrant, (i & 512) != 0 ? null : f6, (i & 1024) != 0 ? null : f7, (i & 2048) != 0 ? null : f8, (i & 4096) != 0 ? null : f9);
    }
}
