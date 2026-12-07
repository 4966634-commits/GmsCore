package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.a;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.stm;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001:\u00016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u0004\u0018\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\"\u0010#J?\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010(JA\u0010*\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0014J\u0019\u0010/\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b/\u0010\u001dJ9\u00100\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010!J\u001f\u00101\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0012H\u0002¢\u0006\u0004\b1\u00102J\u001b\u00104\u001a\u0004\u0018\u00010\n2\b\u00103\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/b;", "", "<init>", "()V", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "backplateItems", "", "screenW", "screenH", "Landroid/graphics/Bitmap;", "b", "(Ljava/util/List;II)Landroid/graphics/Bitmap;", "items", "Lcom/heytap/health/watchface/business/creation/category/template/preview/b$a;", "c", "(Ljava/util/List;IILjava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/preview/b$a;", "item", "", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "Landroid/graphics/Canvas;", "fgDraw", "Landroid/graphics/Paint;", "paint", "f", "(Landroid/graphics/Canvas;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Paint;II)Z", "", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "slotW", "slotH", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIII)Landroid/graphics/Bitmap;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)Landroid/graphics/Bitmap;", "canvas", "recycleLayer", "", "e", "(Landroid/graphics/Canvas;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILandroid/graphics/Paint;Z)V", "isForeground", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZIIII)Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/Bitmap;", "n", CmcdData.OBJECT_TYPE_INIT_SEGMENT, TtmlNode.TAG_P, "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Z)Z", "path", "d", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiSlotImageCompositor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiSlotImageCompositor.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/MultiSlotImageCompositor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,428:1\n1#2:429\n1869#3,2:430\n1869#3,2:432\n774#3:434\n865#3,2:435\n774#3:437\n865#3,2:438\n1869#3,2:440\n1869#3,2:442\n1869#3,2:444\n774#3:446\n865#3,2:447\n774#3:449\n865#3,2:450\n1869#3,2:452\n1869#3,2:454\n*S KotlinDebug\n*F\n+ 1 MultiSlotImageCompositor.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/MultiSlotImageCompositor\n*L\n44#1:430,2\n66#1:432,2\n71#1:434\n71#1:435,2\n72#1:437\n72#1:438,2\n74#1:440,2\n97#1:442,2\n144#1:444,2\n159#1:446\n159#1:447,2\n160#1:449\n160#1:450,2\n162#1:452,2\n167#1:454,2\n*E\n"})
/* loaded from: classes2.dex */
public final class b {

    @NotNull
    public static final b a = new b();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0013\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/b$a;", "", "", "bgPath", "fgPath", "Landroid/graphics/Bitmap;", "bgBitmap", "fgBitmap", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getBgPath", "b", "getFgPath", "c", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.b$a, reason: from toString */
    public static final /* data */ class CompositeResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String bgPath;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String fgPath;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap bgBitmap;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap fgBitmap;

        public CompositeResult(@Nullable String str, @Nullable String str2, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2) {
            this.bgPath = str;
            this.fgPath = str2;
            this.bgBitmap = bitmap;
            this.fgBitmap = bitmap2;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Bitmap getBgBitmap() {
            return this.bgBitmap;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Bitmap getFgBitmap() {
            return this.fgBitmap;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompositeResult)) {
                return false;
            }
            CompositeResult compositeResult = (CompositeResult) other;
            return Intrinsics.areEqual(this.bgPath, compositeResult.bgPath) && Intrinsics.areEqual(this.fgPath, compositeResult.fgPath) && Intrinsics.areEqual(this.bgBitmap, compositeResult.bgBitmap) && Intrinsics.areEqual(this.fgBitmap, compositeResult.fgBitmap);
        }

