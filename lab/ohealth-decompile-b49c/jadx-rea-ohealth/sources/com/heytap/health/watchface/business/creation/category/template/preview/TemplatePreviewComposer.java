package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.i;
import com.heytap.health.watchface.business.creation.category.template.preview.j;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.bw7;
import com.oplus.aiunit.vision.d2n;
import com.oplus.aiunit.vision.gdn;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.stm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u00017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ,\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#JA\u0010%\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b)\u0010*J)\u0010/\u001a\u0004\u0018\u00010\b2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0011H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u0004\u0018\u0001012\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u00020\u00112\b\u00104\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "liveMask", "Landroid/graphics/Bitmap;", "d", "(Lcom/oplus/aiunit/vision/azm;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer$UnderlayCutoff;", "cutoff", "f", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer$UnderlayCutoff;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "background", DownloadService.KEY_FOREGROUND, "", "targetWidth", "targetHeight", CmcdData.STREAM_TYPE_LIVE, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer$UnderlayCutoff;)Landroid/graphics/Bitmap;", "Landroid/graphics/Canvas;", "canvas", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "isForeground", "canvasWidth", "canvasHeight", "Landroid/graphics/Paint;", "paint", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/Canvas;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZIILandroid/graphics/Paint;)V", "bitmap", "j", "(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILandroid/graphics/Paint;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "k", "(Landroid/graphics/Canvas;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Landroid/graphics/Paint;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "overlay", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "n", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;II)Landroid/graphics/Bitmap;", "Landroid/graphics/Typeface;", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;)Landroid/graphics/Typeface;", "weight", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/Integer;)I", "UnderlayCutoff", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,345:1\n1#2:346\n1869#3,2:347\n827#3:349\n855#3,2:350\n1869#3,2:352\n774#3:354\n865#3,2:355\n1869#3,2:357\n1869#3,2:359\n1869#3,2:361\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer\n*L\n106#1:347,2\n116#1:349\n116#1:350,2\n116#1:352,2\n126#1:354\n126#1:355,2\n126#1:357,2\n137#1:359,2\n164#1:361,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplatePreviewComposer {

    @NotNull
    public static final TemplatePreviewComposer a = new TemplatePreviewComposer();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewComposer$UnderlayCutoff;", "", "<init>", "(Ljava/lang/String;I)V", "BEFORE_TIME_DIGITS", "BEFORE_TOP_OVERLAYS", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnderlayCutoff {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UnderlayCutoff[] $VALUES;
        public static final UnderlayCutoff BEFORE_TIME_DIGITS = new UnderlayCutoff("BEFORE_TIME_DIGITS", 0);
        public static final UnderlayCutoff BEFORE_TOP_OVERLAYS = new UnderlayCutoff("BEFORE_TOP_OVERLAYS", 1);

        private static final /* synthetic */ UnderlayCutoff[] $values() {
            return new UnderlayCutoff[]{BEFORE_TIME_DIGITS, BEFORE_TOP_OVERLAYS};
        }

        static {
            UnderlayCutoff[] underlayCutoffArr$values = $values();
            $VALUES = underlayCutoffArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(underlayCutoffArr$values);
        }

        private UnderlayCutoff(String str, int i) {
        }

        @NotNull
        public static EnumEntries<UnderlayCutoff> getEntries() {
            return $ENTRIES;
        }

        public static UnderlayCutoff valueOf(String str) {
            return (UnderlayCutoff) Enum.valueOf(UnderlayCutoff.class, str);
        }

        public static UnderlayCutoff[] values() {
            return (UnderlayCutoff[]) $VALUES.clone();
        }
    }

    public static /* synthetic */ Object e(TemplatePreviewComposer templatePreviewComposer, TemplatePreviewFrame templatePreviewFrame, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return templatePreviewComposer.d(templatePreviewFrame, z, continuation);
    }

    public static /* synthetic */ Object g(TemplatePreviewComposer templatePreviewComposer, TemplatePreviewFrame templatePreviewFrame, UnderlayCutoff underlayCutoff, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return templatePreviewComposer.f(templatePreviewFrame, underlayCutoff, z, continuation);
    }

    @Nullable
    public final Object d(@NotNull TemplatePreviewFrame templatePreviewFrame, boolean z, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplatePreviewComposer$compose$2(templatePreviewFrame, null), continuation);
    }

    @Nullable
    public final Object f(@NotNull TemplatePreviewFrame templatePreviewFrame, @NotNull UnderlayCutoff underlayCutoff, boolean z, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplatePreviewComposer$composeUnderlay$2(templatePreviewFrame, underlayCutoff, null), continuation);
    }

    public final Bitmap h(TemplatePreviewFrame frame, UnderlayCutoff cutoff) {
        TemplateTimeState time;
        int screenWidth = frame.getScreenWidth();
        int screenHeight = frame.getScreenHeight();
        if (screenWidth <= 0 || screenHeight <= 0) {
            hnp.g("TemplatePreviewComposer", "composeUnderlay skip: invalid size " + screenWidth + " x " + screenHeight);
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(screenWidth, screenHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        if (!frame.getIsMultiImage() || (frame.e().isEmpty() && frame.d().isEmpty())) {
            Iterator<T> it = frame.e().iterator();
            while (it.hasNext()) {
                a.i(canvas, (TemplateImageItem) it.next(), false, screenWidth, screenHeight, paint);
            }
        } else {
            Iterator<T> it2 = frame.d().iterator();
            while (it2.hasNext()) {
                a.i(canvas, (TemplateImageItem) it2.next(), false, screenWidth, screenHeight, paint);
            }
            List<TemplateImageItem> listE = frame.e();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listE) {
                if (!((TemplateImageItem) obj).getDofEnabled()) {
                    arrayList.add(obj);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                a.i(canvas, (TemplateImageItem) it3.next(), false, screenWidth, screenHeight, paint);
            }
            List<TemplateImageItem> listE2 = frame.e();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listE2) {
                if (((TemplateImageItem) obj2).getDofEnabled()) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                a.i(canvas, (TemplateImageItem) it4.next(), false, screenWidth, screenHeight, paint);
            }
        }
        gdn gdnVar = gdn.a;
        if (gdnVar.b(frame.getTime()) != null && (time = frame.getTime()) != null) {
            gdnVar.a(bitmapCreateBitmap, time, screenWidth, screenHeight);
        }
        if (cutoff != UnderlayCutoff.BEFORE_TIME_DIGITS) {
            TemplateTimeState time2 = frame.getTime();
            if (time2 != null) {
                a.k(canvas, time2, paint);
            }
            if (!frame.getIsMultiImage()) {
                for (TemplateImageItem templateImageItem : frame.e()) {
                    if (stm.a.a(templateImageItem)) {
                        a.i(canvas, templateImageItem, true, screenWidth, screenHeight, paint);
                    }
                }
            }
        }
        return bitmapCreateBitmap;
    }

    public final void i(Canvas canvas, TemplateImageItem item, boolean isForeground, int canvasWidth, int canvasHeight, Paint paint) {
        Bitmap bitmapN = g.a.n(item, isForeground);
        if (bitmapN == null) {
            return;
        }
        j(canvas, bitmapN, item, canvasWidth, canvasHeight, paint);
        bitmapN.recycle();
    }

    public final void j(Canvas canvas, Bitmap bitmap, TemplateImageItem item, int canvasWidth, int canvasHeight, Paint paint) {
        if (bitmap == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(item.getWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            canvasWidth = numValueOf.intValue();
        }
        Integer numValueOf2 = Integer.valueOf(item.getHeightPx());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            canvasHeight = numValueOf2.intValue();
        }
        int positionX = item.getPositionX();
        int positionY = item.getPositionY();
        canvas.drawBitmap(bitmap, (Rect) null, new Rect(positionX, positionY, canvasWidth + positionX, canvasHeight + positionY), paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Canvas canvas, TemplateTimeState time, Paint paint) {
        float width;
        float height;
        Bitmap timeBp = time.getTimeBp();
        if (timeBp == null) {
            return;
        }
        Float startX = time.getStartX();
        float fFloatValue = startX != null ? startX.floatValue() : 0.0f;
        Float startY = time.getStartY();
        float fFloatValue2 = startY != null ? startY.floatValue() : 0.0f;
        Float width2 = time.getWidth();
        if (width2 == null) {
            width = timeBp.getWidth();
        } else {
            if (width2.floatValue() <= 0.0f) {
                width2 = null;
            }
            if (width2 != null) {
                width = width2.floatValue();
            }
        }
        Float height2 = time.getHeight();
        if (height2 == null) {
            height = timeBp.getHeight();
        } else {
            if (height2.floatValue() <= 0.0f) {
                height2 = null;
            }
            if (height2 != null) {
                height = height2.floatValue();
            }
        }
        canvas.drawBitmap(timeBp, (Rect) null, new RectF(fFloatValue, fFloatValue2, width + fFloatValue, height + fFloatValue2), paint);
    }

    @Nullable
    public final Bitmap l(@Nullable Bitmap background, @Nullable Bitmap foreground, int targetWidth, int targetHeight) {
        return bw7.a.b(background, foreground, targetWidth, targetHeight);
    }

    public final int m(Integer weight) {
        return RangesKt.coerceIn((((weight != null ? weight.intValue() : 400) + 50) / 100) * 100, 100, 900);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap n(TemplateTopOverlayData overlay, int width, int height) {
        Pair pair;
        Integer numValueOf;
        Object objM4889constructorimpl;
        float width2;
        float height2;
        String imagePath = overlay.getImagePath();
        Float f = null;
        if (imagePath != null) {
            if (imagePath.length() <= 0) {
                imagePath = null;
            }
            if (imagePath != null) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(1);
                paint.setFilterBitmap(true);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(imagePath));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                    objM4889constructorimpl = null;
                }
                Bitmap bitmap = (Bitmap) objM4889constructorimpl;
                if (bitmap == null) {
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
                Typeface typefaceO = o(overlay);
                j jVar = j.a;
                if (jVar.f(overlay)) {
                    j.Result aVarB = jVar.b(overlay, typefaceO);
                    pair = TuplesKt.to(aVarB.getDisplayText(), Float.valueOf(aVarB.getTextSizePx()));
                } else {
                    pair = TuplesKt.to(text, Float.valueOf(TemplateTopOverlayData.INSTANCE.d(width, overlay.getTextSize())));
                }
                String str = (String) pair.component1();
                float fFloatValue3 = ((Number) pair.component2()).floatValue();
                Paint paint2 = new Paint(1);
                Integer textColor = overlay.getTextColor();
                paint2.setColor(textColor != null ? textColor.intValue() : -1);
                paint2.setTextSize(fFloatValue3);
                paint2.setTextAlign(Paint.Align.CENTER);
                paint2.setTypeface(typefaceO);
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
                i iVar = i.a;
                Bitmap bitmapB = iVar.b(overlay.getDrawableLeftPath(), numValueOf);
                Bitmap bitmapB2 = iVar.b(overlay.getDrawableRightPath(), numValueOf);
                i.Measured measuredE = i.e(iVar, paint2.measureText(str), fFloatValue3, overlay, bitmapB, bitmapB2, null, 32, null);
                d2n d2nVar = d2n.a;
                Float width4 = overlay.getWidth();
                if (width4 != null && width4.floatValue() > 0.0f) {
                    f = width4;
                }
                float fA = d2nVar.a(fB, f, measuredE.getTotalWidth(), overlay.getAlign());
                if (measuredE.a()) {
                    Paint paint3 = new Paint(1);
                    paint3.setFilterBitmap(true);
                    iVar.c(canvas2, paint2, str, fA, fC, fDescent, measuredE, bitmapB, bitmapB2, paint3);
                } else {
                    canvas2.drawText(str, fA, fDescent, paint2);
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
    public final Typeface o(TemplateTopOverlayData overlay) {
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
        int iM = m(overlay.getFontWeight());
        try {
            Result.Companion companion3 = Result.INSTANCE;
            typefaceM4889constructorimpl = Result.m4889constructorimpl(Typeface.create(typeface, iM, false));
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
