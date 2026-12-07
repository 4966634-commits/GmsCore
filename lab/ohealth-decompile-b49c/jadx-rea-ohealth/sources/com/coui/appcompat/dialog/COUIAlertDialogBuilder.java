package com.coui.appcompat.dialog;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxScrollView;
import com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.kh0;
import com.oplus.aiunit.vision.nd2;
import com.oplus.aiunit.vision.otl;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.u92;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.x53;
import com.oplus.aiunit.vision.y92;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;
import com.support.dialog.R$style;
import com.support.dialog.R$styleable;

/* loaded from: classes9.dex */
public class COUIAlertDialogBuilder extends AlertDialog.Builder {
    public static final int W = R.attr.alertDialogStyle;
    public static final int X = R$style.AlertDialogBuildStyle;
    public static final int Y = R$style.Animation_COUI_Dialog_Alpha;
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public Configuration H;
    public boolean I;
    public int J;
    public boolean K;
    public Drawable L;
    public String M;
    public CharSequence N;
    public int O;
    public int Q;
    public boolean R;
    public u92 S;
    public boolean T;
    public int U;
    public ComponentCallbacks V;
    public AlertDialog a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public CharSequence[] h;
    public CharSequence[] i;
    public DialogInterface.OnClickListener j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public nd2 p;
    public boolean q;
    public View r;
    public int s;
    public x53 t;
    public boolean u;
    public View v;
    public int[] w;
    public Point x;
    public Point y;
    public int z;

    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        @RequiresApi(api = 29)
        public void onViewAttachedToWindow(View view) {
            COUIAlertDialogBuilder.this.E();
            try {
                COUIAlertDialogBuilder.this.D(view);
            } catch (Exception e) {
                Log.e("COUIAlertDialogBuilder", "operateBlur error message:" + e.getMessage());
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            COUIAlertDialogBuilder.this.F();
            COUIAlertDialogBuilder.this.S.j();
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class b implements COUIMaxHeightNestedScrollView.b {
        public final /* synthetic */ ViewGroup a;

        public b(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        @Override // com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView.b
        public void onChange() {
            this.a.setPadding(0, COUIAlertDialogBuilder.this.getContext().getResources().getDimensionPixelOffset(R$dimen.bottom_dialog_scroll_padding_top), 0, COUIAlertDialogBuilder.this.getContext().getResources().getDimensionPixelOffset(R$dimen.bottom_dialog_scroll_padding_bottom));
        }
    }

    public class c implements View.OnTouchListener {
        public final /* synthetic */ COUIMaxHeightScrollView i;

        public c(COUIMaxHeightScrollView cOUIMaxHeightScrollView) {
            this.i = cOUIMaxHeightScrollView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return this.i.getHeight() < this.i.getMaxHeight();
        }
    }

    public class d implements ComponentCallbacks {
        public d() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NonNull Configuration configuration) throws Resources.NotFoundException {
            if (COUIAlertDialogBuilder.this.E) {
                COUIAlertDialogBuilder.this.H = configuration;
                COUIAlertDialogBuilder.this.j0(configuration);
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    }

    public static class e implements View.OnTouchListener {
        public final Dialog i;
        public final int j;

        public e(Dialog dialog) {
            this.i = dialog;
            this.j = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (view.findViewById(R$id.parentPanel) == null) {
                sd2.c("COUIAlertDialogBuilder", "parentPanel is null; Need to check whether the application has a layout that covers the coui's");
                return this.i.onTouchEvent(motionEvent);
            }
            if (new RectF(r0.getLeft() + r0.getPaddingLeft(), r0.getTop() + r0.getPaddingTop(), r0.getRight() - r0.getPaddingRight(), r0.getBottom() - r0.getPaddingBottom()).contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            if (motionEvent.getAction() == 1) {
                motionEventObtain.setAction(4);
            }
            view.performClick();
            boolean zOnTouchEvent = this.i.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            return zOnTouchEvent;
        }
    }

    public COUIAlertDialogBuilder(@NonNull Context context) {
        this(context, R$style.COUIAlertDialog_BottomWarning);
    }

    public static Context l0(@NonNull Context context, int i, int i2) {
        return new ContextThemeWrapper(new ContextThemeWrapper(context, i), i2);
    }

    public final boolean A(Configuration configuration) {
        return B(configuration) && this.G;
    }

    public final boolean B(Configuration configuration) {
        int iP = configuration.screenWidthDp;
        int iP2 = configuration.screenHeightDp;
        if (this.I) {
            iP = uxn.p(getContext(), uxn.n(getContext()));
            iP2 = uxn.p(getContext(), uxn.k(getContext()));
        }
        return COUIResponsiveUtils.isLargePadWindow(getContext(), iP, iP2);
    }

    public final boolean C(Configuration configuration) {
        if (this.A) {
            return true;
        }
        return !COUIResponsiveUtils.isSmallScreenDp(configuration.screenWidthDp);
    }

    public final void D(View view) {
        if (!view.isHardwareAccelerated()) {
            sd2.c("COUIAlertDialogBuilder", "Hardware accelerate is disabled! Set background blur failed.");
            return;
        }
        if (this.S.x()) {
            View viewFindViewById = this.a.getWindow().findViewById(R$id.rootView);
            View viewFindViewById2 = this.a.getWindow().findViewById(R$id.parentPanel);
            this.S.t(viewFindViewById);
            this.S.r(view);
            if (viewFindViewById2 instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) viewFindViewById2).setBlurBackgroundWindow(this.S.x());
            } else {
                sd2.c("COUIAlertDialogBuilder", "operateBlur: parentPanel is not COUIAlertDialogMaxLinearLayout");
            }
            int i = R$attr.couiRoundCornerXXLWeight;
            if (this.n) {
                i = R$attr.couiRoundCornerMWeight;
            }
            if (d6h.e()) {
                this.S.s(zb2.e(getContext(), i));
            }
            int i2 = R$attr.couiRoundCornerXXLRadius;
            if (this.n) {
                i2 = R$attr.couiRoundCornerMRadius;
            }
            float fC = zb2.c(getContext(), i2);
            if (this.C) {
                this.S.o(fC, fC, 0.0f, 0.0f);
            } else {
                this.S.n(fC);
            }
            this.S.e();
        }
    }

    public final void E() {
        getContext().registerComponentCallbacks(this.V);
    }

    public final void F() {
        if (this.V != null) {
            getContext().unregisterComponentCallbacks(this.V);
        }
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        this.m = listAdapter != null;
        if (listAdapter instanceof nd2) {
            this.p = (nd2) listAdapter;
        }
        super.setAdapter(listAdapter, onClickListener);
        return this;
    }

    public COUIAlertDialogBuilder H(boolean z) {
        I(z, uxn.a);
        return this;
    }

    public COUIAlertDialogBuilder I(boolean z, AnimLevel animLevel) {
        this.S.u(z, animLevel);
        return this;
    }

    public COUIAlertDialogBuilder J(Drawable drawable) {
        this.L = drawable;
        return this;
    }

    public final void K() {
        if (this.K) {
            if (this.L != null) {
                View viewFindViewById = this.a.findViewById(R$id.customImageview);
                if (viewFindViewById instanceof COUIRoundImageView) {
                    COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) viewFindViewById;
                    if (cOUIRoundImageView != null) {
                        cOUIRoundImageView.setImageDrawable(this.L);
                        cOUIRoundImageView.setVisibility(0);
                    }
                } else {
                    sd2.c("COUIAlertDialogBuilder", "customImageview is error; Need to check whether the application has a layout that covers the coui's");
                }
            }
            if (this.M != null) {
                View viewFindViewById2 = this.a.findViewById(R$id.customTitle);
                if (viewFindViewById2 instanceof TextView) {
                    TextView textView = (TextView) viewFindViewById2;
                    if (textView != null) {
                        textView.setText(this.M);
                        textView.setVisibility(0);
                    }
                } else {
                    sd2.c("COUIAlertDialogBuilder", "customTitle is error; Need to check whether the application has a layout that covers the coui's");
                }
            }
            if (this.N != null) {
                View viewFindViewById3 = this.a.findViewById(R$id.customMessage);
                if (!(viewFindViewById3 instanceof TextView)) {
                    sd2.c("COUIAlertDialogBuilder", "customMessage is error; Need to check whether the application has a layout that covers the coui's");
                    return;
                }
                TextView textView2 = (TextView) viewFindViewById3;
                if (textView2 != null) {
                    textView2.setText(this.N);
                    textView2.setVisibility(0);
                }
            }
        }
    }

    public COUIAlertDialogBuilder L(CharSequence charSequence) {
        this.N = charSequence;
        return this;
    }

    public COUIAlertDialogBuilder M(String str) {
        this.M = str;
        return this;
    }

    public void N(boolean z) {
        this.u = z;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setItems(int i, DialogInterface.OnClickListener onClickListener) {
        this.h = getContext().getResources().getTextArray(i);
        this.j = onClickListener;
        super.setItems(i, onClickListener);
        return this;
    }

    public COUIAlertDialogBuilder P(int i, DialogInterface.OnClickListener onClickListener, int[] iArr) {
        this.h = getContext().getResources().getTextArray(i);
        this.j = onClickListener;
        this.w = iArr;
        super.setItems(i, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        this.h = charSequenceArr;
        this.j = onClickListener;
        super.setItems(charSequenceArr, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setMessage(int i) {
        this.l = !TextUtils.isEmpty(getContext().getString(i));
        super.setMessage(i);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setMessage(CharSequence charSequence) {
        this.l = !TextUtils.isEmpty(charSequence);
        super.setMessage(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(i, onClickListener);
        N(true);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(charSequence, onClickListener);
        N(true);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
        super.setNeutralButton(i, onClickListener);
        N(true);
        return this;
    }

    public COUIAlertDialogBuilder W(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
        super.setNeutralButton(i, onClickListener);
        N(true);
        if (z) {
            this.J = android.R.id.button3;
        }
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setNeutralButton(charSequence, onClickListener);
        N(true);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(i, onClickListener);
        N(true);
        return this;
    }

    public COUIAlertDialogBuilder Z(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
        super.setPositiveButton(i, onClickListener);
        N(true);
        if (z) {
            this.J = android.R.id.button1;
        }
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(charSequence, onClickListener);
        N(true);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setSingleChoiceItems(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        this.m = listAdapter != null;
        super.setSingleChoiceItems(listAdapter, i, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setTitle(int i) {
        this.k = !TextUtils.isEmpty(getContext().getString(i));
        super.setTitle(i);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    public AlertDialog create() {
        r();
        k();
        AlertDialog alertDialogCreate = super.create();
        this.a = alertDialogCreate;
        y(alertDialogCreate.getWindow());
        return this.a;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public COUIAlertDialogBuilder setTitle(CharSequence charSequence) {
        this.k = !TextUtils.isEmpty(charSequence);
        super.setTitle(charSequence);
        return this;
    }

    public final void e0(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            layoutParams.height = 0;
            ((LinearLayout.LayoutParams) layoutParams).weight = i;
            view.setLayoutParams(layoutParams);
        }
    }

    public COUIAlertDialogBuilder f0(int i) {
        this.b = i;
        return this;
    }

    @NonNull
    public AlertDialog g(View view, int i, int i2) {
        return i(view, i, i2, 0, 0);
    }

    public final void g0(@NonNull Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        int i = this.s;
        if (i > 0) {
            attributes.type = i;
        }
        window.setAttributes(attributes);
    }

    @NonNull
    public AlertDialog h(View view, Point point) {
        return g(view, point.x, point.y);
    }

    public final void h0(@NonNull Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = z() ? -2 : Math.min(uxn.m(getContext()), this.d);
        window.setAttributes(attributes);
    }

    @NonNull
    public AlertDialog i(View view, int i, int i2, int i3, int i4) {
        if (C(getContext().getResources().getConfiguration())) {
            this.v = view;
            if (i != 0 || i2 != 0) {
                Point point = new Point();
                this.x = point;
                point.set(i, i2);
            }
            if (i3 != 0 || i4 != 0) {
                Point point2 = new Point();
                this.y = point2;
                point2.set(i3, i4);
            }
        }
        return create();
    }

    public final void i0(Configuration configuration) {
        if (A(configuration)) {
            this.F = true;
            this.a.getWindow().setGravity(17);
            this.a.getWindow().setWindowAnimations(Y);
        } else {
            this.F = false;
            this.a.getWindow().setGravity(this.b);
            this.a.getWindow().setWindowAnimations(this.c);
        }
    }

    public final void j(AlertDialog alertDialog) {
        View viewFindViewById = alertDialog.findViewById(R$id.alert_title_scroll_view);
        if (!(viewFindViewById instanceof COUIMaxHeightScrollView)) {
            sd2.c("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
        } else {
            COUIMaxHeightScrollView cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) viewFindViewById;
            cOUIMaxHeightScrollView.setOnTouchListener(new c(cOUIMaxHeightScrollView));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j0(Configuration configuration) throws Resources.NotFoundException {
        AlertDialog alertDialog = this.a;
        if (alertDialog != null) {
            int i = this.O;
            int i2 = configuration.screenWidthDp;
            if (i == i2 || i2 != alertDialog.getContext().getResources().getConfiguration().screenWidthDp) {
                int i3 = this.Q;
                int i4 = configuration.screenHeightDp;
                if (i3 != i4 && i4 == this.a.getContext().getResources().getConfiguration().screenHeightDp) {
                    if (this.k) {
                        View viewFindViewById = this.a.findViewById(R$id.alert_title_scroll_view);
                        if (viewFindViewById instanceof COUIMaxHeightScrollView) {
                            ((COUIMaxHeightScrollView) viewFindViewById).setMaxHeight(getContext().getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_title_scroll_max_height));
                        } else {
                            sd2.c("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
                        }
                    }
                    if (this.l) {
                        View viewFindViewById2 = this.a.findViewById(R$id.scrollView);
                        if (viewFindViewById2 instanceof COUIMaxHeightNestedScrollView) {
                            ((COUIMaxHeightNestedScrollView) viewFindViewById2).setMaxHeight(getContext().getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_content_max_height));
                        } else {
                            sd2.c("COUIAlertDialogBuilder", "scrollView is error; Need to check whether the application has a layout that covers the coui's");
                        }
                    }
                }
            }
            this.O = configuration.screenWidthDp;
            this.Q = configuration.screenHeightDp;
            if (!z()) {
                if (this.F != A(configuration)) {
                    i0(configuration);
                }
                h0(this.a.getWindow());
                return;
            }
            this.x = null;
            this.v = null;
            if (this.r != null) {
                View viewFindViewById3 = this.a.getWindow().findViewById(R$id.custom);
                if (viewFindViewById3 instanceof FrameLayout) {
                    ((FrameLayout) viewFindViewById3).removeView(this.r);
                } else {
                    sd2.c("COUIAlertDialogBuilder", "custom is error; Need to check whether the application has a layout that covers the coui's");
                }
            }
            this.a.dismiss();
            show();
        }
    }

    public void k() {
        CharSequence[] charSequenceArr;
        nd2 nd2Var = this.p;
        if (nd2Var != null) {
            nd2Var.f((this.k || this.l) ? false : true);
            this.p.e((this.q || this.u) ? false : true);
        }
        x53 x53Var = this.t;
        if (x53Var != null) {
            x53Var.o((this.k || this.l) ? false : true);
            this.t.n((this.q || this.u) ? false : true);
        }
        if (this.m || (charSequenceArr = this.h) == null || charSequenceArr.length <= 0) {
            return;
        }
        setAdapter(new otl(getContext(), (this.k || this.l) ? false : true, (this.q || this.u) ? false : true, this.h, this.i, this.w), this.j);
    }

    public void k0() throws Resources.NotFoundException {
        AlertDialog alertDialog = this.a;
        if (alertDialog == null) {
            return;
        }
        w(alertDialog.getWindow());
        u();
        s(this.a.getWindow());
        t(this.a.getWindow());
        q(this.a.getWindow());
        p(this.a.getWindow());
        v(this.a.getWindow());
        K();
        n();
        h0(this.a.getWindow());
    }

    public final void l() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIAlertDialogBuilder, W, X);
        this.b = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIAlertDialogBuilder_android_gravity, 17);
        this.c = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIAlertDialogBuilder_windowAnimStyle, Y);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIAlertDialogBuilder_contentMaxWidth, 0);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIAlertDialogBuilder_contentMaxHeight, 0);
        this.f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIAlertDialogBuilder_customContentLayout, 0);
        this.g = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isNeedToAdaptMessageAndList, false);
        this.C = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isTinyDialog, false);
        this.n = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_hasLoading, false);
        this.o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isAssignMentLayout, false);
        this.G = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isForceCenterStyleInLargeScreen, false);
        this.K = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isCustomStyle, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void m(@NonNull Context context) {
        u92 u92Var = new u92(context);
        this.S = u92Var;
        u92Var.q(uxn.a(zb2.h(getContext(), R$color.coui_dialog_list_mix_blur_light)));
        this.S.p(uxn.a(zb2.h(getContext(), R$color.coui_dialog_list_mix_blur_dark)));
        this.S.l(uxn.a(zb2.h(getContext(), R$color.coui_dialog_list_blend_blur_light)));
        this.S.k(uxn.a(zb2.h(getContext(), R$color.coui_dialog_list_blend_blur_dark)));
    }

    public final void n() {
        this.a.getWindow().getDecorView().addOnAttachStateChangeListener(new a());
    }

    public final void o(View view) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = -1;
        view.setLayoutParams(layoutParams);
    }

    public final void p(@NonNull Window window) {
        if (this.e <= 0) {
            return;
        }
        View viewFindViewById = window.findViewById(R$id.parentPanel);
        if (viewFindViewById instanceof COUIAlertDialogMaxLinearLayout) {
            ((COUIAlertDialogMaxLinearLayout) viewFindViewById).setMaxHeight(this.e);
        } else if (viewFindViewById instanceof COUIAlertDialogMaxScrollView) {
            ((COUIAlertDialogMaxScrollView) viewFindViewById).setMaxHeight(this.e);
        } else {
            sd2.c("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
        }
    }

    public final void q(@NonNull Window window) {
        if (this.d <= 0) {
            return;
        }
        View viewFindViewById = window.findViewById(R$id.parentPanel);
        if (viewFindViewById instanceof COUIAlertDialogMaxLinearLayout) {
            ((COUIAlertDialogMaxLinearLayout) viewFindViewById).setMaxWidth(this.d);
        } else if (viewFindViewById instanceof COUIAlertDialogMaxScrollView) {
            ((COUIAlertDialogMaxScrollView) viewFindViewById).setMaxWidth(this.d);
        } else {
            sd2.c("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
        }
    }

    public final void r() {
        int i;
        if (this.q || (i = this.f) == 0) {
            return;
        }
        setView(i);
    }

    public final void s(@NonNull Window window) {
        if (this.q) {
            View viewFindViewById = window.findViewById(R$id.customPanel);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            View viewFindViewById2 = window.findViewById(R$id.custom);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            if (this.n || this.l) {
                return;
            }
            viewFindViewById2.setPaddingRelative(viewFindViewById2.getPaddingStart(), !this.k ? getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_builder_customstyle_padding_top_withouttitle) : !this.o ? getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_customer_layout_imageview_margin_top) : 0, viewFindViewById2.getPaddingEnd(), this.o ? getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_customer_layout_imageview_margin_bottom) : 0);
        }
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog.Builder setView(int i) {
        this.q = true;
        return super.setView(i);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog show() throws Resources.NotFoundException {
        AlertDialog alertDialogShow = super.show();
        j(alertDialogShow);
        k0();
        return alertDialogShow;
    }

    public final void t(@NonNull Window window) {
        View viewFindViewById = window.findViewById(R$id.listPanel);
        if (!(viewFindViewById instanceof ViewGroup)) {
            sd2.c("COUIAlertDialogBuilder", "listPanel is error; Need to check whether the application has a layout that covers the coui's");
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        AlertDialog alertDialog = this.a;
        ListView listView = alertDialog != null ? alertDialog.getListView() : null;
        if (listView != null) {
            listView.setScrollIndicators(0);
        }
        boolean z = (viewGroup == null || listView == null) ? false : true;
        if (z) {
            if (listView.getParent() != null && (listView.getParent() instanceof ViewGroup)) {
                ((ViewGroup) listView.getParent()).removeView(listView);
            }
            viewGroup.addView(listView, new ViewGroup.LayoutParams(-1, -1));
        }
        ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R$id.scrollView);
        if (viewGroup2 != null) {
            viewGroup2.setScrollIndicators(0);
            if (this.g && z) {
                e0(viewGroup2, 1);
                e0(viewGroup, 1);
            }
            if (!(viewGroup2 instanceof COUIMaxHeightNestedScrollView)) {
                sd2.c("COUIAlertDialogBuilder", "scrollView isn't instanceof COUIMaxHeightNestedScrollView; Need to check whether the application has a layout that covers the coui's");
                return;
            }
            boolean zC = kh0.c(getContext());
            if (this.m && !zC) {
                ((COUIMaxHeightNestedScrollView) viewGroup2).setMaxHeight(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_builder_content_max_height_with_adapter));
            }
            if (window.getAttributes().gravity == 80 && this.l) {
                if (this.n || this.C) {
                    ((COUIMaxHeightNestedScrollView) viewGroup2).setConfigChangeListener(new b(viewGroup2));
                }
            }
        }
    }

    public final void u() throws Resources.NotFoundException {
        AlertDialog alertDialog = this.a;
        if (alertDialog == null) {
            return;
        }
        int i = R$id.scrollView;
        View viewFindViewById = alertDialog.findViewById(i);
        View viewFindViewById2 = this.a.getWindow().findViewById(R$id.parentPanel);
        if (!(viewFindViewById2 instanceof COUIAlertDialogMaxLinearLayout)) {
            sd2.c("COUIAlertDialogBuilder", "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            return;
        }
        COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) viewFindViewById2;
        cOUIAlertDialogMaxLinearLayout.setHasLoading(this.n);
        cOUIAlertDialogMaxLinearLayout.setIsTiny(this.C);
        cOUIAlertDialogMaxLinearLayout.setSupportDynamicMarginTop(this.T);
        if (this.v != null) {
            this.U = 0;
        }
        cOUIAlertDialogMaxLinearLayout.setCustomDialogPaddingBottom(this.U);
        if (!this.C && !this.n && this.l && viewFindViewById != null) {
            if (this.k && this.o) {
                viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment));
            }
            if (!this.C && !this.o) {
                cOUIAlertDialogMaxLinearLayout.setNeedSetPaddingLayoutId(i);
            }
        }
        cOUIAlertDialogMaxLinearLayout.setHasMessageMerge(this.R);
    }

    public final void v(@NonNull Window window) {
        View viewFindViewById = window.findViewById(R$id.buttonPanel);
        CharSequence[] charSequenceArr = this.h;
        boolean z = this.k || this.l || this.q || this.m || (charSequenceArr != null && charSequenceArr.length > 0);
        if (this.C) {
            if (viewFindViewById == null || z) {
                return;
            }
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tiny_dialog_btn_bar_padding_vertical), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
            return;
        }
        if (!(viewFindViewById instanceof COUIButtonBarLayout)) {
            sd2.c("COUIAlertDialogBuilder", "buttonPanel is error; Need to check whether the application has a layout that covers the coui's");
            return;
        }
        COUIButtonBarLayout cOUIButtonBarLayout = (COUIButtonBarLayout) viewFindViewById;
        cOUIButtonBarLayout.setRecommendButtonId(this.J);
        cOUIButtonBarLayout.setDynamicLayout(this.B);
        cOUIButtonBarLayout.setShowDividerWhenHasItems(this.h != null);
    }

    public final void w(@NonNull Window window) {
        if (this.C || this.n) {
            return;
        }
        View viewFindViewById = window.findViewById(R$id.title_template);
        if (viewFindViewById == null || !(viewFindViewById instanceof LinearLayout)) {
            sd2.c("COUIAlertDialogBuilder", "title_template is error; Need to check whether the application has a layout that covers the coui's");
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.topMargin = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_no_message_alert_dialog_title_margin_top);
        layoutParams.bottomMargin = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_no_message_alert_dialog_title_margin_bottom);
        viewFindViewById.setLayoutParams(layoutParams);
        x(window, window.findViewById(R$id.alert_title_scroll_view));
        o(window.findViewById(R$id.alertTitle));
    }

    public final void x(@NonNull Window window, View view) {
        if (view == null || !(view instanceof COUIMaxHeightScrollView)) {
            sd2.c("COUIAlertDialogBuilder", "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
            return;
        }
        COUIMaxHeightScrollView cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) view;
        cOUIMaxHeightScrollView.setMinHeight((window.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_builder_title_scroll_min_height) - getContext().getResources().getDimensionPixelOffset(R$dimen.coui_no_message_alert_dialog_title_margin_top)) - getContext().getResources().getDimensionPixelOffset(R$dimen.coui_no_message_alert_dialog_title_margin_bottom));
        cOUIMaxHeightScrollView.setFillViewport(true);
        View viewFindViewById = window.findViewById(R$id.parentPanel);
        if (!(viewFindViewById instanceof COUIAlertDialogMaxLinearLayout)) {
            sd2.c("COUIAlertDialogBuilder", "parentPanelView is error; Need to check whether the application has a layout that covers the coui's");
            return;
        }
        COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) viewFindViewById;
        if (!this.l) {
            cOUIAlertDialogMaxLinearLayout.setNeedMinHeight(window.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_builder_parent_panel_min_height_normal));
        }
        cOUIAlertDialogMaxLinearLayout.setNeedReMeasureLayoutId(cOUIMaxHeightScrollView.getId());
    }

    public final void y(@NonNull Window window) {
        if (z()) {
            y92.c(window, this.v, this.x, this.y);
            window.getDecorView().setVisibility(4);
        } else {
            Configuration configuration = this.H;
            if (configuration == null) {
                configuration = window.getContext().getResources().getConfiguration();
            }
            i0(configuration);
        }
        window.getDecorView().setOnTouchListener(new e(this.a));
        g0(window);
        h0(window);
    }

    public final boolean z() {
        return (this.v == null && this.x == null) ? false : true;
    }

    public COUIAlertDialogBuilder(@NonNull Context context, int i) {
        super(new ContextThemeWrapper(context, i));
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = null;
        this.q = false;
        this.s = 0;
        this.t = null;
        this.u = false;
        this.v = null;
        this.x = null;
        this.y = null;
        this.z = -1;
        this.B = true;
        this.C = false;
        this.E = true;
        this.G = false;
        this.I = false;
        this.J = -1;
        this.K = false;
        this.R = false;
        this.T = false;
        this.V = new d();
        this.D = i;
        l();
        m(context);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog.Builder setView(View view) {
        this.q = true;
        this.r = view;
        return super.setView(view);
    }

    public COUIAlertDialogBuilder(@NonNull Context context, int i, int i2) {
        super(l0(context, i, i2));
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = null;
        this.q = false;
        this.s = 0;
        this.t = null;
        this.u = false;
        this.v = null;
        this.x = null;
        this.y = null;
        this.z = -1;
        this.B = true;
        this.C = false;
        this.E = true;
        this.G = false;
        this.I = false;
        this.J = -1;
        this.K = false;
        this.R = false;
        this.T = false;
        this.V = new d();
        l();
        m(context);
    }
}