        public int hashCode() {
            String str = this.bgPath;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.fgPath;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Bitmap bitmap = this.bgBitmap;
            int iHashCode3 = (iHashCode2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            Bitmap bitmap2 = this.fgBitmap;
            return iHashCode3 + (bitmap2 != null ? bitmap2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CompositeResult(bgPath=" + this.bgPath + ", fgPath=" + this.fgPath + ", bgBitmap=" + this.bgBitmap + ", fgBitmap=" + this.fgBitmap + ")";
        }
    }

    public static final Bitmap q(a.FrameLayers use) {
        Intrinsics.checkNotNullParameter(use, "$this$use");
        return use.getMerged();
    }

    @Nullable
    public final Bitmap b(@NotNull List<TemplateImageItem> backplateItems, int screenW, int screenH) {
        Intrinsics.checkNotNullParameter(backplateItems, "backplateItems");
        if (backplateItems.isEmpty() || screenW <= 0 || screenH <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(screenW, screenH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        Iterator<T> it = backplateItems.iterator();
        while (it.hasNext()) {
            a.e(canvas, (TemplateImageItem) it.next(), screenW, screenH, paint, true);
        }
        return bitmapCreateBitmap;
    }

    @Nullable
    public final CompositeResult c(@NotNull List<TemplateImageItem> items, int screenW, int screenH, @NotNull List<TemplateImageItem> backplateItems) {
        boolean z;
        Bitmap bitmapL;
        int i = screenW;
        int i2 = screenH;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(backplateItems, "backplateItems");
        if ((items.isEmpty() && backplateItems.isEmpty()) || i <= 0 || i2 <= 0) {
            return null;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i2, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        Iterator<T> it = backplateItems.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            int i3 = i2;
            Paint paint2 = paint;
            int i4 = i;
            a.e(canvas, (TemplateImageItem) it.next(), i4, i3, paint2, true);
            i = i4;
            paint = paint2;
            i2 = i3;
            z2 = true;
        }
        if (z2 || (bitmapL = l(items)) == null) {
            z = z2;
        } else {
            canvas.drawBitmap(bitmapL, (Rect) null, new Rect(0, 0, i, i2), paint);
            bitmapL.recycle();
            hnp.a("MultiSlotImageCompositor", "composeForPackApply bg fallback shared slot_m plate");
            z = true;
        }
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            if (templateImageItem.getBehindTime() && templateImageItem.getDofEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            TemplateImageItem templateImageItem2 = (TemplateImageItem) obj2;
            if (!templateImageItem2.getBehindTime() || !templateImageItem2.getDofEnabled()) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        boolean z3 = false;
        while (it2.hasNext()) {
            Canvas canvas3 = canvas2;
            ArrayList arrayList3 = arrayList;
            z3 = a.f(canvas3, (TemplateImageItem) it2.next(), paint, i, i2) || z3;
            canvas2 = canvas3;
            arrayList = arrayList3;
            i = screenW;
            i2 = screenH;
        }
        Canvas canvas4 = canvas2;
        Iterator it3 = arrayList.iterator();
        boolean z4 = z3;
        while (it3.hasNext()) {
            z4 = a.f(canvas4, (TemplateImageItem) it3.next(), paint, screenW, screenH) || z4;
        }
        if (!z && !z4) {
            return null;
        }
        hnp.d("MultiSlotImageCompositor", "composeForPackApply done slots=" + items.size() + " backplate=" + backplateItems.size() + " drewBg=" + z + " drewFg=" + z4 + " size=" + screenW + "x" + screenH);
        return new CompositeResult(null, null, bitmapCreateBitmap, bitmapCreateBitmap2);
    }

    public final Bitmap d(String path) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ln1.b(path));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (Bitmap) objM4889constructorimpl;
    }

    public final void e(Canvas canvas, TemplateImageItem item, int screenW, int screenH, Paint paint, boolean recycleLayer) {
        Integer numValueOf = Integer.valueOf(item.getWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : screenW;
        Integer numValueOf2 = Integer.valueOf(item.getHeightPx());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : screenH;
        Rect rect = new Rect(item.getPositionX(), item.getPositionY(), item.getPositionX() + iIntValue, item.getPositionY() + iIntValue2);
        Bitmap bitmapH = h(item, false, iIntValue, iIntValue2, screenW, screenH);
        if (bitmapH != null) {
            canvas.drawBitmap(bitmapH, (Rect) null, rect, paint);
            if (recycleLayer && a.o(item, false)) {
                bitmapH.recycle();
            }
        }
    }

    public final boolean f(Canvas fgDraw, TemplateImageItem item, Paint paint, int screenW, int screenH) {
        if (item.getLocked()) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(item.getWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : screenW;
        Integer numValueOf2 = Integer.valueOf(item.getHeightPx());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : screenH;
        Rect rect = new Rect(item.getPositionX(), item.getPositionY(), item.getPositionX() + iIntValue, item.getPositionY() + iIntValue2);
        String strK = k(item);
        if (strK != null) {
            Bitmap bitmapD = d(strK);
            if (bitmapD != null) {
                fgDraw.drawBitmap(bitmapD, (Rect) null, rect, paint);
                bitmapD.recycle();
                hnp.a("MultiSlotImageCompositor", "composeForPackApply fg widgetId=" + item.getWidgetId() + " path=" + strK);
                return true;
            }
        } else {
            Bitmap bitmapJ = j(item, iIntValue, iIntValue2, screenW, screenH);
            if (bitmapJ != null) {
                fgDraw.drawBitmap(bitmapJ, (Rect) null, rect, paint);
                bitmapJ.recycle();
                hnp.a("MultiSlotImageCompositor", "composeForPackApply fg fallback widgetId=" + item.getWidgetId());
                return true;
            }
        }
        return false;
    }

    public final boolean g(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getEditVersion() > 0 || item.getUserImageReplaced();
    }

    public final Bitmap h(TemplateImageItem item, boolean isForeground, int slotW, int slotH, int screenW, int screenH) {
        Bitmap bitmapD;
        Bitmap bitmapD2;
        if (isForeground) {
            String strI = i(item);
            if (strI == null || StringsKt.isBlank(strI)) {
                hnp.a("MultiSlotImageCompositor", "resolveLayerBitmap fg empty widgetId=" + item.getWidgetId());
                return null;
            }
            Bitmap bitmapD3 = d(strI);
            if (bitmapD3 == null) {
                return null;
            }
            hnp.a("MultiSlotImageCompositor", "resolveLayerBitmap fg decode widgetId=" + item.getWidgetId() + " path=" + strI);
            return bitmapD3;
        }
        if (item.getLocked()) {
            return m(item);
        }
        String strJ = stm.a.j(item);
        if (g(item)) {
            Bitmap bitmapP = p(item, slotW, slotH, screenW, screenH);
            if (bitmapP != null) {
                hnp.a("MultiSlotImageCompositor", "resolveLayerBitmap bg synthesize edited widgetId=" + item.getWidgetId() + " userReplaced=" + item.getUserImageReplaced() + " editVersion=" + item.getEditVersion());
                return bitmapP;
            }
            hnp.g("MultiSlotImageCompositor", "resolveLayerBitmap bg synthesize edited failed widgetId=" + item.getWidgetId() + ", fallback path=" + strJ);
        }
        if (g(item) && strJ != null && !StringsKt.isBlank(strJ) && (bitmapD2 = d(strJ)) != null) {
            hnp.a("MultiSlotImageCompositor", "resolveLayerBitmap bg decode edited widgetId=" + item.getWidgetId() + " path=" + strJ);
            return bitmapD2;
        }
        Bitmap bitmapP2 = p(item, slotW, slotH, screenW, screenH);
        if (bitmapP2 != null) {
            hnp.a("MultiSlotImageCompositor", "resolveLayerBitmap bg synthesize widgetId=" + item.getWidgetId());
            return bitmapP2;
        }
        if (strJ == null || (bitmapD = a.d(strJ)) == null) {
            return null;
        }
        hnp.a("MultiSlotImageCompositor", "resolveLayerBitmap bg decode fallback widgetId=" + item.getWidgetId() + " path=" + strJ);
        return bitmapD;
    }

    public final String i(TemplateImageItem item) {
        String fgPath;
        String strK = stm.a.k(item);
        if (strK != null) {
            return strK;
        }
        if (!item.getBehindTime() || g(item) || (fgPath = item.getFgPath()) == null || StringsKt.isBlank(fgPath) || !new File(fgPath).exists()) {
            return null;
        }
        return fgPath;
    }

    public final Bitmap j(TemplateImageItem item, int slotW, int slotH, int screenW, int screenH) {
        Bitmap bitmapD;
        String strJ = stm.a.j(item);
        if (strJ != null && !StringsKt.isBlank(strJ) && (bitmapD = d(strJ)) != null) {
            hnp.a("MultiSlotImageCompositor", "resolvePackApplySlotFallback bgPath widgetId=" + item.getWidgetId());
            return bitmapD;
        }
        Bitmap bitmapP = p(item, slotW, slotH, screenW, screenH);
        if (bitmapP == null) {
            return null;
        }
        hnp.a("MultiSlotImageCompositor", "resolvePackApplySlotFallback synthesize widgetId=" + item.getWidgetId());
        return bitmapP;
    }

    public final String k(TemplateImageItem item) {
        String strI;
        String strM = stm.a.m(item);
        if (strM != null) {
            return strM;
        }
        if (n(item) && (strI = i(item)) != null) {
            return strI;
        }
        String fgPath = item.getFgPath();
        if (fgPath == null || StringsKt.isBlank(fgPath) || !new File(fgPath).exists()) {
            return null;
        }
        return fgPath;
    }

    public final Bitmap l(List<TemplateImageItem> items) {
        String strJ;
        List<TemplateImageItem> list = items;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                strJ = null;
                break;
            }
            strJ = stm.a.j((TemplateImageItem) it.next());
            if (strJ == null || !StringsKt.contains$default((CharSequence) strJ, (CharSequence) "slot_m", false, 2, (Object) null)) {
                strJ = null;
            }
            if (strJ != null) {
                break;
            }
        }
        if (strJ == null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    strJ = null;
                    break;
                }
                strJ = stm.a.j((TemplateImageItem) it2.next());
                if (strJ != null) {
                    break;
                }
            }
        }
        if (strJ != null) {
            return a.d(strJ);
        }
        return null;
    }

