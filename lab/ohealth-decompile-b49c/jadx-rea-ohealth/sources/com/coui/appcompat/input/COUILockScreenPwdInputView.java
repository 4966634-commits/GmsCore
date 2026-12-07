package com.coui.appcompat.input;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.og2;
import com.oplus.aiunit.vision.p7a;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.graphics.OplusPathAdapter;
import com.support.input.R$attr;
import com.support.input.R$color;
import com.support.input.R$dimen;
import com.support.input.R$drawable;
import com.support.input.R$id;
import com.support.input.R$layout;

/* loaded from: classes9.dex */
public class COUILockScreenPwdInputView extends COUIInputView {
    public final int R;
    public final int W;
    public final Rect d0;
    public final Path e0;
    public final RectF f0;
    public int g0;
    public View h0;
    public int i0;
    public int j0;
    public OplusOutlineAdapter k0;
    public b l0;
    public p7a m0;
    public int n0;
    public float o0;
    public int p0;
    public int q0;

    /* renamed from: r0, reason: collision with root package name */
    public Bitmap f85r0;
    public Paint s0;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (d6h.a() != 1) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getHeight() / 2.0f);
                return;
            }
            if (COUILockScreenPwdInputView.this.k0 == null) {
                COUILockScreenPwdInputView.this.k0 = new OplusOutlineAdapter(outline, 1);
            }
            COUILockScreenPwdInputView.this.d0.set(0, 0, view.getWidth(), view.getHeight());
            COUILockScreenPwdInputView.this.k0.setSmoothRoundRect(COUILockScreenPwdInputView.this.d0, (view.getHeight() * view.getScaleY()) / 2.0f);
        }
    }

    public final class b {
        public final int a;
        public OplusPathAdapter b;

        public b() {
            this.b = null;
            int iA = d6h.a();
            this.a = iA;
            if (iA == 1) {
                this.b = new OplusPathAdapter(COUILockScreenPwdInputView.this.e0, iA);
            }
        }

        public OplusPathAdapter a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }

        public void c(RectF rectF, float f) {
            og2.a(COUILockScreenPwdInputView.this.e0, rectF, f);
        }
    }

    public COUILockScreenPwdInputView(Context context) {
        this(context, null);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void B(Context context, AttributeSet attributeSet) {
    }

    public final void M(RectF rectF) {
        float fHeight = rectF.height() / 2.0f;
        if (this.l0 == null) {
            this.l0 = new b();
        }
        int iB = this.l0.b();
        if (iB == 0) {
            this.e0.reset();
            this.l0.c(rectF, fHeight);
        } else if (iB != 1) {
            this.e0.reset();
            this.e0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CCW);
        } else {
            OplusPathAdapter oplusPathAdapterA = this.l0.a();
            this.e0.reset();
            oplusPathAdapterA.addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, fHeight, fHeight, Path.Direction.CCW);
        }
    }

    public final void N() {
        setOutlineProvider(new a());
        setClipToOutline(true);
    }

    public void O() {
        String couiEditTexttNoEllipsisText = this.n.getCouiEditTexttNoEllipsisText();
        if (this.l <= 0 || this.n.getText() == null) {
            return;
        }
        int length = couiEditTexttNoEllipsisText.length();
        int i = this.l;
        if (length > i) {
            this.n.setText(couiEditTexttNoEllipsisText.subSequence(0, i));
        }
    }

    public final void P(Canvas canvas) {
        int iSave = canvas.save();
        if (this.s0 == null) {
            Paint paint = new Paint();
            this.s0 = paint;
            paint.setColor(this.n0);
            this.s0.setStyle(Paint.Style.STROKE);
            this.s0.setStrokeWidth(this.o0 * 2.0f);
        }
        canvas.drawPath(this.e0, this.s0);
        canvas.restoreToCount(iSave);
    }

    public final void Q(Canvas canvas) {
        int iSave = canvas.save();
        canvas.drawBitmap(this.f85r0, 0.0f, 0.0f, (Paint) null);
        canvas.restoreToCount(iSave);
    }

    public final void R() {
        this.g0 = getResources().getDimensionPixelOffset(R$dimen.coui_input_lock_screen_pwd_setting_width);
        this.h0 = findViewById(R$id.lock_screen_pwd_card);
        getEditText().setVerticalScrollBarEnabled(false);
        ua2.c(getEditText(), 3);
        Resources resources = getContext().getResources();
        this.n0 = resources.getColor(R$color.coui_input_lock_screen_border_color);
        this.o0 = resources.getDimension(R$dimen.coui_input_lock_screen_border_width);
        this.p0 = resources.getColor(R$color.coui_input_lock_screen_upper_inner_shadow_color);
        this.q0 = resources.getColor(R$color.coui_input_lock_screen_lower_inner_shadow_color);
    }

    public final void S() {
        p7a p7aVar = this.m0;
        if (p7aVar == null) {
            this.m0 = new p7a(getWidth(), getHeight());
        } else {
            p7aVar.c();
        }
        this.m0.a(32.0f, 0.0f, -8.0f, this.p0, 0, 20.0f, this.e0);
        this.m0.a(8.0f, 0.0f, 2.0f, this.q0, 0, 12.0f, this.e0);
        this.f85r0 = this.m0.b();
    }

    public void T(AttributeSet attributeSet, int i) {
        this.j0 = i;
        A(getContext(), attributeSet);
        R();
        N();
    }

    public void U() {
        ((CheckBox) findViewById(R$id.checkbox_password)).setButtonDrawable(R$drawable.coui_edittext_password_icon_desktop);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingBottom() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_lock_screen_pwd_title_padding_bottom);
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingEnd() {
        return this.i.getWidth();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getEdittextPaddingTop() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_lock_screen_pwd_title_padding_top);
    }

    public int getInputCount() {
        String couiEditTexttNoEllipsisText = this.n.getCouiEditTexttNoEllipsisText();
        if (this.n.getText() == null || couiEditTexttNoEllipsisText.length() <= 0) {
            return 0;
        }
        return couiEditTexttNoEllipsisText.length();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public int getLayoutResId() {
        return R$layout.coui_input_lock_screen_pwd_view;
    }

    public int getMinInputCount() {
        return this.i0;
    }

    @Deprecated
    public View getmLockScreenPwdCard() {
        return this.h0;
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void n() {
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        if (this.j0 == 1 && uxn.b(uxn.a)) {
            P(canvas);
            Q(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.f0;
        rectF.right = i;
        rectF.bottom = i2;
        M(rectF);
        if (i <= 0 || i2 <= 0 || this.j0 != 1 || !uxn.b(uxn.a)) {
            return;
        }
        S();
    }

    @Deprecated
    public void setDefaultInputLockScreenPwdWidth(int i) {
        this.g0 = i;
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void setEnableInputCount(boolean z) {
        this.k = z;
        O();
        m();
    }

    public void setInputType(int i) {
        if (this.m == i) {
            return;
        }
        this.m = i;
        p();
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public void setMaxCount(int i) {
        this.l = i;
        O();
        m();
    }

    public void setMinInputCount(int i) {
        this.i0 = i;
    }

    @Override // com.coui.appcompat.edittext.COUIInputView
    public COUIEditText v(Context context, AttributeSet attributeSet) {
        return this.j0 == 1 ? new COUIEditText(context, attributeSet, R$attr.COUICardLockScreenPwdInputStyleEditDesktop) : new COUIEditText(context, attributeSet, R$attr.COUICardLockScreenPwdInputStyleEdit);
    }

    public COUILockScreenPwdInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILockScreenPwdInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.R = LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        this.W = getResources().getDimensionPixelOffset(R$dimen.coui_input_lock_screen_pwd_edit_margin);
        this.d0 = new Rect();
        this.e0 = new Path();
        this.f0 = new RectF();
        this.i0 = 6;
        this.j0 = 0;
        this.l0 = null;
        this.n0 = 0;
    }
}
