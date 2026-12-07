package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class ore {
    public static final boolean U;
    public static final Rect V;
    public static final Rect W;
    public lre A;
    public int B;
    public int C;
    public int D;
    public int E;
    public ResponsiveUIModel F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean S;
    public DisplayCutout T;
    public kre l;
    public kre m;
    public kre n;
    public kre o;
    public kre p;
    public kre q;
    public kre r;
    public kre s;
    public kre t;
    public lre u;
    public lre v;
    public lre w;
    public lre x;
    public lre y;
    public lre z;
    public final Rect a = new Rect();
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final Rect g = new Rect();
    public final Rect h = new Rect();
    public final int[] i = new int[2];
    public final int[] j = new int[2];
    public final int[] k = new int[2];
    public int M = 0;
    public int N = 0;
    public boolean O = false;
    public boolean P = false;
    public boolean Q = true;
    public boolean R = false;
    public final mre b = new mre();
    public final qre c = new qre();

    public class a implements lre {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.lre
        public void a(@NonNull mre mreVar) {
            int iCenterX = mreVar.b.centerX() - (ore.this.B / 2);
            if (ore.this.f.right - ore.this.f.left >= ore.this.B) {
                iCenterX = Math.min(Math.max(iCenterX, ore.this.f.left), ore.this.f.right - ore.this.B);
            }
            Rect rect = mreVar.c;
            rect.set(iCenterX, rect.top, ore.this.B + iCenterX, mreVar.c.bottom);
        }
    }

    public class b implements lre {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.lre
        public void a(@NonNull mre mreVar) {
            int iCenterY = mreVar.b.centerY() - (ore.this.C / 2);
            if (ore.this.f.bottom - ore.this.f.top >= ore.this.C) {
                iCenterY = Math.min(Math.max(iCenterY, ore.this.f.top), ore.this.f.bottom - ore.this.C);
            }
            Rect rect = mreVar.c;
            rect.set(rect.left, iCenterY, rect.right, ore.this.C + iCenterY);
        }
    }

    public class c implements lre {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.lre
        public void a(@NonNull mre mreVar) {
            int iB = b();
            Rect rect = mreVar.c;
            rect.set(iB, rect.top, ore.this.B + iB, mreVar.c.bottom);
        }

        public final int b() {
            int iCenterX = ore.this.b.b.centerX() - (ore.this.B / 2);
            if (iCenterX < ore.this.f.left) {
                iCenterX = ore.this.f.left;
            }
            if (ore.this.B + iCenterX > ore.this.f.right) {
                iCenterX = ore.this.f.right - ore.this.B;
            }
            if (iCenterX < ore.this.f.left) {
                iCenterX = ore.this.f.centerX() - (ore.this.B / 2);
            }
            if (ore.U) {
                Log.d("PopupMenuLocateHelper", "mMainMenuLocateXRule mAnchor [left " + ore.this.b.b.left + " top " + ore.this.b.b.top + " right " + ore.this.b.b.right + " bottom " + ore.this.b.b.bottom + "] mMainMenuWidth " + ore.this.B + " mAvailableBounds [left " + ore.this.f.left + " top " + ore.this.f.top + " right " + ore.this.f.right + " bottom " + ore.this.f.bottom + "] result x = " + iCenterX);
            }
            return iCenterX;
        }
    }

    public class d implements lre {
        public int i = 0;

        public d() {
        }

        @Override // com.oplus.aiunit.vision.lre
        public void a(@NonNull mre mreVar) {
            Rect rect = new Rect();
            mreVar.b(rect);
            this.i = ore.this.f.top;
            b(rect);
            Rect rect2 = mreVar.c;
            int i = rect2.left;
            int i2 = this.i;
            rect2.set(i, i2, rect2.right, ore.this.C + i2);
        }

        public final void b(Rect rect) {
            int iMax = Math.max(rect.bottom, ore.this.f.top);
            int iMin = Math.min(rect.top, ore.this.f.bottom);
            if (ore.this.O) {
                if (!c(iMin)) {
                    d(iMax);
                }
            } else if (!d(iMax)) {
                c(iMin);
            }
            if (ore.U) {
                Log.d("PopupMenuLocateHelper", "mMainMenuLocateYRule anchorBounds [left " + rect.left + " top " + rect.top + " right " + rect.right + " bottom " + rect.bottom + "] mMainMenuHeight " + ore.this.C + " mAvailableBounds [left " + ore.this.f.left + " top " + ore.this.f.top + " right " + ore.this.f.right + " bottom " + ore.this.f.bottom + "] result y = " + this.i);
            }
        }

        public final boolean c(int i) {
            if (i - ore.this.f.top < ore.this.C) {
                return false;
            }
            this.i = i - ore.this.C;
            return true;
        }

        public final boolean d(int i) {
            if (ore.this.f.bottom - i < ore.this.C) {
                return false;
            }
            this.i = i;
            return true;
        }
    }

    public class e implements lre {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.lre
        public void a(@NonNull mre mreVar) {
            if (!ore.this.K()) {
                mreVar.d.set(mreVar.c);
                return;
            }
            Rect rect = mreVar.d;
            Rect rect2 = mreVar.c;
            rect.set(rect2.left, rect2.top, rect2.right - ore.this.L, mreVar.c.bottom - ((int) ((ore.this.L / mreVar.c.width()) * mreVar.c.height())));
            mreVar.d.offset(b(mreVar), c(mreVar));
        }

        public final int b(mre mreVar) {
            int iCenterX = mreVar.b.centerX();
            int iCenterX2 = mreVar.c.centerX();
            if (iCenterX < iCenterX2 - 1) {
                return 0;
            }
            return iCenterX > iCenterX2 + 1 ? ore.this.L : ore.this.L / 2;
        }

        public final int c(mre mreVar) {
            if (mreVar.c.top + ore.this.I + ore.this.E < ore.this.f.bottom) {
                return 0;
            }
            return ((ore.this.f.bottom - ore.this.E) - ore.this.I) - mreVar.c.top;
        }
    }

    public class f implements lre {
        public f() {
        }

        private int b(mre mreVar) {
            int i;
            int i2;
            if (ore.this.K()) {
                return mreVar.c.left;
            }
            if (ore.this.P) {
                if ((mreVar.d.right - ore.this.J) + ore.this.D < ore.this.f.right) {
                    i = mreVar.d.right;
                    i2 = ore.this.J;
                } else {
                    i = mreVar.d.left + ore.this.J;
                    i2 = ore.this.D;
                }
            } else if ((mreVar.d.left + ore.this.J) - ore.this.D > ore.this.f.left) {
                i = mreVar.d.left + ore.this.J;
                i2 = ore.this.D;
            } else {
                i = mreVar.d.right;
                i2 = ore.this.J;
            }
            return i - i2;
        }

        private int c(mre mreVar) {
            int iD;
            int i;
            if (ore.this.K()) {
                iD = d(mreVar);
                if ((iD - ore.this.K) + ore.this.E < ore.this.f.bottom) {
                    i = ore.this.K;
                } else {
                    iD = ore.this.f.bottom;
                    i = ore.this.E;
                }
            } else {
                if (ore.this.g.top + ore.this.E < ore.this.f.bottom) {
                    return ore.this.g.top;
                }
                iD = ore.this.f.bottom;
                i = ore.this.E;
            }
            return iD - i;
        }

        @Override // com.oplus.aiunit.vision.lre
        public void a(@NonNull mre mreVar) {
            mreVar.e.set(0, 0, ore.this.D, ore.this.E);
            mreVar.e.offset(b(mreVar), c(mreVar));
        }

        public final int d(mre mreVar) {
            int i = ore.this.g.top;
            return (int) (mreVar.d.top + ((mreVar.c.height() > 0 ? mreVar.d.height() / mreVar.c.height() : 1.0f) * (i - r0.top)));
        }
    }

    public class g extends p {
        public g() {
            super(null);
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getBarrierDirection() {
            return -1;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getDisplayFrame() {
            return ore.this.a;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getOutsets() {
            return ore.V;
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getType() {
            return 0;
        }
    }

    public class h extends p {
        public final Rect j;

        public h() {
            super(null);
            this.j = new Rect();
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getBarrierDirection() {
            return 0;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getDisplayFrame() {
            this.j.set(0, 0, Math.max(ore.this.F.margin(), ore.this.d.left), Math.abs(ore.this.a.height()));
            return this.j;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getOutsets() {
            return ore.V;
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getType() {
            return 2;
        }
    }

    public class i extends p {
        public final Rect j;

        public i() {
            super(null);
            this.j = new Rect();
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getBarrierDirection() {
            return 2;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getDisplayFrame() {
            int iMargin = ore.this.F.margin();
            ore oreVar = ore.this;
            int iMax = Math.max(iMargin, oreVar.a.right - oreVar.d.right);
            Rect rect = this.j;
            Rect rect2 = ore.this.a;
            int i = rect2.right;
            rect.set(i - iMax, 0, i, Math.abs(rect2.height()));
            return this.j;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getOutsets() {
            return ore.V;
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getType() {
            return 2;
        }
    }

    public class j extends p {
        public final Rect j;

        public j() {
            super(null);
            this.j = new Rect();
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getBarrierDirection() {
            return 1;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getDisplayFrame() {
            this.j.set(0, 0, Math.abs(ore.this.a.width()), ore.this.d.top + ore.this.G);
            return this.j;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getOutsets() {
            return ore.V;
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getType() {
            return 2;
        }
    }

    public class k extends p {
        public final Rect j;

        public k() {
            super(null);
            this.j = new Rect();
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getBarrierDirection() {
            if (ore.this.T == null) {
                return -1;
            }
            if (!ore.this.T.getBoundingRectTop().isEmpty()) {
                return 1;
            }
            if (!ore.this.T.getBoundingRectBottom().isEmpty()) {
                return 3;
            }
            if (ore.this.T.getBoundingRectLeft().isEmpty()) {
                return !ore.this.T.getBoundingRectRight().isEmpty() ? 2 : -1;
            }
            return 0;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getDisplayFrame() {
            if (ore.this.T == null) {
                return this.j;
            }
            if (!ore.this.T.getBoundingRectTop().isEmpty()) {
                this.j.set(0, 0, ore.this.a.width(), Math.max(ore.this.d.top, ore.this.T.getBoundingRectTop().bottom));
            } else if (!ore.this.T.getBoundingRectBottom().isEmpty()) {
                this.j.set(0, ore.this.T.getBoundingRectBottom().top, Math.abs(ore.this.a.width()), ore.this.a.bottom);
            } else if (!ore.this.T.getBoundingRectLeft().isEmpty()) {
                this.j.set(0, 0, ore.this.T.getBoundingRectLeft().right, Math.abs(ore.this.a.height()));
            } else if (!ore.this.T.getBoundingRectRight().isEmpty()) {
                Rect rect = this.j;
                int i = ore.this.T.getBoundingRectRight().left;
                Rect rect2 = ore.this.a;
                rect.set(i, 0, rect2.right, Math.abs(rect2.height()));
            }
            return this.j;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getOutsets() {
            return ore.V;
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getType() {
            return 2;
        }
    }

    public class l extends p {
        public final Rect j;
        public final Rect k;

        public l() {
            super(null);
            this.j = new Rect();
            this.k = new Rect(0, ore.this.H, 0, 0);
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getBarrierDirection() {
            return 3;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getDisplayFrame() {
            ore oreVar = ore.this;
            int i = oreVar.a.bottom - oreVar.d.bottom;
            Rect rect = this.j;
            Rect rect2 = ore.this.a;
            rect.set(0, rect2.bottom - i, Math.abs(rect2.width()), ore.this.a.bottom);
            return this.j;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getOutsets() {
            return this.k;
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getType() {
            return 2;
        }
    }

    public class m extends p {
        public m() {
            super(null);
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getBarrierDirection() {
            return -1;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getDisplayFrame() {
            return ore.this.e;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getOutsets() {
            return ore.V;
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getType() {
            return 1;
        }
    }

    public class n extends p {
        public n() {
            super(null);
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getBarrierDirection() {
            return -1;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getDisplayFrame() {
            return ore.this.e;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getOutsets() {
            return ore.W;
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getType() {
            return 1;
        }
    }

    public class o extends p {
        public o() {
            super(null);
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getBarrierDirection() {
            return -1;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getDisplayFrame() {
            return ore.this.g;
        }

        @Override // com.oplus.aiunit.vision.kre
        @NonNull
        public Rect getOutsets() {
            return ore.V;
        }

        @Override // com.oplus.aiunit.vision.kre
        public int getType() {
            return 3;
        }
    }

    static {
        U = sd2.b || sd2.e("PopupMenuLocateHelper", 3);
        V = new Rect();
        W = new Rect();
    }

    public ore(Context context) throws Resources.NotFoundException {
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.G = context.getResources().getDimensionPixelOffset(com.support.poplist.R$dimen.coui_popup_list_window_top_status_bar_margin);
        this.H = context.getResources().getDimensionPixelOffset(com.support.poplist.R$dimen.coui_popup_list_window_bottom_navigation_bar_margin);
        this.I = context.getResources().getDimensionPixelOffset(com.support.poplist.R$dimen.coui_popup_list_window_min_gap_to_top);
        this.L = context.getResources().getDimensionPixelOffset(com.support.poplist.R$dimen.coui_popup_list_window_main_menu_shrink_width);
        this.J = context.getResources().getDimensionPixelOffset(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_overlap_between_main_and_sub_menu);
        this.K = context.getResources().getDimensionPixelOffset(com.support.poplist.R$dimen.coui_popup_list_window_vertical_overlap_between_main_and_sub_menu);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(com.support.poplist.R$dimen.coui_popup_list_window_default_vertical_gap_to_anchor);
        W.set(0, dimensionPixelOffset, 0, dimensionPixelOffset);
        Z();
    }

    public static /* synthetic */ void a(ore oreVar, mre mreVar) {
        int i2 = oreVar.M;
        mreVar.j = i2;
        mreVar.k = oreVar.N;
        int iMin = Math.min(Math.max(oreVar.f.left, mreVar.c.left + i2), oreVar.f.right - mreVar.c.width());
        int iMin2 = Math.min(Math.max(oreVar.f.top, mreVar.c.top + oreVar.N), oreVar.f.bottom - mreVar.c.height());
        Rect rect = mreVar.c;
        rect.set(iMin, iMin2, rect.width() + iMin, mreVar.c.height() + iMin2);
    }

    public final void A() {
        this.c.a(this.t, this.b).a(this.z, this.b).a(this.A, this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B(View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof kre) {
            kre kreVar = (kre) view;
            if (kreVar.getType() == 2) {
                this.c.a(kreVar, this.b);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                B(viewGroup.getChildAt(i2));
            }
        }
    }

    public mre C() {
        return this.b;
    }

    public final void D(View view, Rect rect) {
        view.getGlobalVisibleRect(rect);
        view.getLocationInWindow(this.k);
        int[] iArr = this.k;
        rect.offset(iArr[0] - rect.left, iArr[1] - rect.top);
        int iWidth = rect.left;
        int iHeight = rect.top;
        if (view.getWidth() != 0 && view.getScaleX() != 0.0f) {
            float pivotX = view.getPivotX() / view.getWidth();
            iWidth = (int) ((rect.left + (rect.width() * pivotX)) - ((rect.width() * pivotX) / view.getScaleX()));
        }
        if (view.getHeight() != 0 && view.getScaleY() != 0.0f) {
            float pivotY = view.getPivotY() / view.getHeight();
            iHeight = (int) ((rect.top + (rect.height() * pivotY)) - ((rect.height() * pivotY) / view.getScaleY()));
        }
        rect.set(iWidth, iHeight, view.getWidth() + iWidth, view.getHeight() + iHeight);
        if (U) {
            Log.d("PopupMenuLocateHelper", "bounds with scale transform = " + rect + ",mAnchorLocationInWindow:" + Arrays.toString(this.k) + " origin width = " + view.getWidth() + " origin height = " + view.getHeight() + " offset x = " + iWidth + " offset y = " + iHeight + " bounds = " + rect);
        }
    }

    public int E() {
        return this.C;
    }

    public int F() {
        return this.B;
    }

    public int G() {
        return this.b.d();
    }

    public int H() {
        return K() ? this.b.d() : this.b.d() - this.I;
    }

    public int I() {
        return this.E;
    }

    public int J() {
        return this.D;
    }

    public boolean K() {
        ResponsiveUIModel responsiveUIModel = this.F;
        return responsiveUIModel != null && responsiveUIModel.windowSizeClass().getWindowTotalSizeClass() == WindowTotalSizeClass.Compact;
    }

    public void L(int i2, int i3, boolean z, int i4, int i5) {
        this.O = z;
        this.M = i4;
        this.N = i5;
        this.b.c(this.f);
        this.B = Math.min(i2, Math.abs(this.f.width()));
        this.C = Math.min(i3, Math.abs(this.f.height()));
        z();
        this.b.a();
        this.c.f();
    }

    public void M(View view, int i2, int i3, boolean z) {
        this.P = z;
        boolean zK = K();
        Q(view);
        this.D = Math.min(i2, Math.abs(this.f.width()));
        this.E = Math.min(i3, Math.abs(this.f.height()) - (zK ? this.I : 0));
        A();
        this.b.a();
    }

    public void N(View view, int i2, int i3, View view2) {
        View rootView = view2 != null ? view2 : view.getRootView();
        rootView.getLocationOnScreen(this.i);
        rootView.getGlobalVisibleRect(this.a);
        rootView.getWindowVisibleDisplayFrame(this.d);
        if (U) {
            Log.d("PopupMenuLocateHelper", "limited window = " + rootView + " anchor = " + view + " window location = (" + this.i[0] + Consistents.SPLIT_DOS + this.i[1] + ") anchor location = (" + this.j[0] + Consistents.SPLIT_DOS + this.j[1] + ") final offset = (" + i2 + Consistents.SPLIT_DOS + i3 + ") use window barrier = " + this.Q + " center align = " + this.R + " mApplicationWindow [left " + this.a.left + " top " + this.a.top + " right " + this.a.right + " bottom " + this.a.bottom + "]");
        }
        O(view, i2, i3, view2);
        if (view.getRootWindowInsets() != null) {
            this.T = view.getRootWindowInsets().getDisplayCutout();
        }
        this.c.e();
        y(view, i2, i3);
        B(view.getRootView());
    }

    public final void O(View view, int i2, int i3, View view2) {
        D(view, this.e);
        if (i2 != Integer.MIN_VALUE && i3 != Integer.MIN_VALUE) {
            Rect rect = this.e;
            int i4 = rect.left;
            int i5 = rect.top;
            rect.set(i4 + i2, i5 + i3, i4 + i2, i5 + i3);
        }
        Rect rect2 = this.d;
        int[] iArr = this.i;
        rect2.offset(-iArr[0], -iArr[1]);
        Rect rect3 = this.d;
        rect3.bottom = Math.min(rect3.bottom, this.a.bottom);
        ResponsiveUIModel responsiveUIModel = this.F;
        if (responsiveUIModel == null) {
            ResponsiveUIModel responsiveUIModel2 = new ResponsiveUIModel(view.getContext(), Math.abs(this.a.width()), Math.abs(this.a.height()));
            this.F = responsiveUIModel2;
            responsiveUIModel2.chooseMargin(MarginType.MARGIN_SMALL);
        } else {
            responsiveUIModel.rebuild(Math.abs(this.a.width()), Math.abs(this.a.height()));
        }
        if (view.getRootView().isAttachedToWindow()) {
            return;
        }
        Log.d("PopupMenuLocateHelper", "Detected an unattached anchor, could be a dummy anchor");
        this.S = true;
    }

    public void P(boolean z) {
        this.b.l = z;
    }

    public final void Q(View view) {
        view.getGlobalVisibleRect(this.g);
    }

    public final void R() {
        this.r = new m();
    }

    public final void S() {
        this.s = new n();
    }

    public final void T() {
        this.w = new a();
    }

    public final void U() {
        this.x = new b();
    }

    public final void V() {
        this.y = new lre() { // from class: com.oplus.aiunit.vision.nre
            @Override // com.oplus.aiunit.vision.lre
            public final void a(mre mreVar) {
                ore.a(this.i, mreVar);
            }
        };
    }

    public final void W() {
        this.u = new c();
    }

    public final void X() {
        this.v = new d();
    }

    public final void Y() {
        this.z = new e();
    }

    public final void Z() {
        d0();
        f0();
        g0();
        h0();
        c0();
        e0();
        R();
        S();
        b0();
        W();
        X();
        V();
        Y();
        a0();
        T();
        U();
    }

    public final void a0() {
        this.A = new f();
    }

    public final void b0() {
        this.t = new o();
    }

    public final void c0() {
        this.p = new l();
    }

    public final void d0() {
        this.l = new g();
    }

    public final void e0() {
        this.q = new k();
    }

    public final void f0() {
        this.m = new h();
    }

    public final void g0() {
        this.n = new i();
    }

    public final void h0() {
        this.o = new j();
    }

    public boolean x(View view, int i2, int i3, View view2) {
        boolean z = true;
        if (view == null) {
            sd2.c("PopupMenuLocateHelper", "Anchor is null!");
            return true;
        }
        if (view2 == null) {
            view2 = view.getRootView();
        }
        view2.getWindowVisibleDisplayFrame(this.h);
        if (this.h.width() == this.d.width() && this.h.height() == this.d.height()) {
            z = false;
        } else {
            sd2.g("PopupMenuLocateHelper", "Visible bounds changed!");
        }
        sd2.a("PopupMenuLocateHelper", " old content visible bounds = " + this.d + " new content visible bounds = " + this.h);
        this.d.set(this.h);
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(View view, int i2, int i3) {
        this.b.i();
        this.c.a(this.l, this.b);
        if (!this.S && this.Q) {
            this.c.a(this.m, this.b).a(this.o, this.b).a(this.n, this.b).a(this.p, this.b).a(this.q, this.b);
        }
        if (view instanceof kre) {
            kre kreVar = (kre) view;
            if (kreVar.getType() == 1) {
                this.c.a(kreVar, this.b);
                return;
            }
        }
        if (i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE) {
            this.c.a(this.s, this.b);
        } else {
            this.c.a(this.r, this.b);
        }
    }

    public final void z() {
        if (this.R) {
            this.c.a(this.w, this.b).a(this.x, this.b);
        } else {
            this.c.a(this.u, this.b).a(this.v, this.b);
        }
        this.c.a(this.y, this.b);
    }

    public static class p implements kre {
        public boolean i;

        public p() {
            this.i = true;
        }

        @Override // com.oplus.aiunit.vision.kre
        public boolean getPopupMenuRuleEnabled() {
            return this.i;
        }

        public /* synthetic */ p(g gVar) {
            this();
        }
    }
}