    public final Bitmap m(TemplateImageItem item) {
        Bitmap bitmapD;
        String strJ = stm.a.j(item);
        if (strJ != null && !StringsKt.isBlank(strJ) && (bitmapD = d(strJ)) != null) {
            return bitmapD;
        }
        Bitmap origin = item.getOrigin();
        if (origin != null) {
            return origin.copy(Bitmap.Config.ARGB_8888, false);
        }
        return null;
    }

    public final boolean n(TemplateImageItem item) {
        String fgPath;
        if (item.getLocked()) {
            return false;
        }
        if (stm.a.a(item)) {
            return true;
        }
        if (item.getBehindTime() && !g(item) && (fgPath = item.getFgPath()) != null) {
            if (StringsKt.isBlank(fgPath)) {
                fgPath = null;
            }
            if (fgPath != null) {
                return new File(fgPath).exists();
            }
        }
        return false;
    }

    public final boolean o(TemplateImageItem item, boolean isForeground) {
        if (isForeground || item.getLocked()) {
            return true;
        }
        return g(item);
    }

    public final Bitmap p(TemplateImageItem item, int slotW, int slotH, int screenW, int screenH) {
        if (item.getOrigin() == null) {
            return null;
        }
        a.FrameLayers frameLayersM = a.a.m((!item.getBehindTime() && item.getPenetrationEnabled()) ? TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null) : item, slotW, slotH, screenW, screenH);
        if (frameLayersM != null) {
            return (Bitmap) frameLayersM.f(true, new Function1() { // from class: com.oplus.aiunit.vision.jlc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.health.watchface.business.creation.category.template.preview.b.q((a.FrameLayers) obj);
                }
            });
        }
        return null;
    }
}
