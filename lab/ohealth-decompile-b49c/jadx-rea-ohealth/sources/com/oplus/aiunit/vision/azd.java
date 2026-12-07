package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001\u0016Bu\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b \u0010\u001fR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b#\u0010\u001fR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b'\u0010\u001fR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b(\u0010&¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/azd;", "", "", "active", "", "bBounds", "", "alpha", "contentCenterXPx", "contentCenterYPx", "contentWidthPx", "contentHeightPx", "", "shapeMode", "cornerRadiusPx", "shapeMaskTexId", "placeholderMaskTexId", "<init>", "(Z[FFFFFFIFII)V", "texId", CmcdData.OBJECT_TYPE_MANIFEST, "(I)Lcom/oplus/aiunit/vision/azd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "b", "()Z", "[F", "d", "()[F", "c", UserInfo.SEX_FEMALE, "()F", "e", "f", CmcdData.STREAMING_FORMAT_HLS, "g", "I", CmcdData.STREAM_TYPE_LIVE, "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "k", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class azd {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final azd m = new azd(false, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, 0, 2047, null);

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean active;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final float[] bBounds;

    /* renamed from: c, reason: from kotlin metadata */
    public final float alpha;

    /* renamed from: d, reason: from kotlin metadata */
    public final float contentCenterXPx;

    /* renamed from: e, reason: from kotlin metadata */
    public final float contentCenterYPx;

    /* renamed from: f, reason: from kotlin metadata */
    public final float contentWidthPx;

    /* renamed from: g, reason: from kotlin metadata */
    public final float contentHeightPx;

    /* renamed from: h, reason: from kotlin metadata */
    public final int shapeMode;

    /* renamed from: i, reason: from kotlin metadata */
    public final float cornerRadiusPx;

    /* renamed from: j, reason: from kotlin metadata */
    public final int shapeMaskTexId;

    /* renamed from: k, reason: from kotlin metadata */
    public final int placeholderMaskTexId;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/azd$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/azd;", "INACTIVE", "Lcom/oplus/aiunit/vision/azd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/azd;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.azd$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final azd a() {
            return azd.m;
        }

        public Companion() {
        }
    }

    public azd(boolean z, @NotNull float[] bBounds, float f, float f2, float f3, float f4, float f5, int i, float f6, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bBounds, "bBounds");
        this.active = z;
        this.bBounds = bBounds;
        this.alpha = f;
        this.contentCenterXPx = f2;
        this.contentCenterYPx = f3;
        this.contentWidthPx = f4;
        this.contentHeightPx = f5;
        this.shapeMode = i;
        this.cornerRadiusPx = f6;
        this.shapeMaskTexId = i2;
        this.placeholderMaskTexId = i3;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* renamed from: c, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final float[] getBBounds() {
        return this.bBounds;
    }

    /* renamed from: e, reason: from getter */
    public final float getContentCenterXPx() {
        return this.contentCenterXPx;
    }

    /* renamed from: f, reason: from getter */
    public final float getContentCenterYPx() {
        return this.contentCenterYPx;
    }

    /* renamed from: g, reason: from getter */
    public final float getContentHeightPx() {
        return this.contentHeightPx;
    }

    /* renamed from: h, reason: from getter */
    public final float getContentWidthPx() {
        return this.contentWidthPx;
    }

    /* renamed from: i, reason: from getter */
    public final float getCornerRadiusPx() {
        return this.cornerRadiusPx;
    }

    /* renamed from: j, reason: from getter */
    public final int getPlaceholderMaskTexId() {
        return this.placeholderMaskTexId;
    }

    /* renamed from: k, reason: from getter */
    public final int getShapeMaskTexId() {
        return this.shapeMaskTexId;
    }

    /* renamed from: l, reason: from getter */
    public final int getShapeMode() {
        return this.shapeMode;
    }

    @NotNull
    public final azd m(int texId) {
        return (this.placeholderMaskTexId != 0 || texId == 0) ? this : new azd(this.active, this.bBounds, this.alpha, this.contentCenterXPx, this.contentCenterYPx, this.contentWidthPx, this.contentHeightPx, this.shapeMode, this.cornerRadiusPx, this.shapeMaskTexId, texId);
    }

    public /* synthetic */ azd(boolean z, float[] fArr, float f, float f2, float f3, float f4, float f5, int i, float f6, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z, (i4 & 2) != 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : fArr, (i4 & 4) != 0 ? 0.0f : f, (i4 & 8) != 0 ? 0.0f : f2, (i4 & 16) != 0 ? 0.0f : f3, (i4 & 32) != 0 ? 0.0f : f4, (i4 & 64) != 0 ? 0.0f : f5, (i4 & 128) != 0 ? 0 : i, (i4 & 256) != 0 ? 0.0f : f6, (i4 & 512) != 0 ? 0 : i2, (i4 & 1024) != 0 ? 0 : i3);
    }
}
