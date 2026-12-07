package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010JZ\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0016R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b&\u0010'R\u0011\u0010*\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/zr6;", "", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "allItems", "", "selectedWidgetId", "", "screenWidth", "screenHeight", "backplateItems", "Landroid/graphics/Bitmap;", "shadeBackground", "<init>", "(Ljava/util/List;Ljava/lang/String;IILjava/util/List;Landroid/graphics/Bitmap;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Ljava/lang/String;IILjava/util/List;Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/zr6;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "Ljava/lang/String;", "getSelectedWidgetId", "I", "f", "d", "e", "Landroid/graphics/Bitmap;", "g", "()Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, "()Z", "isMulti", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditVideoMultiContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditVideoMultiContext.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/preview/EditVideoMultiContext\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,31:1\n295#2,2:32\n774#2:34\n865#2,2:35\n1056#2:37\n774#2:38\n865#2,2:39\n*S KotlinDebug\n*F\n+ 1 EditVideoMultiContext.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/preview/EditVideoMultiContext\n*L\n20#1:32,2\n25#1:34\n25#1:35,2\n26#1:37\n29#1:38\n29#1:39,2\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.zr6, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class EditVideoMultiContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateImageItem> allItems;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String selectedWidgetId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int screenWidth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int screenHeight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateImageItem> backplateItems;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap shadeBackground;

    public EditVideoMultiContext(@NotNull List<TemplateImageItem> allItems, @NotNull String selectedWidgetId, int i, int i2, @NotNull List<TemplateImageItem> backplateItems, @Nullable Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(allItems, "allItems");
        Intrinsics.checkNotNullParameter(selectedWidgetId, "selectedWidgetId");
        Intrinsics.checkNotNullParameter(backplateItems, "backplateItems");
        this.allItems = allItems;
        this.selectedWidgetId = selectedWidgetId;
        this.screenWidth = i;
        this.screenHeight = i2;
        this.backplateItems = backplateItems;
        this.shadeBackground = bitmap;
    }

    public static /* synthetic */ EditVideoMultiContext b(EditVideoMultiContext editVideoMultiContext, List list, String str, int i, int i2, List list2, Bitmap bitmap, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = editVideoMultiContext.allItems;
        }
        if ((i3 & 2) != 0) {
            str = editVideoMultiContext.selectedWidgetId;
        }
        if ((i3 & 4) != 0) {
            i = editVideoMultiContext.screenWidth;
        }
        if ((i3 & 8) != 0) {
            i2 = editVideoMultiContext.screenHeight;
        }
        if ((i3 & 16) != 0) {
            list2 = editVideoMultiContext.backplateItems;
        }
        if ((i3 & 32) != 0) {
            bitmap = editVideoMultiContext.shadeBackground;
        }
        List list3 = list2;
        Bitmap bitmap2 = bitmap;
        return editVideoMultiContext.a(list, str, i, i2, list3, bitmap2);
    }

    @NotNull
    public final EditVideoMultiContext a(@NotNull List<TemplateImageItem> allItems, @NotNull String selectedWidgetId, int screenWidth, int screenHeight, @NotNull List<TemplateImageItem> backplateItems, @Nullable Bitmap shadeBackground) {
        Intrinsics.checkNotNullParameter(allItems, "allItems");
        Intrinsics.checkNotNullParameter(selectedWidgetId, "selectedWidgetId");
        Intrinsics.checkNotNullParameter(backplateItems, "backplateItems");
        return new EditVideoMultiContext(allItems, selectedWidgetId, screenWidth, screenHeight, backplateItems, shadeBackground);
    }

    @NotNull
    public final List<TemplateImageItem> c() {
        return this.allItems;
    }

    @NotNull
    public final List<TemplateImageItem> d() {
        return this.backplateItems;
    }

    /* renamed from: e, reason: from getter */
    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditVideoMultiContext)) {
            return false;
        }
        EditVideoMultiContext editVideoMultiContext = (EditVideoMultiContext) other;
        return Intrinsics.areEqual(this.allItems, editVideoMultiContext.allItems) && Intrinsics.areEqual(this.selectedWidgetId, editVideoMultiContext.selectedWidgetId) && this.screenWidth == editVideoMultiContext.screenWidth && this.screenHeight == editVideoMultiContext.screenHeight && Intrinsics.areEqual(this.backplateItems, editVideoMultiContext.backplateItems) && Intrinsics.areEqual(this.shadeBackground, editVideoMultiContext.shadeBackground);
    }

    /* renamed from: f, reason: from getter */
    public final int getScreenWidth() {
        return this.screenWidth;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Bitmap getShadeBackground() {
        return this.shadeBackground;
    }

    public final boolean h() {
        return this.allItems.size() > 1;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.allItems.hashCode() * 31) + this.selectedWidgetId.hashCode()) * 31) + Integer.hashCode(this.screenWidth)) * 31) + Integer.hashCode(this.screenHeight)) * 31) + this.backplateItems.hashCode()) * 31;
        Bitmap bitmap = this.shadeBackground;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    @Nullable
    public final TemplateImageItem i() {
        Object next;
        Iterator<T> it = this.allItems.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TemplateImageItem) next).getWidgetId(), this.selectedWidgetId)) {
                break;
            }
        }
        return (TemplateImageItem) next;
    }

    @NotNull
    public String toString() {
        return "EditVideoMultiContext(allItems=" + this.allItems + ", selectedWidgetId=" + this.selectedWidgetId + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", backplateItems=" + this.backplateItems + ", shadeBackground=" + this.shadeBackground + ")";
    }
}
