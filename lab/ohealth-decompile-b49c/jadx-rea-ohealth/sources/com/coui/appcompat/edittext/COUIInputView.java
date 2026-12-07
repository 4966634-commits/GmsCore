package com.coui.appcompat.edittext;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.oplus.aiunit.vision.cf4;
import com.oplus.aiunit.vision.fc2;
import com.oplus.aiunit.vision.hrg;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.input.R$dimen;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$style;
import com.support.input.R$styleable;
import java.util.Locale;

/* loaded from: classes9.dex */
public class COUIInputView extends ConstraintLayout {
    public Paint A;
    public boolean B;
    public boolean C;
    public ImageButton D;
    public TextWatcher E;
    public View.OnFocusChangeListener F;
    public int G;
    public CheckBox H;
    public int I;
    public String L;
    public String M;
    public Runnable Q;
    public View i;
    public TextView j;
    public boolean k;
    public int l;
    public int m;
    public COUIEditText n;
    public l o;
    public CharSequence p;
    public CharSequence q;
    public boolean r;
    public int s;
    public boolean t;
    public TextView u;
    public TextView v;
    public ValueAnimator w;
    public ValueAnimator x;
    public PathInterpolator y;
    public LinearLayout z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            COUIInputView.this.u.setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUIInputView.this.u.setVisibility(8);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIInputView cOUIInputView = COUIInputView.this;
            cOUIInputView.n.setPaddingRelative(0, cOUIInputView.getEdittextPaddingTop(), COUIInputView.this.getEdittextPaddingEnd(), COUIInputView.this.getEdittextPaddingBottom());
            TextView textView = COUIInputView.this.v;
            textView.setPaddingRelative(textView.getPaddingStart(), COUIInputView.this.getTitlePaddingTop(), COUIInputView.this.v.getPaddingEnd(), COUIInputView.this.v.getPaddingBottom());
            uxn.r(COUIInputView.this.i, 1, (COUIInputView.this.getEdittextPaddingTop() - COUIInputView.this.getEdittextPaddingBottom()) / 2);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            COUIInputView.this.n.getTextDeleteListener();
            COUIInputView.this.n.I();
        }
    }

    public class d implements COUIEditText.h {
        public d() {
        }

        @Override // com.coui.appcompat.edittext.COUIEditText.h
        public void a(boolean z) {
        }

        @Override // com.coui.appcompat.edittext.COUIEditText.h
        public void b(boolean z) {
            COUIInputView.this.n.setSelectAllOnFocus(z);
            if (z) {
                COUIInputView.this.F();
            } else {
                COUIInputView.this.r();
            }
            COUIInputView.e(COUIInputView.this);
        }
    }

    public class e implements TextWatcher {
        public e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            COUIInputView cOUIInputView = COUIInputView.this;
            if (cOUIInputView.k && cOUIInputView.l > 0) {
                l lVar = cOUIInputView.o;
                if (lVar != null) {
                    lVar.a(editable);
                } else {
                    int length = editable.length();
                    COUIInputView cOUIInputView2 = COUIInputView.this;
                    if (length < cOUIInputView2.l) {
                        cOUIInputView2.j.setText(length + "/" + COUIInputView.this.l);
                        COUIInputView cOUIInputView3 = COUIInputView.this;
                        cOUIInputView3.j.setTextColor(zb2.a(cOUIInputView3.getContext(), R$attr.couiColorHintNeutral));
                    } else {
                        cOUIInputView2.j.setText(COUIInputView.this.l + "/" + COUIInputView.this.l);
                        COUIInputView cOUIInputView4 = COUIInputView.this;
                        cOUIInputView4.j.setTextColor(zb2.a(cOUIInputView4.getContext(), R$attr.couiColorError));
                        COUIInputView cOUIInputView5 = COUIInputView.this;
                        int i = cOUIInputView5.l;
                        if (length > i) {
                            cOUIInputView5.n.setText(editable.subSequence(0, i));
                        }
                    }
                }
            }
            COUIInputView cOUIInputView6 = COUIInputView.this;
            cOUIInputView6.G(cOUIInputView6.hasFocus());
            COUIInputView.this.H(true);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (COUIInputView.this.y() && COUIInputView.this.C) {
                COUIInputView.this.l(charSequence);
            }
        }
    }

    public class f implements View.OnFocusChangeListener {
        public f() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            COUIInputView.this.G(z);
            COUIInputView.this.H(true);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIInputView.this.D.setVisibility(0);
        }
    }

    public class h implements CompoundButton.OnCheckedChangeListener {
        public h() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                COUIInputView cOUIInputView = COUIInputView.this;
                int i = cOUIInputView.m;
                if (i == 1 || i == 2) {
                    cOUIInputView.n.setInputType(2);
                    return;
                } else {
                    cOUIInputView.n.setInputType(NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE);
                    return;
                }
            }
            COUIInputView cOUIInputView2 = COUIInputView.this;
            int i2 = cOUIInputView2.m;
            if (i2 == 1 || i2 == 2) {
                cOUIInputView2.n.setInputType(18);
            } else {
                cOUIInputView2.n.setInputType(129);
            }
        }
    }

    public class i implements ValueAnimator.AnimatorUpdateListener {
        public i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIInputView.this.u.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public class j implements ValueAnimator.AnimatorUpdateListener {
        public j() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIInputView.this.u.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public interface k {
    }

    public interface l {
        void a(Editable editable);
    }

    public COUIInputView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void b(COUIInputView cOUIInputView, View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (i8 - i6 != i4 - i2) {
            cOUIInputView.H(true);
        } else {
            cOUIInputView.getClass();
        }
    }

    public static /* synthetic */ k e(COUIInputView cOUIInputView) {
        cOUIInputView.getClass();
        return null;
    }

    private int getCountTextWidth() {
        if (!this.k) {
            return 0;
        }
        if (this.A == null) {
            Paint paint = new Paint();
            this.A = paint;
            paint.setTextSize(this.j.getTextSize());
        }
        return ((int) this.A.measureText((String) this.j.getText())) + 8;
    }

    private int getCustomButtonShowNum() {
        TextView textView;
        View view = this.i;
        if (!(view instanceof ViewGroup)) {
            return 0;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i2 = 0;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt.getVisibility() == 0 && (textView = this.j) != null && textView.getId() != childAt.getId()) {
                i2++;
            }
        }
        return i2;
    }

    private void s() {
        q();
        this.n.setTopHint(this.p);
        if (this.B) {
            this.n.setDefaultStrokeColor(zb2.a(getContext(), R$attr.couiColorPrimary));
        }
        m();
        p();
        o();
        t();
        H(false);
    }

    private void u() {
        View view = this.i;
        if (view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.ld2
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    COUIInputView.b(this.i, view2, i2, i3, i4, i5, i6, i7, i8, i9);
                }
            });
        }
    }

    public void A(Context context, AttributeSet attributeSet) {
        COUIEditText cOUIEditTextV = v(context, attributeSet);
        this.n = cOUIEditTextV;
        cOUIEditTextV.setMaxLines(5);
        this.z.addView(this.n, -1, -2);
        s();
    }

    public void B(Context context, AttributeSet attributeSet) {
        A(context, attributeSet);
    }

    public final void C(CharSequence charSequence) {
        if (this.L != null) {
            String strValueOf = String.valueOf(charSequence);
            int selectionStart = this.n.getSelectionStart();
            this.n.setText(strValueOf);
            COUIEditText cOUIEditText = this.n;
            cOUIEditText.setSelection(Math.min(selectionStart, cOUIEditText.getText().length()));
            this.L = null;
        }
    }

    public final void D() {
        int i2 = this.m;
        if (i2 == -1) {
            return;
        }
        if (i2 == 0) {
            this.n.setInputType(1);
            return;
        }
        if (i2 == 1) {
            this.n.setInputType(2);
        } else if (i2 != 2) {
            this.n.setInputType(0);
        } else {
            this.n.setInputType(18);
        }
    }

    public void E(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.n.setErrorState(false);
        } else {
            this.n.setErrorState(true);
            if (this.t) {
                this.u.setVisibility(0);
            }
        }
        this.u.setText(charSequence);
    }

    public final void F() {
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.x.cancel();
        }
        this.u.setVisibility(0);
        if (this.w == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(217L).setInterpolator(this.y);
            this.w.addUpdateListener(new i());
        }
        if (this.w.isStarted()) {
            this.w.cancel();
        }
        this.w.start();
    }

    public final void G(boolean z) {
        if (this.D != null) {
            if (!z() || !z || TextUtils.isEmpty(this.n.getText().toString())) {
                this.D.setVisibility(8);
            } else {
                if (uxn.o(this.D)) {
                    return;
                }
                this.D.setVisibility(4);
                post(new g());
            }
        }
    }

    public final void H(boolean z) {
        if (!z) {
            this.Q.run();
        } else {
            this.n.removeCallbacks(this.Q);
            this.n.post(this.Q);
        }
    }

    public TextView getCountTextView() {
        return this.j;
    }

    public COUIEditText getEditText() {
        return this.n;
    }

    public int getEdittextPaddingBottom() {
        return !TextUtils.isEmpty(this.q) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_error_text_has_title_padding_bottom) : (int) getResources().getDimension(com.support.appcompat.R$dimen.coui_input_edit_text_no_title_padding_bottom);
    }

    public int getEdittextPaddingEnd() {
        return this.i.getWidth();
    }

    public int getEdittextPaddingTop() {
        return !TextUtils.isEmpty(this.q) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_text_has_title_padding_top) : (int) getResources().getDimension(com.support.appcompat.R$dimen.coui_input_edit_text_no_title_padding_top);
    }

    public CharSequence getHint() {
        return this.p;
    }

    public int getLayoutResId() {
        return R$layout.coui_input_view;
    }

    public int getMaxCount() {
        return this.l;
    }

    public CharSequence getTitle() {
        return this.q;
    }

    public int getTitlePaddingTop() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_preference_title_padding_top);
    }

    public final void l(CharSequence charSequence) {
        if (Locale.getDefault().getLanguage().equals("zh")) {
            String str = this.M;
            if (str == null || !str.equals(charSequence.toString())) {
                this.M = charSequence.toString();
                boolean zB = hrg.b(charSequence);
                boolean zA = hrg.a(charSequence);
                if (!zB && !zA) {
                    C(charSequence);
                    return;
                }
                this.L = charSequence.toString();
                SpannableString spannableString = new SpannableString(charSequence);
                int length = spannableString.length() / 4;
                for (int i2 = 0; i2 < length; i2++) {
                    if (zB) {
                        int i3 = (i2 + 1) * 4;
                        spannableString.setSpan(new cf4(), i3 - 2, i3 - 1, 17);
                    } else {
                        int i4 = (i2 + 1) * 4;
                        spannableString.setSpan(new cf4(), i4 - 1, i4, 17);
                    }
                }
                int selectionStart = this.n.getSelectionStart();
                this.n.setText(spannableString);
                COUIEditText cOUIEditText = this.n;
                cOUIEditText.setSelection(Math.min(selectionStart, cOUIEditText.getText().length()));
            }
        }
    }

    public void m() {
        n();
        if (this.E == null) {
            e eVar = new e();
            this.E = eVar;
            this.n.addTextChangedListener(eVar);
        }
        if (this.F == null) {
            f fVar = new f();
            this.F = fVar;
            this.n.setOnFocusChangeListener(fVar);
        }
    }

    public void n() {
        if (!this.k || this.l <= 0) {
            this.j.setVisibility(8);
            return;
        }
        this.j.setVisibility(0);
        this.j.setText(this.n.getText().length() + "/" + this.l);
    }

    public final void o() {
        if (!this.t) {
            this.u.setVisibility(8);
            return;
        }
        if (!TextUtils.isEmpty(this.u.getText())) {
            this.u.setVisibility(0);
        }
        this.n.addOnErrorStateChangedListener(new d());
    }

    public void p() {
        if (!x()) {
            this.H.setVisibility(8);
            D();
            return;
        }
        this.H.setVisibility(0);
        if (this.s == 1) {
            this.H.setChecked(false);
            int i2 = this.m;
            if (i2 == 1 || i2 == 2) {
                this.n.setInputType(18);
            } else {
                this.n.setInputType(129);
            }
        } else {
            this.H.setChecked(true);
            int i3 = this.m;
            if (i3 == 1 || i3 == 2) {
                this.n.setInputType(2);
            } else {
                this.n.setInputType(NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE);
            }
        }
        this.H.setOnCheckedChangeListener(new h());
    }

    public final void q() {
        if (TextUtils.isEmpty(this.q)) {
            return;
        }
        this.v.setText(this.q);
        this.v.setVisibility(0);
    }

    public final void r() {
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.w.cancel();
        }
        if (this.x == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.x = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(283L).setInterpolator(this.y);
            this.x.addUpdateListener(new j());
            this.x.addListener(new a());
        }
        if (this.x.isStarted()) {
            this.x.cancel();
        }
        this.x.start();
    }

    public void setCustomFormat(Boolean bool) {
        this.C = bool.booleanValue();
        if (this.n.getText() == null) {
            return;
        }
        if (y() && this.C) {
            l(this.n.getText());
        } else {
            C(this.n.getText());
        }
    }

    public void setEnableError(boolean z) {
        if (this.t != z) {
            this.t = z;
            o();
            H(false);
        }
    }

    public void setEnableInputCount(boolean z) {
        this.k = z;
        m();
        H(true);
    }

    public void setEnablePassword(boolean z) {
        if (this.r != z) {
            this.r = z;
            p();
            H(true);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.n.setEnabled(z);
        this.v.setEnabled(z);
        this.i.setEnabled(z);
        this.H.setEnabled(z);
        this.j.setEnabled(z);
    }

    public void setErrorStateChangeCallBack(k kVar) {
    }

    public void setHint(CharSequence charSequence) {
        this.p = charSequence;
        this.n.setTopHint(charSequence);
    }

    public void setMaxCount(int i2) {
        this.l = i2;
        m();
    }

    public void setOnEditTextChangeListener(l lVar) {
        this.o = lVar;
    }

    public void setPasswordType(int i2) {
        if (this.s != i2) {
            this.s = i2;
            p();
            H(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null || charSequence.equals(this.q)) {
            return;
        }
        this.q = charSequence;
        q();
        H(false);
    }

    public final void t() {
        if (this.D == null || this.n.G()) {
            return;
        }
        this.D.setOnClickListener(new c());
    }

    public COUIEditText v(Context context, AttributeSet attributeSet) {
        context.getTheme().applyStyle(R$style.COUIInputViewStyle, true);
        COUIEditText cOUIEditText = new COUIEditText(context, attributeSet, com.support.input.R$attr.couiInputPreferenceEditTextStyle);
        cOUIEditText.setShowDeleteIcon(false);
        cOUIEditText.setVerticalScrollBarEnabled(false);
        cOUIEditText.setMinHeight(this.I);
        return cOUIEditText;
    }

    public boolean w() {
        return this.k;
    }

    public final boolean x() {
        return this.H.getVisibility() == 0 ? this.r : this.r && getCustomButtonShowNum() < 2;
    }

    public boolean y() {
        return false;
    }

    public final boolean z() {
        return this.D.getVisibility() == 0 ? this.n.C() : this.n.C() && getCustomButtonShowNum() < 2;
    }

    public COUIInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIInputView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.o = null;
        this.y = new fc2();
        this.A = null;
        this.B = false;
        this.C = true;
        this.Q = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputView, i2, 0);
        this.q = typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputView_couiTitle);
        this.p = typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputView_couiHint);
        this.r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnablePassword, false);
        this.s = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiPasswordType, 0);
        this.t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnableError, false);
        this.l = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiInputMaxCount, 0);
        this.k = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnableInputCount, false);
        this.m = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIInputView_couiInputType, -1);
        this.C = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiInputCustomFormat, true);
        this.B = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEditLineColor, false);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        this.v = (TextView) findViewById(R$id.title);
        this.j = (TextView) findViewById(R$id.input_count);
        this.u = (TextView) findViewById(R$id.text_input_error);
        this.i = findViewById(R$id.button_layout);
        this.z = (LinearLayout) findViewById(R$id.edittext_container);
        this.D = (ImageButton) findViewById(R$id.delete_button);
        this.H = (CheckBox) findViewById(R$id.checkbox_password);
        this.G = getResources().getDimensionPixelSize(R$dimen.coui_inputview_delete_button_margin_end_with_passwordicon);
        this.I = getResources().getDimensionPixelOffset(R$dimen.coui_inputView_edittext_content_minheight);
        B(context, attributeSet);
        u();
    }
}
