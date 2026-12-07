package com.heytap.health.healthbase.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.health_base.R$color;
import com.heytap.health.health_base.R$drawable;
import com.heytap.health.health_base.R$styleable;
import com.oplus.aiunit.vision.b1f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.List;

@Keep
/* loaded from: classes10.dex */
public class HealthProgressBarView extends View {
    private final String TAG;
    private float bgBottom;
    private float bgHeight;
    private float bgMarginTop;
    private Paint bgPaint;
    private CurSorType curSorType;
    private int cursorColor;
    private int cursorColor2;
    private float cursorMarginTop;
    private Paint cursorPaint;
    private float cursorRadius;
    private float cursorValue;
    private float cursorValue2;
    private int cursorX;
    private int cursorX2;
    private DescribeTextType describeType;
    private float intervalPx;
    private boolean isDrawCursor;
    private float maxRangeValue;
    private float minRangeValue;
    private float phaseY;
    private List<b1f> progressSegmentList;
    private float radius;
    private float shadeViewHeight;
    private int textColor;
    private float textLineY;
    private float textMarginTop;
    private Paint textPaint;
    private float textSize;
    private int width;

    public enum CurSorType {
        CENTER,
        TRULY
    }

    public enum DescribeTextType {
        CENTER,
        INTERVAL,
        PADDING
    }

    public HealthProgressBarView(Context context) {
        super(context);
        this.TAG = "HealthProgressBarView";
        this.progressSegmentList = new ArrayList();
        this.describeType = DescribeTextType.INTERVAL;
        this.curSorType = CurSorType.CENTER;
        this.isDrawCursor = true;
        this.cursorValue = -1.0f;
        this.cursorValue2 = -1.0f;
        this.cursorX = -1;
        this.cursorX2 = -1;
        this.radius = 0.0f;
        this.phaseY = 1.0f;
        initView(null);
    }

    public static int calcTextWidth(Paint paint, String str) {
        return (int) paint.measureText(str);
    }

