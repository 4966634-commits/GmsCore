package com.oplus.aiunit.vision;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes8.dex */
public class m2f {
    public final b a;
    public ClickableSpan b;

    public class a extends ClickableSpan {
        public a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (m2f.this.a != null) {
                m2f.this.a.a();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(jf8.a().getResources().getColor(com.heytap.health.base.R$color.lib_base_colorPrimary));
            textPaint.setUnderlineText(false);
        }
    }

    public interface b {
        void a();
    }

    public m2f(b bVar) {
        c();
        this.a = bVar;
    }

    public ClickableSpan b() {
        return this.b;
    }

    public final void c() {
        this.b = new a();
    }
}
