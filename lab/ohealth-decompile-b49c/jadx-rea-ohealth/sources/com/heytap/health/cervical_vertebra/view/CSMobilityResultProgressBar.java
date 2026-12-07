package com.heytap.health.cervical_vertebra.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0012J%\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u001dJ\u001d\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\u001dJ\u0017\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0015H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b+\u0010%J\u001f\u0010,\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b1\u0010%J\u0013\u00102\u001a\u00020\u0015*\u00020\u0015H\u0002¢\u0006\u0004\b2\u0010*J\u0013\u00103\u001a\u00020\u0015*\u00020\u0015H\u0002¢\u0006\u0004\b3\u0010*R\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\t048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00105R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\t048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00105R\u0016\u0010:\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00109R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010;R\u0016\u0010=\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010<R\u0016\u0010>\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010<R\u0016\u0010 \u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010?R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010@R\u0016\u0010B\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010<R\u0016\u0010D\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010?R\u0016\u0010F\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010<R\u0016\u0010H\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010<R\u0016\u0010J\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010<R\u0016\u0010L\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010?R\u0016\u0010N\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010<R\u0016\u0010P\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010<R\u0016\u0010R\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010<R\u0016\u0010T\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010<R\u0016\u0010V\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010<R\u0018\u0010Y\u001a\u00020\u0015*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0018\u0010[\u001a\u00020\u0015*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010X¨\u0006\\"}, d2 = {"Lcom/heytap/health/cervical_vertebra/view/CSMobilityResultProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "colors", "", Constants.JsbConstants.METHOD_REFRESH, "", "k", "(Ljava/util/List;Z)V", "levels", "o", "", "data", "", "dataText", CmcdData.OBJECT_TYPE_MANIFEST, "(FLjava/lang/String;Z)V", "color", "n", "(IZ)V", "textColor", "j", "cursorColor", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "f", "()V", "_textSize", "e", "(F)F", "g", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Canvas;F)V", "Landroid/graphics/RectF;", "b", "(F)Landroid/graphics/RectF;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "Ljava/util/List;", "colorArr", "levelArr", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mPaint", "Ljava/lang/Float;", UserInfo.SEX_FEMALE, "cursorWidth", "cursorHeight", "I", "Ljava/lang/String;", "q", "dataTextPadding", "r", "dataTextColor", CmcdData.STREAMING_FORMAT_SS, "barHeight", "t", "gap", "u", "bottomTextSize", "v", "bottomTextColor", "w", "bottomTextPadding", "x", "contentWidth", "y", "contentHeight", "z", "contentX0", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "contentY0", "d", "(I)F", "sp", "c", "dp", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CSMobilityResultProgressBar extends View {

    /* renamed from: A, reason: from kotlin metadata */
    public float contentY0;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<Integer> colorArr;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<Integer> levelArr;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Paint mPaint;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Float data;

    /* renamed from: m, reason: from kotlin metadata */
    public float cursorWidth;

    /* renamed from: n, reason: from kotlin metadata */
    public float cursorHeight;

    /* renamed from: o, reason: from kotlin metadata */
    public int cursorColor;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public String dataText;

    /* renamed from: q, reason: from kotlin metadata */
    public float dataTextPadding;

    /* renamed from: r, reason: from kotlin metadata */
    public int dataTextColor;

    /* renamed from: s, reason: from kotlin metadata */
    public float barHeight;

    /* renamed from: t, reason: from kotlin metadata */
    public float gap;

    /* renamed from: u, reason: from kotlin metadata */
    public float bottomTextSize;

    /* renamed from: v, reason: from kotlin metadata */
    public int bottomTextColor;

    /* renamed from: w, reason: from kotlin metadata */
    public float bottomTextPadding;

    /* renamed from: x, reason: from kotlin metadata */
    public float contentWidth;

    /* renamed from: y, reason: from kotlin metadata */
    public float contentHeight;

    /* renamed from: z, reason: from kotlin metadata */
    public float contentX0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSMobilityResultProgressBar(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorArr = CollectionsKt.mutableListOf(-15602, -14758451, -13395457);
        this.levelArr = CollectionsKt.mutableListOf(0, 60, 80, 90);
        this.mPaint = new Paint();
        this.cursorWidth = c(4);
        this.cursorHeight = c(20);
        this.cursorColor = ViewCompat.MEASURED_STATE_MASK;
        this.dataText = "";
        this.dataTextPadding = c(6);
        this.dataTextColor = -654311424;
        this.barHeight = c(12);
        this.bottomTextSize = d(12);
        this.bottomTextColor = 1291845632;
        this.bottomTextPadding = c(8);
        f();
    }

    public final float a(float f) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
            Intrinsics.checkNotNull(resources);
        } else {
            resources = context.getResources();
            Intrinsics.checkNotNull(resources);
        }
        return TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RectF b(float data) {
        float f;
        float f2;
        float f3;
        float f4 = this.contentX0;
        int iIntValue = ((Number) CollectionsKt.last((List) this.levelArr)).intValue();
        int iIntValue2 = ((Number) CollectionsKt.first((List) this.levelArr)).intValue();
        float fAbs = this.contentWidth / Math.abs(iIntValue - iIntValue2);
        List<Integer> list = this.levelArr;
        if (data >= list.get(list.size() - 1).intValue()) {
            f = this.contentWidth;
            f2 = this.cursorWidth;
        } else {
            if (data <= this.levelArr.get(0).intValue()) {
                f3 = 0;
                float f5 = f4 + f3;
                float f6 = this.cursorHeight;
                float f7 = this.barHeight;
                float fE = ((this.contentY0 + e(this.bottomTextSize)) + this.dataTextPadding) - (f6 <= f7 ? (f6 - f7) / 2.0f : 0.0f);
                return new RectF(f5, fE, this.cursorWidth + f5, this.cursorHeight + fE);
            }
            f = (data - iIntValue2) * fAbs;
            f2 = this.cursorWidth / 2.0f;
        }
        f3 = f - f2;
        float f52 = f4 + f3;
        float f62 = this.cursorHeight;
        float f72 = this.barHeight;
        float fE2 = ((this.contentY0 + e(this.bottomTextSize)) + this.dataTextPadding) - (f62 <= f72 ? (f62 - f72) / 2.0f : 0.0f);
        return new RectF(f52, fE2, this.cursorWidth + f52, this.cursorHeight + fE2);
    }

    public final float c(int i) {
        return a(i);
    }

    public final float d(int i) {
        return p(i);
    }

    public final float e(float _textSize) {
        Paint paint = new Paint();
        paint.setTextSize(_textSize);
        return paint.measureText("---");
    }

    public final void f() {
        this.mPaint.setAntiAlias(true);
        this.mPaint.setPathEffect(new CornerPathEffect(2.0f));
        this.mPaint.setStyle(Paint.Style.FILL);
    }

    public final void g(Canvas canvas) {
        Canvas canvas2;
        float f = this.contentX0;
        Path path = new Path();
        float fE = this.dataTextPadding + this.contentY0 + e(this.bottomTextSize);
        float fAbs = this.contentWidth / Math.abs(((Number) CollectionsKt.last((List) this.levelArr)).intValue() - ((Number) CollectionsKt.first((List) this.levelArr)).intValue());
        Path path2 = new Path();
        Float f2 = this.data;
        if (f2 != null) {
            Intrinsics.checkNotNull(f2);
            RectF rectFB = b(f2.floatValue());
            float f3 = rectFB.left;
            float f4 = this.cursorWidth;
            float f5 = 2;
            path2.addRect(f3 - (f4 / f5), rectFB.top, (f4 / f5) + rectFB.right, rectFB.bottom, Path.Direction.CW);
        }
        int size = this.levelArr.size();
        float f6 = f;
        int i = 0;
        while (i < size) {
            if (i == 0) {
                canvas2 = canvas;
            } else {
                float fIntValue = (this.levelArr.get(i).intValue() - this.levelArr.get(r7).intValue()) * fAbs;
                canvas.save();
                path.reset();
                path.addRect(f6, fE, f6 + fIntValue, this.barHeight + fE, Path.Direction.CW);
                path.op(path2, Path.Op.DIFFERENCE);
                canvas.clipPath(path);
                f6 += fIntValue + this.gap;
                Paint paint = this.mPaint;
                List<Integer> list = this.colorArr;
                paint.setColor(list.get((i - 1) % list.size()).intValue());
                float f7 = this.contentX0;
                canvas2 = canvas;
                canvas2.drawRect(f7, fE, f7 + this.contentWidth, fE + this.barHeight, this.mPaint);
                canvas2.restore();
            }
            i++;
            canvas = canvas2;
        }
    }

    public final void h(Canvas canvas, float data) {
        RectF rectFB = b(data);
        Path path = new Path();
        path.addRect(rectFB, Path.Direction.CW);
        this.mPaint.setColor(this.cursorColor);
        this.mPaint.setPathEffect(new CornerPathEffect(9.0f));
        canvas.drawPath(path, this.mPaint);
        String str = this.dataText;
        float fE = e(this.bottomTextSize);
        float fMeasureText = this.mPaint.measureText(str);
        float f = rectFB.left;
        float f2 = this.cursorWidth;
        float f3 = fMeasureText / 2.0f;
        float f4 = ((f2 / 2.0f) + f) - f3;
        float f5 = f + (f2 / 2.0f) + f3;
        float f6 = this.contentX0;
        float f7 = this.contentWidth;
        if (f5 >= f6 + f7) {
            f4 = (f6 + f7) - fMeasureText;
        } else if (f4 <= f6) {
            f4 = f6;
        }
        this.mPaint.setColor(this.dataTextColor);
        canvas.drawText(str, f4, this.contentY0 + fE, this.mPaint);
    }

    public final void i(Canvas canvas) {
        this.mPaint.setTextSize(this.bottomTextSize);
        this.mPaint.setColor(this.bottomTextColor);
        int iIntValue = ((Number) CollectionsKt.last((List) this.levelArr)).intValue();
        int iIntValue2 = ((Number) CollectionsKt.first((List) this.levelArr)).intValue();
        float fAbs = this.contentWidth / Math.abs(iIntValue - iIntValue2);
        float f = 2;
        float fE = this.contentY0 + (e(this.bottomTextSize) * f) + (this.bottomTextPadding * f) + this.barHeight;
        float f2 = this.contentX0 + this.contentWidth;
        int size = this.levelArr.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            String strValueOf = String.valueOf(this.levelArr.get(size).intValue());
            float fMeasureText = this.mPaint.measureText(strValueOf);
            if (size == 0) {
                f2 = this.contentX0;
            } else if (size == this.levelArr.size() - 1) {
                f2 = (this.contentX0 + this.contentWidth) - fMeasureText;
            } else {
                float fIntValue = this.contentX0 + ((this.levelArr.get(size).intValue() - iIntValue2) * fAbs);
                float f3 = fMeasureText / 2.0f;
                float f4 = fIntValue - f3;
                if (fMeasureText + f4 > f2) {
                    f4 -= f3;
                }
                f2 = f4;
            }
            canvas.drawText(strValueOf, f2, fE, this.mPaint);
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final void j(int textColor, boolean refresh) {
        this.bottomTextColor = textColor;
        if (refresh) {
            invalidate();
        }
    }

    public final void k(@NotNull List<Integer> colors, boolean refresh) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.colorArr.clear();
        if (colors.isEmpty()) {
            this.colorArr.add(-15602);
        } else {
            this.colorArr.addAll(colors);
        }
        if (refresh) {
            invalidate();
        }
    }

    public final void l(int cursorColor, boolean refresh) {
        this.cursorColor = cursorColor;
        if (refresh) {
            invalidate();
        }
    }

    public final void m(float data, @NotNull String dataText, boolean refresh) {
        Intrinsics.checkNotNullParameter(dataText, "dataText");
        this.data = Float.valueOf(data);
        this.dataText = dataText;
        if (refresh) {
            invalidate();
        }
    }

    public final void n(int color, boolean refresh) {
        this.dataTextColor = color;
        if (refresh) {
            invalidate();
        }
    }

    public final void o(@NotNull List<Integer> levels, boolean refresh) {
        Intrinsics.checkNotNullParameter(levels, "levels");
        this.levelArr.clear();
        if (levels.size() < 2) {
            this.levelArr.add(0);
            this.levelArr.add(100);
        } else {
            this.levelArr.addAll(levels);
            CollectionsKt.sort(this.levelArr);
        }
        if (refresh) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.levelArr.size() < 2) {
            return;
        }
        this.contentX0 = getPaddingStart();
        this.contentY0 = getPaddingTop();
        this.contentWidth = (canvas.getWidth() - getPaddingStart()) - getPaddingEnd();
        this.contentHeight = (canvas.getHeight() - getPaddingTop()) - getPaddingBottom();
        i(canvas);
        g(canvas);
        Float f = this.data;
        if (f != null) {
            h(canvas, f.floatValue());
        }
    }

    public final float p(float f) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
            Intrinsics.checkNotNull(resources);
        } else {
            resources = context.getResources();
            Intrinsics.checkNotNull(resources);
        }
        return TypedValue.applyDimension(2, f, resources.getDisplayMetrics());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSMobilityResultProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorArr = CollectionsKt.mutableListOf(-15602, -14758451, -13395457);
        this.levelArr = CollectionsKt.mutableListOf(0, 60, 80, 90);
        this.mPaint = new Paint();
        this.cursorWidth = c(4);
        this.cursorHeight = c(20);
        this.cursorColor = ViewCompat.MEASURED_STATE_MASK;
        this.dataText = "";
        this.dataTextPadding = c(6);
        this.dataTextColor = -654311424;
        this.barHeight = c(12);
        this.bottomTextSize = d(12);
        this.bottomTextColor = 1291845632;
        this.bottomTextPadding = c(8);
        f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSMobilityResultProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorArr = CollectionsKt.mutableListOf(-15602, -14758451, -13395457);
        this.levelArr = CollectionsKt.mutableListOf(0, 60, 80, 90);
        this.mPaint = new Paint();
        this.cursorWidth = c(4);
        this.cursorHeight = c(20);
        this.cursorColor = ViewCompat.MEASURED_STATE_MASK;
        this.dataText = "";
        this.dataTextPadding = c(6);
        this.dataTextColor = -654311424;
        this.barHeight = c(12);
        this.bottomTextSize = d(12);
        this.bottomTextColor = 1291845632;
        this.bottomTextPadding = c(8);
        f();
    }
}
