package com.coui.appcompat.tablayout;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.tablayout.COUITabView;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.hd2;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.yg2;
import com.support.reddot.R$plurals;
import com.support.reddot.R$string;
import com.support.tablayout.R$layout;

/* loaded from: classes9.dex */
public class COUITabView extends LinearLayout {
    public final RectF i;
    public fh2 j;
    public TextView k;
    public ImageView l;
    public COUIHintRedDot m;
    public View n;
    public TextView o;
    public ImageView p;
    public vd2 q;
    public yg2 r;
    public int s;
    public int t;
    public boolean u;
    public COUITabLayout v;

    public COUITabView(Context context, @NonNull COUITabLayout cOUITabLayout) {
        super(context);
        this.i = new RectF();
        this.t = 1;
        this.v = cOUITabLayout;
        if (cOUITabLayout.k0 != 0) {
            ViewCompat.setBackground(this, ResourcesCompat.getDrawable(context.getResources(), this.v.k0, getContext().getTheme()));
        }
        ViewCompat.setPaddingRelative(this, this.v.getTabPaddingStart(), this.v.getTabPaddingTop(), this.v.getTabPaddingEnd(), this.v.getTabPaddingBottom());
        setGravity(17);
        setOrientation(0);
        setClickable(true);
        b();
        this.s = R$plurals.red_dot_with_number_description;
    }

    public static /* synthetic */ void a(COUITabView cOUITabView) {
        COUITabLayout cOUITabLayout = cOUITabView.v;
        cOUITabLayout.A0 = false;
        cOUITabLayout.l0.requestLayout();
    }

