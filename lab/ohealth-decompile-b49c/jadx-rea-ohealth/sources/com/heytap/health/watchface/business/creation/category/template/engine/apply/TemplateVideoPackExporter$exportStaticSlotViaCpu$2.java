package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewComposer;
import com.heytap.health.watchface.business.creation.category.template.preview.g;
import com.oplus.aiunit.vision.FgStripWriteResult;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.eva;
import com.oplus.aiunit.vision.fom;
import com.oplus.aiunit.vision.g0n;
import com.oplus.aiunit.vision.gva;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.r78;
import com.oplus.aiunit.vision.stm;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$exportStaticSlotViaCpu$2", f = "TemplateVideoPackExporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateVideoPackExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$exportStaticSlotViaCpu$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1959:1\n1#2:1960\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackExporter$exportStaticSlotViaCpu$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateVideoPackExporter.SlotDepthExport>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $editableWorkspaceRoot;
    final /* synthetic */ boolean $isLinkage;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ File $outputRoot;
    final /* synthetic */ d.SlotOverlayBundle $overlayBundle;
    final /* synthetic */ String $packRoot;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ PackDepthSplitLayout $sdkLayout;
    final /* synthetic */ int $slotIndex;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackExporter$exportStaticSlotViaCpu$2(int i, int i2, TemplateImageItem templateImageItem, int i3, String str, String str2, Context context, boolean z, d.SlotOverlayBundle slotOverlayBundle, File file, PackDepthSplitLayout packDepthSplitLayout, Continuation<? super TemplateVideoPackExporter$exportStaticSlotViaCpu$2> continuation) {
        super(2, continuation);
        this.$screenW = i;
        this.$screenH = i2;
        this.$item = templateImageItem;
        this.$slotIndex = i3;
        this.$editableWorkspaceRoot = str;
        this.$packRoot = str2;
        this.$context = context;
        this.$isLinkage = z;
        this.$overlayBundle = slotOverlayBundle;
        this.$outputRoot = file;
        this.$sdkLayout = packDepthSplitLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateVideoPackExporter$exportStaticSlotViaCpu$2(this.$screenW, this.$screenH, this.$item, this.$slotIndex, this.$editableWorkspaceRoot, this.$packRoot, this.$context, this.$isLinkage, this.$overlayBundle, this.$outputRoot, this.$sdkLayout, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bitmap bitmap;
        Integer numBoxInt;
        int i;
        Bitmap bitmap2;
        Bitmap bitmap3;
        String str;
        Triple triple;
        Integer num;
        d.SlotOverlayBundle slotOverlayBundle;
        Bitmap bitmapD;
        Bitmap bitmapC;
        TemplateStickerLayer sticker;
        Bitmap bitmap4;
        String bgShadeMask;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.$screenW, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.$screenH, 1);
        g.VpStaticPreviewLayers vpStaticPreviewLayersO = com.heytap.health.watchface.business.creation.category.template.preview.g.a.o(this.$item, iCoerceAtLeast, iCoerceAtLeast2, this.$slotIndex, this.$editableWorkspaceRoot, this.$packRoot);
        hnp.d("TemplateVideoPackExporter", "exportStaticSlotViaCpu baked slot=" + this.$slotIndex + " bgSource=" + vpStaticPreviewLayersO.getBgSource() + " fgSource=" + vpStaticPreviewLayersO.getFgSource() + " bgPath=" + this.$item.getBgPath() + " fgPath=" + this.$item.getFgPath());
        boolean zF = stm.a.f(this.$item);
        Bitmap background = vpStaticPreviewLayersO.getBackground();
        if (!zF || (bgShadeMask = this.$item.getBgShadeMask()) == null || StringsKt.isBlank(bgShadeMask)) {
            bitmap = background;
        } else {
            Bitmap bitmapB = fom.b(fom.a, this.$item, g0n.k(g0n.a, this.$context, this.$item, null, null, null, null, null, 124, null), null, null, null, 12, null);
            if (bitmapB != null) {
                if (background != null && background != bitmapB && !background.isRecycled()) {
                    background.recycle();
                }
                bitmap = bitmapB;
            }
        }
        Bitmap foreground = vpStaticPreviewLayersO.getForeground();
        if (bitmap == null && foreground == null) {
            throw new IllegalStateException("slot=" + this.$slotIndex + " static apply missing baked layers bgPath=" + this.$item.getBgPath() + " fgPath=" + this.$item.getFgPath() + " editVersion=" + this.$item.getEditVersion());
        }
        if (foreground == null && zF) {
            throw new IllegalStateException("slot=" + this.$slotIndex + " shadeSplit pack fg missing baked=" + this.$item.getFgPath());
        }
        b bVar = b.a;
        boolean zM = b.m(bVar, this.$item, this.$isLinkage, false, 4, null);
        boolean zP = b.p(bVar, this.$item, false, this.$isLinkage, 2, null);
        d.SlotOverlayBundle slotOverlayBundle2 = this.$overlayBundle;
        boolean z = slotOverlayBundle2 != null && slotOverlayBundle2.d();
        d.SlotOverlayBundle slotOverlayBundle3 = this.$overlayBundle;
        boolean z2 = (slotOverlayBundle3 == null || (sticker = slotOverlayBundle3.getSticker()) == null || (bitmap4 = sticker.getBitmap()) == null || !(bitmap4.isRecycled() ^ true)) ? false : true;
        boolean zJ = bVar.j(this.$item, z2, this.$isLinkage, false);
        hnp.d("TemplateVideoPackExporter", "stickerKitBg slot=" + this.$slotIndex + " bake=" + zJ + " sticker=" + z2 + " mergeToBg=" + zP + " linkage=" + this.$isLinkage);
        String str2 = zF ? "cpu-sxjk-baked" : "cpu-baked";
        if (zM) {
            Bitmap bitmapA = eva.a.a(this.$item, foreground, iCoerceAtLeast, iCoerceAtLeast2);
            if (bitmapA == null) {
                bitmapA = foreground;
            }
            d.SlotOverlayBundle slotOverlayBundle4 = this.$overlayBundle;
            if (slotOverlayBundle4 == null || (bitmapD = c.a.d(bitmap, slotOverlayBundle4, iCoerceAtLeast, iCoerceAtLeast2)) == null) {
                bitmapD = bitmap;
            }
            d.SlotOverlayBundle slotOverlayBundle5 = this.$overlayBundle;
            if (slotOverlayBundle5 == null || (bitmapC = c.a.c(bitmapA, slotOverlayBundle5, iCoerceAtLeast, iCoerceAtLeast2)) == null) {
                bitmapC = bitmapA;
            }
            File file = new File(this.$outputRoot, "bg");
            File file2 = new File(this.$outputRoot, "bg_no_text");
            File file3 = new File(this.$outputRoot, "portrait");
            file.mkdirs();
            file2.mkdirs();
            file3.mkdirs();
            if (bitmapD != null) {
                TemplateVideoPackExporter.a.l0(file, bitmapD, iCoerceAtLeast, iCoerceAtLeast2);
            }
            if (bitmap != null) {
                TemplateVideoPackExporter.a.l0(file2, bitmap, iCoerceAtLeast, iCoerceAtLeast2);
            }
            if (bitmapC != null) {
                FgStripWriteResult fgStripWriteResultK = r78.a.l(bitmapC, this.$item, file3);
                if (fgStripWriteResultK == null) {
                    fgStripWriteResultK = r78.a.k(this.$item, file3);
                }
                numBoxInt = Boxing.boxInt(fgStripWriteResultK.getWidth());
                Integer stripHeight = fgStripWriteResultK.getStripHeight();
                if (bitmapD != null && bitmapD != bitmap && !bitmapD.isRecycled()) {
                    bitmapD.recycle();
                }
                if (bitmapC != null && bitmapC != bitmapA && bitmapC != foreground && !bitmapC.isRecycled()) {
                    bitmapC.recycle();
                }
                if (bitmapA != null && bitmapA != foreground && bitmapA != bitmap && !bitmapA.isRecycled()) {
                    bitmapA.recycle();
                }
                triple = new Triple(file, file3, file2);
                str = "cpu-linkage-framesplit-depthon";
                num = stripHeight;
                bitmap3 = bitmap;
            }
        } else {
            numBoxInt = null;
            if (zP) {
                Bitmap bitmapL = TemplatePreviewComposer.a.l(bitmap, foreground, iCoerceAtLeast, iCoerceAtLeast2);
                if (bitmapL == null) {
                    if (foreground != null) {
                        bitmapL = foreground;
                    } else {
                        if (bitmap == null) {
                            throw new IllegalStateException("slot=" + this.$slotIndex + " cpu static merge failed");
                        }
                        bitmapL = bitmap;
                    }
                }
                TemplateVideoPackExporter templateVideoPackExporter = TemplateVideoPackExporter.a;
                Bitmap bitmap5 = bitmapL;
                Pair pairN0 = templateVideoPackExporter.n0(this.$outputRoot, bitmap5, iCoerceAtLeast, iCoerceAtLeast2, this.$sdkLayout);
                iCoerceAtLeast = iCoerceAtLeast;
                iCoerceAtLeast2 = iCoerceAtLeast2;
                if (z && (slotOverlayBundle = this.$overlayBundle) != null) {
                    Bitmap bitmapS = TemplateVideoPackExporter.s(templateVideoPackExporter, slotOverlayBundle, iCoerceAtLeast, iCoerceAtLeast2, false, !zJ, 8, null);
                    templateVideoPackExporter.l0((File) pairN0.getSecond(), bitmapS, iCoerceAtLeast, iCoerceAtLeast2);
                    if (!bitmapS.isRecycled()) {
                        bitmapS.recycle();
                    }
                }
                if (bitmap5 != bitmap && bitmap5 != foreground && !bitmap5.isRecycled()) {
                    bitmap5.recycle();
                }
                str = str2;
                triple = new Triple(pairN0.getFirst(), pairN0.getSecond(), null);
                bitmap3 = bitmap;
            } else {
                d.SlotOverlayBundle slotOverlayBundle6 = this.$overlayBundle;
                if (slotOverlayBundle6 != null) {
                    Bitmap bitmapB2 = c.a.b(foreground, slotOverlayBundle6, iCoerceAtLeast, iCoerceAtLeast2, !zJ);
                    i = iCoerceAtLeast;
                    iCoerceAtLeast2 = iCoerceAtLeast2;
                    bitmap2 = bitmapB2;
                } else {
                    i = iCoerceAtLeast;
                    bitmap2 = foreground;
                }
                int i2 = i;
                int i3 = iCoerceAtLeast2;
                Bitmap bitmap6 = bitmap;
                Pair pairM0 = TemplateVideoPackExporter.a.m0(this.$outputRoot, this.$sdkLayout, bitmap6, bitmap2, i2, i3);
                iCoerceAtLeast = i2;
                bitmap3 = bitmap6;
                iCoerceAtLeast2 = i3;
                str = str2;
                triple = new Triple(pairM0.getFirst(), pairM0.getSecond(), null);
                foreground = bitmap2;
            }
            num = null;
        }
        File file4 = (File) triple.component1();
        File file5 = (File) triple.component2();
        File file6 = (File) triple.component3();
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        if (foreground != null && foreground != bitmap3) {
            foreground.recycle();
        }
        if (zM) {
            gva.a.f(this.$slotIndex, this.$item.getDofEnabled(), numBoxInt, num, this.$outputRoot, file4, file5, this.$packRoot);
        }
        TemplateVideoPackExporter.i0(TemplateVideoPackExporter.a, this.$slotIndex, this.$sdkLayout, file4, file5, iCoerceAtLeast, iCoerceAtLeast2, false, false, null, null, 960, null);
        return new TemplateVideoPackExporter.SlotDepthExport(file4, file5, file6, this.$sdkLayout, TemplateVideoPackExporter.STATIC_TIME_RANGE, str, false, this.$item.getDofEnabled(), 0, 0, null, 1024, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateVideoPackExporter.SlotDepthExport> continuation) {
        return ((TemplateVideoPackExporter$exportStaticSlotViaCpu$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