    private void drawBackground(Canvas canvas) {
        float f;
        float f2;
        char c;
        float f3;
        char c2;
        float f4;
        float f5;
        float f6;
        boolean z = false;
        int i = 1;
        if (this.progressSegmentList.size() <= 0) {
            f2b.g("HealthProgressBarView", "no data");
            return;
        }
        this.bgPaint.setStyle(Paint.Style.FILL);
        this.bgPaint.setAntiAlias(true);
        this.bgPaint.setColor(SupportMenu.CATEGORY_MASK);
        float fH = this.progressSegmentList.get(0).h();
        List<b1f> list = this.progressSegmentList;
        float fC = list.get(list.size() - 1).c();
        float fAbs = this.width / Math.abs(fC - fH);
        f2b.c("HealthProgressBarView", "drawBackground width:" + this.width + "/minValue:" + fH + "/maxValue:" + fC + "/unit:" + fAbs);
        this.cursorX = -1;
        this.cursorX2 = -1;
        int i2 = 0;
        int iH = 0;
        while (i2 < this.progressSegmentList.size()) {
            b1f b1fVar = this.progressSegmentList.get(i2);
            if (iH <= 0) {
                iH = (int) ((b1fVar.h() - fH) * fAbs);
            }
            int iC = (int) ((b1fVar.c() - fH) * fAbs);
            if (i2 != 0) {
                f = iH;
                f2 = this.intervalPx / 2.0f;
            } else {
                f = iH;
                f2 = this.cursorRadius;
            }
            int i3 = (int) (f + f2);
            int i4 = (int) (i2 != this.progressSegmentList.size() - i ? iC - (this.intervalPx / 2.0f) : iC - this.cursorRadius);
            float f7 = i3;
            b1fVar.k(f7);
            float f8 = i4;
            b1fVar.j(f8);
            int i5 = i4 - i3;
            float f9 = i5;
            float fC2 = f9 / (b1fVar.c() - b1fVar.h());
            boolean z2 = z;
            if (!this.isDrawCursor || this.cursorValue < b1fVar.h() || this.cursorValue > b1fVar.c()) {
                c = 2;
            } else {
                c = 2;
                if (this.curSorType == CurSorType.CENTER) {
                    this.cursorX = (i5 / 2) + i3;
                } else {
                    int iH2 = ((int) ((this.cursorValue - b1fVar.h()) * fC2)) + i3;
                    this.cursorX = iH2;
                    float f10 = iH2;
                    float f11 = this.cursorRadius;
                    if (f10 < f11) {
                        this.cursorX = (int) Math.ceil(f11);
                    } else {
                        if (iH2 > this.width - f11) {
                            this.cursorX = (int) Math.ceil(r3 - f11);
                        }
                    }
                }
            }
            if (this.isDrawCursor && this.cursorValue2 >= b1fVar.h() && this.cursorValue2 <= b1fVar.c()) {
                if (this.curSorType == CurSorType.CENTER) {
                    this.cursorX2 = (i5 / 2) + i3;
                } else {
                    int i6 = (int) ((this.cursorValue2 - fH) * fAbs);
                    this.cursorX2 = i6;
                    float f12 = i6;
                    float f13 = this.cursorRadius;
                    if (f12 < f13) {
                        this.cursorX2 = (int) Math.ceil(f13);
                    } else {
                        if (i6 > this.width - f13) {
                            this.cursorX2 = (int) Math.ceil(r3 - f13);
                        }
                    }
                }
            }
            f2b.c("HealthProgressBarView", "startX:" + i3 + "/endX:" + i4);
            this.bgPaint.reset();
            this.bgPaint.setColor(b1fVar.a());
            RectF animatedRectFByPhaseY = AnimatorUtil.getAnimatedRectFByPhaseY(this.phaseY, f7 * 1.0f, this.bgMarginTop, f8 * 1.0f, this.bgBottom);
            Path path = new Path();
            if (i2 == 0) {
                float f14 = this.radius;
                f3 = 1.0f;
                c2 = 1;
                f5 = this.progressSegmentList.size() == 1 ? this.radius : 0.0f;
                f6 = f14;
                f4 = f5;
                f = f6;
            } else {
                f3 = 1.0f;
                if (i2 == this.progressSegmentList.size() - 1) {
                    f4 = this.radius;
                    c2 = 1;
                    f6 = 0.0f;
                    f5 = f4;
                } else {
                    c2 = 1;
                    f4 = 0.0f;
                    f5 = 0.0f;
                    f6 = 0.0f;
                }
            }
            float[] fArr = new float[8];
            fArr[z2 ? 1 : 0] = f;
            fArr[c2] = f;
            fArr[c] = f4;
            fArr[3] = f4;
            fArr[4] = f5;
            fArr[5] = f5;
            fArr[6] = f6;
            fArr[7] = f6;
            path.addRoundRect(animatedRectFByPhaseY, fArr, Path.Direction.CCW);
            canvas.drawPath(path, this.bgPaint);
            float f15 = this.maxRangeValue;
            float f16 = this.minRangeValue;
            if (f15 > f16 && f16 <= b1fVar.c() && this.maxRangeValue >= b1fVar.h()) {
                float fH2 = this.minRangeValue;
                if (fH2 < b1fVar.h()) {
                    fH2 = b1fVar.h();
                }
                float fC3 = this.maxRangeValue;
                if (fC3 > b1fVar.c()) {
                    fC3 = b1fVar.c();
                }
                float fC4 = f9 / (b1fVar.c() - b1fVar.h());
                int iH3 = ((int) ((fH2 - b1fVar.h()) * fC4)) + i3;
                int iH4 = ((int) ((fC3 - b1fVar.h()) * fC4)) + i3;
                if (iH4 > iH3) {
                    int i7 = (int) (this.cursorMarginTop + this.shadeViewHeight);
                    this.bgPaint.reset();
                    this.bgPaint.setColor(b1fVar.f());
                    float f17 = iH3;
                    float f18 = iH4;
                    float f19 = i7;
                    canvas.drawRect(AnimatorUtil.getAnimatedRectFByPhaseY(this.phaseY, f17 * f3, this.cursorMarginTop, f18 * f3, f19), this.bgPaint);
                    this.bgPaint.reset();
                    this.bgPaint.setColor(b1fVar.e());
                    canvas.drawRect(AnimatorUtil.getAnimatedRectFByPhaseY(this.phaseY, f17, f19, f18, this.bgBottom), this.bgPaint);
                }
            }
            i2++;
            iH = i4;
            i = 1;
            z = z2 ? 1 : 0;
        }
        drawDescribeText(canvas);
        drawProgressImg(canvas);
        if (this.cursorX2 > 0) {
            drawProgressImg2(canvas);
        }
    }

