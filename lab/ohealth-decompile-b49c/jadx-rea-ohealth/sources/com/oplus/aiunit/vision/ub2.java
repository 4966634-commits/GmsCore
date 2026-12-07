package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;

/* loaded from: classes9.dex */
public class ub2 extends ClickableSpan {
    public a a;
    public ColorStateList b;
    public Context c;

    public interface a {
        void a();
    }

    public ub2(Context context) {
        this.c = context;
    }

    public void a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.b = colorStateList;
        }
    }

    public void b(a aVar) {
        this.a = aVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        ColorStateList colorStateList = AppCompatResources.getColorStateList(this.c, com.support.clickablespan.R$color.coui_clickable_text_color);
        this.b = colorStateList;
        textPaint.setColor(colorStateList.getColorForState(textPaint.drawableState, 0));
    }
}
