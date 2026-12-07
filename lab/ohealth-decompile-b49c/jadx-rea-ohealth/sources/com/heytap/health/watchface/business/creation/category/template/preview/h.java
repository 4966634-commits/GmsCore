package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.g;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.m3n;
import com.oplus.aiunit.vision.s1n;
import com.oplus.aiunit.vision.stm;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ)\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u000bJ)\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ1\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/h;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "screenW", "screenH", "Lcom/heytap/health/watchface/business/creation/category/template/preview/h$a;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)Lcom/heytap/health/watchface/business/creation/category/template/preview/h$a;", CmcdData.STREAMING_FORMAT_HLS, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "b", "f", "g", "", "packRoot", "templateRootDirPath", "Landroid/graphics/Bitmap;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateRenderStateBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateRenderStateBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateRenderStateBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,295:1\n1#2:296\n*E\n"})
/* loaded from: classes2.dex */
public final class h {

    @NotNull
    public static final h a = new h();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010\u001eR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b-\u0010\"R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b#\u0010\u0016R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u0018R\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b6\u00104\u001a\u0004\b7\u0010\u0018¨\u00068"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/h$a;", "", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "", "depthEnabled", "cutoutEnabled", "", "cutoutColorHex", "backgroundMask", "foregroundMask", "maskPolicyEnabled", "sourceKind", "Lcom/oplus/aiunit/vision/ic4;", "textureWindow", "", "referenceLayoutWidthPx", "referenceLayoutHeightPx", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZLjava/lang/String;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZLjava/lang/String;Lcom/oplus/aiunit/vision/ic4;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "c", "Z", "()Z", "d", "getCutoutEnabled", "e", "Ljava/lang/String;", "getCutoutColorHex", "f", "getBackgroundMask", "g", "getForegroundMask", CmcdData.STREAMING_FORMAT_HLS, "getMaskPolicyEnabled", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "Lcom/oplus/aiunit/vision/ic4;", "getTextureWindow", "()Lcom/oplus/aiunit/vision/ic4;", "k", "I", "getReferenceLayoutWidthPx", CmcdData.STREAM_TYPE_LIVE, "getReferenceLayoutHeightPx", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.h$a, reason: from toString */
    public static final /* data */ class StaticRenderState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap background;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap foreground;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean depthEnabled;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean cutoutEnabled;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final String cutoutColorHex;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap backgroundMask;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap foregroundMask;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean maskPolicyEnabled;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sourceKind;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final ic4 textureWindow;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final int referenceLayoutWidthPx;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final int referenceLayoutHeightPx;

