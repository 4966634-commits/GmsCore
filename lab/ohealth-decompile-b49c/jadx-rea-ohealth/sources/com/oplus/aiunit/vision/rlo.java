package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Observer;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.health.base.resposiveui.config.NearUIConfig;

/* loaded from: classes8.dex */
public class rlo {
    public static final int a = com.heytap.health.base.R$id.lib_base_vsc_fill;
    public static final int b = com.heytap.health.base.R$id.lib_base_vsc_clip;

    public static final class a {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public boolean g;

        public boolean a() {
            return this.g;
        }

        public int b() {
            return this.f;
        }

        public int c() {
            return this.e;
        }

        public int d() {
            return this.d;
        }

        public int e() {
            return this.c;
        }

        public int f() {
            return this.a;
        }

        public int g() {
            return this.b;
        }

        public void h(boolean z) {
            this.g = z;
        }

        public void i(int i) {
            this.f = i;
        }

        public void j(int i) {
            this.e = i;
        }

        public void k(int i) {
            this.d = i;
        }

        public void l(int i) {
            this.c = i;
        }

        public void m(int i) {
            this.a = i;
        }

        public void n(int i) {
            this.b = i;
        }

        public a() {
        }
    }

    public static /* synthetic */ void a(View view, NearUIConfig.Status status) {
        f2b.o("ViewSizeControl", "autoClipContent.onChanged() called with: status = [" + status + "]");
        g(view, status);
        h(view, status);
    }

    public static /* synthetic */ void b(View view, NearUIConfig.Status status) {
        f2b.o("ViewSizeControl", "autoFillScreenWidth.onChanged() called with: status = [" + status + "]");
        h(view, status);
    }

    public static /* synthetic */ void c(View view, NearUIConfig.Status status) {
        f2b.o("ViewSizeControl", "autoClipContent.onChanged() called with: status = [" + status + "]");
        g(view, status);
    }

    public static void d(BaseViewSizeControl baseViewSizeControl, final View view) {
        if (k()) {
            l(view, b);
            com.heytap.health.base.resposiveui.config.a.m(view.getContext()).p().observe(baseViewSizeControl, new Observer() { // from class: com.oplus.aiunit.vision.olo
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    rlo.c(view, (NearUIConfig.Status) obj);
                }
            });
        }
    }

    public static void e(BaseViewSizeControl baseViewSizeControl, final View view) {
        if (k()) {
            l(view, b);
            l(view, a);
            com.heytap.health.base.resposiveui.config.a.m(view.getContext()).p().observe(baseViewSizeControl, new Observer() { // from class: com.oplus.aiunit.vision.plo
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    rlo.a(view, (NearUIConfig.Status) obj);
                }
            });
        }
    }

    public static void f(BaseViewSizeControl baseViewSizeControl, final View view) {
        if (k()) {
            l(view, a);
            com.heytap.health.base.resposiveui.config.a.m(view.getContext()).p().observe(baseViewSizeControl, new Observer() { // from class: com.oplus.aiunit.vision.qlo
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    rlo.b(view, (NearUIConfig.Status) obj);
                }
            });
        }
    }

    public static void g(View view, NearUIConfig.Status status) {
        a aVarJ = j(view, b);
        if (status == NearUIConfig.Status.UNFOLD) {
            int i = i(view.getContext());
            view.setPaddingRelative(aVarJ.f() + i, aVarJ.g(), aVarJ.e() + i, aVarJ.d());
        } else if (status == NearUIConfig.Status.FOLD) {
            view.setPaddingRelative(aVarJ.f(), aVarJ.g(), aVarJ.e(), aVarJ.d());
        }
    }

    public static void h(View view, NearUIConfig.Status status) {
        a aVarJ = j(view, a);
        ViewParent parent = view.getParent();
        if (status == NearUIConfig.Status.UNFOLD) {
            int i = i(view.getContext());
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).setClipToPadding(false);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.setMarginStart(aVarJ.c() - i);
            marginLayoutParams.setMarginEnd(aVarJ.b() - i);
            view.setLayoutParams(marginLayoutParams);
            return;
        }
        if (status == NearUIConfig.Status.FOLD) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).setClipToPadding(aVarJ.a());
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams2.setMarginStart(aVarJ.c());
            marginLayoutParams2.setMarginEnd(aVarJ.b());
            view.setLayoutParams(marginLayoutParams2);
        }
    }

    public static int i(Context context) {
        return oth.a(context, (((context.getResources().getConfiguration().screenWidthDp - 104) * 1.0f) / 8.0f) + 8.0f + 8.0f);
    }

    public static a j(View view, int i) {
        return (a) view.getTag(i);
    }

    public static boolean k() {
        return true;
    }

    public static void l(View view, int i) {
        if (j(view, i) != null) {
            f2b.o("ViewSizeControl", "saveViewDefault, has saved current key view");
            return;
        }
        a aVar = new a();
        if (i == b) {
            aVar.m(view.getPaddingStart());
            aVar.n(view.getPaddingTop());
            aVar.l(view.getPaddingEnd());
            aVar.k(view.getPaddingBottom());
        } else if (i == a) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                aVar.h(((ViewGroup) parent).getClipChildren());
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            aVar.j(marginLayoutParams.getMarginStart());
            aVar.i(marginLayoutParams.getMarginEnd());
        }
        view.setTag(i, aVar);
    }
}
