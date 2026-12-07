package com.coui.appcompat.rotateview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.oplus.aiunit.vision.sd2;
import com.support.rotateview.R$attr;
import com.support.rotateview.R$string;
import com.support.rotateview.R$styleable;

/* loaded from: classes9.dex */
public class COUIRotateView extends AppCompatImageView {
    public static final int[] p = {R$attr.supportExpanded};
    public static final int[] q = {R$attr.supportCollapsed};
    public static final int[] r = {R$attr.supportExpandedAnimate};
    public static final int[] s = {R$attr.supportCollapsedAnimate};
    public Interpolator i;
    public long j;
    public boolean k;
    public boolean l;
    public int m;
    public String n;
    public String o;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            COUIRotateView.this.l = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUIRotateView.this.l = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            COUIRotateView.this.l = true;
        }
    }

    public interface b {
    }

    public COUIRotateView(Context context) {
        this(context, null);
    }

    private void setState(boolean z) {
        if (this.k) {
            if (z) {
                setImageState(r, true);
                return;
            } else {
                setImageState(p, true);
                return;
            }
        }
        if (z) {
            setImageState(s, true);
        } else {
            setImageState(q, true);
        }
    }

    public boolean e() {
        return this.k;
    }

    public void f(boolean z, boolean z2) {
        if (this.k == z) {
            return;
        }
        int i = this.m;
        if (i == 1) {
            if (this.l) {
                return;
            }
            this.k = z;
            if (z2) {
                animate().rotation(z ? 180.0f : 0.0f);
            } else {
                setRotation(z ? 180.0f : 0.0f);
            }
        } else if (i == 0) {
            this.k = z;
            setState(z2);
        }
        i();
    }

    @Deprecated
    public void g() {
        int i = this.m;
        if (i == 1) {
            animate().rotation(0.0f);
            this.k = false;
            i();
        } else if (i == 0) {
            setExpanded(false);
        }
    }

    @Deprecated
    public void h() {
        int i = this.m;
        if (i == 1) {
            animate().rotation(180.0f);
            this.k = true;
            i();
        } else if (i == 0) {
            setExpanded(true);
        }
    }

    public final void i() {
        CharSequence contentDescription = super.getContentDescription();
        if (TextUtils.isEmpty(contentDescription) || TextUtils.equals(contentDescription, this.n) || TextUtils.equals(contentDescription, this.o)) {
            setContentDescription(this.k ? this.n : this.o);
        } else {
            sd2.c("COUIRotateView", "The user has set the content description, so the default description does not take effect.");
        }
    }

    public void setExpanded(boolean z) {
        f(z, true);
    }

    public void setOnRotateStateChangeListener(b bVar) {
    }

    public COUIRotateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIRotateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.i = PathInterpolatorCompat.create(0.133f, 0.0f, 0.3f, 1.0f);
        this.j = 400L;
        this.k = false;
        this.l = false;
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIRotateView);
            this.m = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIRotateView_supportRotateType, 0);
            this.k = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIRotateView_supportExpanded, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        int i2 = this.m;
        if (i2 == 1) {
            animate().setDuration(this.j).setInterpolator(this.i).setListener(new a());
        } else if (i2 == 0) {
            setState(true);
        }
        this.n = getContext().getString(R$string.coui_toolar_expand_button_description);
        this.o = getContext().getString(R$string.coui_toolar_close_button_description);
        i();
    }
}