        public StaticRenderState(@NotNull Bitmap background, @Nullable Bitmap bitmap, boolean z, boolean z2, @Nullable String str, @Nullable Bitmap bitmap2, @Nullable Bitmap bitmap3, boolean z3, @NotNull String sourceKind, @Nullable ic4 ic4Var, int i, int i2) {
            Intrinsics.checkNotNullParameter(background, "background");
            Intrinsics.checkNotNullParameter(sourceKind, "sourceKind");
            this.background = background;
            this.foreground = bitmap;
            this.depthEnabled = z;
            this.cutoutEnabled = z2;
            this.cutoutColorHex = str;
            this.backgroundMask = bitmap2;
            this.foregroundMask = bitmap3;
            this.maskPolicyEnabled = z3;
            this.sourceKind = sourceKind;
            this.textureWindow = ic4Var;
            this.referenceLayoutWidthPx = i;
            this.referenceLayoutHeightPx = i2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBackground() {
            return this.background;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getDepthEnabled() {
            return this.depthEnabled;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final Bitmap getForeground() {
            return this.foreground;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSourceKind() {
            return this.sourceKind;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StaticRenderState)) {
                return false;
            }
            StaticRenderState staticRenderState = (StaticRenderState) other;
            return Intrinsics.areEqual(this.background, staticRenderState.background) && Intrinsics.areEqual(this.foreground, staticRenderState.foreground) && this.depthEnabled == staticRenderState.depthEnabled && this.cutoutEnabled == staticRenderState.cutoutEnabled && Intrinsics.areEqual(this.cutoutColorHex, staticRenderState.cutoutColorHex) && Intrinsics.areEqual(this.backgroundMask, staticRenderState.backgroundMask) && Intrinsics.areEqual(this.foregroundMask, staticRenderState.foregroundMask) && this.maskPolicyEnabled == staticRenderState.maskPolicyEnabled && Intrinsics.areEqual(this.sourceKind, staticRenderState.sourceKind) && Intrinsics.areEqual(this.textureWindow, staticRenderState.textureWindow) && this.referenceLayoutWidthPx == staticRenderState.referenceLayoutWidthPx && this.referenceLayoutHeightPx == staticRenderState.referenceLayoutHeightPx;
        }

        public int hashCode() {
            int iHashCode = this.background.hashCode() * 31;
            Bitmap bitmap = this.foreground;
            int iHashCode2 = (((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Boolean.hashCode(this.depthEnabled)) * 31) + Boolean.hashCode(this.cutoutEnabled)) * 31;
            String str = this.cutoutColorHex;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Bitmap bitmap2 = this.backgroundMask;
            int iHashCode4 = (iHashCode3 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
            Bitmap bitmap3 = this.foregroundMask;
            int iHashCode5 = (((((iHashCode4 + (bitmap3 == null ? 0 : bitmap3.hashCode())) * 31) + Boolean.hashCode(this.maskPolicyEnabled)) * 31) + this.sourceKind.hashCode()) * 31;
            ic4 ic4Var = this.textureWindow;
            return ((((iHashCode5 + (ic4Var != null ? ic4Var.hashCode() : 0)) * 31) + Integer.hashCode(this.referenceLayoutWidthPx)) * 31) + Integer.hashCode(this.referenceLayoutHeightPx);
        }

        @NotNull
        public String toString() {
            return "StaticRenderState(background=" + this.background + ", foreground=" + this.foreground + ", depthEnabled=" + this.depthEnabled + ", cutoutEnabled=" + this.cutoutEnabled + ", cutoutColorHex=" + this.cutoutColorHex + ", backgroundMask=" + this.backgroundMask + ", foregroundMask=" + this.foregroundMask + ", maskPolicyEnabled=" + this.maskPolicyEnabled + ", sourceKind=" + this.sourceKind + ", textureWindow=" + this.textureWindow + ", referenceLayoutWidthPx=" + this.referenceLayoutWidthPx + ", referenceLayoutHeightPx=" + this.referenceLayoutHeightPx + ")";
        }
    }

    public static /* synthetic */ Bitmap d(h hVar, TemplateImageItem templateImageItem, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return hVar.c(templateImageItem, str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(@NotNull TemplateImageItem item) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getEditVersion() <= 0) {
            return false;
        }
        if (item.isVideoSlot()) {
            return b(item);
        }
        String fgPath = item.getFgPath();
        if (fgPath == null) {
            z = false;
        } else {
            if (StringsKt.isBlank(fgPath)) {
                fgPath = null;
            }
            if (fgPath != null && new File(fgPath).exists()) {
                z = true;
            }
        }
        String bgPath = item.getBgPath();
        if (bgPath == null) {
            z2 = false;
        } else {
            String str = StringsKt.isBlank(bgPath) ? null : bgPath;
            if (str != null && new File(str).exists()) {
                z2 = true;
            }
        }
        return z || z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(@NotNull TemplateImageItem item) {
        boolean z;
        boolean z2;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.isVideoSlot()) {
            return false;
        }
        if (stm.a.g(item)) {
            String bgPath = item.getBgPath();
            if (bgPath != null) {
                str = StringsKt.isBlank(bgPath) ? null : bgPath;
                if (str != null && new File(str).exists()) {
                    return true;
                }
            }
            return false;
        }
        String fgPath = item.getFgPath();
        if (fgPath == null) {
            z = false;
        } else {
            if (StringsKt.isBlank(fgPath)) {
                fgPath = null;
            }
            if (fgPath != null && new File(fgPath).exists()) {
                z = true;
            }
        }
        String bgPath2 = item.getBgPath();
        if (bgPath2 == null) {
            z2 = false;
        } else {
            str = StringsKt.isBlank(bgPath2) ? null : bgPath2;
            if (str != null && new File(str).exists()) {
                z2 = true;
            }
        }
        return z || z2;
    }

    public final Bitmap c(TemplateImageItem item, String packRoot, String templateRootDirPath) {
        Bitmap bitmapB;
        Bitmap bitmapB2;
        Bitmap bitmapB3;
        String strC;
        if (((packRoot != null && !StringsKt.isBlank(packRoot)) || (templateRootDirPath != null && !StringsKt.isBlank(templateRootDirPath))) && (strC = m3n.a.c(item, packRoot, templateRootDirPath)) != null) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strC);
            if (bitmapDecodeFile != null) {
                hnp.d("TemplateRenderStateBinder", "decodeFrameRebakeOrigin hit file: " + strC + " size=" + bitmapDecodeFile.getWidth() + "x" + bitmapDecodeFile.getHeight());
                return bitmapDecodeFile;
            }
            Bitmap bitmapB4 = ln1.b(strC);
            if (bitmapB4 != null) {
                hnp.d("TemplateRenderStateBinder", "decodeFrameRebakeOrigin hit decodeSource: " + strC + " size=" + bitmapB4.getWidth() + "x" + bitmapB4.getHeight());
                return bitmapB4;
            }
        }
        String userImagePath = item.getUserImagePath();
        if (userImagePath == null || item.isVideoSlot() || m3n.a.a(userImagePath)) {
            userImagePath = null;
        }
        if (userImagePath != null && !StringsKt.isBlank(userImagePath) && (bitmapB3 = ln1.b(userImagePath)) != null) {
            hnp.d("TemplateRenderStateBinder", "decodeFrameRebakeOrigin hit userImagePath: " + userImagePath + " size=" + bitmapB3.getWidth() + "x" + bitmapB3.getHeight());
            return bitmapB3;
        }
        if (item.getUserImageReplaced()) {
            String cover = item.isVideoSlot() ? item.getCover() : item.getSourceUri();
            if (cover != null) {
                if (StringsKt.isBlank(cover)) {
                    cover = null;
                }
                if (cover != null && (bitmapB2 = ln1.b(cover)) != null) {
                    String str = item.isVideoSlot() ? "cover" : "sourceUri";
                    hnp.d("TemplateRenderStateBinder", "decodeFrameRebakeOrigin hit " + str + ": " + cover + " size=" + bitmapB2.getWidth() + "x" + bitmapB2.getHeight());
                    return bitmapB2;
                }
            }
        }
        String presetImagePath = item.getPresetImagePath();
        if (presetImagePath == null || m3n.a.a(presetImagePath)) {
            presetImagePath = null;
        }
        if (presetImagePath != null && !StringsKt.isBlank(presetImagePath) && (bitmapB = ln1.b(presetImagePath)) != null) {
            hnp.d("TemplateRenderStateBinder", "decodeFrameRebakeOrigin hit presetImagePath: " + presetImagePath + " size=" + bitmapB.getWidth() + "x" + bitmapB.getHeight());
            return bitmapB;
        }
        Bitmap origin = item.getOrigin();
        if (origin != null) {
            if (origin.isRecycled()) {
                origin = null;
            }
            if (origin != null) {
                hnp.d("TemplateRenderStateBinder", "decodeFrameRebakeOrigin hit item.origin size=" + origin.getWidth() + "x" + origin.getHeight());
                return origin;
            }
        }
        hnp.g("TemplateRenderStateBinder", "decodeFrameRebakeOrigin miss widgetId=" + item.getWidgetId() + " user=" + item.getUserImagePath() + " preset=" + item.getPresetImagePath() + " bg=" + item.getBgPath());
        return null;
    }