    public static Integer e(String str) {
        if (str != null && !str.trim().isEmpty()) {
            try {
                return Integer.valueOf(str.trim());
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final void b() {
        setDefaultFocusHighlightEnabled(false);
        vd2 vd2Var = new vd2(getContext(), 1);
        this.q = vd2Var;
        vd2Var.D(this.i, c(8), c(8));
        this.q.y(false);
        this.q.F(0.0f);
        yg2 yg2Var = new yg2(new Drawable[]{getBackground() == null ? new ColorDrawable(0) : getBackground(), this.q});
        this.r = yg2Var;
        super.setBackground(yg2Var);
        cc2.c(this, false);
    }

    public int c(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    public void d() {
        setTab(null);
        setSelected(false);
    }

    public final void f() {
        fh2 fh2Var = this.j;
        hd2 hd2VarB = null;
        View viewB = fh2Var != null ? fh2Var.b() : null;
        boolean z = false;
        if (viewB != null) {
            ViewParent parent = viewB.getParent();
            if (parent != this) {
                if (parent != null) {
                    ((ViewGroup) parent).removeView(viewB);
                }
                addView(viewB, 0, new ViewGroup.LayoutParams(-2, -2));
            }
            this.n = viewB;
            TextView textView = this.k;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.l;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.l.setImageDrawable(null);
            }
            TextView textView2 = (TextView) viewB.findViewById(R.id.text1);
            this.o = textView2;
            if (textView2 != null) {
                this.t = TextViewCompat.getMaxLines(textView2);
            }
            this.p = (ImageView) viewB.findViewById(R.id.icon);
        } else {
            View view = this.n;
            if (view != null) {
                removeView(view);
                this.n = null;
            }
            this.o = null;
            this.p = null;
        }
        if (this.n == null) {
            if (this.l == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R$layout.coui_tab_layout_icon, (ViewGroup) this, false);
                addView(imageView2, 0);
                this.l = imageView2;
            }
            if (this.k == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.coui_tab_layout_text, (ViewGroup) this, false);
                this.k = textView3;
                addView(textView3);
                TextView textView4 = this.k;
                COUITabLayout cOUITabLayout = this.v;
                ViewCompat.setPaddingRelative(textView4, cOUITabLayout.s0, cOUITabLayout.t0, cOUITabLayout.u0, cOUITabLayout.v0);
                this.t = TextViewCompat.getMaxLines(this.k);
                ua2.b(this.k, fh2Var != null && fh2Var.h());
            }
            COUIHintRedDot cOUIHintRedDot = this.m;
            if (cOUIHintRedDot != null) {
                hd2VarB = cOUIHintRedDot.b();
                removeView(this.m);
            }
            this.m = new COUIHintRedDot(getContext());
            this.m.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            addView(this.m);
            if (hd2VarB != null) {
                hd2VarB.a(this.m);
            }
            this.k.setTextSize(0, this.v.getTabTextSize());
            if (fh2Var == null || !fh2Var.h()) {
                this.k.setTypeface(this.v.y0);
            } else {
                this.k.setTypeface(this.v.x0);
            }
            this.k.setIncludeFontPadding(false);
            ColorStateList colorStateList = this.v.w0;
            if (colorStateList != null) {
                this.k.setTextColor(colorStateList);
            }
            g(this.k, this.l);
        } else {
            if (this.k == null) {
                this.k = (TextView) LayoutInflater.from(getContext()).inflate(R$layout.coui_tab_layout_text, (ViewGroup) this, false);
            }
            TextView textView5 = this.o;
            if (textView5 != null || this.p != null) {
                g(textView5, this.p);
            }
        }
        if (fh2Var != null && fh2Var.h()) {
            z = true;
        }
        setSelected(z);
    }

    public final void g(@Nullable TextView textView, @Nullable ImageView imageView) {
        fh2 fh2Var = this.j;
        Drawable drawableC = fh2Var != null ? fh2Var.c() : null;
        fh2 fh2Var2 = this.j;
        CharSequence charSequenceF = fh2Var2 != null ? fh2Var2.f() : null;
        fh2 fh2Var3 = this.j;
        CharSequence charSequenceA = fh2Var3 != null ? fh2Var3.a() : null;
        int iC = 0;
        if (imageView != null) {
            if (drawableC != null) {
                imageView.setImageDrawable(drawableC);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable(null);
            }
            imageView.setContentDescription(charSequenceA);
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequenceF);
        if (textView != null) {
            if (zIsEmpty) {
                textView.setVisibility(8);
                textView.setText((CharSequence) null);
            } else {
                CharSequence text = textView.getText();
                textView.setText(charSequenceF);
                textView.setVisibility(0);
                COUITabLayout cOUITabLayout = this.v;
                if (cOUITabLayout.A0) {
                    COUISlidingTabStrip cOUISlidingTabStrip = cOUITabLayout.l0;
                    if (cOUISlidingTabStrip != null) {
                        cOUITabLayout.A0 = false;
                        cOUISlidingTabStrip.requestLayout();
                    }
                } else if (!charSequenceF.equals(text)) {
                    this.v.l0.post(new Runnable() { // from class: com.oplus.aiunit.vision.hh2
                        @Override // java.lang.Runnable
                        public final void run() {
                            COUITabView.a(this.i);
                        }
                    });
                }
                textView.setMaxLines(this.t);
                setVisibility(0);
            }
            textView.setContentDescription(charSequenceA);
        }
        if (imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            if (!zIsEmpty && imageView.getVisibility() == 0) {
                iC = c(8);
            }
            if (iC != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iC;
                imageView.requestLayout();
            }
        }
        TooltipCompat.setTooltipText(this, zIsEmpty ? charSequenceA : null);
    }

    public COUIHintRedDot getHintRedDot() {
        return this.m;
    }

    public boolean getSelectedByClick() {
        return this.u;
    }

    public fh2 getTab() {
        return this.j;
    }

    public TextView getTextView() {
        return this.k;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ActionBar.Tab.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) throws Resources.NotFoundException {
        TextView textView;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ActionBar.Tab.class.getName());
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
        accessibilityNodeInfoCompatWrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, this.j.d(), 1, false, isSelected()));
        if (isSelected()) {
            accessibilityNodeInfoCompatWrap.setClickable(false);
            accessibilityNodeInfoCompatWrap.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
        }
        CharSequence charSequenceA = this.j.a();
        if (this.n == null && ((charSequenceA == null || charSequenceA == "") && (textView = this.k) != null)) {
            charSequenceA = textView.getText();
        }
        if (this.m.getPointMode() == 1 || this.m.getPointMode() == 4) {
            charSequenceA = ((Object) charSequenceA) + Consistents.CONTACT_DOS + getResources().getString(R$string.red_dot_description);
        }
        if (this.m.getPointMode() == 2 || this.m.getPointMode() == 5) {
            String quantityString = Consistents.CONTACT_DOS + getResources().getString(R$string.red_dot_description);
            Integer numE = e(this.m.getPointText());
            if (numE != null) {
                quantityString = getResources().getQuantityString(this.s, numE.intValue(), numE);
            }
            charSequenceA = ((Object) charSequenceA) + Consistents.CONTACT_DOS + quantityString;
        }
        accessibilityNodeInfo.setContentDescription(charSequenceA);
        accessibilityNodeInfoCompatWrap.setRoleDescription(getResources().getString(com.google.android.material.R.string.item_view_role_description));
        if (isSelected()) {
            return;
        }
        String string = getContext().getResources().getString(com.support.appcompat.R$string.coui_accessibility_unselected);
        if (Build.VERSION.SDK_INT >= 30) {
            accessibilityNodeInfo.setStateDescription(string);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.i.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (motionEvent.getAction() == 0) {
                COUITabLayout cOUITabLayout = this.v;
                if (cOUITabLayout.F0) {
                    fh2 fh2Var = cOUITabLayout.f102r0;
                    if (fh2Var != null && fh2Var.b != this) {
                        performHapticFeedback(302);
                    }
                    this.r.h(true);
                }
            }
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.r.h(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.j == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        this.v.B0 = false;
        this.u = true;
        this.j.j();
        this.u = false;
        return true;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        yg2 yg2Var = this.r;
        if (yg2Var == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            yg2Var.i(new ColorDrawable(0));
        } else {
            yg2Var.i(drawable);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        TextView textView = this.k;
        if (textView != null) {
            textView.setEnabled(z);
        }
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        View view = this.n;
        if (view != null) {
            view.setEnabled(z);
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        TextView textView;
        boolean z2 = isSelected() != z;
        super.setSelected(z);
        if (z2 && (textView = this.k) != null) {
            if (z) {
                textView.setTypeface(this.v.x0);
            } else {
                textView.setTypeface(this.v.y0);
            }
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            cc2.c(textView2, !z);
        }
        TextView textView3 = this.k;
        if (textView3 != null) {
            textView3.setSelected(z);
        }
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        View view = this.n;
        if (view != null) {
            view.setSelected(z);
        }
    }

    public void setTab(@Nullable fh2 fh2Var) {
        if (fh2Var != this.j) {
            this.j = fh2Var;
            f();
        }
    }
}
