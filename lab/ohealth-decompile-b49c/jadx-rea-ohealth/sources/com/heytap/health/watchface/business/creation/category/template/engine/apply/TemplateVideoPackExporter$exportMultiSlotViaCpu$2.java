package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewComposer;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.b;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.gdn;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.stm;
import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$exportMultiSlotViaCpu$2", f = "TemplateVideoPackExporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateVideoPackExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$exportMultiSlotViaCpu$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1959:1\n1#2:1960\n1761#3,3:1961\n*S KotlinDebug\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$exportMultiSlotViaCpu$2\n*L\n1625#1:1961,3\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackExporter$exportMultiSlotViaCpu$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateVideoPackExporter.SlotDepthExport>, Object> {
    final /* synthetic */ List<TemplateImageItem> $backplateItems;
    final /* synthetic */ List<TemplateImageItem> $imageItems;
    final /* synthetic */ File $outputRoot;
    final /* synthetic */ d.SlotOverlayBundle $overlayBundle;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ PackDepthSplitLayout $sdkLayout;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackExporter$exportMultiSlotViaCpu$2(int i, int i2, List<TemplateImageItem> list, List<TemplateImageItem> list2, d.SlotOverlayBundle slotOverlayBundle, File file, PackDepthSplitLayout packDepthSplitLayout, Continuation<? super TemplateVideoPackExporter$exportMultiSlotViaCpu$2> continuation) {
        super(2, continuation);
        this.$screenW = i;
        this.$screenH = i2;
        this.$imageItems = list;
        this.$backplateItems = list2;
        this.$overlayBundle = slotOverlayBundle;
        this.$outputRoot = file;
        this.$sdkLayout = packDepthSplitLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoPackExporter$exportMultiSlotViaCpu$2(this.$screenW, this.$screenH, this.$imageItems, this.$backplateItems, this.$overlayBundle, this.$outputRoot, this.$sdkLayout, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        d.SlotOverlayBundle slotOverlayBundle;
        TemplateStickerLayer sticker;
        Bitmap bitmap;
        boolean z;
        String str;
        boolean z2;
        Bitmap bgBitmap;
        boolean z3;
        List<TemplateImageItem> list;
        boolean z4;
        List<TemplateTopOverlayData> listC;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.$screenW, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.$screenH, 1);
        b.CompositeResult compositeResultC = com.heytap.health.watchface.business.creation.category.template.preview.b.a.c(this.$imageItems, iCoerceAtLeast, iCoerceAtLeast2, this.$backplateItems);
        if (compositeResultC == null) {
            throw new IllegalStateException("multi cpu compositor export failed");
        }
        Bitmap bitmapL = TemplatePreviewComposer.a.l(compositeResultC.getBgBitmap(), compositeResultC.getFgBitmap(), iCoerceAtLeast, iCoerceAtLeast2);
        if (bitmapL == null && (bitmapL = compositeResultC.getFgBitmap()) == null && (bitmapL = compositeResultC.getBgBitmap()) == null) {
            throw new IllegalStateException("multi cpu static merge failed");
        }
        d.SlotOverlayBundle slotOverlayBundle2 = this.$overlayBundle;
        TemplateTimeState time = slotOverlayBundle2 != null ? slotOverlayBundle2.getTime() : null;
        if (time != null) {
            gdn gdnVar = gdn.a;
            if (gdnVar.b(time) != null) {
                bitmapL = gdnVar.a(bitmapL, time, iCoerceAtLeast, iCoerceAtLeast2);
                hnp.d("TemplateVideoPackExporter", "exportMultiSlotViaCpu timeBg baked onto bg " + iCoerceAtLeast + "x" + iCoerceAtLeast2);
            }
        }
        Bitmap bitmap2 = bitmapL;
        File file = new File(this.$outputRoot, "bg");
        File file2 = new File(this.$outputRoot, "portrait");
        file.mkdirs();
        file2.mkdirs();
        TemplateVideoPackExporter templateVideoPackExporter = TemplateVideoPackExporter.a;
        templateVideoPackExporter.l0(file, bitmap2, iCoerceAtLeast, iCoerceAtLeast2);
        d.SlotOverlayBundle slotOverlayBundle3 = this.$overlayBundle;
        boolean z5 = ((slotOverlayBundle3 == null || (listC = slotOverlayBundle3.c()) == null || !(listC.isEmpty() ^ true)) && ((slotOverlayBundle = this.$overlayBundle) == null || (sticker = slotOverlayBundle.getSticker()) == null || (bitmap = sticker.getBitmap()) == null || !(bitmap.isRecycled() ^ true))) ? false : true;
        if (z5) {
            boolean z6 = z5;
            d.SlotOverlayBundle slotOverlayBundle4 = this.$overlayBundle;
            if (slotOverlayBundle4 != null) {
                str = "x";
                z2 = false;
                z = z6;
                Bitmap bitmapS = TemplateVideoPackExporter.s(templateVideoPackExporter, slotOverlayBundle4, iCoerceAtLeast, iCoerceAtLeast2, false, false, 16, null);
                templateVideoPackExporter.l0(file2, bitmapS, iCoerceAtLeast, iCoerceAtLeast2);
                if (!bitmapS.isRecycled()) {
                    bitmapS.recycle();
                }
                bgBitmap = compositeResultC.getBgBitmap();
                if (bgBitmap != null) {
                    bgBitmap.recycle();
                }
                if (compositeResultC.getFgBitmap() != null && compositeResultC.getFgBitmap() != compositeResultC.getBgBitmap() && !compositeResultC.getFgBitmap().isRecycled()) {
                    compositeResultC.getFgBitmap().recycle();
                }
                if (bitmap2 != compositeResultC.getBgBitmap() && bitmap2 != compositeResultC.getFgBitmap() && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                z3 = z2;
                TemplateVideoPackExporter.i0(templateVideoPackExporter, 0, this.$sdkLayout, file, file2, iCoerceAtLeast, iCoerceAtLeast2, false, false, null, null, 960, null);
                hnp.d("TemplateVideoPackExporter", "exportMultiSlotViaCpu composited slots=" + this.$imageItems.size() + " backplate=" + this.$backplateItems.size() + " -> mergedBg " + iCoerceAtLeast + str + iCoerceAtLeast2 + " fgOverlay=" + z);
                PackDepthSplitLayout packDepthSplitLayout = this.$sdkLayout;
                ExportTimeRange exportTimeRange = TemplateVideoPackExporter.STATIC_TIME_RANGE;
                list = this.$imageItems;
                if ((list instanceof Collection) || !list.isEmpty()) {
                    for (TemplateImageItem templateImageItem : list) {
                        if (templateImageItem.getDofEnabled() && stm.a.a(templateImageItem)) {
                            z4 = true;
                            break;
                        }
                    }
                    z4 = z3;
                } else {
                    z4 = z3;
                }
                return new TemplateVideoPackExporter.SlotDepthExport(file, file2, null, packDepthSplitLayout, exportTimeRange, "cpu-compositor-multi", false, z4, 0, 0, null, AnalyticsListener.EVENT_PLAYER_RELEASED, null);
            }
            z = z6;
        } else {
            z = z5;
        }
        str = "x";
        z2 = false;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(0);
        templateVideoPackExporter.l0(file2, bitmapCreateBitmap, 1, 1);
        if (!bitmapCreateBitmap.isRecycled()) {
            bitmapCreateBitmap.recycle();
        }
        bgBitmap = compositeResultC.getBgBitmap();
        if (bgBitmap != null) {
        }
        if (compositeResultC.getFgBitmap() != null) {
            compositeResultC.getFgBitmap().recycle();
        }
        if (bitmap2 != compositeResultC.getBgBitmap()) {
            bitmap2.recycle();
        }
        z3 = z2;
        TemplateVideoPackExporter.i0(templateVideoPackExporter, 0, this.$sdkLayout, file, file2, iCoerceAtLeast, iCoerceAtLeast2, false, false, null, null, 960, null);
        hnp.d("TemplateVideoPackExporter", "exportMultiSlotViaCpu composited slots=" + this.$imageItems.size() + " backplate=" + this.$backplateItems.size() + " -> mergedBg " + iCoerceAtLeast + str + iCoerceAtLeast2 + " fgOverlay=" + z);
        PackDepthSplitLayout packDepthSplitLayout2 = this.$sdkLayout;
        ExportTimeRange exportTimeRange2 = TemplateVideoPackExporter.STATIC_TIME_RANGE;
        list = this.$imageItems;
        if (list instanceof Collection) {
            while (r0.hasNext()) {
            }
            z4 = z3;
        }
        return new TemplateVideoPackExporter.SlotDepthExport(file, file2, null, packDepthSplitLayout2, exportTimeRange2, "cpu-compositor-multi", false, z4, 0, 0, null, AnalyticsListener.EVENT_PLAYER_RELEASED, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateVideoPackExporter.SlotDepthExport> continuation) {
        return ((TemplateVideoPackExporter$exportMultiSlotViaCpu$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
