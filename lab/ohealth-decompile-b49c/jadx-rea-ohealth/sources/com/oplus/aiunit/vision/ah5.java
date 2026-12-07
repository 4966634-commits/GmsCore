package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.PictureLayoutCanvas;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.PictureLayoutOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.PictureLayoutSlots;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeStyleOption;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\u000b=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JI\u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 JC\u0010%\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u00182\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b'\u0010(J=\u0010*\u001a\u0004\u0018\u00010\u00182\b\u0010)\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00180,2\b\u0010\"\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b-\u0010.J'\u00102\u001a\b\u0012\u0004\u0012\u0002010,2\b\u0010\"\u001a\u0004\u0018\u00010\u00182\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J3\u00108\u001a\u0004\u0018\u0001072\u0006\u00104\u001a\u00020\u00132\b\u00106\u001a\u0004\u0018\u0001052\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u0004\u0018\u00010\u00152\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00150,H\u0002¢\u0006\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/ah5;", "Lcom/oplus/aiunit/vision/m2n;", "<init>", "()V", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "timeState", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qnm;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "Lcom/oplus/aiunit/vision/odn;", "fontChoice", "Lcom/oplus/aiunit/vision/ten;", "styleChoice", "Lcom/oplus/aiunit/vision/hen;", "palette", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "layoutRect", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/odn;Lcom/oplus/aiunit/vision/ten;Lcom/oplus/aiunit/vision/hen;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;)Landroid/graphics/Bitmap;", "", "fontId", "targetW", "targetH", "k", "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/ten;Ljava/lang/String;IILcom/oplus/aiunit/vision/hen;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Landroid/graphics/Bitmap;", "bitmap", "d", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/ten;Lcom/oplus/aiunit/vision/hen;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Landroid/graphics/Bitmap;", "assetDir", "type", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;", "pictureLayout", "j", "(Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;II)Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/lang/String;", "source", "e", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/hen;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/oplus/aiunit/vision/qnm;)Ljava/lang/String;", "", "g", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutSlots;", "slots", "Lcom/oplus/aiunit/vision/ah5$b;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutSlots;)Ljava/util/List;", "slot", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutCanvas;", "canvas", "Landroid/graphics/Rect;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutCanvas;II)Landroid/graphics/Rect;", "bitmaps", "n", "(Ljava/util/List;)Landroid/graphics/Bitmap;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateTimeStyleResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateTimeStyleResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/DefaultTemplateTimeStyleResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,366:1\n1#2:367\n1#2:378\n1617#3,9:368\n1869#3:377\n1870#3:379\n1626#3:380\n1869#3,2:381\n*S KotlinDebug\n*F\n+ 1 TemplateTimeStyleResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/DefaultTemplateTimeStyleResolver\n*L\n192#1:378\n192#1:368,9\n192#1:377\n192#1:379\n192#1:380\n247#1:381,2\n*E\n"})
/* loaded from: classes2.dex */
public final class ah5 implements m2n {

    @NotNull
    public static final List<String> b = CollectionsKt.listOf((Object[]) new String[]{"01", "00", TtmlNode.TEXT_EMPHASIS_MARK_DOT, "00", "08"});

