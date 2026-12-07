package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u0000 82\u00020\u0001:\u0001\u001cB\u0089\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b-\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u001d\u001a\u0004\b1\u0010\u001fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u001d\u001a\u0004\b3\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010\u001d\u001a\u0004\b5\u0010\u001fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010\u001d\u001a\u0004\b7\u0010\u001f¨\u00069"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/c;", "", "", "groupRatioThreshold", "subjectVerticalThreshold", "subjectHorizontalThreshold", "subjectLeftThreshold", "subjectRightThreshold", "faceSizeFactor", "faceLeftThreshold", "faceRightThreshold", "facePosLeft", "facePosCenter", "facePosRight", "facePosTopRow", "facePosCenterRow", "<init>", "(FFFFFFFFFFFFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "getGroupRatioThreshold", "()F", "b", "getSubjectVerticalThreshold", "c", "getSubjectHorizontalThreshold", "d", "getSubjectLeftThreshold", "e", "getSubjectRightThreshold", "f", "getFaceSizeFactor", "g", "getFaceLeftThreshold", CmcdData.STREAMING_FORMAT_HLS, "getFaceRightThreshold", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getFacePosLeft", "j", "getFacePosCenter", "k", "getFacePosRight", CmcdData.STREAM_TYPE_LIVE, "getFacePosTopRow", CmcdData.OBJECT_TYPE_MANIFEST, "getFacePosCenterRow", "n", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SmartLayoutConfig {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final SmartLayoutConfig o = new SmartLayoutConfig(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8191, null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float groupRatioThreshold;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float subjectVerticalThreshold;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float subjectHorizontalThreshold;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float subjectLeftThreshold;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float subjectRightThreshold;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float faceSizeFactor;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final float faceLeftThreshold;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final float faceRightThreshold;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final float facePosLeft;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final float facePosCenter;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final float facePosRight;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final float facePosTopRow;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final float facePosCenterRow;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/c$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/c;", "DEFAULT", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/c;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SmartLayoutConfig a() {
            return SmartLayoutConfig.o;
        }

        public Companion() {
        }
    }

    public SmartLayoutConfig() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8191, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartLayoutConfig)) {
            return false;
        }
        SmartLayoutConfig smartLayoutConfig = (SmartLayoutConfig) other;
        return Float.compare(this.groupRatioThreshold, smartLayoutConfig.groupRatioThreshold) == 0 && Float.compare(this.subjectVerticalThreshold, smartLayoutConfig.subjectVerticalThreshold) == 0 && Float.compare(this.subjectHorizontalThreshold, smartLayoutConfig.subjectHorizontalThreshold) == 0 && Float.compare(this.subjectLeftThreshold, smartLayoutConfig.subjectLeftThreshold) == 0 && Float.compare(this.subjectRightThreshold, smartLayoutConfig.subjectRightThreshold) == 0 && Float.compare(this.faceSizeFactor, smartLayoutConfig.faceSizeFactor) == 0 && Float.compare(this.faceLeftThreshold, smartLayoutConfig.faceLeftThreshold) == 0 && Float.compare(this.faceRightThreshold, smartLayoutConfig.faceRightThreshold) == 0 && Float.compare(this.facePosLeft, smartLayoutConfig.facePosLeft) == 0 && Float.compare(this.facePosCenter, smartLayoutConfig.facePosCenter) == 0 && Float.compare(this.facePosRight, smartLayoutConfig.facePosRight) == 0 && Float.compare(this.facePosTopRow, smartLayoutConfig.facePosTopRow) == 0 && Float.compare(this.facePosCenterRow, smartLayoutConfig.facePosCenterRow) == 0;
    }

    public int hashCode() {
        return (((((((((((((((((((((((Float.hashCode(this.groupRatioThreshold) * 31) + Float.hashCode(this.subjectVerticalThreshold)) * 31) + Float.hashCode(this.subjectHorizontalThreshold)) * 31) + Float.hashCode(this.subjectLeftThreshold)) * 31) + Float.hashCode(this.subjectRightThreshold)) * 31) + Float.hashCode(this.faceSizeFactor)) * 31) + Float.hashCode(this.faceLeftThreshold)) * 31) + Float.hashCode(this.faceRightThreshold)) * 31) + Float.hashCode(this.facePosLeft)) * 31) + Float.hashCode(this.facePosCenter)) * 31) + Float.hashCode(this.facePosRight)) * 31) + Float.hashCode(this.facePosTopRow)) * 31) + Float.hashCode(this.facePosCenterRow);
    }

    @NotNull
    public String toString() {
        return "SmartLayoutConfig(groupRatioThreshold=" + this.groupRatioThreshold + ", subjectVerticalThreshold=" + this.subjectVerticalThreshold + ", subjectHorizontalThreshold=" + this.subjectHorizontalThreshold + ", subjectLeftThreshold=" + this.subjectLeftThreshold + ", subjectRightThreshold=" + this.subjectRightThreshold + ", faceSizeFactor=" + this.faceSizeFactor + ", faceLeftThreshold=" + this.faceLeftThreshold + ", faceRightThreshold=" + this.faceRightThreshold + ", facePosLeft=" + this.facePosLeft + ", facePosCenter=" + this.facePosCenter + ", facePosRight=" + this.facePosRight + ", facePosTopRow=" + this.facePosTopRow + ", facePosCenterRow=" + this.facePosCenterRow + ")";
    }

    public SmartLayoutConfig(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        this.groupRatioThreshold = f;
        this.subjectVerticalThreshold = f2;
        this.subjectHorizontalThreshold = f3;
        this.subjectLeftThreshold = f4;
        this.subjectRightThreshold = f5;
        this.faceSizeFactor = f6;
        this.faceLeftThreshold = f7;
        this.faceRightThreshold = f8;
        this.facePosLeft = f9;
        this.facePosCenter = f10;
        this.facePosRight = f11;
        this.facePosTopRow = f12;
        this.facePosCenterRow = f13;
    }

    public /* synthetic */ SmartLayoutConfig(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.7f : f, (i & 2) != 0 ? 0.9f : f2, (i & 4) != 0 ? 1.2f : f3, (i & 8) != 0 ? 0.45f : f4, (i & 16) != 0 ? 0.55f : f5, (i & 32) != 0 ? 0.5333f : f6, (i & 64) != 0 ? 0.4f : f7, (i & 128) != 0 ? 0.6f : f8, (i & 256) != 0 ? 0.33333334f : f9, (i & 512) != 0 ? 0.5f : f10, (i & 1024) != 0 ? 0.6666667f : f11, (i & 2048) == 0 ? f12 : 0.33333334f, (i & 4096) != 0 ? 0.5f : f13);
    }
}