    private void drawDescribeText(Canvas canvas) {
        this.textPaint.setStyle(Paint.Style.FILL);
        this.textPaint.setAntiAlias(true);
        this.textPaint.setStrokeWidth(0.0f);
        this.textPaint.setTextAlign(Paint.Align.LEFT);
        this.textPaint.setTextSize(this.textSize);
        this.textPaint.setColor(this.textColor);
        this.textPaint.setTypeface(Typeface.DEFAULT);
        Rect rect = new Rect();
        this.textPaint.getTextBounds("0", 0, 1, rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        f2b.c("HealthProgressBarView", "text w=" + iWidth + "  h=" + iHeight);
        this.textLineY = this.bgBottom + this.textMarginTop + ((float) iHeight);
        for (int i = 0; i < this.progressSegmentList.size(); i++) {
            b1f b1fVar = this.progressSegmentList.get(i);
            String strG = b1fVar.g();
            DescribeTextType describeTextType = this.describeType;
            if (describeTextType == DescribeTextType.INTERVAL) {
                float fI = b1fVar.i();
                if (i != 0) {
                    fI = (fI - (calcTextWidth(this.textPaint, strG) / 2.0f)) - (this.intervalPx / 2.0f);
                }
                drawItemText(canvas, strG, fI, this.textLineY);
                if (i == this.progressSegmentList.size() - 1) {
                    drawItemText(canvas, b1fVar.b(), b1fVar.d() - calcTextWidth(this.textPaint, r2), this.textLineY);
                }
            } else if (describeTextType == DescribeTextType.CENTER) {
                this.textPaint.setTextAlign(Paint.Align.CENTER);
                drawItemText(canvas, strG, b1fVar.i() + ((b1fVar.d() - b1fVar.i()) / 2.0f), this.textLineY);
            } else {
                drawItemText(canvas, strG, b1fVar.i(), this.textLineY);
                drawItemText(canvas, b1fVar.b(), b1fVar.d() - calcTextWidth(this.textPaint, r2), this.textLineY);
            }
        }
    }

    private void drawItemText(Canvas canvas, String str, float f, float f2) {
        f2b.c("HealthProgressBarView", "drawText x:" + f + "/y:" + f2 + "/textStr:" + str);
        canvas.drawText(str, f, f2, this.textPaint);
    }

    private void drawProgressImg(Canvas canvas) {
        if (this.cursorX < 0) {
            f2b.c("HealthProgressBarView", "Don't draw cursor");
            return;
        }
        this.cursorPaint.setStyle(Paint.Style.FILL);
        this.cursorPaint.setAntiAlias(true);
        this.cursorPaint.setStrokeWidth(0.0f);
        this.cursorPaint.setColor(this.cursorColor);
        canvas.drawBitmap(drawableToBitmap(jf8.a().getResources().getDrawable(R$drawable.health_icon_chart_cursor, null)), (Rect) null, AnimatorUtil.getAnimatedRectFByPhaseY(this.phaseY, this.cursorX - (r0.getWidth() / 2.0f), this.bgBottom - r0.getHeight(), this.cursorX + (r0.getWidth() / 2.0f), this.bgBottom), this.cursorPaint);
    }

    private void drawProgressImg2(Canvas canvas) {
        if (this.cursorX2 < 0) {
            f2b.c("HealthProgressBarView", "Don't draw cursor");
            return;
        }
        this.cursorPaint.setStyle(Paint.Style.FILL);
        this.cursorPaint.setAntiAlias(true);
        this.cursorPaint.setStrokeWidth(0.0f);
        this.cursorPaint.setColor(this.cursorColor2);
        canvas.drawBitmap(drawableToBitmap(jf8.a().getResources().getDrawable(R$drawable.health_icon_chart_cursor, null)), (Rect) null, AnimatorUtil.getAnimatedRectFByPhaseY(this.phaseY, this.cursorX2 - (r0.getWidth() / 2.0f), this.bgBottom - r0.getHeight(), this.cursorX2 + (r0.getWidth() / 2.0f), this.bgBottom), this.cursorPaint);
    }

    private void initView(AttributeSet attributeSet) {
        this.bgPaint = new Paint();
        this.textPaint = new Paint();
        this.cursorPaint = new Paint();
        this.bgHeight = UIUtil.dip(getContext(), 18.0f);
        this.bgMarginTop = UIUtil.dip(getContext(), 9.0f);
        this.intervalPx = UIUtil.dip(getContext(), 4.0f);
        this.textSize = UIUtil.dip(getContext(), 10.0f);
        this.textColor = ContextCompat.getColor(getContext(), R$color.health_FF4D4D4D);
        this.textMarginTop = UIUtil.dip(getContext(), 3.0f);
        this.radius = oth.j(getContext(), 2);
        this.isDrawCursor = true;
        Context context = getContext();
        int i = R$color.health_FFEC3E50;
        this.cursorColor = ContextCompat.getColor(context, i);
        this.cursorColor2 = ContextCompat.getColor(getContext(), i);
        this.cursorMarginTop = UIUtil.dip(getContext(), 0.0f);
        this.cursorRadius = UIUtil.dip(getContext(), 2.5f);
        this.shadeViewHeight = UIUtil.dip(getContext(), 3.33f);
        TypedArray typedArrayObtainStyledAttributes = attributeSet == null ? null : getContext().obtainStyledAttributes(attributeSet, R$styleable.HealthProgressBarAttrs);
        if (typedArrayObtainStyledAttributes != null) {
            this.bgHeight = typedArrayObtainStyledAttributes.getDimension(R$styleable.HealthProgressBarAttrs_bgHeight, this.bgHeight);
            this.bgMarginTop = typedArrayObtainStyledAttributes.getDimension(R$styleable.HealthProgressBarAttrs_bgMarginTop, this.bgMarginTop);
            this.intervalPx = typedArrayObtainStyledAttributes.getDimension(R$styleable.HealthProgressBarAttrs_intervalPx, this.intervalPx);
            this.textSize = typedArrayObtainStyledAttributes.getDimension(R$styleable.HealthProgressBarAttrs_textSize, this.textSize);
            this.textColor = typedArrayObtainStyledAttributes.getColor(R$styleable.HealthProgressBarAttrs_textColor, this.textColor);
            this.textMarginTop = typedArrayObtainStyledAttributes.getDimension(R$styleable.HealthProgressBarAttrs_textMarginTop, this.textMarginTop);
            this.isDrawCursor = typedArrayObtainStyledAttributes.getBoolean(R$styleable.HealthProgressBarAttrs_isDrawCursor, this.isDrawCursor);
            this.cursorColor = typedArrayObtainStyledAttributes.getColor(R$styleable.HealthProgressBarAttrs_cursorColor, this.cursorColor);
            this.cursorMarginTop = typedArrayObtainStyledAttributes.getDimension(R$styleable.HealthProgressBarAttrs_cursorMarginTop, this.cursorMarginTop);
            this.cursorRadius = typedArrayObtainStyledAttributes.getDimension(R$styleable.HealthProgressBarAttrs_cursorRadius, this.cursorRadius);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.bgBottom = this.bgMarginTop + this.bgHeight;
    }

    public void animateY() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseY", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(466L);
        objectAnimatorOfFloat.start();
    }

    public Bitmap drawableToBitmap(Drawable drawable) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public float getPhaseY() {
        return this.phaseY;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.width = getMeasuredWidth();
        f2b.c("HealthProgressBarView", "width:" + this.width + "/height:" + getMeasuredHeight());
        drawBackground(canvas);
    }

    public void setCurSorType(CurSorType curSorType) {
        this.curSorType = curSorType;
    }

    public void setCursorColor(int i) {
        this.cursorColor = i;
    }

    public void setCursorColor2(int i) {
        this.cursorColor2 = i;
    }

    public void setData(List<b1f> list) {
        this.progressSegmentList = list;
        requestLayout();
        animateY();
    }

    public void setDescribeType(DescribeTextType describeTextType) {
        this.describeType = describeTextType;
    }

    public void setDrawCursor(boolean z) {
        this.isDrawCursor = z;
        if (z) {
            return;
        }
        this.cursorRadius = 0.0f;
    }

    public void setIntervalPx(int i) {
        this.intervalPx = i;
    }

    public void setPhaseY(float f) {
        this.phaseY = Math.max(0.2f, f);
        invalidate();
    }

    public void setRadius(int i) {
        this.radius = oth.j(getContext(), i);
        invalidate();
    }

    public void setRange(float f, float f2) {
        this.minRangeValue = f;
        this.maxRangeValue = f2;
    }

    public void setData(List<b1f> list, float f) {
        this.progressSegmentList = list;
        this.cursorValue = f;
        requestLayout();
    }

    public void setData(List<b1f> list, float f, float f2) {
        this.progressSegmentList = list;
        this.cursorValue = f;
        this.cursorValue2 = f2;
        requestLayout();
    }

    public HealthProgressBarView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "HealthProgressBarView";
        this.progressSegmentList = new ArrayList();
        this.describeType = DescribeTextType.INTERVAL;
        this.curSorType = CurSorType.CENTER;
        this.isDrawCursor = true;
        this.cursorValue = -1.0f;
        this.cursorValue2 = -1.0f;
        this.cursorX = -1;
        this.cursorX2 = -1;
        this.radius = 0.0f;
        this.phaseY = 1.0f;
        initView(attributeSet);
    }

    public HealthProgressBarView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "HealthProgressBarView";
        this.progressSegmentList = new ArrayList();
        this.describeType = DescribeTextType.INTERVAL;
        this.curSorType = CurSorType.CENTER;
        this.isDrawCursor = true;
        this.cursorValue = -1.0f;
        this.cursorValue2 = -1.0f;
        this.cursorX = -1;
        this.cursorX2 = -1;
        this.radius = 0.0f;
        this.phaseY = 1.0f;
        initView(attributeSet);
    }
}