    @NotNull
    public static final List<String> c = CollectionsKt.listOf((Object[]) new String[]{"01", "00", TtmlNode.TEXT_EMPHASIS_MARK_DOT, "00", "08", TtmlNode.TEXT_EMPHASIS_MARK_DOT, "03", "06"});

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/ah5$b;", "", "", "assetName", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "slot", "<init>", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ah5$b, reason: from toString */
    public static final /* data */ class SlotAssetTarget {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String assetName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final TemplateRect slot;

        public SlotAssetTarget(@NotNull String assetName, @Nullable TemplateRect templateRect) {
            Intrinsics.checkNotNullParameter(assetName, "assetName");
            this.assetName = assetName;
            this.slot = templateRect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAssetName() {
            return this.assetName;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final TemplateRect getSlot() {
            return this.slot;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SlotAssetTarget)) {
                return false;
            }
            SlotAssetTarget slotAssetTarget = (SlotAssetTarget) other;
            return Intrinsics.areEqual(this.assetName, slotAssetTarget.assetName) && Intrinsics.areEqual(this.slot, slotAssetTarget.slot);
        }

        public int hashCode() {
            int iHashCode = this.assetName.hashCode() * 31;
            TemplateRect templateRect = this.slot;
            return iHashCode + (templateRect == null ? 0 : templateRect.hashCode());
        }

        @NotNull
        public String toString() {
            return "SlotAssetTarget(assetName=" + this.assetName + ", slot=" + this.slot + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Paint.Align.values().length];
            try {
                iArr[Paint.Align.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Paint.Align.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean f(qnm qnmVar, String rel) {
        Intrinsics.checkNotNullParameter(rel, "rel");
        return qnmVar.getAssetLoader().c(rel) != null;
    }

    @Override // com.oplus.aiunit.vision.m2n
    @Nullable
    public TemplateTimeState a(@Nullable qnm template, @Nullable TemplateTimeState timeState, @Nullable Integer width, @Nullable Integer height) {
        hen timePalette;
        TimeStyleChoice timeStyleChoice;
        TimeStyleLayoutRects timeStyleLayoutRectsB;
        TimeFontChoice timeFontChoice;
        hen henVar;
        TemplateRect templateRect;
        Bitmap bitmapK;
        if (template == null || timeState == null || (timePalette = template.getTimePalette()) == null) {
            return null;
        }
        TimeStyleChoice timeStyleChoiceL = timePalette.l(timeState.getTimeStyleId());
        if ((timeStyleChoiceL == null && (timeStyleChoiceL = (TimeStyleChoice) timePalette.g().c()) == null) || (timeStyleLayoutRectsB = l2n.b((timeStyleChoice = timeStyleChoiceL))) == null) {
            return null;
        }
        TemplateRect digits = (width == null || height == null || width.intValue() <= 0 || height.intValue() <= 0) ? timeStyleLayoutRectsB.getDigits() : TemplateRect.copy$default(timeStyleLayoutRectsB.getDigits(), 0, 0, width.intValue(), height.intValue(), 3, null);
        w53<TimeFontChoice> w53VarC = timePalette.c(timeStyleChoice.getId());
        TimeFontChoice timeFontChoice2 = (TimeFontChoice) w53VarC.h(timeState.getFontId());
        if (timeFontChoice2 == null && (timeFontChoice2 = (TimeFontChoice) w53VarC.c()) == null) {
            return null;
        }
        TimeFontChoice timeFontChoice3 = timeFontChoice2;
        String backgroundImage = timeStyleChoice.getBackgroundImage();
        Bitmap bitmapA = backgroundImage != null ? template.getAssetLoader().a(backgroundImage) : null;
        TemplateRect region = timeStyleLayoutRectsB.getRegion();
        if (timeFontChoice3.e()) {
            timeFontChoice = timeFontChoice3;
            templateRect = digits;
            bitmapK = i(timeFontChoice3, timeStyleChoice, timePalette, timeState, digits);
            henVar = timePalette;
        } else {
            timeFontChoice = timeFontChoice3;
            henVar = timePalette;
            templateRect = digits;
            bitmapK = k(template, timeStyleChoice, timeFontChoice.getId(), templateRect.getW(), templateRect.getH(), henVar, timeState);
        }
        if (bitmapK == null) {
            return null;
        }
        return TemplateTimeState.copy$default(timeState, null, null, null, null, 0.0f, null, bitmapK, timeFontChoice.e() ? timeFontChoice.getRelativePath() : e(timeStyleChoice.g(), timeFontChoice.getId(), henVar, timeState, template), Float.valueOf(templateRect.getX()), Float.valueOf(templateRect.getY()), Float.valueOf(templateRect.getW()), Float.valueOf(templateRect.getH()), timeStyleChoice.getType(), bitmapA, bitmapA != null ? Float.valueOf(region.getX()) : null, bitmapA != null ? Float.valueOf(region.getY()) : null, bitmapA != null ? Float.valueOf(region.getW()) : null, bitmapA != null ? Float.valueOf(region.getH()) : null, 63, null);
    }

    public final Bitmap d(Bitmap bitmap, TimeStyleChoice styleChoice, hen palette, TemplateTimeState timeState) {
        if (styleChoice.getSupportColor()) {
            String finalColorHex = timeState.getFinalColorHex();
            if (finalColorHex == null) {
                finalColorHex = timeState.getColorHex();
            }
            Integer numB = palette.b(finalColorHex);
            if (numB != null) {
                Bitmap bitmapD = in1.d(bitmap, numB.intValue());
                Intrinsics.checkNotNullExpressionValue(bitmapD, "changeColor(...)");
                return bitmapD;
            }
        }
        return bitmap;
    }

    public final String e(String source, String fontId, hen palette, TemplateTimeState timeState, final qnm template) {
        FontWeightChoice fontWeightChoice = (FontWeightChoice) palette.h().h(timeState.getFontWeightId());
        return jen.a.b(source, fontId, fontWeightChoice != null ? fontWeightChoice.b() : null, new Function1() { // from class: com.oplus.aiunit.vision.zg5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ah5.f(template, (String) obj));
            }
        });
    }

    public final List<String> g(String type) {
        return Intrinsics.areEqual(type, TimeStyleOption.TYPE_HOUR_MINUTE_SECOND) ? c : Intrinsics.areEqual(type, TimeStyleOption.TYPE_HOUR_MINUTE) ? b : b;
    }

    public final String h(String type) {
        if (Intrinsics.areEqual(type, TimeStyleOption.TYPE_HOUR_MINUTE_SECOND)) {
            return "10:08:36";
        }
        Intrinsics.areEqual(type, TimeStyleOption.TYPE_HOUR_MINUTE);
        return "10:08";
    }

    public final Bitmap i(TimeFontChoice fontChoice, TimeStyleChoice styleChoice, hen palette, TemplateTimeState timeState, TemplateRect layoutRect) {
        int w = layoutRect.getW();
        int h = layoutRect.getH();
        if (w <= 0 || h <= 0) {
            return null;
        }
        String strH = h(styleChoice.getType());
        Typeface typefaceG = fontChoice.g();
        String finalColorHex = timeState.getFinalColorHex();
        if (finalColorHex == null) {
            finalColorHex = timeState.getColorHex();
        }
        Integer numB = palette.b(finalColorHex);
        int iIntValue = numB != null ? numB.intValue() : -1;
        TemplateRect templateRectA = l2n.a(styleChoice);
        float fMin = (templateRectA == null || templateRectA.getW() <= 0 || templateRectA.getH() <= 0) ? 1.0f : Math.min(layoutRect.getW() / templateRectA.getW(), layoutRect.getH() / templateRectA.getH());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setSubpixelText(true);
        paint.setTypeface(typefaceG);
        paint.setTextAlign(fontChoice.b());
        paint.setTextSize(fontChoice.getTextSize() * fMin);
        paint.setLetterSpacing(0.0f);
        paint.setColor(iIntValue);
        Paint.Align textAlign = paint.getTextAlign();
        int i = textAlign != null ? c.$EnumSwitchMapping$0[textAlign.ordinal()] : -1;
        canvas.drawText(strH, i != 1 ? i != 2 ? w / 2.0f : w : 0.0f, (h / 2.0f) - ((paint.descent() + paint.ascent()) / 2.0f), paint);
        return bitmapCreateBitmap;
    }

    public final Bitmap j(qnm template, String assetDir, String type, PictureLayoutOption pictureLayout, int targetW, int targetH) {
        Rect rectL;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(targetW, targetH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        if (assetDir != null) {
            List<SlotAssetTarget> listM = m(type, pictureLayout.getSlots());
            if (!listM.isEmpty()) {
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(1);
                paint.setFilterBitmap(true);
                com assetLoader = template.getAssetLoader();
                for (SlotAssetTarget slotAssetTarget : listM) {
                    TemplateRect slot = slotAssetTarget.getSlot();
                    if (slot != null && (rectL = l(slot, pictureLayout.getCanvas(), targetW, targetH)) != null) {
                        Bitmap bitmapA = assetLoader.a(assetDir + slotAssetTarget.getAssetName() + ".png");
                        if (bitmapA != null) {
                            canvas.drawBitmap(bitmapA, (Rect) null, rectL, paint);
                        }
                    }
                }
            }
        }
        return bitmapCreateBitmap;
    }

    public final Bitmap k(qnm template, TimeStyleChoice styleChoice, String fontId, int targetW, int targetH, hen palette, TemplateTimeState timeState) {
        Bitmap bitmapN;
        if (targetW <= 0 || targetH <= 0) {
            return null;
        }
        String strE = e(styleChoice.g(), fontId, palette, timeState, template);
        PictureLayoutOption pictureLayout = styleChoice.getPictureLayout();
        if (pictureLayout != null && pictureLayout.getEnabled()) {
            bitmapN = j(template, strE, styleChoice.getType(), pictureLayout, targetW, targetH);
        } else {
            if (strE == null) {
                return null;
            }
            com assetLoader = template.getAssetLoader();
            List<String> listG = g(styleChoice.getType());
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                Bitmap bitmapA = assetLoader.a(strE + ((String) it.next()) + ".png");
                if (bitmapA != null) {
                    arrayList.add(bitmapA);
                }
            }
            if (arrayList.isEmpty() || (bitmapN = n(arrayList)) == null) {
                return null;
            }
            if (targetW > 0 && targetH > 0 && (bitmapN.getWidth() != targetW || bitmapN.getHeight() != targetH)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapN, targetW, targetH, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                if (!Intrinsics.areEqual(bitmapCreateScaledBitmap, bitmapN)) {
                    bitmapN.recycle();
                }
                bitmapN = bitmapCreateScaledBitmap;
            }
        }
        return d(bitmapN, styleChoice, palette, timeState);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Rect l(TemplateRect slot, PictureLayoutCanvas canvas, int targetW, int targetH) {
        int x;
        int y;
        int x2;
        int h;
        if (slot.getW() > 0 && slot.getH() > 0) {
            if ((canvas != null ? canvas.getW() : 0) <= 0) {
                canvas = null;
                if (canvas == null) {
                    float w = targetW / canvas.getW();
                    float h2 = targetH / canvas.getH();
                    x = MathKt.roundToInt(slot.getX() * w);
                    y = MathKt.roundToInt(slot.getY() * h2);
                    x2 = MathKt.roundToInt((slot.getX() + slot.getW()) * w);
                    h = MathKt.roundToInt((slot.getY() + slot.getH()) * h2);
                } else {
                    x = slot.getX();
                    y = slot.getY();
                    x2 = slot.getX() + slot.getW();
                    h = slot.getH() + slot.getY();
                }
                if (x2 > x && h > y) {
                    return new Rect(x, y, x2, h);
                }
            } else {
                if ((canvas != null ? canvas.getH() : 0) <= 0) {
                }
                if (canvas == null) {
                }
                if (x2 > x) {
                    return new Rect(x, y, x2, h);
                }
            }
        }
        return null;
    }

    public final List<SlotAssetTarget> m(String type, PictureLayoutSlots slots) {
        return Intrinsics.areEqual(type, TimeStyleOption.TYPE_HOUR_MINUTE_SECOND) ? CollectionsKt.listOf((Object[]) new SlotAssetTarget[]{new SlotAssetTarget("01", slots.getHourTens()), new SlotAssetTarget("00", slots.getHourOnes()), new SlotAssetTarget(TtmlNode.TEXT_EMPHASIS_MARK_DOT, slots.getColon1()), new SlotAssetTarget("00", slots.getMinuteTens()), new SlotAssetTarget("08", slots.getMinuteOnes()), new SlotAssetTarget(TtmlNode.TEXT_EMPHASIS_MARK_DOT, slots.getColon2()), new SlotAssetTarget("03", slots.getSecondTens()), new SlotAssetTarget("06", slots.getSecondOnes())}) : CollectionsKt.listOf((Object[]) new SlotAssetTarget[]{new SlotAssetTarget("01", slots.getHourTens()), new SlotAssetTarget("00", slots.getHourOnes()), new SlotAssetTarget(TtmlNode.TEXT_EMPHASIS_MARK_DOT, slots.getColon1()), new SlotAssetTarget("00", slots.getMinuteTens()), new SlotAssetTarget("08", slots.getMinuteOnes())});
    }

    public final Bitmap n(List<Bitmap> bitmaps) {
        List<Bitmap> list = bitmaps;
        Iterator<T> it = list.iterator();
        int width = 0;
        int width2 = 0;
        while (it.hasNext()) {
            width2 += ((Bitmap) it.next()).getWidth();
        }
        Iterator<T> it2 = list.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int height = ((Bitmap) it2.next()).getHeight();
        while (it2.hasNext()) {
            int height2 = ((Bitmap) it2.next()).getHeight();
            if (height < height2) {
                height = height2;
            }
        }
        if (width2 <= 0 || height <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width2, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        for (Bitmap bitmap : bitmaps) {
            int height3 = (height - bitmap.getHeight()) / 2;
            canvas.drawBitmap(bitmap, (Rect) null, new Rect(width, height3, bitmap.getWidth() + width, bitmap.getHeight() + height3), paint);
            width += bitmap.getWidth();
        }
        return bitmapCreateBitmap;
    }
}
