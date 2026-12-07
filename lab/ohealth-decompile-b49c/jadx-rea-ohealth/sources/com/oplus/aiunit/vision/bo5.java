package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public class bo5 extends ReplacementSpan {
    public Context a;
    public String b;
    public String c;
    public TextPaint d;
    public TextPaint e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;

    public bo5(Context context, String str, String str2, int i, int i2, int i3, int i4, Paint paint, boolean z) throws Resources.NotFoundException {
        this.b = str;
        this.c = str2;
        this.f = i;
        this.g = i2 < 0 ? 0 : i2;
        this.a = context;
        this.j = i3;
        this.k = i4;
        this.m = z;
        this.d = new TextPaint(paint);
        f();
        e();
    }

    public final int a() {
        return ((int) this.d.measureText(" ")) / 2;
    }

    public final int b() {
        return Math.abs(this.h - this.i) / 2;
    }

    public final String c(String str, int i, TextPaint textPaint) {
        return (TextUtils.isEmpty(str) || i < 0) ? "" : StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, i).setMaxLines(1).setEllipsize(TextUtils.TruncateAt.END).build().getText().toString();
    }

    public final int d() {
        if (TextUtils.isEmpty(this.c) || TextUtils.isEmpty(this.b)) {
            return 0;
        }
        return Math.max(this.i, this.h);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        Paint.FontMetricsInt fontMetricsInt = this.e.getFontMetricsInt();
        Paint.FontMetricsInt fontMetricsInt2 = this.d.getFontMetricsInt();
        int i6 = fontMetricsInt.descent;
        int i7 = fontMetricsInt.ascent;
        int i8 = fontMetricsInt.leading;
        int i9 = i4 - ((((i6 - i7) + i8) + this.l) / 2);
        int iAbs = fontMetricsInt2.bottom + i9 + i8 + Math.abs(i7) + this.l;
        int iA = a();
        int iB = b();
        if (this.m) {
            iA = -iA;
        }
        float f2 = f - iA;
        if (this.h > this.i) {
            canvas.drawText(this.b, f2, i9, this.d);
            canvas.drawText(this.c, f2 + iB, iAbs, this.e);
        } else {
            canvas.drawText(this.b, iB + f2, i9, this.d);
            canvas.drawText(this.c, f2, iAbs, this.e);
        }
    }

    public final void e() {
        int i = this.i;
        int i2 = this.f;
        if (i > i2) {
            String strC = c(this.c, i2, this.e);
            this.c = strC;
            this.i = (int) this.e.measureText(strC);
        }
        int i3 = this.h;
        int i4 = this.f;
        if (i3 > i4) {
            String strC2 = c(this.b, i4, this.d);
            this.b = strC2;
            this.h = (int) this.d.measureText(strC2);
        }
    }

    public final void f() throws Resources.NotFoundException {
        float f = this.a.getResources().getConfiguration().fontScale;
        int dimensionPixelSize = this.a.getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_btn_desc_text_size);
        int dimensionPixelSize2 = this.a.getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_btn_desc_sub_text_size);
        int iG = (int) ua2.g(dimensionPixelSize, f, 2);
        int iG2 = (int) ua2.g(dimensionPixelSize2, f, 2);
        this.d.setTextSize(iG);
        this.d.setColor(this.k);
        TextPaint textPaint = new TextPaint(this.d);
        this.e = textPaint;
        textPaint.setTextSize(iG2);
        this.e.setColor(this.k);
        this.i = (int) this.e.measureText(this.c);
        this.h = (int) this.d.measureText(this.b);
        this.l = this.a.getResources().getDimensionPixelSize(com.support.appcompat.R$dimen.coui_btn_desc_top_margin);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        return d();
    }
}
