package com.coui.appcompat.input;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.a;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.p7a;
import com.oplus.aiunit.vision.ue2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.input.R$color;
import com.support.input.R$dimen;
import com.support.input.R$drawable;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$styleable;

/* loaded from: classes9.dex */
public class COUILockScreenPwdInputLayout extends ConstraintLayout {
    public static final int d0 = R$color.coui_input_lock_screen_pwd_view_bg_color_desktop;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public Bitmap F;
    public Matrix G;
    public Paint H;
    public ue2 I;
    public com.coui.appcompat.input.a L;
    public float M;
    public float Q;
    public float R;
    public float W;
    public final Path i;
    public final Path j;
    public final Path k;
    public final Rect l;
    public final Paint m;
    public COUILockScreenPwdInputView n;
    public ImageView o;
    public COUIInputView.l p;
    public int q;
    public boolean r;
    public OplusOutlineAdapter s;
    public p7a t;
    public RadialGradient u;
    public RadialGradient v;
    public boolean w;
    public int x;
    public int y;
    public int z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Outline outline2;
            if (d6h.a() != 1) {
                outline.setRoundRect(0, 0, (int) (view.getWidth() * view.getScaleX()), (int) (view.getHeight() * view.getScaleY()), (view.getHeight() * view.getScaleY()) / 2.0f);
                outline2 = outline;
            } else {
                if (COUILockScreenPwdInputLayout.this.s == null) {
                    outline2 = outline;
                    COUILockScreenPwdInputLayout.this.s = new OplusOutlineAdapter(outline2, 1);
                } else {
                    outline2 = outline;
                }
                COUILockScreenPwdInputLayout.this.l.set(0, 0, (int) (view.getWidth() * view.getScaleX()), (int) (view.getHeight() * view.getScaleY()));
                COUILockScreenPwdInputLayout.this.s.setSmoothRoundRect(COUILockScreenPwdInputLayout.this.l, (view.getHeight() * view.getScaleY()) / 2.0f);
            }
            outline2.setRoundRect(0, 0, (int) (view.getWidth() * view.getScaleX()), (int) (view.getHeight() * view.getScaleY()), (view.getHeight() * view.getScaleY()) / 2.0f);
        }
    }

    public class b implements a.InterfaceC0176a {
        public b() {
        }

        @Override // com.coui.appcompat.input.a.InterfaceC0176a
        public void onInnerLightUpdate(float f) {
            COUILockScreenPwdInputLayout.this.W = f;
        }
    }

    public class c implements ue2.b {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.ue2.b
        public void onScaleUpdate(float f) {
            if (COUILockScreenPwdInputLayout.this.q == 1 && COUILockScreenPwdInputLayout.this.o.getVisibility() == 0 && uxn.b(uxn.a)) {
                COUILockScreenPwdInputLayout.this.m();
            }
            COUILockScreenPwdInputLayout.this.invalidate();
        }
    }

    public interface d {
    }

    public COUILockScreenPwdInputLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void b(COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout, Editable editable) {
        if (cOUILockScreenPwdInputLayout.n.w()) {
            if (cOUILockScreenPwdInputLayout.n.getMinInputCount() <= editable.length()) {
                cOUILockScreenPwdInputLayout.l(true);
            } else {
                cOUILockScreenPwdInputLayout.l(false);
            }
            if (editable.length() > cOUILockScreenPwdInputLayout.n.getMaxCount()) {
                cOUILockScreenPwdInputLayout.n.getEditText().setText(editable.subSequence(0, cOUILockScreenPwdInputLayout.n.getMaxCount()));
            }
        }
        COUIInputView.l lVar = cOUILockScreenPwdInputLayout.p;
        if (lVar != null) {
            lVar.a(editable);
        }
    }

    public static /* synthetic */ boolean c(COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout, View view, MotionEvent motionEvent) {
        if (!cOUILockScreenPwdInputLayout.n.w() || cOUILockScreenPwdInputLayout.n.getMinInputCount() <= cOUILockScreenPwdInputLayout.n.getInputCount()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                cOUILockScreenPwdInputLayout.s(true);
                return false;
            }
            if (action == 1) {
                cOUILockScreenPwdInputLayout.s(false);
                return false;
            }
            if (action == 3) {
                cOUILockScreenPwdInputLayout.s(false);
                return false;
            }
        }
        return false;
    }

    public static /* synthetic */ void d(COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout, View view) {
        if (cOUILockScreenPwdInputLayout.n.w()) {
            cOUILockScreenPwdInputLayout.n.getMinInputCount();
            cOUILockScreenPwdInputLayout.n.getInputCount();
        }
    }

    private void o(Canvas canvas) {
        float left = (this.o.getLeft() + this.o.getRight()) / 2.0f;
        float top = (this.o.getTop() + this.o.getBottom()) / 2.0f;
        float measuredHeight = (this.o.getMeasuredHeight() * this.o.getScaleY()) / 2.0f;
        int iSave = canvas.save();
        Matrix matrix = this.G;
        if (matrix == null) {
            this.G = new Matrix();
        } else {
            matrix.reset();
        }
        this.G.postScale(this.o.getScaleY(), this.o.getScaleY());
        this.G.postTranslate(left - measuredHeight, top - measuredHeight);
        canvas.drawBitmap(this.F, this.G, null);
        canvas.clipPath(this.k);
        canvas.restoreToCount(iSave);
    }

    private void u() {
        this.k.reset();
        float measuredHeight = this.o.getMeasuredHeight() / 2.0f;
        this.k.addCircle(measuredHeight, measuredHeight, measuredHeight, Path.Direction.CCW);
        p7a p7aVar = this.t;
        if (p7aVar == null) {
            this.t = new p7a(this.o.getMeasuredWidth(), this.o.getMeasuredHeight());
        } else {
            p7aVar.c();
        }
        this.t.a(32.0f, 0.0f, -8.0f, this.x, 0, 20.0f, this.k);
        this.t.a(8.0f, 0.0f, 2.0f, this.y, 0, 12.0f, this.k);
        this.F = this.t.b();
    }

    private void w() {
        this.o.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pd2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                COUILockScreenPwdInputLayout.d(this.i, view);
            }
        });
        if (this.q == 1 && uxn.b(uxn.a)) {
            this.o.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.qd2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return COUILockScreenPwdInputLayout.c(this.i, view, motionEvent);
                }
            });
        }
        this.n.setOnEditTextChangeListener(new COUIInputView.l() { // from class: com.oplus.aiunit.vision.rd2
            @Override // com.coui.appcompat.edittext.COUIInputView.l
            public final void a(Editable editable) {
                COUILockScreenPwdInputLayout.b(this.a, editable);
            }
        });
    }

    public final void A() {
        if (this.w) {
            float left = (this.o.getLeft() + this.o.getRight()) / 2.0f;
            float top = (this.o.getTop() + this.o.getBottom()) / 2.0f;
            y(left, top);
            this.L.g(this.Q, this.M, this.v, this.u);
            this.j.reset();
            Path.Direction direction = Path.Direction.CCW;
            this.j.addRoundRect(this.n.getLeft(), this.n.getTop(), this.n.getRight(), this.n.getBottom(), this.n.getHeight() / 2.0f, this.n.getHeight() / 2.0f, direction);
            this.i.reset();
            this.i.addCircle(left, top, this.M, direction);
            this.i.op(this.j, Path.Op.INTERSECT);
            this.w = false;
        }
    }

    public final void B() {
        this.o.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_desktop_src_allow);
    }

    public final void C() {
        this.o.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_src_allow);
        this.o.setBackgroundResource(R$drawable.coui_input_lock_screen_pwd_next_bg);
    }

    public final void D() {
        this.o.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_desktop_src);
    }

    public final void E() {
        this.o.setBackgroundResource(R$drawable.coui_input_lock_screen_pwd_next_bg);
        this.o.setImageResource(R$drawable.coui_input_lock_screen_pwd_next_src);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NonNull Canvas canvas) throws NumberFormatException {
        super.dispatchDraw(canvas);
        if (this.q == 1 && this.o.getVisibility() == 0 && uxn.b(uxn.a)) {
            x();
            o(canvas);
            n(canvas, this.k);
            p(canvas);
        }
    }

    public COUILockScreenPwdInputView getInputView() {
        return this.n;
    }

    public int getLayoutResId() {
        return R$layout.coui_input_lock_screen_pwd_layout;
    }

    public ImageView getNextIconView() {
        return this.o;
    }

    public final void l(boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        if (z && this.q == 1) {
            B();
            return;
        }
        if (!z && this.q == 1) {
            D();
        } else if (z) {
            C();
        } else {
            E();
        }
    }

    public final void m() {
        ImageView imageView = this.o;
        if (imageView == null) {
            return;
        }
        imageView.setOutlineProvider(new a());
        this.o.setClipToOutline(true);
    }

    public final void n(Canvas canvas, Path path) {
        int iSave = canvas.save();
        canvas.clipPath(path);
        if (this.H == null) {
            Paint paint = new Paint(1);
            this.H = paint;
            paint.setColor(this.E);
            this.H.setStyle(Paint.Style.STROKE);
            this.H.setStrokeWidth(this.R * 2.0f);
        }
        canvas.drawPath(path, this.H);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0 && this.q == 1 && this.o.getVisibility() == 0 && uxn.b(uxn.a)) {
            this.M = (i - (this.n.getMeasuredWidth() / 2.0f)) - (this.o.getMeasuredWidth() / 2.0f);
            this.Q = this.o.getMeasuredWidth() / 2.0f;
            this.w = true;
            u();
        }
    }

    public final void p(Canvas canvas) {
        if (this.W > 0.0f) {
            A();
            canvas.save();
            this.L.c(canvas, this.o.getScaleX(), this.i, this.m, (this.o.getLeft() + this.o.getRight()) / 2.0f, (this.o.getTop() + this.o.getBottom()) / 2.0f);
            canvas.restore();
        }
    }

    public final void q() {
        if (this.I == null) {
            ue2 ue2Var = new ue2(this.o);
            this.I = ue2Var;
            ue2Var.i(new c());
        }
    }

    public final void r() {
        if (this.L == null) {
            com.coui.appcompat.input.a aVar = new com.coui.appcompat.input.a(this);
            this.L = aVar;
            aVar.f(new b());
        }
    }

    public final void s(boolean z) {
        r();
        q();
        this.L.e(z);
        this.I.e(z);
    }

    public void setCOUIEditTextChangeListener(COUIInputView.l lVar) {
        this.p = lVar;
    }

    public void setCOUIInputType(int i) {
        this.n.setInputType(i);
    }

    public void setNextIcOnClickListener(d dVar) {
    }

    public final void t(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILockScreenPwdInputLayout, i, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUILockScreenPwdInputLayout_couiEnableInputCount, false);
        int i2 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputMaxCount, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputType, 2);
        this.q = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiIsScenesMode, 0);
        int i4 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUILockScreenPwdInputLayout_couiInputMinCount, 6);
        typedArrayObtainStyledAttributes.recycle();
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = (COUILockScreenPwdInputView) findViewById(R$id.coui_lock_screen_pwd_input_view);
        this.n = cOUILockScreenPwdInputView;
        cOUILockScreenPwdInputView.T(attributeSet, this.q);
        this.n.setInputType(i3);
        this.n.setEnableInputCount(z);
        this.o = (ImageView) findViewById(R$id.iv_intput_next);
        Resources resources = context.getResources();
        this.E = resources.getColor(R$color.coui_input_lock_screen_border_color);
        this.R = resources.getDimension(R$dimen.coui_input_lock_screen_border_width);
        this.M = resources.getDimensionPixelOffset(R$dimen.coui_input_lock_screen_light_shader_radius);
        this.x = resources.getColor(R$color.coui_input_lock_screen_upper_inner_shadow_color);
        this.y = resources.getColor(R$color.coui_input_lock_screen_lower_inner_shadow_color);
        this.z = resources.getColor(R$color.coui_input_lock_screen_outer_gradient_color_1);
        this.A = resources.getColor(R$color.coui_input_lock_screen_outer_gradient_color_2);
        this.B = resources.getColor(R$color.coui_input_lock_screen_outer_gradient_color_3);
        this.C = resources.getColor(R$color.coui_input_lock_screen_inner_gradient_color_1);
        this.D = resources.getColor(R$color.coui_input_lock_screen_inner_gradient_color_2);
        v(i2, i4);
        w();
        z(context);
        cc2.c(this, false);
    }

    public final void v(int i, int i2) {
        if (i <= 0 || i2 <= 0 || i <= i2) {
            this.n.setMaxCount(16);
            this.n.setMinInputCount(6);
        } else {
            this.n.setMaxCount(i);
            this.n.setMinInputCount(i2);
        }
    }

    public final void x() {
        this.k.reset();
        this.k.addCircle((this.o.getLeft() + this.o.getRight()) / 2.0f, (this.o.getTop() + this.o.getBottom()) / 2.0f, (this.o.getHeight() * this.o.getScaleY()) / 2.0f, Path.Direction.CCW);
    }

    public final void y(float f, float f2) {
        float f3 = this.M;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.u = new RadialGradient(f, f2, f3, new int[]{0, this.z, this.A, this.B, 0}, new float[]{0.0f, 0.3f, 0.6f, 0.8f, 1.0f}, tileMode);
        this.v = new RadialGradient(f, f2, this.Q, new int[]{0, this.C, this.D}, new float[]{0.0f, 0.7f, 1.0f}, tileMode);
    }

    public final void z(Context context) {
        if (this.q == 1) {
            m();
            if (uxn.b(uxn.a)) {
                this.o.setBackgroundColor(0);
                this.n.setBackgroundColor(0);
            } else {
                ImageView imageView = this.o;
                Context context2 = getContext();
                int i = R$color.coui_input_lock_screen_pwd_view_bg_color_desktop;
                imageView.setBackgroundColor(zb2.h(context2, i));
                this.n.setBackgroundColor(zb2.h(context, i));
            }
            this.n.U();
            COUIEditText editText = this.n.getEditText();
            Resources resources = getResources();
            int i2 = R$color.coui_input_lock_screen_pwd_view_edittext_text_color_desktop;
            editText.setTextColor(resources.getColor(i2, context.getTheme()));
            this.n.getEditText().setEditTextColor(getResources().getColor(i2, context.getTheme()));
            D();
        } else {
            this.n.setBackgroundColor(zb2.a(context, R$attr.couiColorCard));
        }
        if (!this.n.w() || this.n.getInputCount() >= this.n.getMinInputCount()) {
            l(true);
        } else {
            l(false);
        }
    }

    public COUILockScreenPwdInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUILockScreenPwdInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new Path();
        this.j = new Path();
        this.k = new Path();
        this.l = new Rect();
        this.m = new Paint(1);
        this.q = 0;
        this.r = false;
        this.w = true;
        this.E = 0;
        this.W = 0.0f;
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        t(context, attributeSet, i);
    }
}
