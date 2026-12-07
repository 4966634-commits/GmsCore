package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.i;
import com.heytap.health.watchface.business.creation.category.template.preview.j;
import com.oplus.aiunit.vision.d2n;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\u001bJ!\u0010%\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010\u001bJ\u0019\u0010*\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00107\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00109R\u0018\u0010G\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00109R\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010J¨\u0006N"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/FilteredTextOverlayView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "overlay", "Landroid/graphics/Typeface;", "typeface", "screenWidth", "screenHeight", "argb", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;Landroid/graphics/Typeface;III)V", "setTintColor", "(I)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "()V", "current", Constants.JS_VIP_NEXT_BTN_PRESS, "", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;Lcom/heytap/health/watchface/business/creation/category/template/preview/k;)Z", "e", "", "path", "isLeft", "f", "(Ljava/lang/String;Z)V", "d", "Landroid/graphics/Bitmap;", "bitmap", "c", "(Landroid/graphics/Bitmap;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "j", "Landroid/graphics/Typeface;", "k", "I", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "tintArgb", "n", "Z", "sideDecorNoTint", "o", "Ljava/lang/String;", "drawText", "", TtmlNode.TAG_P, UserInfo.SEX_FEMALE, "textSizePx", "q", "Landroid/graphics/Bitmap;", "leftBmp", "r", "rightBmp", CmcdData.STREAMING_FORMAT_SS, "leftPath", "t", "rightPath", "Landroid/graphics/Paint;", "u", "Landroid/graphics/Paint;", "textPaint", "v", "bitmapPaint", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilteredTextOverlayView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilteredTextOverlayView.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/FilteredTextOverlayView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
/* loaded from: classes2.dex */
public final class FilteredTextOverlayView extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public TemplateTopOverlayData overlay;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Typeface typeface;

    /* renamed from: k, reason: from kotlin metadata */
    public int screenWidth;

    /* renamed from: l, reason: from kotlin metadata */
    public int screenHeight;

    /* renamed from: m, reason: from kotlin metadata */
    public int tintArgb;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean sideDecorNoTint;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public String drawText;

    /* renamed from: p, reason: from kotlin metadata */
    public float textSizePx;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Bitmap leftBmp;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Bitmap rightBmp;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public String leftPath;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public String rightPath;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Paint textPaint;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Paint bitmapPaint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilteredTextOverlayView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(@NotNull TemplateTopOverlayData overlay, @Nullable Typeface typeface, int screenWidth, int screenHeight, int argb) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(screenWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(screenHeight, 1);
        if (!b(this.overlay, overlay) || this.typeface != typeface || this.screenWidth != iCoerceAtLeast || this.screenHeight != iCoerceAtLeast2) {
            this.overlay = overlay;
            this.typeface = typeface;
            this.screenWidth = iCoerceAtLeast;
            this.screenHeight = iCoerceAtLeast2;
            e();
        }
        setTintColor(argb);
    }

    public final boolean b(TemplateTopOverlayData current, TemplateTopOverlayData next) {
        return current != null && Intrinsics.areEqual(current.getSlotId(), next.getSlotId()) && Intrinsics.areEqual(current.getText(), next.getText()) && Intrinsics.areEqual(current.getTextSize(), next.getTextSize()) && Intrinsics.areEqual(current.getFontFamily(), next.getFontFamily()) && Intrinsics.areEqual(current.getFontWeight(), next.getFontWeight()) && Intrinsics.areEqual(current.getPositionX(), next.getPositionX()) && Intrinsics.areEqual(current.getPositionY(), next.getPositionY()) && Intrinsics.areEqual(current.getWidth(), next.getWidth()) && Intrinsics.areEqual(current.getHeight(), next.getHeight()) && Intrinsics.areEqual(current.getMaxFontSize(), next.getMaxFontSize()) && Intrinsics.areEqual(current.getMinFontSize(), next.getMinFontSize()) && Intrinsics.areEqual(current.getMaxTextWidth(), next.getMaxTextWidth()) && Intrinsics.areEqual(current.getDrawableLeftPath(), next.getDrawableLeftPath()) && Intrinsics.areEqual(current.getDrawableRightPath(), next.getDrawableRightPath()) && Intrinsics.areEqual(current.getDrawableSpacing(), next.getDrawableSpacing()) && current.getSideDecorNoTint() == next.getSideDecorNoTint();
    }

    public final void c(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public final void d() {
        c(this.leftBmp);
        c(this.rightBmp);
        this.leftBmp = null;
        this.rightBmp = null;
        this.leftPath = null;
        this.rightPath = null;
    }

    public final void e() {
        Pair pair;
        TemplateTopOverlayData templateTopOverlayData = this.overlay;
        if (templateTopOverlayData == null) {
            return;
        }
        j jVar = j.a;
        if (jVar.f(templateTopOverlayData)) {
            j.Result resultB = jVar.b(templateTopOverlayData, this.typeface);
            pair = TuplesKt.to(resultB.getDisplayText(), Float.valueOf(resultB.getTextSizePx()));
        } else {
            String text = templateTopOverlayData.getText();
            if (text == null) {
                text = "";
            }
            pair = TuplesKt.to(text, Float.valueOf(TemplateTopOverlayData.INSTANCE.d(this.screenWidth, templateTopOverlayData.getTextSize())));
        }
        String str = (String) pair.component1();
        float fFloatValue = ((Number) pair.component2()).floatValue();
        this.drawText = str;
        this.textSizePx = RangesKt.coerceAtLeast(fFloatValue, 1.0f);
        f(templateTopOverlayData.getDrawableLeftPath(), true);
        f(templateTopOverlayData.getDrawableRightPath(), false);
        invalidate();
    }

    public final void f(String path, boolean isLeft) {
        if (Intrinsics.areEqual(isLeft ? this.leftPath : this.rightPath, path)) {
            if ((isLeft ? this.leftBmp : this.rightBmp) != null) {
                return;
            }
        }
        if (isLeft) {
            c(this.leftBmp);
            this.leftBmp = i.a.a(path);
            this.leftPath = path;
        } else {
            c(this.rightBmp);
            this.rightBmp = i.a.a(path);
            this.rightPath = path;
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        this.overlay = null;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        TemplateTopOverlayData templateTopOverlayData = this.overlay;
        if (templateTopOverlayData == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0 || this.drawText.length() == 0) {
            return;
        }
        float f = width / this.screenWidth;
        float f2 = height / this.screenHeight;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        canvas.save();
        canvas.scale(f, f2);
        this.textPaint.setTypeface(this.typeface);
        this.textPaint.setTextSize(this.textSizePx);
        TemplateTopOverlayData.Companion companion = TemplateTopOverlayData.INSTANCE;
        float fB = companion.b(this.screenWidth, templateTopOverlayData.getPositionX());
        float fC = companion.c(this.screenHeight, templateTopOverlayData.getPositionY());
        float fDescent = fC - ((this.textPaint.descent() + this.textPaint.ascent()) / 2.0f);
        i iVar = i.a;
        i.Measured measuredE = i.e(iVar, this.textPaint.measureText(this.drawText), this.textSizePx, templateTopOverlayData, this.leftBmp, this.rightBmp, null, 32, null);
        d2n d2nVar = d2n.a;
        Float width2 = templateTopOverlayData.getWidth();
        if (width2 == null || width2.floatValue() <= 0.0f) {
            width2 = null;
        }
        float fA = d2nVar.a(fB, width2, measuredE.getTotalWidth(), templateTopOverlayData.getAlign());
        if (measuredE.a()) {
            iVar.c(canvas, this.textPaint, this.drawText, fA, fC, fDescent, measuredE, this.leftBmp, this.rightBmp, this.bitmapPaint);
        } else {
            canvas.drawText(this.drawText, fA, fDescent, this.textPaint);
        }
        canvas.restore();
    }

    public final void setTintColor(int argb) {
        TemplateTopOverlayData templateTopOverlayData = this.overlay;
        boolean z = false;
        if (templateTopOverlayData != null && templateTopOverlayData.getSideDecorNoTint()) {
            z = true;
        }
        if (this.tintArgb == argb && this.textPaint.getColor() == argb && this.sideDecorNoTint == z) {
            return;
        }
        this.tintArgb = argb;
        this.sideDecorNoTint = z;
        this.textPaint.setColor(argb);
        this.bitmapPaint.setColorFilter(z ? null : new PorterDuffColorFilter(argb, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilteredTextOverlayView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FilteredTextOverlayView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilteredTextOverlayView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.screenWidth = 1;
        this.screenHeight = 1;
        this.tintArgb = -1;
        this.drawText = "";
        this.textSizePx = 1.0f;
        Paint paint = new Paint(1);
        paint.setTextAlign(Paint.Align.CENTER);
        this.textPaint = paint;
        this.bitmapPaint = new Paint(3);
    }
}
