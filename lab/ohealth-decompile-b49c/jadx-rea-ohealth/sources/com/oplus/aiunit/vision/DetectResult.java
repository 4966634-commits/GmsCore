package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Path;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0011\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J¤\u0001\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0011\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b'\u00103R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b1\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b6\u00105\u001a\u0004\b-\u0010\u001eR%\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0011\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b4\u00109R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b&\u0010:\u001a\u0004\b6\u0010\u001cR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b#\u0010;\u001a\u0004\b)\u0010<R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\b7\u0010>¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/bp5;", "", "", "supportsDof", "supportsCutout", "supportsStroke", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "templateItem", "Lcom/oplus/aiunit/vision/kee;", "personSubject", "Lcom/oplus/aiunit/vision/mob;", "uiState", "Landroid/graphics/Path;", "contourPath", "", "imageWidth", "imageHeight", "", "mappedCoordinates", "", "maskFilePath", "Landroid/graphics/Bitmap;", "dofBitmap", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/kee;Lcom/oplus/aiunit/vision/mob;Landroid/graphics/Path;IILjava/util/List;Ljava/lang/String;Landroid/graphics/Bitmap;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/kee;Lcom/oplus/aiunit/vision/mob;Landroid/graphics/Path;IILjava/util/List;Ljava/lang/String;Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/bp5;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", "b", "j", "c", CmcdData.STREAM_TYPE_LIVE, "d", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "e", "Lcom/oplus/aiunit/vision/mob;", "getUiState", "()Lcom/oplus/aiunit/vision/mob;", "f", "Landroid/graphics/Path;", "()Landroid/graphics/Path;", "g", "I", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "()Ljava/util/List;", "Ljava/lang/String;", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "Lcom/oplus/aiunit/vision/kee;", "()Lcom/oplus/aiunit/vision/kee;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.bp5, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DetectResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean supportsDof;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean supportsCutout;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean supportsStroke;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem templateItem;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final MediaEditUiState uiState;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Path contourPath;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int imageWidth;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int imageHeight;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final List<List<Integer>> mappedCoordinates;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String maskFilePath;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap dofBitmap;

    /* JADX WARN: Multi-variable type inference failed */
    public DetectResult(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @NotNull TemplateImageItem templateItem, @Nullable kee keeVar, @NotNull MediaEditUiState uiState, @Nullable Path path, int i, int i2, @Nullable List<? extends List<Integer>> list, @Nullable String str, @Nullable Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(templateItem, "templateItem");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        this.supportsDof = bool;
        this.supportsCutout = bool2;
        this.supportsStroke = bool3;
        this.templateItem = templateItem;
        this.uiState = uiState;
        this.contourPath = path;
        this.imageWidth = i;
        this.imageHeight = i2;
        this.mappedCoordinates = list;
        this.maskFilePath = str;
        this.dofBitmap = bitmap;
    }

    public static /* synthetic */ DetectResult b(DetectResult detectResult, Boolean bool, Boolean bool2, Boolean bool3, TemplateImageItem templateImageItem, kee keeVar, MediaEditUiState mediaEditUiState, Path path, int i, int i2, List list, String str, Bitmap bitmap, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bool = detectResult.supportsDof;
        }
        if ((i3 & 2) != 0) {
            bool2 = detectResult.supportsCutout;
        }
        if ((i3 & 4) != 0) {
            bool3 = detectResult.supportsStroke;
        }
        if ((i3 & 8) != 0) {
            templateImageItem = detectResult.templateItem;
        }
        if ((i3 & 16) != 0) {
            detectResult.getClass();
            keeVar = null;
        }
        if ((i3 & 32) != 0) {
            mediaEditUiState = detectResult.uiState;
        }
        if ((i3 & 64) != 0) {
            path = detectResult.contourPath;
        }
        if ((i3 & 128) != 0) {
            i = detectResult.imageWidth;
        }
        if ((i3 & 256) != 0) {
            i2 = detectResult.imageHeight;
        }
        if ((i3 & 512) != 0) {
            list = detectResult.mappedCoordinates;
        }
        if ((i3 & 1024) != 0) {
            str = detectResult.maskFilePath;
        }
        if ((i3 & 2048) != 0) {
            bitmap = detectResult.dofBitmap;
        }
        String str2 = str;
        Bitmap bitmap2 = bitmap;
        int i4 = i2;
        List list2 = list;
        Path path2 = path;
        int i5 = i;
        kee keeVar2 = keeVar;
        MediaEditUiState mediaEditUiState2 = mediaEditUiState;
        return detectResult.a(bool, bool2, bool3, templateImageItem, keeVar2, mediaEditUiState2, path2, i5, i4, list2, str2, bitmap2);
    }

    @NotNull
    public final DetectResult a(@Nullable Boolean supportsDof, @Nullable Boolean supportsCutout, @Nullable Boolean supportsStroke, @NotNull TemplateImageItem templateItem, @Nullable kee personSubject, @NotNull MediaEditUiState uiState, @Nullable Path contourPath, int imageWidth, int imageHeight, @Nullable List<? extends List<Integer>> mappedCoordinates, @Nullable String maskFilePath, @Nullable Bitmap dofBitmap) {
        Intrinsics.checkNotNullParameter(templateItem, "templateItem");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        return new DetectResult(supportsDof, supportsCutout, supportsStroke, templateItem, personSubject, uiState, contourPath, imageWidth, imageHeight, mappedCoordinates, maskFilePath, dofBitmap);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Path getContourPath() {
        return this.contourPath;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Bitmap getDofBitmap() {
        return this.dofBitmap;
    }

    /* renamed from: e, reason: from getter */
    public final int getImageHeight() {
        return this.imageHeight;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectResult)) {
            return false;
        }
        DetectResult detectResult = (DetectResult) other;
        return Intrinsics.areEqual(this.supportsDof, detectResult.supportsDof) && Intrinsics.areEqual(this.supportsCutout, detectResult.supportsCutout) && Intrinsics.areEqual(this.supportsStroke, detectResult.supportsStroke) && Intrinsics.areEqual(this.templateItem, detectResult.templateItem) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.uiState, detectResult.uiState) && Intrinsics.areEqual(this.contourPath, detectResult.contourPath) && this.imageWidth == detectResult.imageWidth && this.imageHeight == detectResult.imageHeight && Intrinsics.areEqual(this.mappedCoordinates, detectResult.mappedCoordinates) && Intrinsics.areEqual(this.maskFilePath, detectResult.maskFilePath) && Intrinsics.areEqual(this.dofBitmap, detectResult.dofBitmap);
    }

    /* renamed from: f, reason: from getter */
    public final int getImageWidth() {
        return this.imageWidth;
    }

    @Nullable
    public final List<List<Integer>> g() {
        return this.mappedCoordinates;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final String getMaskFilePath() {
        return this.maskFilePath;
    }

    public int hashCode() {
        Boolean bool = this.supportsDof;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.supportsCutout;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.supportsStroke;
        int iHashCode3 = (((((iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31) + this.templateItem.hashCode()) * 961) + this.uiState.hashCode()) * 31;
        Path path = this.contourPath;
        int iHashCode4 = (((((iHashCode3 + (path == null ? 0 : path.hashCode())) * 31) + Integer.hashCode(this.imageWidth)) * 31) + Integer.hashCode(this.imageHeight)) * 31;
        List<List<Integer>> list = this.mappedCoordinates;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.maskFilePath;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Bitmap bitmap = this.dofBitmap;
        return iHashCode6 + (bitmap != null ? bitmap.hashCode() : 0);
    }

    @Nullable
    public final kee i() {
        return null;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final Boolean getSupportsCutout() {
        return this.supportsCutout;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final Boolean getSupportsDof() {
        return this.supportsDof;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final Boolean getSupportsStroke() {
        return this.supportsStroke;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final TemplateImageItem getTemplateItem() {
        return this.templateItem;
    }

    @NotNull
    public String toString() {
        return "DetectResult(supportsDof=" + this.supportsDof + ", supportsCutout=" + this.supportsCutout + ", supportsStroke=" + this.supportsStroke + ", templateItem=" + this.templateItem + ", personSubject=" + ((Object) null) + ", uiState=" + this.uiState + ", contourPath=" + this.contourPath + ", imageWidth=" + this.imageWidth + ", imageHeight=" + this.imageHeight + ", mappedCoordinates=" + this.mappedCoordinates + ", maskFilePath=" + this.maskFilePath + ", dofBitmap=" + this.dofBitmap + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ DetectResult(java.lang.Boolean r23, java.lang.Boolean r24, java.lang.Boolean r25, com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem r26, com.oplus.aiunit.vision.kee r27, com.oplus.aiunit.vision.MediaEditUiState r28, android.graphics.Path r29, int r30, int r31, java.util.List r32, java.lang.String r33, android.graphics.Bitmap r34, int r35, kotlin.jvm.internal.DefaultConstructorMarker r36) {
        /*
            r22 = this;
            r0 = r35
            r1 = r0 & 1
            if (r1 == 0) goto La
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r3 = r1
            goto Lc
        La:
            r3 = r23
        Lc:
            r1 = r0 & 2
            if (r1 == 0) goto L14
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r4 = r1
            goto L16
        L14:
            r4 = r24
        L16:
            r1 = r0 & 4
            if (r1 == 0) goto L1e
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5 = r1
            goto L20
        L1e:
            r5 = r25
        L20:
            r1 = r0 & 16
            r2 = 0
            if (r1 == 0) goto L27
            r7 = r2
            goto L29
        L27:
            r7 = r27
        L29:
            r1 = r0 & 32
            if (r1 == 0) goto L46
            com.oplus.aiunit.vision.mob r8 = new com.oplus.aiunit.vision.mob
            r20 = 2047(0x7ff, float:2.868E-42)
            r21 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            goto L48
        L46:
            r8 = r28
        L48:
            r1 = r0 & 64
            if (r1 == 0) goto L4e
            r9 = r2
            goto L50
        L4e:
            r9 = r29
        L50:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r6 = 0
            if (r1 == 0) goto L57
            r10 = r6
            goto L59
        L57:
            r10 = r30
        L59:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L5f
            r11 = r6
            goto L61
        L5f:
            r11 = r31
        L61:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L67
            r12 = r2
            goto L69
        L67:
            r12 = r32
        L69:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L6f
            r13 = r2
            goto L71
        L6f:
            r13 = r33
        L71:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L7b
            r14 = r2
            r6 = r26
            r2 = r22
            goto L81
        L7b:
            r14 = r34
            r2 = r22
            r6 = r26
        L81:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.DetectResult.<init>(java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem, com.oplus.aiunit.vision.kee, com.oplus.aiunit.vision.mob, android.graphics.Path, int, int, java.util.List, java.lang.String, android.graphics.Bitmap, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
