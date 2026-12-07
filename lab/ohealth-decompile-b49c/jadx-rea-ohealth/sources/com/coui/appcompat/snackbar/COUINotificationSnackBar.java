package com.coui.appcompat.snackbar;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.snackbar.COUINotificationSnackBar;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.o8i;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusOutline;
import com.support.appcompat.R$attr;
import com.support.snackbar.R$color;
import com.support.snackbar.R$dimen;
import com.support.snackbar.R$drawable;
import com.support.snackbar.R$id;
import com.support.snackbar.R$layout;
import com.support.snackbar.R$styleable;

/* loaded from: classes9.dex */
public class COUINotificationSnackBar extends COUISnackBar {
    public static final PathInterpolator B0 = new yd2();
    public boolean A0;
    public ImageView g0;
    public ImageView h0;
    public COUIButton i0;
    public TextView j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public int o0;
    public int p0;
    public int q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f98r0;
    public int s0;
    public int t0;
    public int u0;
    public Drawable v0;
    public View.OnClickListener w0;
    public View.OnClickListener x0;
    public com.coui.appcompat.animation.dynamicanimation.b y0;
    public com.coui.appcompat.animation.dynamicanimation.b z0;

    public class a extends ViewOutlineProvider {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (!COUINotificationSnackBar.this.A0) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), zb2.c(this.a, R$attr.couiRoundCornerL));
            } else {
                new OplusOutline(outline).setSmoothRoundRect(0, 0, view.getWidth(), view.getHeight(), zb2.c(this.a, R$attr.couiRoundCornerLRadius), zb2.e(this.a, R$attr.couiRoundCornerLWeight));
            }
        }
    }

    public class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUINotificationSnackBar.this.j();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public COUINotificationSnackBar(Context context) {
        super(context);
    }

    public static /* synthetic */ void A(COUINotificationSnackBar cOUINotificationSnackBar, View view) {
        View.OnClickListener onClickListener = cOUINotificationSnackBar.w0;
        if (onClickListener != null) {
            onClickListener.onClick(cOUINotificationSnackBar.i0);
        }
    }

    public static /* synthetic */ void B(COUINotificationSnackBar cOUINotificationSnackBar, View view) {
        View.OnClickListener onClickListener = cOUINotificationSnackBar.x0;
        if (onClickListener != null) {
            onClickListener.onClick(cOUINotificationSnackBar.g0);
        }
        cOUINotificationSnackBar.j();
    }

    private void setButtonText(String str) {
        if (this.i0 == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.i0.setText(str);
        this.i0.setVisibility(0);
    }

    public final boolean D() {
        return Math.abs(getTranslationX()) > ((float) (getMeasuredWidth() / 8));
    }

    public final boolean E() {
        float translationY = getTranslationY();
        return Math.abs(translationY) > ((float) (getMeasuredWidth() / 8)) && translationY > 0.0f;
    }

    public final ObjectAnimator F(View view, float f, Property<View, Float> property) {
        return ObjectAnimator.ofFloat(view, property, f);
    }

    public final com.coui.appcompat.animation.dynamicanimation.b G(View view, float f, COUIDynamicAnimation.ViewProperty viewProperty) {
        com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(view, viewProperty, f);
        bVar.A().i(0.0f);
        bVar.A().l(0.35f);
        return bVar;
    }

    public final Animator H(View view, float f, int i, Property<View, Float> property) {
        ObjectAnimator objectAnimatorF = F(view, f, property);
        objectAnimatorF.addListener(new b());
        objectAnimatorF.setDuration(i);
        objectAnimatorF.setInterpolator(B0);
        return objectAnimatorF;
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void I() throws Resources.NotFoundException {
        this.u0 = getContext().getResources().getDisplayMetrics().widthPixels;
        this.k0 = getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_icon_width);
        this.n0 = getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_horizontal_icon_width);
        this.o0 = getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_horizontal_icon_height);
        this.l0 = getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_vertical_icon_width);
        this.m0 = getContext().getResources().getDimensionPixelSize(R$dimen.coui_notification_snack_bar_vertical_icon_height);
        Drawable drawable = getContext().getResources().getDrawable(R$drawable.coui_menu_ic_cancel_normal, getContext().getTheme());
        this.v0 = drawable;
        drawable.setColorFilter(zb2.b(getContext(), R$attr.couiColorLabelTertiary, 0), PorterDuff.Mode.SRC_IN);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void J() {
        ImageView imageView = this.g0;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ae2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    COUINotificationSnackBar.B(this.i, view);
                }
            });
        }
        COUIButton cOUIButton = this.i0;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.be2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    COUINotificationSnackBar.A(this.i, view);
                }
            });
        }
    }

    public final void K() {
        float translationX = getTranslationX();
        int measuredWidth = ((this.u0 - getMeasuredWidth()) / 2) + getMeasuredWidth();
        float f = measuredWidth;
        int iAbs = (int) ((f - Math.abs(translationX)) / 1.75f);
        if (translationX < 0.0f) {
            f = -measuredWidth;
        }
        ((ObjectAnimator) H(this, f, iAbs, View.TRANSLATION_X)).start();
    }

    public final void L() {
        float bottom = getBottom() + getMeasuredHeight();
        ((ObjectAnimator) H(this, bottom, (int) (bottom / 1.75f), View.TRANSLATION_Y)).start();
    }

    public final void M() {
        if (this.y0 == null) {
            this.y0 = G(this, 0.0f, COUIDynamicAnimation.s);
        }
        this.y0.u();
    }

    public final void N() {
        if (this.z0 == null) {
            this.z0 = G(this, 0.0f, COUIDynamicAnimation.t);
        }
        this.z0.u();
    }

    public COUIButton getNotificationButton() {
        return this.i0;
    }

    public ViewGroup getSnackBarLayout() {
        return this.t;
    }

    public TextView getSubContentView() {
        return this.j0;
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar
    @SuppressLint({"LongLogTag"})
    public void o(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        I();
        View viewInflate = View.inflate(context, R$layout.coui_notification_snack_bar_item, this);
        this.x = viewInflate;
        this.t = (ViewGroup) viewInflate.findViewById(R$id.snack_bar);
        this.u = (TextView) this.x.findViewById(R$id.tv_snack_bar_content);
        this.v = (TextView) this.x.findViewById(R$id.tv_snack_bar_action);
        this.w = (ImageView) this.x.findViewById(R$id.iv_snack_bar_icon);
        this.g0 = (ImageView) this.x.findViewById(R$id.iv_notification_snack_bar_close);
        this.i0 = (COUIButton) this.x.findViewById(R$id.bt_notification_snack_bar);
        this.h0 = (ImageView) this.x.findViewById(R$id.iv_notification_snack_bar_icon);
        this.j0 = (TextView) this.x.findViewById(R$id.tv_snack_bar_sub_content);
        COUISnackBar.f0 = new ViewGroup.MarginLayoutParams(context, attributeSet).bottomMargin;
        setVisibility(8);
        this.D = new COUISnackBar.e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISnackBar, 0, 0);
        try {
            try {
                int i = R$styleable.COUISnackBar_defaultSnackBarContentText;
                if (typedArrayObtainStyledAttributes.getString(i) != null) {
                    setContentText(typedArrayObtainStyledAttributes.getString(i));
                    setDuration(typedArrayObtainStyledAttributes.getInt(R$styleable.COUISnackBar_snackBarDisappearTime, 0));
                }
            } catch (Exception e) {
                Log.e("COUINotificationSnackBar", "Failure setting COUINotificationSnackBar " + e.getMessage());
            }
            this.A0 = d6h.f();
            a aVar = new a(context);
            J();
            this.t.setOutlineProvider(aVar);
            this.t.setClipToOutline(true);
            o8i.g(this.t, 2, zb2.c(context, R$attr.couiRoundCornerL), context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_four), getContext().getResources().getColor(R$color.coui_snack_bar_background_shadow_color));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int rawY = (int) motionEvent.getRawY();
        int rawX = (int) motionEvent.getRawX();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.s0 = rawX;
            this.t0 = rawY;
            return false;
        }
        if (action != 2) {
            return false;
        }
        this.q0 = rawX;
        this.f98r0 = rawY;
        if (Math.abs(rawX - this.s0) <= 0 && Math.abs(this.f98r0 - this.t0) <= 0) {
            return false;
        }
        this.p0 = -1;
        return true;
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        this.H = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    @Override // com.coui.appcompat.snackbar.COUISnackBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int i = rawX - this.q0;
        int i2 = rawY - this.f98r0;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.p0 = -1;
        } else if (action != 1) {
            if (action == 2) {
                if (this.p0 == -1 && (i != 0 || i2 != 0)) {
                    this.p0 = Math.abs(i) > Math.abs(i2) ? 1 : 2;
                }
                int i3 = this.p0;
                if (i3 != -1) {
                    if (i3 == 1) {
                        setTranslationX(getTranslationX() + i);
                    } else {
                        float translationY = getTranslationY() + i2;
                        int measuredWidth = getMeasuredWidth() / 8;
                        if (translationY < 0.0f) {
                            translationY = Math.max(-measuredWidth, translationY);
                        }
                        setTranslationY(translationY);
                    }
                }
            } else if (action == 3) {
                if (this.p0 == 1) {
                    if (D()) {
                        K();
                    } else {
                        M();
                    }
                } else if (E()) {
                    L();
                } else {
                    N();
                }
            }
        }
        this.q0 = rawX;
        this.f98r0 = rawY;
        return super.onTouchEvent(motionEvent);
    }

    public void setButtonClickListener(View.OnClickListener onClickListener) {
        this.w0 = onClickListener;
    }

    public void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        this.x0 = onClickListener;
    }

    public void setSubContent(String str) {
        if (this.j0 == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.j0.setText(str);
        this.j0.setVisibility(0);
    }

    public COUINotificationSnackBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
