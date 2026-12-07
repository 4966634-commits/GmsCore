package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.PictureLayoutOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001B\u0091\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b\"\u0010\u001eR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b/\u0010&R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b0\u0010&R\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b1\u0010&R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b#\u0010\u001eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b%\u00102\u001a\u0004\b)\u00103R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u001b\u00104\u001a\u0004\b'\u00105R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0011\u00108\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b.\u0010\u001e¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/ten;", "Lcom/oplus/aiunit/vision/v53;", "", "id", "rawValue", "", "isSmartComposition", "previewRel", "type", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "rect", "backgroundImage", "supportColor", "supportFont", "supportWeight", "defaultColorHex", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;", "pictureLayout", "Lcom/oplus/aiunit/vision/w53;", "Lcom/oplus/aiunit/vision/odn;", "fonts", "Lkotlin/Function0;", "Lcom/oplus/aiunit/vision/com;", "loaderProvider", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Ljava/lang/String;ZZZLjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;Lcom/oplus/aiunit/vision/w53;Lkotlin/jvm/functions/Function0;)V", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_MANIFEST, "()Landroid/graphics/Bitmap;", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getId", "b", "c", "Z", CmcdData.STREAM_TYPE_LIVE, "()Z", "d", "getPreviewRel", "e", "k", "f", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;", "Lcom/oplus/aiunit/vision/w53;", "()Lcom/oplus/aiunit/vision/w53;", "n", "Lkotlin/jvm/functions/Function0;", "sourceDir", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ten, reason: from toString */
/* loaded from: classes2.dex */
public final class TimeStyleChoice implements v53 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isSmartComposition;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String previewRel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String type;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final TemplateRect rect;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final String backgroundImage;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean supportColor;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean supportFont;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean supportWeight;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public final String defaultColorHex;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public final PictureLayoutOption pictureLayout;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final w53<TimeFontChoice> fonts;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Function0<com> loaderProvider;

    public TimeStyleChoice(@NotNull String id, @NotNull String rawValue, boolean z, @NotNull String previewRel, @NotNull String type, @Nullable TemplateRect templateRect, @Nullable String str, boolean z2, boolean z3, boolean z4, @Nullable String str2, @Nullable PictureLayoutOption pictureLayoutOption, @NotNull w53<TimeFontChoice> fonts, @NotNull Function0<com> loaderProvider) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        Intrinsics.checkNotNullParameter(previewRel, "previewRel");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(fonts, "fonts");
        Intrinsics.checkNotNullParameter(loaderProvider, "loaderProvider");
        this.id = id;
        this.rawValue = rawValue;
        this.isSmartComposition = z;
        this.previewRel = previewRel;
        this.type = type;
        this.rect = templateRect;
        this.backgroundImage = str;
        this.supportColor = z2;
        this.supportFont = z3;
        this.supportWeight = z4;
        this.defaultColorHex = str2;
        this.pictureLayout = pictureLayoutOption;
        this.fonts = fonts;
        this.loaderProvider = loaderProvider;
    }

    @Override // com.oplus.aiunit.vision.v53
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getRawValue() {
        return this.rawValue;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getDefaultColorHex() {
        return this.defaultColorHex;
    }

    @NotNull
    public final w53<TimeFontChoice> d() {
        return this.fonts;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final PictureLayoutOption getPictureLayout() {
        return this.pictureLayout;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final TemplateRect getRect() {
        return this.rect;
    }

    @NotNull
    public final String g() {
        return getRawValue();
    }

    @Override // com.oplus.aiunit.vision.v53
    @NotNull
    public String getId() {
        return this.id;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getSupportColor() {
        return this.supportColor;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getSupportFont() {
        return this.supportFont;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getSupportWeight() {
        return this.supportWeight;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getIsSmartComposition() {
        return this.isSmartComposition;
    }

    @Nullable
    public final Bitmap m() {
        com comVarInvoke = this.loaderProvider.invoke();
        if (comVarInvoke != null) {
            return comVarInvoke.a(this.previewRel);
        }
        return null;
    }

    @NotNull
    public String toString() {
        return "TimeStyleChoice(id=" + getId() + ", source=" + getRawValue() + ")";
    }
}
