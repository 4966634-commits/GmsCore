package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.preview.OverlayRole;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.i;
import com.heytap.health.watchface.business.creation.category.template.preview.j;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.d2n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/c;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "portrait", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "bundle", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "includeSticker", "b", "(Landroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;IIZ)Landroid/graphics/Bitmap;", "background", "d", "(Landroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;II)Landroid/graphics/Bitmap;", "c", "source", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "overlay", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;II)Landroid/graphics/Bitmap;", "Landroid/graphics/Typeface;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;)Landroid/graphics/Typeface;", "weight", "e", "(Ljava/lang/Integer;)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStaticPackOverlayMerger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticPackOverlayMerger.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/StaticPackOverlayMerger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n1#2:282\n774#3:283\n865#3,2:284\n1869#3,2:286\n774#3:288\n865#3,2:289\n1869#3,2:291\n774#3:293\n865#3,2:294\n1869#3,2:296\n774#3:298\n865#3,2:299\n1869#3,2:301\n774#3:303\n865#3,2:304\n1869#3,2:306\n*S KotlinDebug\n*F\n+ 1 StaticPackOverlayMerger.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/StaticPackOverlayMerger\n*L\n55#1:283\n55#1:284,2\n55#1:286,2\n70#1:288\n70#1:289,2\n70#1:291,2\n79#1:293\n79#1:294,2\n79#1:296,2\n105#1:298\n105#1:299,2\n113#1:301,2\n135#1:303\n135#1:304,2\n144#1:306,2\n*E\n"})
/* loaded from: classes2.dex */
public final class c {

    @NotNull
    public static final c a = new c();

