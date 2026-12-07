package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.coui.appcompat.button.COUIButton;

/* loaded from: classes9.dex */
public class ph2 extends COUIButton {
    public TextPaint n0;
    public TextPaint o0;
    public float p0;
    public float q0;

    /* renamed from: r0, reason: collision with root package name */
    public String f129r0;
    public String s0;

    public ph2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f129r0 = "";
        this.s0 = "";
    }

    public void A(float f) {
        this.p0 = f;
    }

    public void B(CharSequence charSequence) {
        this.f129r0 = (String) charSequence;
    }

    public void C(float f) {
        this.q0 = f;
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.n0 == null) {
            this.n0 = new TextPaint(getPaint());
        }
        if (this.o0 == null) {
            this.o0 = new TextPaint(getPaint());
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        w(canvas, this.f129r0, this.n0, this.q0);
        w(canvas, this.s0, this.o0, this.p0);
        canvas.restoreToCount(iSave);
    }

    public final void w(Canvas canvas, String str, TextPaint textPaint, float f) {
        int width = getWidth();
        String str2 = (String) TextUtils.ellipsize(str, textPaint, (width - getPaddingStart()) - getPaddingEnd(), TextUtils.TruncateAt.END);
        float fMeasureText = ((width - textPaint.measureText(str2)) / 2.0f) - ((getPaddingEnd() - getPaddingStart()) / 2.0f);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float measuredHeight = (((getMeasuredHeight() + (fontMetrics.bottom - fontMetrics.top)) / 2.0f) - fontMetrics.bottom) - ((getPaddingBottom() - getPaddingTop()) / 2.0f);
        textPaint.setAlpha((int) (f * 255.0f));
        canvas.drawText(str2, fMeasureText, measuredHeight, textPaint);
    }

    public float x() {
        return this.p0;
    }

    public float y() {
        return this.q0;
    }

    public void z(CharSequence charSequence) {
        this.s0 = (String) charSequence;
    }
}
