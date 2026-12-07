package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u0019J\u0094\u0001\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b%\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b&\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010 R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010 R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0019R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b%\u0010-\u001a\u0004\b*\u0010.R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\b/\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b)\u00104\u001a\u0004\b5\u00106R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b8\u0006¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010.R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b5\u00109\u001a\u0004\b7\u0010:¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/azm;", "", "", "pageId", DBHealthReviewPlan.TITLE, "", "screenWidth", "screenHeight", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "images", "", "isMultiImage", "backplateItems", "", "imagesRevision", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "topOverlays", "Lcom/oplus/aiunit/vision/x1n;", "sticker", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/util/List;ZLjava/util/List;JLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/util/List;Lcom/oplus/aiunit/vision/x1n;)V", "n", "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "(Ljava/lang/String;Ljava/lang/String;IILjava/util/List;ZLjava/util/List;JLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/util/List;Lcom/oplus/aiunit/vision/x1n;)Lcom/oplus/aiunit/vision/azm;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", CmcdData.STREAM_TYPE_LIVE, "c", "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "d", CmcdData.STREAMING_FORMAT_HLS, "e", "Ljava/util/List;", "()Ljava/util/List;", "f", "Z", "o", "J", "()J", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "k", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "j", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/x1n;", "()Lcom/oplus/aiunit/vision/x1n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewFrame.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewFrame\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1761#2,3:43\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewFrame.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewFrame\n*L\n40#1:43,3\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.azm, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplatePreviewFrame {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int screenWidth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int screenHeight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateImageItem> images;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isMultiImage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateImageItem> backplateItems;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final long imagesRevision;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final TemplateTimeState time;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateTopOverlayData> topOverlays;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final TemplateStickerLayer sticker;

    public TemplatePreviewFrame(@NotNull String pageId, @NotNull String title, int i, int i2, @NotNull List<TemplateImageItem> images, boolean z, @NotNull List<TemplateImageItem> backplateItems, long j, @Nullable TemplateTimeState templateTimeState, @NotNull List<TemplateTopOverlayData> topOverlays, @Nullable TemplateStickerLayer x1nVar) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(backplateItems, "backplateItems");
        Intrinsics.checkNotNullParameter(topOverlays, "topOverlays");
        this.pageId = pageId;
        this.title = title;
        this.screenWidth = i;
        this.screenHeight = i2;
        this.images = images;
        this.isMultiImage = z;
        this.backplateItems = backplateItems;
        this.imagesRevision = j;
        this.time = templateTimeState;
        this.topOverlays = topOverlays;
        this.sticker = x1nVar;
    }

    public static /* synthetic */ TemplatePreviewFrame c(TemplatePreviewFrame templatePreviewFrame, String str, String str2, int i, int i2, List list, boolean z, List list2, long j, TemplateTimeState templateTimeState, List list3, TemplateStickerLayer x1nVar, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = templatePreviewFrame.pageId;
        }
        if ((i3 & 2) != 0) {
            str2 = templatePreviewFrame.title;
        }
        if ((i3 & 4) != 0) {
            i = templatePreviewFrame.screenWidth;
        }
        if ((i3 & 8) != 0) {
            i2 = templatePreviewFrame.screenHeight;
        }
        if ((i3 & 16) != 0) {
            list = templatePreviewFrame.images;
        }
        if ((i3 & 32) != 0) {
            z = templatePreviewFrame.isMultiImage;
        }
        if ((i3 & 64) != 0) {
            list2 = templatePreviewFrame.backplateItems;
        }
        if ((i3 & 128) != 0) {
            j = templatePreviewFrame.imagesRevision;
        }
        if ((i3 & 256) != 0) {
            templateTimeState = templatePreviewFrame.time;
        }
        if ((i3 & 512) != 0) {
            list3 = templatePreviewFrame.topOverlays;
        }
        if ((i3 & 1024) != 0) {
            x1nVar = templatePreviewFrame.sticker;
        }
        TemplateStickerLayer x1nVar2 = x1nVar;
        TemplateTimeState templateTimeState2 = templateTimeState;
        long j2 = j;
        boolean z2 = z;
        List list4 = list2;
        int i4 = i2;
        List list5 = list;
        int i5 = i;
        return templatePreviewFrame.b(str, str2, i5, i4, list5, z2, list4, j2, templateTimeState2, list3, x1nVar2);
    }

    public final boolean a() {
        List<TemplateImageItem> list = this.images;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((TemplateImageItem) it.next()).getDofEnabled()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final TemplatePreviewFrame b(@NotNull String pageId, @NotNull String title, int screenWidth, int screenHeight, @NotNull List<TemplateImageItem> images, boolean isMultiImage, @NotNull List<TemplateImageItem> backplateItems, long imagesRevision, @Nullable TemplateTimeState time, @NotNull List<TemplateTopOverlayData> topOverlays, @Nullable TemplateStickerLayer sticker) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(backplateItems, "backplateItems");
        Intrinsics.checkNotNullParameter(topOverlays, "topOverlays");
        return new TemplatePreviewFrame(pageId, title, screenWidth, screenHeight, images, isMultiImage, backplateItems, imagesRevision, time, topOverlays, sticker);
    }

    @NotNull
    public final List<TemplateImageItem> d() {
        return this.backplateItems;
    }

    @NotNull
    public final List<TemplateImageItem> e() {
        return this.images;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplatePreviewFrame)) {
            return false;
        }
        TemplatePreviewFrame templatePreviewFrame = (TemplatePreviewFrame) other;
        return Intrinsics.areEqual(this.pageId, templatePreviewFrame.pageId) && Intrinsics.areEqual(this.title, templatePreviewFrame.title) && this.screenWidth == templatePreviewFrame.screenWidth && this.screenHeight == templatePreviewFrame.screenHeight && Intrinsics.areEqual(this.images, templatePreviewFrame.images) && this.isMultiImage == templatePreviewFrame.isMultiImage && Intrinsics.areEqual(this.backplateItems, templatePreviewFrame.backplateItems) && this.imagesRevision == templatePreviewFrame.imagesRevision && Intrinsics.areEqual(this.time, templatePreviewFrame.time) && Intrinsics.areEqual(this.topOverlays, templatePreviewFrame.topOverlays) && Intrinsics.areEqual(this.sticker, templatePreviewFrame.sticker);
    }

    /* renamed from: f, reason: from getter */
    public final long getImagesRevision() {
        return this.imagesRevision;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    /* renamed from: h, reason: from getter */
    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.pageId.hashCode() * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.screenWidth)) * 31) + Integer.hashCode(this.screenHeight)) * 31) + this.images.hashCode()) * 31) + Boolean.hashCode(this.isMultiImage)) * 31) + this.backplateItems.hashCode()) * 31) + Long.hashCode(this.imagesRevision)) * 31;
        TemplateTimeState templateTimeState = this.time;
        int iHashCode2 = (((iHashCode + (templateTimeState == null ? 0 : templateTimeState.hashCode())) * 31) + this.topOverlays.hashCode()) * 31;
        TemplateStickerLayer x1nVar = this.sticker;
        return iHashCode2 + (x1nVar != null ? x1nVar.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final int getScreenWidth() {
        return this.screenWidth;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final TemplateStickerLayer getSticker() {
        return this.sticker;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final TemplateTimeState getTime() {
        return this.time;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<TemplateTopOverlayData> m() {
        return this.topOverlays;
    }

    public final boolean n() {
        return (this.time == null && this.topOverlays.isEmpty() && this.sticker == null) ? false : true;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getIsMultiImage() {
        return this.isMultiImage;
    }

    @NotNull
    public String toString() {
        return "TemplatePreviewFrame(pageId=" + this.pageId + ", title=" + this.title + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", images=" + this.images + ", isMultiImage=" + this.isMultiImage + ", backplateItems=" + this.backplateItems + ", imagesRevision=" + this.imagesRevision + ", time=" + this.time + ", topOverlays=" + this.topOverlays + ", sticker=" + this.sticker + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ TemplatePreviewFrame(java.lang.String r16, java.lang.String r17, int r18, int r19, java.util.List r20, boolean r21, java.util.List r22, long r23, com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState r25, java.util.List r26, com.oplus.aiunit.vision.TemplateStickerLayer r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r15 = this;
            r0 = r28
            r1 = r0 & 16
            if (r1 == 0) goto Lc
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r7 = r1
            goto Le
        Lc:
            r7 = r20
        Le:
            r1 = r0 & 32
            if (r1 == 0) goto L15
            r1 = 0
            r8 = r1
            goto L17
        L15:
            r8 = r21
        L17:
            r1 = r0 & 64
            if (r1 == 0) goto L21
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r9 = r1
            goto L23
        L21:
            r9 = r22
        L23:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L2b
            r1 = 0
            r10 = r1
            goto L2d
        L2b:
            r10 = r23
        L2d:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r2 = 0
            if (r1 == 0) goto L34
            r12 = r2
            goto L36
        L34:
            r12 = r25
        L36:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L40
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r13 = r1
            goto L42
        L40:
            r13 = r26
        L42:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L51
            r14 = r2
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r2 = r15
            goto L5c
        L51:
            r14 = r27
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
        L5c:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.TemplatePreviewFrame.<init>(java.lang.String, java.lang.String, int, int, java.util.List, boolean, java.util.List, long, com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState, java.util.List, com.oplus.aiunit.vision.x1n, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