    public final Bitmap a(Bitmap source, int width, int height) {
        if (source.getWidth() == width && source.getHeight() == height) {
            return source;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(source, width, height, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }

    @Nullable
    public final Bitmap b(@Nullable Bitmap portrait, @NotNull d.SlotOverlayBundle bundle, int width, int height, boolean includeSticker) {
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapV;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!bundle.d()) {
            return portrait;
        }
        TemplateStickerLayer sticker = bundle.getSticker();
        Bitmap bitmap2 = null;
        if (sticker != null && (bitmap = sticker.getBitmap()) != null && includeSticker && !bitmap.isRecycled()) {
            bitmap2 = bitmap;
        }
        if (bundle.c().isEmpty() && bitmap2 == null) {
            return portrait;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        if (portrait == null || (bitmapCreateBitmap = a.a(portrait, iCoerceAtLeast, iCoerceAtLeast2)) == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        }
        List<TemplateTopOverlayData> listC = bundle.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (((TemplateTopOverlayData) obj).getOverlayRole() == OverlayRole.TEXT) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Bitmap bitmapF = a.f((TemplateTopOverlayData) it.next(), iCoerceAtLeast, iCoerceAtLeast2);
            if (bitmapF != null) {
                Bitmap bitmapV2 = in1.v(bitmapCreateBitmap, bitmapF);
                if (bitmapV2 != null) {
                    if (!Intrinsics.areEqual(bitmapCreateBitmap, portrait) && !Intrinsics.areEqual(bitmapCreateBitmap, bitmapV2)) {
                        bitmapCreateBitmap.recycle();
                    }
                    bitmapCreateBitmap = bitmapV2;
                }
                if (!Intrinsics.areEqual(bitmapF, bitmapCreateBitmap)) {
                    bitmapF.recycle();
                }
            }
        }
        if (bitmap2 != null && (bitmapV = in1.v(bitmapCreateBitmap, bitmap2)) != null) {
            if (!Intrinsics.areEqual(bitmapCreateBitmap, portrait) && !Intrinsics.areEqual(bitmapCreateBitmap, bitmapV)) {
                bitmapCreateBitmap.recycle();
            }
            bitmapCreateBitmap = bitmapV;
        }
        List<TemplateTopOverlayData> listC2 = bundle.c();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listC2) {
            if (((TemplateTopOverlayData) obj2).getOverlayRole() == OverlayRole.WIDGET_BG) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Bitmap bitmapF2 = a.f((TemplateTopOverlayData) it2.next(), iCoerceAtLeast, iCoerceAtLeast2);
            if (bitmapF2 != null) {
                Bitmap bitmapV3 = in1.v(bitmapCreateBitmap, bitmapF2);
                if (bitmapV3 != null) {
                    if (!Intrinsics.areEqual(bitmapCreateBitmap, portrait) && !Intrinsics.areEqual(bitmapCreateBitmap, bitmapV3)) {
                        bitmapCreateBitmap.recycle();
                    }
                    bitmapCreateBitmap = bitmapV3;
                }
                if (!Intrinsics.areEqual(bitmapF2, bitmapCreateBitmap)) {
                    bitmapF2.recycle();
                }
            }
        }
        List<TemplateTopOverlayData> listC3 = bundle.c();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listC3) {
            if (((TemplateTopOverlayData) obj3).getOverlayRole() == OverlayRole.WIDGET_ICON) {
                arrayList3.add(obj3);
            }
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Bitmap bitmapF3 = a.f((TemplateTopOverlayData) it3.next(), iCoerceAtLeast, iCoerceAtLeast2);
            if (bitmapF3 != null) {
                Bitmap bitmapV4 = in1.v(bitmapCreateBitmap, bitmapF3);
                if (bitmapV4 != null) {
                    if (!Intrinsics.areEqual(bitmapCreateBitmap, portrait) && !Intrinsics.areEqual(bitmapCreateBitmap, bitmapV4)) {
                        bitmapCreateBitmap.recycle();
                    }
                    bitmapCreateBitmap = bitmapV4;
                }
                if (!Intrinsics.areEqual(bitmapF3, bitmapCreateBitmap)) {
                    bitmapF3.recycle();
                }
            }
        }
        hnp.d("StaticPackOverlayMerger", "mergeExportableOverlays portrait=" + iCoerceAtLeast + "x" + iCoerceAtLeast2 + " topOverlays=" + bundle.c().size() + " sticker=" + (bitmap2 != null));
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Bitmap c(@Nullable Bitmap portrait, @NotNull d.SlotOverlayBundle bundle, int width, int height) {
        boolean z;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap;
        Bitmap bitmapV;
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        List<TemplateTopOverlayData> listC = bundle.c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listC.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String imagePath = ((TemplateTopOverlayData) next).getImagePath();
            if (!(imagePath == null || StringsKt.isBlank(imagePath))) {
                arrayList.add(next);
            }
        }
        TemplateStickerLayer sticker = bundle.getSticker();
        if (sticker != null && (bitmap2 = sticker.getBitmap()) != null && (!bitmap2.isRecycled())) {
            z = true;
        }
        if (arrayList.isEmpty() && !z) {
            return portrait;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        if (portrait == null || (bitmapCreateBitmap = a.a(portrait, iCoerceAtLeast, iCoerceAtLeast2)) == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Bitmap bitmapF = a.f((TemplateTopOverlayData) it2.next(), iCoerceAtLeast, iCoerceAtLeast2);
            if (bitmapF != null) {
                Bitmap bitmapV2 = in1.v(bitmapCreateBitmap, bitmapF);
                if (bitmapV2 != null) {
                    if (!Intrinsics.areEqual(bitmapCreateBitmap, portrait) && !Intrinsics.areEqual(bitmapCreateBitmap, bitmapV2)) {
                        bitmapCreateBitmap.recycle();
                    }
                    bitmapCreateBitmap = bitmapV2;
                }
                if (!Intrinsics.areEqual(bitmapF, bitmapCreateBitmap)) {
                    bitmapF.recycle();
                }
            }
        }
        TemplateStickerLayer sticker2 = bundle.getSticker();
        if (sticker2 != null && (bitmap = sticker2.getBitmap()) != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null && (bitmapV = in1.v(bitmapCreateBitmap, bitmap)) != null) {
                if (!Intrinsics.areEqual(bitmapCreateBitmap, portrait) && !Intrinsics.areEqual(bitmapCreateBitmap, bitmapV)) {
                    bitmapCreateBitmap.recycle();
                }
                bitmapCreateBitmap = bitmapV;
            }
        }
        hnp.d("StaticPackOverlayMerger", "mergeStickerOverlaysOnly " + iCoerceAtLeast + "x" + iCoerceAtLeast2 + " imageOverlays=" + arrayList.size() + " sticker=" + z);
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Bitmap d(@Nullable Bitmap background, @NotNull d.SlotOverlayBundle bundle, int width, int height) {
        Bitmap bitmapCreateBitmap;
        String imagePath;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        List<TemplateTopOverlayData> listC = bundle.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            TemplateTopOverlayData templateTopOverlayData = (TemplateTopOverlayData) obj;
            String text = templateTopOverlayData.getText();
            if (text != null && !StringsKt.isBlank(text) && ((imagePath = templateTopOverlayData.getImagePath()) == null || StringsKt.isBlank(imagePath))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return background;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        if (background == null || (bitmapCreateBitmap = a.a(background, iCoerceAtLeast, iCoerceAtLeast2)) == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Bitmap bitmapF = a.f((TemplateTopOverlayData) it.next(), iCoerceAtLeast, iCoerceAtLeast2);
            if (bitmapF != null) {
                Bitmap bitmapV = in1.v(bitmapCreateBitmap, bitmapF);
                if (bitmapV != null) {
                    if (!Intrinsics.areEqual(bitmapCreateBitmap, background) && !Intrinsics.areEqual(bitmapCreateBitmap, bitmapV)) {
                        bitmapCreateBitmap.recycle();
                    }
                    bitmapCreateBitmap = bitmapV;
                }
                if (!Intrinsics.areEqual(bitmapF, bitmapCreateBitmap)) {
                    bitmapF.recycle();
                }
            }
        }
        hnp.d("StaticPackOverlayMerger", "mergeTextOverlaysOnly " + iCoerceAtLeast + "x" + iCoerceAtLeast2 + " count=" + arrayList.size());
        return bitmapCreateBitmap;
    }

    public final int e(Integer weight) {
        return RangesKt.coerceIn((((weight != null ? weight.intValue() : 400) + 50) / 100) * 100, 100, 900);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap f(TemplateTopOverlayData overlay, int width, int height) {
        Pair pair;
        Integer numValueOf;
        Object objM4889constructorimpl;
        float width2;
        float height2;
        String imagePath = overlay.getImagePath();
        Float f = null;
        if (imagePath != null) {
            String str = imagePath.length() > 0 ? imagePath : null;
            if (str != null) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(1);
                paint.setFilterBitmap(true);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(str));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                    objM4889constructorimpl = null;
                }
                Bitmap bitmap = (Bitmap) objM4889constructorimpl;
                if (bitmap == null) {
                    hnp.g("StaticPackOverlayMerger", "decode image overlay failed role=" + overlay.getOverlayRole() + " slotId=" + overlay.getSlotId() + " path=" + str);
                    return null;
                }
                Integer tintColor = overlay.getTintColor();
                if (tintColor != null) {
                    Bitmap bitmapD = in1.d(bitmap, tintColor.intValue());
                    bitmap.recycle();
                    if (bitmapD != null) {
                        bitmap = bitmapD;
                    }
                }
                Float positionX = overlay.getPositionX();
                float fFloatValue = positionX != null ? positionX.floatValue() : (width - bitmap.getWidth()) / 2.0f;
                Float positionY = overlay.getPositionY();
                float fFloatValue2 = positionY != null ? positionY.floatValue() : (height - bitmap.getHeight()) / 2.0f;
                Float width3 = overlay.getWidth();
                if (width3 == null) {
                    width2 = bitmap.getWidth();
                } else {
                    if (width3.floatValue() <= 0.0f) {
                        width3 = null;
                    }
                    if (width3 != null) {
                        width2 = width3.floatValue();
                    }
                }
                Float height3 = overlay.getHeight();
                if (height3 == null) {
                    height2 = bitmap.getHeight();
                } else {
                    if (height3.floatValue() <= 0.0f) {
                        height3 = null;
                    }
                    if (height3 != null) {
                        height2 = height3.floatValue();
                    }
                }
                canvas.drawBitmap(bitmap, (Rect) null, new RectF(fFloatValue, fFloatValue2, width2 + fFloatValue, height2 + fFloatValue2), paint);
                bitmap.recycle();
                return bitmapCreateBitmap;
            }
        }
        String text = overlay.getText();
        if (text != null) {
            if (text.length() <= 0) {
                text = null;
            }
            if (text != null) {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                Typeface typefaceG = g(overlay);
                com.heytap.health.watchface.business.creation.category.template.preview.j jVar = com.heytap.health.watchface.business.creation.category.template.preview.j.a;
                if (jVar.f(overlay)) {
                    j.Result resultB = jVar.b(overlay, typefaceG);
                    pair = TuplesKt.to(resultB.getDisplayText(), Float.valueOf(resultB.getTextSizePx()));
                } else {
                    pair = TuplesKt.to(text, Float.valueOf(TemplateTopOverlayData.INSTANCE.d(width, overlay.getTextSize())));
                }
                String str2 = (String) pair.component1();
                float fFloatValue3 = ((Number) pair.component2()).floatValue();
                Paint paint2 = new Paint(1);
                Integer textColor = overlay.getTextColor();
                paint2.setColor(textColor != null ? textColor.intValue() : -1);
                paint2.setTextSize(fFloatValue3);
                paint2.setTextAlign(Paint.Align.CENTER);
                paint2.setTypeface(typefaceG);
                TemplateTopOverlayData.Companion companion3 = TemplateTopOverlayData.INSTANCE;
                float fB = companion3.b(width, overlay.getPositionX());
                float fC = companion3.c(height, overlay.getPositionY());
                float fDescent = fC - ((paint2.descent() + paint2.ascent()) / 2.0f);
                if (overlay.getSideDecorNoTint()) {
                    numValueOf = null;
                } else {
                    Integer textColor2 = overlay.getTextColor();
                    numValueOf = Integer.valueOf(textColor2 != null ? textColor2.intValue() : -1);
                }
                com.heytap.health.watchface.business.creation.category.template.preview.i iVar = com.heytap.health.watchface.business.creation.category.template.preview.i.a;
                Bitmap bitmapB = iVar.b(overlay.getDrawableLeftPath(), numValueOf);
                Bitmap bitmapB2 = iVar.b(overlay.getDrawableRightPath(), numValueOf);
                i.Measured measuredE = com.heytap.health.watchface.business.creation.category.template.preview.i.e(iVar, paint2.measureText(str2), fFloatValue3, overlay, bitmapB, bitmapB2, null, 32, null);
                d2n d2nVar = d2n.a;
                Float width4 = overlay.getWidth();
                if (width4 != null && width4.floatValue() > 0.0f) {
                    f = width4;
                }
                float fA = d2nVar.a(fB, f, measuredE.getTotalWidth(), overlay.getAlign());
                if (measuredE.a()) {
                    Paint paint3 = new Paint(1);
                    paint3.setFilterBitmap(true);
                    iVar.c(canvas2, paint2, str2, fA, fC, fDescent, measuredE, bitmapB, bitmapB2, paint3);
                } else {
                    canvas2.drawText(str2, fA, fDescent, paint2);
                }
                if (bitmapB != null) {
                    bitmapB.recycle();
                }
                if (bitmapB2 != null) {
                    bitmapB2.recycle();
                }
                return bitmapCreateBitmap2;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Typeface g(TemplateTopOverlayData overlay) {
        Typeface typefaceM4889constructorimpl;
        Object objM4889constructorimpl;
        Typeface typeface = overlay.getTypeface();
        if (typeface == null) {
            String fontFamily = overlay.getFontFamily();
            if (fontFamily == null) {
                typeface = null;
            } else {
                if (fontFamily.length() <= 0) {
                    fontFamily = null;
                }
                if (fontFamily != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(Typeface.create(fontFamily, 0));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    typeface = (Typeface) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
                }
            }
        }
        int iE = e(overlay.getFontWeight());
        try {
            Result.Companion companion3 = Result.INSTANCE;
            typefaceM4889constructorimpl = Result.m4889constructorimpl(Typeface.create(typeface, iE, false));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            typefaceM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4892exceptionOrNullimpl(typefaceM4889constructorimpl) == null) {
            typeface = typefaceM4889constructorimpl;
        }
        return typeface;
    }
}
