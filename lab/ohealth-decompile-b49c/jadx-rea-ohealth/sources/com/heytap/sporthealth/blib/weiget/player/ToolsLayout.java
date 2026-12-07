package com.heytap.sporthealth.blib.weiget.player;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.sporthealth.blib.weiget.jlayout.MultiStateLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class ToolsLayout extends ConstraintLayout {
    public float i;
    public List<ViewGroup> j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public Animator.AnimatorListener o;

    public ToolsLayout(Context context) {
        super(context);
        this.i = 136.0f;
        this.j = new ArrayList();
        this.o = new Animator.AnimatorListener() { // from class: com.heytap.sporthealth.blib.weiget.player.ToolsLayout.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ToolsLayout.this.n = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ToolsLayout.this.n = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ToolsLayout.this.n = true;
            }
        };
    }

    public final void c(int i, View view, long j) {
        int top = view.getTop();
        int bottom = view.getBottom();
        int left = view.getLeft();
        int right = view.getRight();
        float f = bottom;
        float f2 = this.i;
        if (f < f2) {
            g(view, i != 0 ? -bottom : 0.0f, j);
            return;
        }
        int i2 = this.m;
        if (i2 - top < f2) {
            g(view, i != 0 ? i2 - top : 0.0f, j);
            return;
        }
        if (right < f2) {
            f(view, i != 0 ? -right : 0.0f, j);
            return;
        }
        int i3 = this.l;
        if (i3 - left < f2) {
            f(view, i != 0 ? i3 - left : 0.0f, j);
        } else if (f2 == 0.0f) {
            this.i = MultiStateLayout.g(136.0f);
        }
    }

    public final void d(View view) {
        view.animate().cancel();
    }

    public final void e(View view, int i) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    c(i, viewGroup.getChildAt(i2), 0L);
                }
                return;
            }
        }
        c(i, view, 0L);
    }

    public void f(View view, float f, long j) {
        d(view);
        view.animate().translationX(f).setDuration(300L).setListener(this.o).setStartDelay(j).start();
    }

    public void g(View view, float f, long j) {
        d(view);
        view.animate().translationY(f).setDuration(300L).setListener(this.o).setStartDelay(j).start();
    }

    @Override // android.view.View
    public int getVisibility() {
        return this.k;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, this.l, this.m);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.l = i;
        this.m = i2;
        this.i = i2 / 2.0f;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (this.n) {
            return;
        }
        this.j.clear();
        e(this, i);
        this.k = i;
    }

    public void setVisibilityByTag(String str) {
        if (getChildCount() > 0) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (str.equals(childAt.getTag())) {
                    c(0, childAt, 0L);
                } else {
                    c(8, childAt, 0L);
                }
            }
        }
    }

    public ToolsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 136.0f;
        this.j = new ArrayList();
        this.o = new Animator.AnimatorListener() { // from class: com.heytap.sporthealth.blib.weiget.player.ToolsLayout.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ToolsLayout.this.n = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ToolsLayout.this.n = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ToolsLayout.this.n = true;
            }
        };
    }

    public ToolsLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 136.0f;
        this.j = new ArrayList();
        this.o = new Animator.AnimatorListener() { // from class: com.heytap.sporthealth.blib.weiget.player.ToolsLayout.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ToolsLayout.this.n = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ToolsLayout.this.n = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ToolsLayout.this.n = true;
            }
        };
    }
}
