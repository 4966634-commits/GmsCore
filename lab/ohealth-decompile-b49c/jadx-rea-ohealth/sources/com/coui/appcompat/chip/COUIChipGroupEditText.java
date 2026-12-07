package com.coui.appcompat.chip;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.chip.COUIChipGroupEditText;
import com.coui.appcompat.edittext.COUIEditText;
import com.support.appcompat.R$style;

/* loaded from: classes9.dex */
public class COUIChipGroupEditText extends COUIEditText implements COUIChipGroup.d {
    public final COUIChipGroup.d N0;
    public float O0;

    public static class a implements COUIChipGroup.d {
        public final COUIChipGroupEditText i;
        public final RectF j = new RectF();
        public final RectF k = new RectF();
        public COUIChipGroup l;
        public com.coui.appcompat.animation.dynamicanimation.b m;

        /* renamed from: com.coui.appcompat.chip.COUIChipGroupEditText$a$a, reason: collision with other inner class name */
        public class C0171a extends FloatPropertyCompat<a> {
            public C0171a(String str) {
                super(str);
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public float getValue(a aVar) {
                return aVar.d();
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void setValue(a aVar, float f) {
                aVar.g(f);
            }
        }

        public a(COUIChipGroupEditText cOUIChipGroupEditText) {
            this.i = cOUIChipGroupEditText;
            f();
        }

        private void f() {
            C0171a c0171a = new C0171a("ChipGroupAnimatorImpl");
            com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar.l(0.3f);
            cVar.i(0.0f);
            com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, c0171a);
            this.m = bVar;
            bVar.E(cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void j(int i, int i2, int i3, int i4, boolean z) {
            RectF rectF = this.k;
            float f = i;
            if (rectF.left == f && rectF.top == i2 && rectF.right == i3 && rectF.bottom == i4) {
                return;
            }
            Editable editableText = this.i.getEditableText();
            if (editableText != null) {
                this.i.getPaint().measureText(editableText.toString());
            }
            if (!z) {
                this.j.set(f, i2, i3, i4);
            } else if (this.k.isEmpty() || 0.0f != this.i.O0) {
                this.j.set(f, i2, i3, i4);
                this.i.setX(this.j.left);
            } else {
                RectF rectF2 = this.k;
                if (rectF2.top == i2) {
                    if (rectF2.left != f && this.j.left != f) {
                        this.m.x(f);
                        this.i.setX(this.j.left);
                    }
                }
            }
            this.k.set(f, i2, i3, i4);
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.d
        public void a(boolean z, boolean z2) {
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.d
        public void b() {
            this.m.c();
            this.i.setTranslationX(0.0f);
            this.k.setEmpty();
            this.j.setEmpty();
            this.l = null;
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.d
        public boolean c() {
            return this.m.i();
        }

        public float d() {
            return this.j.left;
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.d
        public void e(COUIChipGroup cOUIChipGroup) {
            if (this.l == null) {
                this.l = cOUIChipGroup;
            }
        }

        public void g(float f) {
            RectF rectF = this.j;
            rectF.offsetTo(f, rectF.top);
            this.i.setX(this.j.left);
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.d
        public void h() {
            if (this.m.y()) {
                this.m.F();
            }
        }

        @Override // com.coui.appcompat.chip.COUIChipGroup.d
        public void i(int i, int i2, int i3, int i4, boolean z) {
            j(i, i2, i3, i4, z);
        }
    }

    public COUIChipGroupEditText(Context context) {
        super(context);
        this.N0 = new a(this);
        this.O0 = 0.0f;
        Z();
    }

    public static /* synthetic */ boolean W(COUIChipGroupEditText cOUIChipGroupEditText, TextView textView, int i, KeyEvent keyEvent) {
        cOUIChipGroupEditText.getClass();
        if (i != 6 && i != 0) {
            return false;
        }
        cOUIChipGroupEditText.requestFocus();
        return true;
    }

    private void Z() {
        setPadding(0, 0, 0, 0);
        setTextAppearance(getContext(), R$style.couiTextAppearanceBodyL);
        setMinimumHeight(0);
        setImeOptions(6);
        setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.oplus.aiunit.vision.ib2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return COUIChipGroupEditText.W(this.i, textView, i, keyEvent);
            }
        });
        setBackground(null);
    }

    public void Y() {
        setMinWidth(10);
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.d
    public void a(boolean z, boolean z2) {
        this.N0.a(z, z2);
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.d
    public void b() {
        this.N0.b();
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.d
    public boolean c() {
        return this.N0.c();
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.d
    public void e(COUIChipGroup cOUIChipGroup) {
        this.N0.e(cOUIChipGroup);
    }

    public int getEdittextMinWidth() {
        return 10;
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.d
    public void h() {
        this.N0.h();
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.d
    public void i(int i, int i2, int i3, int i4, boolean z) {
        this.N0.i(i, i2, i3, i4, z);
    }

    @Override // com.coui.appcompat.edittext.COUIEditText, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Editable editableText = getEditableText();
        if (editableText != null) {
            this.O0 = getPaint().measureText(editableText.toString());
        }
    }

    public COUIChipGroupEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N0 = new a(this);
        this.O0 = 0.0f;
        Z();
    }

    public COUIChipGroupEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.N0 = new a(this);
        this.O0 = 0.0f;
        Z();
    }
}
