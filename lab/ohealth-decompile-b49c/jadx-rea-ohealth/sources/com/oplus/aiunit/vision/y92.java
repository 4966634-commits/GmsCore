package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;

/* loaded from: classes9.dex */
public class y92 {

    public class a implements c {
        public final /* synthetic */ Window a;
        public final /* synthetic */ Point b;
        public final /* synthetic */ View c;
        public final /* synthetic */ Point d;

        /* renamed from: com.oplus.aiunit.vision.y92$a$a, reason: collision with other inner class name */
        public class ViewOnLayoutChangeListenerC0584a implements View.OnLayoutChangeListener {
            public final /* synthetic */ View i;

            public ViewOnLayoutChangeListenerC0584a(View view) {
                this.i = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                a aVar = a.this;
                y92.k(aVar.a, aVar.c, aVar.b, aVar.d);
                this.i.removeOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.x92
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                        this.i.onLayoutChange(view2, i9, i10, i11, i12, i13, i14, i15, i16);
                    }
                });
                a.this.a.getDecorView().setVisibility(0);
            }
        }

        public a(Window window, Point point, View view, Point point2) {
            this.a = window;
            this.b = point;
            this.c = view;
            this.d = point2;
        }

        @Override // com.oplus.aiunit.vision.y92.c
        public void a() throws Resources.NotFoundException {
            View viewFindViewById = this.a.findViewById(com.support.dialog.R$id.parentPanel);
            if (viewFindViewById == null) {
                return;
            }
            Point point = this.b;
            if (point == null) {
                n38.l(this.c);
            } else {
                n38.m(this.c, point.x, point.y);
            }
            y92.j(this.a, true);
            viewFindViewById.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0584a(viewFindViewById));
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ Window i;
        public final /* synthetic */ c j;

        public b(Window window, c cVar) {
            this.i = window;
            this.j = cVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.i.getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.j.a();
        }
    }

    public interface c {
        void a();
    }

    public static void c(@NonNull Window window, @NonNull View view, Point point, Point point2) {
        i(window, -2);
        window.clearFlags(2);
        window.setGravity(51);
        window.setWindowAnimations(com.support.dialog.R$style.Animation_COUI_DialogListWindow);
        h(window, new a(window, point, view, point2));
    }

    public static int d(Context context, float f) {
        return Math.round(TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics()));
    }

    public static int e(@NonNull Window window, int i, int i2) {
        Resources resources = window.getDecorView().getResources();
        return (resources == null || i == 0) ? i2 : resources.getDimensionPixelOffset(i);
    }

    public static Drawable f(@NonNull Window window, int i) {
        Context context = window.getDecorView().getContext();
        if (context == null || i == 0) {
            return null;
        }
        return context.getDrawable(i);
    }

    public static void g(@NonNull Window window, int i, int i2) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = i;
        attributes.y = i2;
        window.setAttributes(attributes);
    }

    public static void h(@NonNull Window window, c cVar) {
        if (cVar == null) {
            return;
        }
        window.getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new b(window, cVar));
    }

    public static void i(@NonNull Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = i;
        window.setAttributes(attributes);
    }

    public static void j(@NonNull Window window, boolean z) throws Resources.NotFoundException {
        View viewFindViewById = window.findViewById(com.support.dialog.R$id.parentPanel);
        if (viewFindViewById instanceof COUIAlertDialogMaxLinearLayout) {
            if (z) {
                int iE = e(window, com.support.appcompat.R$dimen.support_shadow_size_level_four, 0);
                LinearLayout linearLayout = new LinearLayout(window.getContext());
                linearLayout.setLayoutParams(new ViewGroup.LayoutParams(uxn.d(window.getContext(), window.getContext().getResources().getConfiguration().screenWidthDp), n38.h().height()));
                if (n38.k(window.getContext()) && n38.i()[0] > 0) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.copyFrom(window.getAttributes());
                    layoutParams.gravity = 8388659;
                    layoutParams.x = n38.i()[0];
                    layoutParams.y = n38.i()[1];
                    window.setAttributes(layoutParams);
                }
                uxn.q(linearLayout, false);
                linearLayout.setClipToOutline(false);
                linearLayout.setClipChildren(false);
                viewFindViewById.setClipToOutline(false);
                ((COUIAlertDialogMaxLinearLayout) viewFindViewById).setClipChildren(false);
                ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
                viewGroup.removeView(viewFindViewById);
                viewGroup.addView(linearLayout);
                linearLayout.addView(viewFindViewById);
                o8i.f(viewFindViewById, 3, iE, ContextCompat.getColor(window.getContext(), com.support.dialog.R$color.coui_dialog_follow_hand_spot_shadow_color));
            } else {
                ((COUIAlertDialogMaxLinearLayout) viewFindViewById).setMaxWidth(e(window, com.support.dialog.R$dimen.coui_dialog_max_width, 0));
            }
            viewFindViewById.setBackground(f(window, com.support.dialog.R$drawable.coui_alert_dialog_builder_background));
            viewFindViewById.requestLayout();
        }
    }

    public static void k(@NonNull Window window, @NonNull View view, Point point, Point point2) {
        Point pointA;
        if (view == null && point != null) {
            g(window, point.x, point.y);
            return;
        }
        int iE = e(window, com.support.dialog.R$dimen.coui_alert_dialog_layout_anchor_view_padding_top, 0);
        View viewFindViewById = window.findViewById(com.support.dialog.R$id.parentPanel);
        if (point == null) {
            pointA = n38.a(view.getContext(), viewFindViewById.getMeasuredWidth(), viewFindViewById.getMeasuredHeight() + iE, false);
            if (pointA.y < n38.g()) {
                pointA.y += d(view.getContext(), 8.0f);
            }
        } else {
            pointA = n38.a(view.getContext(), viewFindViewById.getMeasuredWidth(), viewFindViewById.getMeasuredHeight() + iE, false);
        }
        int i = pointA.y - n38.h().top;
        pointA.y = i;
        if (point2 != null) {
            pointA.x += point2.x;
            pointA.y = i + point2.y;
        }
        if (viewFindViewById instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams.topMargin = pointA.y + iE;
            Rect rect = new Rect();
            if (n38.i()[0] == 0) {
                view.getWindowVisibleDisplayFrame(rect);
            }
            if (ViewCompat.getLayoutDirection(view) == 1) {
                layoutParams.setMarginStart(((n38.h().width() - pointA.x) - viewFindViewById.getMeasuredWidth()) + rect.left);
            } else {
                layoutParams.setMarginStart(pointA.x - rect.left);
            }
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }
}
