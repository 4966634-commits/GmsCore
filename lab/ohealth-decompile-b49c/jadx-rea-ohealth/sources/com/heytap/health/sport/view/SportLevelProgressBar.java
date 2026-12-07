package com.heytap.health.sport.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.FontRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010 \u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010\u0012J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010\u0012J\u001f\u0010)\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00182\b\b\u0002\u0010(\u001a\u00020\u0018¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0+2\u0006\u0010(\u001a\u00020\u0018¢\u0006\u0004\b-\u0010.J#\u00100\u001a\u00020\f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f0+2\u0006\u0010(\u001a\u00020\u0018¢\u0006\u0004\b0\u0010.J\u0015\u00101\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b1\u00102JE\u00109\u001a\u00020\f26\u0010\"\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b4\u0012\b\b5\u0012\u0004\b\b(6\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b4\u0012\b\b5\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020803¢\u0006\u0004\b9\u0010:J\u001d\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u0018¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\f2\u0006\u0010>\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0018¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\u00020\f2\u0006\u0010A\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u0018¢\u0006\u0004\bB\u0010=J\u0017\u0010D\u001a\u00020\f2\b\b\u0001\u0010C\u001a\u00020\t¢\u0006\u0004\bD\u0010EJ\u0015\u0010D\u001a\u00020\f2\u0006\u0010F\u001a\u000208¢\u0006\u0004\bD\u0010GJ\u001f\u0010I\u001a\u00020\f2\u0006\u0010F\u001a\u0002082\b\u0010H\u001a\u0004\u0018\u00010\t¢\u0006\u0004\bI\u0010JJ\u001d\u0010L\u001a\u00020\f2\u0006\u0010K\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u0018¢\u0006\u0004\bL\u0010@J\u001f\u0010O\u001a\u00020\f2\u0006\u0010M\u001a\u00020\t2\u0006\u0010N\u001a\u00020\tH\u0014¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\bQ\u0010RR\u001c\u0010U\u001a\b\u0012\u0004\u0012\u00020\t0S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010TR\u001c\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000f0S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010TR\u001c\u0010W\u001a\b\u0012\u0004\u0012\u0002080S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010TR\u0016\u0010;\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010XR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010^R\u0016\u0010`\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010XR\u0016\u0010a\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010XR\u0016\u0010b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010XR\u0016\u0010c\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010XR\u0016\u0010d\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010XR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010XR\u0016\u0010>\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010XR\u0016\u0010j\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010XR\u0016\u0010l\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010XR\u0016\u0010K\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010fR*\u0010p\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000208\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010s\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\"\u0010x\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010r\u001a\u0004\bu\u0010v\"\u0004\bw\u00102R\u0016\u0010z\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010r¨\u0006{"}, d2 = {"Lcom/heytap/health/sport/view/SportLevelProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "f", "()V", "", "textSize", "d", "(F)F", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()I", "Landroid/graphics/Canvas;", "canvas", "", "topNeedDrawText", "j", "(Landroid/graphics/Canvas;Z)V", "Landroid/graphics/RectF;", "b", "(Z)Landroid/graphics/RectF;", "underBar", "k", "(Landroid/graphics/Canvas;ZZ)V", CmcdData.STREAM_TYPE_LIVE, "size", "e", "dp", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "draw", Constants.JsbConstants.METHOD_REFRESH, "g", "(ZZ)V", "", "colors", "n", "(Ljava/util/List;Z)V", "levels", "r", "setNumLabelUnderBar", "(Z)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "index", "value", "", "setLevelFormatListener", "(Lkotlin/jvm/functions/Function2;)V", "data", TtmlNode.TAG_P, "(FZ)V", "textColor", CmcdData.STREAMING_FORMAT_SS, "(IZ)V", "padding", "t", "fontId", "setFont", "(I)V", FontOption.TYPE_FONT, "(Ljava/lang/String;)V", "style", "q", "(Ljava/lang/String;Ljava/lang/Integer;)V", "cursorColor", "o", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "onDraw", "(Landroid/graphics/Canvas;)V", "", "Ljava/util/List;", "colorArr", "levelArr", "levelDesArr", UserInfo.SEX_FEMALE, "Landroid/graphics/Paint;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/graphics/Paint;", "mPaint", "Landroid/text/TextPaint;", "Landroid/text/TextPaint;", "mTextPaint", "contentWith", "contentHeight", "contentX0", "contentY0", "barHeight", "u", "I", "v", "textPadding", "w", "cursorWidth", "x", "cursorHeight", "y", "z", "Lkotlin/jvm/functions/Function2;", "levelFormat", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Z", "numLabelUnderBar", "B", "getNeedDrawNumLabel", "()Z", "setNeedDrawNumLabel", "needDrawNumLabel", "C", "isDrawCursor", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportLevelProgressBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportLevelProgressBar.kt\ncom/heytap/health/sport/view/SportLevelProgressBar\n+ 2 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,377:1\n212#2,8:378\n*S KotlinDebug\n*F\n+ 1 SportLevelProgressBar.kt\ncom/heytap/health/sport/view/SportLevelProgressBar\n*L\n259#1:378,8\n*E\n"})
/* loaded from: classes11.dex */
public final class SportLevelProgressBar extends View {

    /* renamed from: A, reason: from kotlin metadata */
    public boolean numLabelUnderBar;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean needDrawNumLabel;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean isDrawCursor;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<Integer> colorArr;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<Float> levelArr;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public List<String> levelDesArr;

    /* renamed from: l, reason: from kotlin metadata */
    public float data;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Paint mPaint;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final TextPaint mTextPaint;

    /* renamed from: o, reason: from kotlin metadata */
    public float contentWith;

    /* renamed from: p, reason: from kotlin metadata */
    public float contentHeight;

    /* renamed from: q, reason: from kotlin metadata */
    public float contentX0;

    /* renamed from: r, reason: from kotlin metadata */
    public float contentY0;

    /* renamed from: s, reason: from kotlin metadata */
    public float barHeight;

    /* renamed from: t, reason: from kotlin metadata */
    public float textSize;

    /* renamed from: u, reason: from kotlin metadata */
    public int textColor;

    /* renamed from: v, reason: from kotlin metadata */
    public float textPadding;

    /* renamed from: w, reason: from kotlin metadata */
    public float cursorWidth;

    /* renamed from: x, reason: from kotlin metadata */
    public float cursorHeight;

    /* renamed from: y, reason: from kotlin metadata */
    public int cursorColor;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Integer, ? super Float, String> levelFormat;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportLevelProgressBar(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorArr = CollectionsKt.mutableListOf(-1294786, -163034, -15602, -7940066, -14037656, -14259211);
        this.levelArr = CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f), Float.valueOf(4.0f), Float.valueOf(5.0f), Float.valueOf(6.0f));
        this.levelDesArr = new ArrayList();
        this.data = 2.8f;
        this.mPaint = new Paint();
        this.mTextPaint = new TextPaint();
        this.barHeight = a(12.0f);
        this.textSize = e(12.0f);
        this.textColor = 1291845632;
        this.textPadding = a(8.0f);
        this.cursorWidth = a(6.0f);
        this.cursorHeight = a(20.0f);
        this.cursorColor = ViewCompat.MEASURED_STATE_MASK;
        this.numLabelUnderBar = true;
        this.needDrawNumLabel = true;
        this.isDrawCursor = true;
        f();
    }

    public static /* synthetic */ void h(SportLevelProgressBar sportLevelProgressBar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        sportLevelProgressBar.g(z, z2);
    }

    public static final boolean m(SportLevelProgressBar sportLevelProgressBar, int i) {
        int i2;
        return sportLevelProgressBar.data >= sportLevelProgressBar.levelArr.get(i).floatValue() && (i2 = i + 1) < sportLevelProgressBar.levelArr.size() && sportLevelProgressBar.data < sportLevelProgressBar.levelArr.get(i2).floatValue();
    }

    public final float a(float dp) {
        return (dp * getContext().getResources().getDisplayMetrics().density) + 0.5f;
    }

    public final RectF b(boolean topNeedDrawText) {
        float fFloatValue;
        float size = (this.contentWith - this.cursorWidth) / (this.levelArr.size() - 1);
        float fIndexOf = this.contentX0;
        if (!this.levelArr.contains(Float.valueOf(this.data))) {
            if (this.data >= this.levelArr.get(r3.size() - 1).floatValue()) {
                fFloatValue = (size * (this.levelArr.size() - 1)) - (this.cursorWidth / 2.0f);
            } else {
                if (this.data <= this.levelArr.get(0).floatValue()) {
                    fFloatValue = 0;
                } else {
                    int size2 = this.levelArr.size();
                    for (int i = 0; i < size2; i++) {
                        if (i != 0 && this.data < this.levelArr.get(i).floatValue()) {
                            int i2 = i - 1;
                            fFloatValue = size * (i2 + ((this.data - this.levelArr.get(i2).floatValue()) / (this.levelArr.get(i).floatValue() - this.levelArr.get(i2).floatValue())));
                        }
                    }
                }
            }
            fIndexOf += fFloatValue;
            break;
        } else {
            fIndexOf += this.levelArr.indexOf(Float.valueOf(this.data)) * size;
        }
        float fD = topNeedDrawText ? this.contentY0 + d(this.textSize) + this.textPadding : this.contentY0;
        return new RectF(fIndexOf, fD, this.cursorWidth + fIndexOf, this.cursorHeight + fD);
    }

    public final float c(float textSize) {
        Paint paint = new Paint();
        paint.setTextSize(textSize);
        return paint.getFontMetrics().leading - paint.getFontMetrics().top;
    }

    public final float d(float textSize) {
        Paint paint = new Paint();
        paint.setTextSize(textSize);
        return paint.getFontMetrics().bottom - paint.getFontMetrics().top;
    }

    public final float e(float size) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
            Intrinsics.checkNotNull(resources);
        } else {
            resources = context.getResources();
            Intrinsics.checkNotNull(resources);
        }
        return TypedValue.applyDimension(2, size, resources.getDisplayMetrics());
    }

    public final void f() {
        this.mPaint.setAntiAlias(true);
        this.mPaint.setPathEffect(new CornerPathEffect(9.0f));
        this.mPaint.setStyle(Paint.Style.FILL);
    }

    public final void g(boolean draw, boolean refresh) {
        this.isDrawCursor = draw;
        if (refresh) {
            invalidate();
        }
    }

    public final boolean getNeedDrawNumLabel() {
        return this.needDrawNumLabel;
    }

    public final int i() {
        return (int) (getPaddingTop() + getPaddingBottom() + Math.max(this.cursorHeight, this.barHeight) + ((this.textPadding + d(this.textSize)) * (!this.levelDesArr.isEmpty() ? 2 : 1)));
    }

    public final void j(Canvas canvas, boolean topNeedDrawText) {
        int i;
        int i2;
        float f;
        float f2 = 3.0f;
        float size = ((this.contentWith - ((this.levelArr.size() - 2) * 3.0f)) - this.cursorWidth) / (this.levelArr.size() - 1);
        float f3 = this.contentX0 + (this.cursorWidth / 2.0f);
        RectF rectFB = b(topNeedDrawText);
        Path path = new Path();
        path.addRect(rectFB, Path.Direction.CW);
        float f4 = this.cursorHeight;
        float f5 = this.barHeight;
        float f6 = f4 > f5 ? (f4 - f5) / 2.0f : 0.0f;
        Path path2 = new Path();
        float fD = (!topNeedDrawText ? this.contentY0 : this.contentY0 + d(this.textSize) + this.textPadding) + f6;
        int size2 = this.levelArr.size();
        float f7 = f3;
        int i3 = 0;
        while (i3 < size2) {
            if (i3 == 0) {
                float f8 = fD;
                i2 = i3;
                f = f8;
                i = size2;
            } else {
                path2.reset();
                path2.addRect(f7, fD, f7 + size, fD + this.barHeight, Path.Direction.CW);
                if (this.isDrawCursor) {
                    path2.op(path, Path.Op.DIFFERENCE);
                }
                int iSave = canvas.save();
                canvas.clipPath(path2);
                f7 += size + f2;
                try {
                    Paint paint = this.mPaint;
                    List<Integer> list = this.colorArr;
                    paint.setColor(list.get((i3 - 1) % list.size()).intValue());
                    float f9 = this.contentX0;
                    float f10 = this.cursorWidth;
                    i = size2;
                    float f11 = fD;
                    i2 = i3;
                    f = f11;
                    canvas.drawRect((f10 / 2.0f) + f9, f, (f9 + this.contentWith) - (f10 / 2.0f), this.barHeight + fD, this.mPaint);
                } finally {
                    canvas.restoreToCount(iSave);
                }
            }
            int i4 = i2 + 1;
            fD = f;
            i3 = i4;
            size2 = i;
            f2 = 3.0f;
        }
        if (this.isDrawCursor) {
            this.mPaint.setColor(this.cursorColor);
            path.reset();
            float f12 = rectFB.right;
            float f13 = rectFB.left;
            float f14 = (f12 - f13) * 0.12f;
            path.addRect(f13 + f14, rectFB.top, f12 - f14, rectFB.bottom, Path.Direction.CW);
            canvas.drawPath(path, this.mPaint);
        }
    }

    public final void k(Canvas canvas, boolean underBar, boolean topNeedDrawText) {
        float fMax;
        String strValueOf;
        if (this.needDrawNumLabel) {
            this.mTextPaint.setTextSize(this.textSize);
            this.mTextPaint.setColor(this.textColor);
            float size = (this.contentWith - this.cursorWidth) / (this.levelArr.size() - 1);
            float fC = c(this.textSize);
            if (underBar) {
                fMax = this.contentY0 + Math.max(this.cursorHeight, this.barHeight);
                fC = (fC + this.textPadding) * (topNeedDrawText ? 2.0f : 1.0f);
            } else {
                fMax = this.contentY0;
            }
            float f = fMax + fC;
            int size2 = this.levelArr.size();
            for (int i = 0; i < size2; i++) {
                if (i != 0 && i != this.levelArr.size() - 1) {
                    Function2<? super Integer, ? super Float, String> function2 = this.levelFormat;
                    if (function2 == null || (strValueOf = function2.invoke(Integer.valueOf(i), this.levelArr.get(i))) == null) {
                        strValueOf = String.valueOf(this.levelArr.get(i).floatValue());
                    }
                    canvas.drawText(strValueOf, ((this.contentX0 + (this.cursorWidth / 2.0f)) + (i * size)) - (this.mTextPaint.measureText(strValueOf) / 2.0f), f, this.mTextPaint);
                }
            }
        }
    }

    public final void l(Canvas canvas, boolean underBar) {
        float fMax;
        this.mTextPaint.setTextSize(this.textSize);
        float size = (this.contentWith - this.cursorWidth) / (this.levelArr.size() - 1);
        float fC = c(this.textSize);
        int size2 = this.levelArr.size();
        int i = 0;
        while (i < size2 && i < this.levelDesArr.size() && i < this.levelArr.size() - 1) {
            String str = this.levelDesArr.get(i);
            this.mTextPaint.setColor((!m(this, i) || i >= this.colorArr.size()) ? this.textColor : this.colorArr.get(i).intValue());
            float fMeasureText = ((this.contentX0 + (this.cursorWidth / 2.0f)) + ((i + 0.5f) * size)) - (this.mTextPaint.measureText(str) / 2.0f);
            if (underBar) {
                float f = 2;
                fMax = this.contentY0 + Math.max(this.cursorHeight, this.barHeight) + (fC * f) + (this.textPadding * f);
            } else {
                fMax = this.contentY0 + fC;
            }
            canvas.drawText(str, fMeasureText, fMax, this.mTextPaint);
            i++;
        }
    }

    public final void n(@NotNull List<Integer> colors, boolean refresh) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.colorArr.clear();
        if (colors.isEmpty()) {
            this.colorArr.add(-7940066);
        } else {
            this.colorArr.addAll(colors);
        }
        if (refresh) {
            invalidate();
        }
    }

    public final void o(int cursorColor, boolean refresh) {
        this.cursorColor = cursorColor;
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
        this.contentWith = (getWidth() - getPaddingStart()) - getPaddingEnd();
        this.contentHeight = (getHeight() - getPaddingTop()) - getPaddingBottom();
        boolean z = (this.numLabelUnderBar && this.levelDesArr.isEmpty()) ? false : true;
        k(canvas, this.numLabelUnderBar, z);
        j(canvas, z);
        if (this.levelDesArr.isEmpty()) {
            return;
        }
        l(canvas, !this.numLabelUnderBar);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            size2 = i();
        }
        setMeasuredDimension(size, size2);
    }

    public final void p(float data, boolean refresh) {
        this.data = data;
        if (refresh) {
            invalidate();
        }
    }

    public final void q(@NotNull String font, @Nullable Integer style) {
        Intrinsics.checkNotNullParameter(font, "font");
        this.mTextPaint.setTypeface(Typeface.create(font, style != null ? style.intValue() : 0));
        invalidate();
    }

    public final void r(@NotNull List<Float> levels, boolean refresh) {
        Intrinsics.checkNotNullParameter(levels, "levels");
        this.levelArr.clear();
        if (levels.size() < 2) {
            this.levelArr.add(Float.valueOf(0.0f));
            this.levelArr.add(Float.valueOf(100.0f));
        } else {
            this.levelArr.addAll(levels);
            CollectionsKt.sort(this.levelArr);
        }
        if (refresh) {
            invalidate();
        }
    }

    public final void s(int textColor, boolean refresh) {
        this.textColor = textColor;
        if (refresh) {
            invalidate();
        }
    }

    public final void setFont(@FontRes int fontId) {
        this.mTextPaint.setTypeface(ResourcesCompat.getFont(getContext(), fontId));
        invalidate();
    }

    public final void setLevelFormatListener(@NotNull Function2<? super Integer, ? super Float, String> l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.levelFormat = l;
    }

    public final void setNeedDrawNumLabel(boolean z) {
        this.needDrawNumLabel = z;
    }

    public final void setNumLabelUnderBar(boolean underBar) {
        this.numLabelUnderBar = underBar;
    }

    public final void t(float padding, boolean refresh) {
        this.textPadding = padding;
        if (refresh) {
            invalidate();
        }
    }

    public final void setFont(@NotNull String font) {
        Intrinsics.checkNotNullParameter(font, "font");
        q(font, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportLevelProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorArr = CollectionsKt.mutableListOf(-1294786, -163034, -15602, -7940066, -14037656, -14259211);
        this.levelArr = CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f), Float.valueOf(4.0f), Float.valueOf(5.0f), Float.valueOf(6.0f));
        this.levelDesArr = new ArrayList();
        this.data = 2.8f;
        this.mPaint = new Paint();
        this.mTextPaint = new TextPaint();
        this.barHeight = a(12.0f);
        this.textSize = e(12.0f);
        this.textColor = 1291845632;
        this.textPadding = a(8.0f);
        this.cursorWidth = a(6.0f);
        this.cursorHeight = a(20.0f);
        this.cursorColor = ViewCompat.MEASURED_STATE_MASK;
        this.numLabelUnderBar = true;
        this.needDrawNumLabel = true;
        this.isDrawCursor = true;
        f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportLevelProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorArr = CollectionsKt.mutableListOf(-1294786, -163034, -15602, -7940066, -14037656, -14259211);
        this.levelArr = CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f), Float.valueOf(4.0f), Float.valueOf(5.0f), Float.valueOf(6.0f));
        this.levelDesArr = new ArrayList();
        this.data = 2.8f;
        this.mPaint = new Paint();
        this.mTextPaint = new TextPaint();
        this.barHeight = a(12.0f);
        this.textSize = e(12.0f);
        this.textColor = 1291845632;
        this.textPadding = a(8.0f);
        this.cursorWidth = a(6.0f);
        this.cursorHeight = a(20.0f);
        this.cursorColor = ViewCompat.MEASURED_STATE_MASK;
        this.numLabelUnderBar = true;
        this.needDrawNumLabel = true;
        this.isDrawCursor = true;
        f();
    }
}