    @Nullable
    public final StaticRenderState e(@NotNull TemplateImageItem item, int screenW, int screenH) {
        Intrinsics.checkNotNullParameter(item, "item");
        StaticRenderState staticRenderStateF = f(item, screenW, screenH);
        return staticRenderStateF != null ? staticRenderStateF : g(item, screenW, screenH);
    }

    public final StaticRenderState f(TemplateImageItem item, int screenW, int screenH) {
        Bitmap bitmap;
        Bitmap bitmap2;
        g.VpStaticPreviewLayers vpStaticPreviewLayersS = g.a.s(item, screenW, screenH);
        Bitmap background = vpStaticPreviewLayersS.getBackground();
        if (background == null || background.isRecycled()) {
            background = null;
        }
        Bitmap foreground = vpStaticPreviewLayersS.getForeground();
        if (foreground == null || foreground.isRecycled()) {
            foreground = null;
        }
        if (background != null) {
            bitmap = null;
            bitmap2 = background;
        } else {
            if (foreground == null) {
                return null;
            }
            bitmap = null;
            bitmap2 = foreground;
        }
        if (background == null) {
            foreground = bitmap;
        }
        return new StaticRenderState(bitmap2, foreground, item.getDofEnabled() && foreground != null, false, null, null, null, false, vpStaticPreviewLayersS.getMode(), item.readPersistedCropRegion(), screenW, screenH);
    }

