package com.oplus.aiunit.vision;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.poplist.COUITouchListView;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes9.dex */
public class d95 extends BaseAdapter {
    public static final int[] D = {R.attr.state_enabled, R.attr.state_selected};
    public static final int[] E = {-16842910};
    public static final Drawable F = new ColorDrawable(0);
    public static final Typeface G = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
    public ColorStateList A;
    public ColorStateList B;
    public yva C;
    public final Context j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean x;
    public List<jre> y;
    public final View.AccessibilityDelegate i = new a();
    public int u = 0;
    public boolean v = false;
    public boolean w = false;
    public Set<Integer> z = null;

    public class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("");
        }
    }

    public class b extends View.AccessibilityDelegate {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            super.performAccessibilityAction(view, i, bundle);
            if (i != 16) {
                return true;
            }
            ViewParent parent = view.getParent();
            if (!(parent instanceof COUITouchListView)) {
                return true;
            }
            COUITouchListView cOUITouchListView = (COUITouchListView) parent;
            int firstVisiblePosition = this.a - cOUITouchListView.getFirstVisiblePosition();
            cOUITouchListView.performItemClick(cOUITouchListView.getChildAt(firstVisiblePosition), firstVisiblePosition, cOUITouchListView.getItemIdAtPosition(firstVisiblePosition));
            return true;
        }
    }

    public static class c {
        public TextView a;

        public final void b(View view) {
            this.a = (TextView) view.findViewById(com.support.poplist.R$id.popup_list_window_header_item_title);
        }
    }

    public static class d {
        public ImageView a;
        public TextView b;
        public TextView c;
        public Space d;
        public LinearLayout e;
        public Space f;
        public CheckBox g;

        public final void b(View view) {
            this.a = (ImageView) view.findViewById(com.support.poplist.R$id.popup_list_window_item_icon);
            this.b = (TextView) view.findViewById(com.support.poplist.R$id.popup_list_window_item_title);
            this.c = (TextView) view.findViewById(com.support.poplist.R$id.popup_list_window_item_description);
            this.d = (Space) view.findViewById(com.support.poplist.R$id.popup_list_window_item_title_end_gap);
            this.e = (LinearLayout) view.findViewById(com.support.poplist.R$id.popup_list_window_item_hint_layout);
            this.f = (Space) view.findViewById(com.support.poplist.R$id.popup_list_window_item_hint_end_gap);
            this.g = (CheckBox) view.findViewById(com.support.poplist.R$id.popup_list_window_item_state_icon);
        }
    }

    public d95(Context context, List<jre> list) {
        this.j = context;
        J(list);
        Resources resources = context.getResources();
        this.k = resources.getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_divider_height);
        this.l = resources.getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_group_divider_height);
        this.m = resources.getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_padding_vertical);
        this.n = resources.getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_item_padding_top_and_bottom);
        this.o = resources.getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_header_item_min_height);
        this.p = resources.getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_item_min_height);
        this.q = resources.getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_default_divider_margin_start_with_icon);
        this.r = resources.getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_default_divider_margin_horizontal);
        this.A = uxn.h(context, com.support.poplist.R$color.coui_popup_list_window_item_tint_selector);
        this.B = uxn.h(context, com.support.poplist.R$color.coui_popup_list_window_item_status_icon_tint_selector);
        this.t = zb2.b(context, com.support.appcompat.R$attr.couiColorError, com.support.appcompat.R$color.coui_color_error);
        this.s = zb2.b(context, com.support.appcompat.R$attr.couiColorLabelSecondary, com.support.appcompat.R$color.coui_color_secondary_neutral);
    }

    public static /* synthetic */ boolean b(View view, MotionEvent motionEvent) {
        if (view != null) {
            Drawable background = view.getBackground();
            if (motionEvent.getActionMasked() == 0 && (background instanceof vd2)) {
                ((vd2) background).a();
            }
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (background instanceof vd2)) {
                ((vd2) background).f();
            }
        }
        return false;
    }

    public static int e(int i) {
        return i * 2;
    }

    @NonNull
    public static View.AccessibilityDelegate f(int i) {
        return new b(i);
    }

    public static boolean u(int i) {
        return i % 2 == 0;
    }

    public static int z(int i) {
        return i / 2;
    }

    public void A(boolean z) {
        this.v = z;
    }

    public final void B(TextView textView, jre jreVar) {
        if (TextUtils.isEmpty(jreVar.e())) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setTextAppearance(com.support.appcompat.R$style.couiTextBodyXS);
        textView.setText(jreVar.e());
        if (this.w) {
            textView.setTextSize(1, 12.0f);
        } else if (this.v) {
            ua2.c(textView, 4);
        }
        textView.setTextColor(this.s);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (TextUtils.isEmpty(jreVar.f())) {
            return;
        }
        textView.setContentDescription(jreVar.f());
    }

    public final void C(d dVar, jre jreVar) {
        boolean z = jreVar.j() != -1;
        boolean z2 = jreVar.p() != null || jreVar.q() != 0 || jreVar.w() || (jreVar.p() == null && jreVar.q() == 0 && jreVar.x());
        if (!z && !z2) {
            dVar.d.setVisibility(8);
            return;
        }
        dVar.d.setVisibility(4);
        if (z && z2) {
            dVar.f.setVisibility(4);
        } else {
            dVar.f.setVisibility(8);
        }
    }

    public void D(Set<Integer> set) {
        this.z = set;
    }

    public final void E(ViewGroup viewGroup, jre jreVar) {
        if (jreVar.y()) {
            viewGroup.setVisibility(0);
        } else {
            viewGroup.setVisibility(8);
        }
        viewGroup.removeAllViews();
        if (jreVar.j() == 0) {
            viewGroup.addView(p(jreVar), new ViewGroup.LayoutParams(-2, -2));
            return;
        }
        if (jreVar.j() != 1 || jreVar.c() == null) {
            return;
        }
        ViewParent parent = jreVar.c().getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(jreVar.c());
        }
        viewGroup.addView(jreVar.c());
    }

    public final void F(ImageView imageView, jre jreVar) {
        if ((this.u & 1) != 0) {
            imageView.setVisibility(0);
            Drawable drawableK = jreVar.k() != null ? jreVar.k() : jreVar.l() != 0 ? ResourcesCompat.getDrawable(this.j.getResources(), jreVar.l(), this.j.getTheme()) : null;
            if ((jreVar.g() & 1) != 0) {
                G(drawableK, this.A, jreVar);
            }
            imageView.setSelected(jreVar.x());
            imageView.setImageDrawable(drawableK);
        } else {
            imageView.setVisibility(8);
        }
        imageView.setEnabled(jreVar.y());
    }

    public final void G(Drawable drawable, ColorStateList colorStateList, jre jreVar) {
        H(drawable, colorStateList, jreVar, false);
    }

    public final void H(Drawable drawable, ColorStateList colorStateList, jre jreVar, boolean z) {
        if (drawable == null) {
            return;
        }
        drawable.setTint(r(colorStateList, jreVar, z));
    }

    public void I(boolean z) {
        this.w = z;
    }

    public void J(List<jre> list) {
        this.y = list;
        if (list == null) {
            return;
        }
        jre jreVar = list.get(0);
        this.x = (jreVar == null || jreVar.i() == 0) ? false : true;
        this.u = 0;
        for (jre jreVar2 : this.y) {
            if (jreVar2 != null) {
                if (jreVar2.l() != 0 || jreVar2.k() != null) {
                    this.u |= 1;
                }
                if (!TextUtils.isEmpty(jreVar2.e())) {
                    this.u |= 2;
                }
                if (jreVar2.j() != -1) {
                    this.u |= 4;
                }
                if (jreVar2.q() != 0 || jreVar2.p() != null) {
                    this.u |= 8;
                }
                if (jreVar2.w()) {
                    this.u |= 16;
                }
            }
        }
    }

    public void K(yva yvaVar) {
        this.C = yvaVar;
    }

    public final void L(CheckBox checkBox, jre jreVar) throws Resources.NotFoundException {
        if (jreVar.p() != null || jreVar.q() != 0 || jreVar.w() || jreVar.x()) {
            checkBox.setVisibility(0);
            Drawable drawable = F;
            if (jreVar.w()) {
                drawable = ResourcesCompat.getDrawable(this.j.getResources(), com.support.listview.R$drawable.coui_list_expandable_indicator, this.j.getTheme());
                H(drawable, this.B, jreVar, true);
            } else {
                if (jreVar.p() != null) {
                    drawable = jreVar.p();
                } else if (jreVar.q() != 0) {
                    drawable = ResourcesCompat.getDrawable(this.j.getResources(), jreVar.q(), this.j.getTheme());
                } else if (jreVar.x()) {
                    drawable = ResourcesCompat.getDrawable(this.j.getResources(), com.support.poplist.R$drawable.coui_menu_ic_checkbox, this.j.getTheme());
                }
                if ((jreVar.g() & 4) != 0) {
                    H(drawable, this.B, jreVar, true);
                }
            }
            checkBox.setButtonDrawable(drawable);
            checkBox.setChecked(jreVar.x());
        } else {
            checkBox.setVisibility(8);
        }
        checkBox.setEnabled(jreVar.y());
    }

    public final void M(TextView textView, ColorStateList colorStateList, jre jreVar) {
        if (textView == null) {
            return;
        }
        textView.setTextColor(q(colorStateList, jreVar));
    }

    public final void N(TextView textView, jre jreVar, int i) {
        boolean zIsEmpty = TextUtils.isEmpty(jreVar.e());
        textView.setTextAppearance(com.support.appcompat.R$style.couiTextBodyL);
        if (jreVar.i() == 2 && i == 0) {
            textView.setTypeface(G);
        } else {
            textView.setTypeface(null);
        }
        textView.setText(jreVar.s());
        if (!TextUtils.isEmpty(jreVar.u())) {
            textView.setContentDescription(jreVar.u());
        }
        if (this.w) {
            textView.setTextSize(1, 16.0f);
        } else if (this.v) {
            ua2.c(textView, 4);
        } else {
            ua2.c(textView, 5);
        }
        if (zIsEmpty) {
            textView.setMaxLines(3);
        } else {
            textView.setMaxLines(2);
        }
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if ((jreVar.g() & 2) != 0) {
            M(textView, this.A, jreVar);
        } else if (jreVar.t() != null) {
            textView.setTextColor(jreVar.t());
        }
        textView.setSelected(jreVar.x());
        textView.setEnabled(jreVar.y());
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    public final void c(View view, int i) {
        if (this.y.size() == 1) {
            view.setMinimumHeight(this.p + (this.m * 2));
            view.setPadding(view.getPaddingStart(), this.n + this.m, view.getPaddingEnd(), this.n + this.m);
        } else if (i == 0) {
            view.setMinimumHeight(this.p + this.m);
            view.setPadding(view.getPaddingStart(), this.n + this.m, view.getPaddingEnd(), this.n);
        } else if (i == this.y.size() - 1) {
            view.setMinimumHeight(this.p + this.m);
            view.setPadding(view.getPaddingStart(), this.n, view.getPaddingEnd(), this.n + this.m);
        } else {
            view.setMinimumHeight(this.p);
            view.setPadding(view.getPaddingStart(), this.n, view.getPaddingEnd(), this.n);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void d(View view, jre jreVar) {
        yva yvaVar;
        if (jreVar != null && jreVar.w() && jreVar.i() != 2 && !(view.getBackground() instanceof yva)) {
            view.setBackground(new yva(this.j, 1, null));
        } else if (jreVar != null && jreVar.w() && jreVar.i() == 2 && (yvaVar = this.C) != null) {
            view.setBackground(yvaVar.I());
        } else if (!(view.getBackground() instanceof vd2)) {
            vd2 vd2Var = new vd2(this.j, 1);
            vd2Var.x(false);
            vd2Var.B(false);
            vd2Var.f();
            view.setBackground(vd2Var);
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.c95
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return d95.b(view2, motionEvent);
            }
        });
    }

    public final View g(int i, View view, ViewGroup viewGroup) {
        jre jreVar = this.y.get(z(i));
        View viewD = jreVar.d();
        if (viewD == null) {
            Log.e("DefaultAdapter", "Popup list item custom view is null! Return an empty view.");
            viewD = new View(viewGroup.getContext());
        }
        if (view == null) {
            viewD.setClickable(true);
            view = viewD;
        }
        view.setAccessibilityDelegate(f(i));
        d(view, jreVar);
        view.setEnabled(jreVar.y());
        return viewD;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (y(this.y)) {
            return e(this.y.size()) - 1;
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (z(i) >= this.y.size()) {
            return null;
        }
        return this.y.get(z(i));
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        if (!u(i)) {
            if (w(i)) {
                return 5;
            }
            return v(i) ? 2 : 1;
        }
        int iZ = z(i);
        if (!y(this.y) || iZ >= this.y.size()) {
            return 0;
        }
        int iM = this.y.get(iZ).m();
        if (iM != 2) {
            return iM != 3 ? 0 : 4;
        }
        return 3;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        int itemViewType = getItemViewType(i);
        if (itemViewType != 0) {
            if (itemViewType != 1 && itemViewType != 2) {
                if (itemViewType != 3 && itemViewType != 4) {
                    if (itemViewType != 5) {
                        Log.e("DefaultAdapter", "View type error!");
                        return null;
                    }
                }
            }
            return l(i, view, itemViewType);
        }
        return o(i, view, viewGroup, itemViewType);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 6;
    }

    public final InsetDrawable h(boolean z) {
        boolean zX = x();
        int i = (zX || z || !s()) ? this.r : this.q;
        int i2 = i;
        int i3 = (zX && !z && s()) ? this.q : this.r;
        return new InsetDrawable((Drawable) new ColorDrawable(zb2.a(this.j, com.support.appcompat.R$attr.couiColorDivider)), i2, 0, i3, 0);
    }

    public final View i(View view, boolean z) {
        if (view != null) {
            return view;
        }
        View view2 = new View(this.j);
        ViewCompat.setImportantForAccessibility(view2, 2);
        cc2.c(view2, false);
        view2.setBackground(h(z));
        view2.setLayoutParams(new ViewGroup.LayoutParams(-1, this.k));
        view2.setFocusable(false);
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return u(i);
    }

    public final View j(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        d dVar;
        int iZ = z(i);
        if (view == null || !(view.getTag() instanceof d)) {
            d dVar2 = new d();
            View viewInflate = LayoutInflater.from(this.j).inflate(com.support.poplist.R$layout.coui_popup_list_window_item, viewGroup, false);
            dVar2.b(viewInflate);
            viewInflate.setClickable(true);
            CheckBox checkBox = dVar2.g;
            if (checkBox != null) {
                checkBox.setAccessibilityDelegate(this.i);
                dVar2.g.setBackground(null);
            }
            viewInflate.setTag(dVar2);
            dVar = dVar2;
            view = viewInflate;
        } else {
            dVar = (d) view.getTag();
        }
        view.setAccessibilityDelegate(f(i));
        c(view, iZ);
        jre jreVar = this.y.get(iZ);
        F(dVar.a, jreVar);
        N(dVar.b, jreVar, i);
        B(dVar.c, jreVar);
        C(dVar, jreVar);
        E(dVar.e, jreVar);
        L(dVar.g, jreVar);
        view.setEnabled(jreVar.y());
        d(view, jreVar);
        return view;
    }

    public int k(int i) {
        if (i == 1) {
            return this.k;
        }
        if (i == 2) {
            return this.l;
        }
        return 0;
    }

    public final View l(int i, View view, int i2) {
        View viewI = i2 != 2 ? i2 != 5 ? i(view, false) : i(view, true) : (this.x && i == 1) ? i(view, false) : m(view);
        viewI.setFocusable(false);
        return viewI;
    }

    public final View m(View view) {
        if (view != null) {
            return view;
        }
        View view2 = new View(this.j);
        ViewCompat.setImportantForAccessibility(view2, 2);
        cc2.c(view2, false);
        view2.setBackgroundColor(ResourcesCompat.getColor(this.j.getResources(), com.support.poplist.R$color.coui_popup_list_group_divider_color, this.j.getTheme()));
        view2.setLayoutParams(new ViewGroup.LayoutParams(-1, this.l));
        return view2;
    }

    public final View n(int i, View view, ViewGroup viewGroup) {
        c cVar;
        int iZ = z(i);
        if (view == null || !(view.getTag() instanceof c)) {
            c cVar2 = new c();
            View viewInflate = LayoutInflater.from(this.j).inflate(com.support.poplist.R$layout.coui_popup_list_window_header_item, viewGroup, false);
            cVar2.b(viewInflate);
            viewInflate.setClickable(false);
            viewInflate.setTag(cVar2);
            cVar = cVar2;
            view = viewInflate;
        } else {
            cVar = (c) view.getTag();
        }
        view.setAccessibilityDelegate(f(i));
        c(view, iZ);
        view.setMinimumHeight(this.o);
        jre jreVar = this.y.get(iZ);
        cVar.a.setText(jreVar.s());
        if (!TextUtils.isEmpty(jreVar.u())) {
            cVar.a.setContentDescription(jreVar.u());
        }
        if (this.w) {
            cVar.a.setTextSize(1, 12.0f);
            return view;
        }
        if (this.v) {
            ua2.c(cVar.a, 4);
            return view;
        }
        ua2.c(cVar.a, 5);
        return view;
    }

    public final View o(int i, View view, ViewGroup viewGroup, int i2) {
        return i2 != 3 ? i2 != 4 ? j(i, view, viewGroup) : n(i, view, viewGroup) : g(i, view, viewGroup);
    }

    public final View p(jre jreVar) {
        COUIHintRedDot cOUIHintRedDot = new COUIHintRedDot(new ContextThemeWrapper(this.j, com.support.reddot.R$style.Widget_COUI_COUIHintRedDot_Small));
        if (!TextUtils.isEmpty(jreVar.o())) {
            cOUIHintRedDot.setPointMode(2);
            cOUIHintRedDot.setPointText(jreVar.o());
            return cOUIHintRedDot;
        }
        cOUIHintRedDot.setPointNumber(jreVar.n());
        int iN = jreVar.n();
        if (iN == -1) {
            cOUIHintRedDot.setPointMode(0);
            return cOUIHintRedDot;
        }
        if (iN != 0) {
            cOUIHintRedDot.setPointMode(2);
            return cOUIHintRedDot;
        }
        cOUIHintRedDot.setPointMode(1);
        return cOUIHintRedDot;
    }

    public final int q(ColorStateList colorStateList, jre jreVar) {
        return r(colorStateList, jreVar, false);
    }

    public final int r(ColorStateList colorStateList, jre jreVar, boolean z) {
        if (!jreVar.y()) {
            return colorStateList.getColorForState(E, com.support.appcompat.R$color.coui_color_error);
        }
        if (jreVar.m() != 0) {
            return jreVar.m() == 1 ? this.t : colorStateList.getDefaultColor();
        }
        if ((!z || jreVar.i() == 0) && !jreVar.x()) {
            return colorStateList.getDefaultColor();
        }
        return colorStateList.getColorForState(D, com.support.appcompat.R$color.coui_color_error);
    }

    public boolean s() {
        return (this.u & 1) != 0;
    }

    public boolean t() {
        return (this.u & 16) != 0;
    }

    public boolean v(int i) {
        Set<Integer> set = this.z;
        return (set == null || !set.contains(Integer.valueOf((i + 1) / 2)) || w(i)) ? false : true;
    }

    public boolean w(int i) {
        if (i <= 0) {
            return false;
        }
        return y(this.y) && this.y.get(z(i - 1)).m() == 3;
    }

    public final boolean x() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public final boolean y(List<?> list) {
        return (list == null || list.isEmpty()) ? false : true;
    }
}