    public final StaticRenderState g(TemplateImageItem item, int screenW, int screenH) {
        Bitmap bitmapM;
        Bitmap bitmap;
        g gVar = g.a;
        Bitmap bitmapM2 = g.m(gVar, item, false, screenW, screenH, false, 16, null);
        Bitmap bitmap2 = (bitmapM2 == null || bitmapM2.isRecycled()) ? null : bitmapM2;
        if (!stm.a.a(item) || (bitmapM = g.m(gVar, item, true, screenW, screenH, false, 16, null)) == null || bitmapM.isRecycled()) {
            bitmapM = null;
        }
        if (bitmap2 != null) {
            bitmap = bitmap2;
        } else {
            if (bitmapM == null) {
                return null;
            }
            bitmap = bitmapM;
        }
        Bitmap bitmap3 = bitmap2 != null ? bitmapM : null;
        hnp.d("TemplateRenderStateBinder", "resolveVpStaticState originFallback widgetId=" + item.getWidgetId() + " bg=" + bitmap.getWidth() + "x" + bitmap.getHeight() + " fg=" + (bitmap3 != null ? Integer.valueOf(bitmap3.getWidth()) : null) + "x" + (bitmap3 != null ? Integer.valueOf(bitmap3.getHeight()) : null));
        return new StaticRenderState(bitmap, bitmap3, item.getDofEnabled() && bitmap3 != null, false, null, null, null, false, "originFallback", item.readPersistedCropRegion(), screenW, screenH);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0099  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final StaticRenderState h(@NotNull TemplateImageItem item, int screenW, int screenH) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap bgMask = item.getBgMask();
        Bitmap bitmap2 = (bgMask == null || bgMask.isRecycled()) ? null : bgMask;
        s1n s1nVar = s1n.a;
        Bitmap bitmapC = s1nVar.c(item);
        boolean zB = s1nVar.b(item);
        Integer numValueOf = Integer.valueOf(item.getContentViewWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : screenW;
        Integer numValueOf2 = Integer.valueOf(item.getContentViewHeight());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : screenH;
        Bitmap origin = item.getOrigin();
        if (origin == null) {
            origin = d(this, item, null, null, 6, null);
            if (origin == null) {
                return null;
            }
        } else {
            if (origin.isRecycled()) {
                origin = null;
            }
            if (origin == null) {
            }
        }
        Bitmap bitmap3 = origin;
        if (item.getDofEnabled() || item.getCutoutEnabled()) {
            Bitmap dofBitmap = item.getDofBitmap();
            if (dofBitmap == null) {
                dofBitmap = g.m(g.a, item, true, screenW, screenH, false, 16, null);
                bitmap = (dofBitmap == null || dofBitmap.isRecycled()) ? null : dofBitmap;
            } else {
                if (dofBitmap.isRecycled()) {
                    dofBitmap = null;
                }
                if (dofBitmap == null) {
                }
            }
        }
        hnp.d("TemplateRenderStateBinder", "resolveVpStaticStateLive widgetId=" + item.getWidgetId() + " origin origin=" + bitmap3.getWidth() + "x" + bitmap3.getHeight() + " fg=" + (bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null) + "x" + (bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null) + " mask=" + zB);
        return new StaticRenderState(bitmap3, bitmap, item.getDofEnabled() && bitmap != null, item.getCutoutEnabled(), item.getBgColor(), bitmap2, bitmapC, zB, "vpLiveMask", item.readPersistedCropRegion(), iIntValue, iIntValue2);
    }
}
