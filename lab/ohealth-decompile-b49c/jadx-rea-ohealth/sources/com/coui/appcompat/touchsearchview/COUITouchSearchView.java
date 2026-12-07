package com.coui.appcompat.touchsearchview;

import android.R;
import android.animation.Animator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.ViewUtils;
import androidx.camera.video.AudioStats;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.hdo;
import com.oplus.aiunit.vision.i92;
import com.oplus.aiunit.vision.jib;
import com.oplus.aiunit.vision.o8i;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.zb2;
import com.oplus.os.LinearmotorVibrator;
import com.support.appcompat.R$attr;
import com.support.poplist.R$style;
import com.support.touchsearchview.R$array;
import com.support.touchsearchview.R$color;
import com.support.touchsearchview.R$dimen;
import com.support.touchsearchview.R$drawable;
import com.support.touchsearchview.R$id;
import com.support.touchsearchview.R$integer;
import com.support.touchsearchview.R$layout;
import com.support.touchsearchview.R$string;
import com.support.touchsearchview.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class COUITouchSearchView extends View implements View.OnClickListener {
    public static final yd2 s1 = new yd2();
    public static final int[] t1;
    public static int[][][] u1;
    public static int[][] v1;
    public static int w1;
    public PopupWindow A;
    public ColorStateList A0;
    public int B;
    public ColorStateList B0;
    public int C;
    public ColorStateList C0;
    public int D;
    public int D0;
    public int E;
    public int E0;
    public int F;
    public int F0;
    public int G;
    public Typeface G0;
    public int H;
    public int H0;
    public int I;
    public int I0;
    public int J0;
    public int K0;
    public int L;
    public int L0;
    public int M;
    public int M0;
    public int N0;
    public TextPaint O0;
    public boolean P0;
    public int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public VelocityTracker S0;
    public Object T0;
    public int U0;
    public float V0;
    public int W;
    public boolean W0;
    public int X0;
    public int Y0;
    public ArrayList<i> Z0;
    public String a1;
    public ArrayList<g> b1;
    public boolean c1;
    public int d0;
    public int d1;
    public int e0;
    public ValueAnimator e1;
    public int f0;
    public ValueAnimator f1;
    public int g0;
    public float g1;
    public int h0;

    /* renamed from: h1, reason: collision with root package name */
    public float f103h1;
    public List<Integer> i;
    public int i0;
    public Runnable i1;
    public List<int[]> j;
    public int j0;
    public Handler j1;
    public Context k;
    public Rect k0;
    public int[] k1;
    public int l;
    public int l0;
    public int l1;
    public int m;
    public LinearLayout m0;
    public j m1;
    public int n;
    public ImageView n0;
    public int n1;
    public int o;
    public TextView o0;
    public boolean o1;
    public int p;
    public ScrollView p0;
    public AccessibilityManager.AccessibilityStateChangeListener p1;
    public Drawable q;
    public ViewGroup q0;
    public AccessibilityManager.TouchExplorationStateChangeListener q1;
    public k r;

    /* renamed from: r0, reason: collision with root package name */
    public LayoutInflater f104r0;
    public AccessibilityManager r1;
    public boolean s;
    public int s0;
    public boolean t;
    public int[] t0;
    public CharSequence u;
    public Drawable u0;
    public CharSequence v;
    public Drawable v0;
    public int w;
    public ArrayList<h> w0;
    public int x;
    public int x0;
    public int y;
    public boolean y0;
    public PopupWindow z;
    public ColorStateList z0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUITouchSearchView.this.r0();
            COUITouchSearchView.this.setPopupWindowAnimatorValues(true);
            COUITouchSearchView.this.f1.start();
        }
    }

    public class b implements Animator.AnimatorListener {
        public final /* synthetic */ ValueAnimator i;

        public b(ValueAnimator valueAnimator) {
            this.i = valueAnimator;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (((Float) this.i.getAnimatedValue("PROPERTY_FIRST_POPUP_ALPHA")).floatValue() <= 0.0f) {
                COUITouchSearchView.this.z.dismiss();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ View j;

        public c(boolean z, View view) {
            this.i = z;
            this.j = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if ((!this.i && COUITouchSearchView.this.g1 < 1.0f) || this.i) {
                COUITouchSearchView.this.g1 = ((Float) valueAnimator.getAnimatedValue("PROPERTY_FIRST_POPUP_ALPHA")).floatValue();
            }
            COUITouchSearchView.this.f103h1 = ((Float) valueAnimator.getAnimatedValue("PROPERTY_FIRST_POPUP_SCALE")).floatValue();
            this.j.setAlpha(COUITouchSearchView.this.g1);
            this.j.setScaleX(COUITouchSearchView.this.f103h1);
            this.j.setScaleY(COUITouchSearchView.this.f103h1);
        }
    }

    public class d implements AccessibilityManager.AccessibilityStateChangeListener {
        public d() {
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean z) {
            COUITouchSearchView cOUITouchSearchView = COUITouchSearchView.this;
            cOUITouchSearchView.o1 = i92.c(cOUITouchSearchView.getContext());
        }
    }

    public class e implements AccessibilityManager.TouchExplorationStateChangeListener {
        public e() {
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z) {
            COUITouchSearchView cOUITouchSearchView = COUITouchSearchView.this;
            cOUITouchSearchView.o1 = i92.c(cOUITouchSearchView.getContext());
        }
    }

    public class f implements View.OnApplyWindowInsetsListener {
        public f() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            uxn.q(COUITouchSearchView.this.z.getContentView(), false);
            for (ViewParent parent = COUITouchSearchView.this.z.getContentView().getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.setClipToOutline(false);
                viewGroup.setClipChildren(false);
                uxn.q((View) parent, false);
            }
            return windowInsets;
        }
    }

    public static class g {
        public String a;
        public boolean b;

        public String toString() {
            return "IndexIndicationKey{keyText='" + this.a + "', hasValue=" + this.b + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static class i {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;

        public i(int i, int i2, int i3, int i4, int i5) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
        }
    }

    public final class j extends ExploreByTouchHelper {
        public Rect i;

        public j(View view) {
            super(view);
            this.i = new Rect();
        }

        private Rect getBoundsForVirtualView(int i) {
            Rect rect = this.i;
            if (i < 0 || i > COUITouchSearchView.this.w0.size() - 1) {
                rect.left = 0;
                rect.top = 0;
                rect.right = COUITouchSearchView.this.getWidth();
                rect.bottom = COUITouchSearchView.this.getHeight();
                return rect;
            }
            h hVar = (h) COUITouchSearchView.this.w0.get(i);
            rect.left = hVar.a;
            rect.top = hVar.b;
            rect.right = COUITouchSearchView.this.getWidth();
            rect.bottom = hVar.d;
            return rect;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            if (COUITouchSearchView.this.b1.isEmpty() || COUITouchSearchView.this.w0.isEmpty()) {
                return -1;
            }
            return COUITouchSearchView.this.x0((int) f2);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            if (COUITouchSearchView.this.b1.isEmpty() || COUITouchSearchView.this.w0.isEmpty()) {
                return;
            }
            for (int i = 0; i < COUITouchSearchView.this.b1.size(); i++) {
                if (((g) COUITouchSearchView.this.b1.get(i)).b) {
                    list.add(Integer.valueOf(i));
                }
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper, androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            int i3 = 0;
            if (i2 != 16) {
                return false;
            }
            while (true) {
                if (i3 >= COUITouchSearchView.this.b1.size()) {
                    break;
                }
                g gVar = (g) COUITouchSearchView.this.b1.get(i3);
                if (gVar.b && i == i3) {
                    COUITouchSearchView.this.a0(COUITouchSearchView.this.O(gVar.a), true);
                    break;
                }
                i3++;
            }
            COUITouchSearchView.this.invalidate();
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (COUITouchSearchView.this.v == null || COUITouchSearchView.this.v.equals("")) {
                return;
            }
            accessibilityEvent.setContentDescription(COUITouchSearchView.this.getContext().getString(R$string.coui_touchsearch_description, COUITouchSearchView.this.v));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            String str;
            if (COUITouchSearchView.this.b1.isEmpty() || COUITouchSearchView.this.w0.isEmpty() || (str = ((g) COUITouchSearchView.this.b1.get(i)).a) == null || str.equals("")) {
                return;
            }
            accessibilityEvent.getText().add(str);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (i == -1) {
                return;
            }
            String str = ((g) COUITouchSearchView.this.b1.get(i)).a;
            if (COUITouchSearchView.this.P0) {
                int i2 = i;
                i = 0;
                while (true) {
                    if (i >= COUITouchSearchView.this.w0.size()) {
                        i = i2;
                        break;
                    }
                    h hVar = (h) COUITouchSearchView.this.w0.get(i);
                    if (hVar.f) {
                        Iterator<h> it = hVar.e.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else if (it.next().i.equals(str)) {
                                i2 = i;
                                break;
                            }
                        }
                    } else if (hVar.i.equals(str)) {
                        break;
                    }
                    i++;
                }
            }
            accessibilityNodeInfoCompat.setContentDescription(COUITouchSearchView.this.getContext().getString(R$string.coui_touchsearch_description, str));
            accessibilityNodeInfoCompat.setText(str);
            accessibilityNodeInfoCompat.setClassName(COUITouchSearchView.class.getName());
            accessibilityNodeInfoCompat.setBoundsInParent(getBoundsForVirtualView(i));
            accessibilityNodeInfoCompat.addAction(16);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onVirtualViewKeyboardFocusChanged(int i, boolean z) {
            super.onVirtualViewKeyboardFocusChanged(i, z);
        }
    }

    public interface k {
        default void m4(int i, int i2, int i3, CharSequence charSequence) {
        }

        void m8(CharSequence charSequence);

        void o1(CharSequence charSequence);
    }

    static {
        int[] iArr = {R.attr.state_window_focused, 1, R.attr.state_selected, 2, R.attr.state_focused, 4, R.attr.state_enabled, 8, R.attr.state_pressed, 16, R.attr.state_activated, 32, R.attr.state_accelerated, 64, R.attr.state_hovered, 128, R.attr.state_drag_can_accept, 256, R.attr.state_drag_hovered, 512};
        t1 = iArr;
        int length = R$styleable.ViewDrawableStates.length;
        w1 = length;
        int length2 = iArr.length / 2;
        if (length2 != length) {
            throw new IllegalStateException("VIEW_STATE_IDS array length does not match ViewDrawableStates style array");
        }
        int length3 = iArr.length;
        int[] iArr2 = new int[length3];
        for (int i2 = 0; i2 < w1; i2++) {
            int i3 = R$styleable.ViewDrawableStates[i2];
            int i4 = 0;
            while (true) {
                int[] iArr3 = t1;
                if (i4 < iArr3.length) {
                    if (iArr3[i4] == i3) {
                        int i5 = i2 * 2;
                        iArr2[i5] = i3;
                        iArr2[i5 + 1] = iArr3[i4 + 1];
                    }
                    i4 += 2;
                }
            }
        }
        int i6 = 1 << length2;
        u1 = new int[i6][][];
        v1 = new int[i6][];
        for (int i7 = 0; i7 < v1.length; i7++) {
            v1[i7] = new int[Integer.bitCount(i7)];
            int i8 = 0;
            for (int i9 = 0; i9 < length3; i9 += 2) {
                if ((iArr2[i9 + 1] & i7) != 0) {
                    v1[i7][i8] = iArr2[i9];
                    i8++;
                }
            }
        }
    }

    public COUITouchSearchView(Context context) {
        this(context, null);
    }

    private int getCharacterStartIndex() {
        return !this.y0 ? 1 : 0;
    }

    private int getDefaultLimitHeight() {
        if (this.Z0.isEmpty()) {
            return 0;
        }
        return this.Z0.get(0).d;
    }

    private void setItemRestore(int i2) {
        ColorStateList colorStateList;
        h hVar = this.w0.get(i2);
        n0(i2, false);
        j0(i2, hVar.a());
        if (!hVar.f || (colorStateList = this.C0) == null) {
            ColorStateList colorStateList2 = this.B0;
            if (colorStateList2 != null) {
                hVar.j.setColor(colorStateList2.getColorForState(H(i2), this.B0.getDefaultColor()));
            }
        } else {
            hVar.j.setColor(colorStateList.getColorForState(H(i2), this.C0.getDefaultColor()));
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPopupWindowAnimatorValues(boolean z) {
        if (z) {
            this.f1.setValues(PropertyValuesHolder.ofFloat("PROPERTY_FIRST_POPUP_ALPHA", this.g1, 0.0f), PropertyValuesHolder.ofFloat("PROPERTY_FIRST_POPUP_SCALE", this.f103h1, 0.8f));
        } else {
            this.e1.setValues(PropertyValuesHolder.ofFloat("PROPERTY_FIRST_POPUP_ALPHA", this.g1, 1.0f), PropertyValuesHolder.ofFloat("PROPERTY_FIRST_POPUP_SCALE", this.f103h1, 1.0f));
        }
    }

    public void A() {
        int i2 = this.x0;
        if (-1 != i2 && this.s0 != i2 && i2 < this.w0.size()) {
            setItemRestore(this.x0);
        }
        int size = this.w0.size();
        int i3 = this.s0;
        if (i3 > -1 && i3 < size) {
            setItemRestore(i3);
        }
        this.x0 = -1;
        if (this.z.isShowing()) {
            r0();
            this.z.dismiss();
        }
        if (this.A.isShowing()) {
            this.A.dismiss();
        }
    }

    public final void B(int i2, MotionEvent motionEvent) {
        if (i2 == 0) {
            W();
            this.S0.addMovement(motionEvent);
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Z();
                this.S0.addMovement(motionEvent);
                return;
            } else if (i2 != 3) {
                return;
            }
        }
        h0();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean C(MotionEvent motionEvent) {
        if (motionEvent.getPointerId(motionEvent.getActionIndex()) > 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                D();
            } else if (action != 2) {
                if (action != 3) {
                    if (action == 6) {
                        e0(motionEvent);
                        sd2.a("COUITouchSearchView", "onTouchEvent --- pointer up --- mActivePointerId = " + this.j0);
                    }
                }
            }
            return true;
        }
        this.j0 = motionEvent.getPointerId(0);
        this.j1.removeCallbacks(this.i1);
        r0();
        l0();
        getLocationInWindow(this.k1);
        v0();
        int iFindPointerIndex = motionEvent.findPointerIndex(this.j0);
        if (iFindPointerIndex == -1) {
            sd2.c("COUITouchSearchView", "Invalid pointerId=" + this.j0 + " in dealWithTouchEvent ACTION_DOWN");
            return false;
        }
        a0((int) motionEvent.getY(iFindPointerIndex), false);
        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.j0);
        if (iFindPointerIndex2 != -1) {
            a0((int) motionEvent.getY(iFindPointerIndex2), true);
        }
        return true;
    }

    public final void D() {
        this.j0 = -1;
        this.v = "";
        if (!this.A.isShowing()) {
            p0();
        }
        this.o1 = false;
    }

    public final void E() {
        r0();
        if (this.z.isShowing()) {
            this.z.dismiss();
        }
    }

    public final boolean F(CharSequence charSequence) {
        return (charSequence == null || charSequence.toString().equals(this.v.toString())) ? false : true;
    }

    public final i G(int i2) {
        i iVar = null;
        for (int i3 = 0; i3 < this.Z0.size(); i3++) {
            i iVar2 = this.Z0.get(i3);
            if (this.Z0.get(i3).a == i2) {
                iVar = iVar2;
            }
        }
        return iVar;
    }

    public int[] H(int i2) {
        int iIntValue = this.i.get(i2).intValue();
        if ((iIntValue & 1024) != 0) {
            this.j.set(i2, c0(i2, 0));
            this.i.set(i2, Integer.valueOf(iIntValue & (-1025)));
        }
        return this.j.get(i2);
    }

    public final int I(int i2) {
        if (this.w0.size() <= 0) {
            return -1;
        }
        if ((this.w0.size() == 1 || (this.w0.size() > 1 && this.w0.get(1).c() > i2)) && this.b1.get(0).b) {
            return 0;
        }
        ArrayList<h> arrayList = this.w0;
        if (i2 > arrayList.get(arrayList.size() - 1).c()) {
            ArrayList<g> arrayList2 = this.b1;
            if (arrayList2.get(arrayList2.size() - 1).b) {
                return this.w0.size() - 1;
            }
        }
        int i3 = -1;
        for (int i4 = 0; i4 < this.w0.size(); i4++) {
            h hVar = this.w0.get(i4);
            if (this.b1.get(i4).b) {
                i3 = i4;
            }
            if ((i2 >= hVar.c && i2 <= hVar.d && i3 != -1) || (i2 <= hVar.d && i3 != -1)) {
                return i3;
            }
        }
        return -1;
    }

    public final int J(String str) {
        if (this.P0) {
            for (int i2 = 0; i2 < this.w0.size(); i2++) {
                h hVar = this.w0.get(i2);
                if (hVar.f) {
                    for (int i3 = 0; i3 < hVar.e.size(); i3++) {
                        if (str.equals(hVar.e.get(i3).i)) {
                            return i2;
                        }
                    }
                } else {
                    if (str.equals(hVar.i)) {
                        return i2;
                    }
                }
            }
        } else {
            for (int i4 = 0; i4 < this.w0.size(); i4++) {
                if (this.w0.get(i4).i.equals(str)) {
                    return i4;
                }
            }
        }
        return 0;
    }

    public final void K(int i2) {
        int i3;
        int size = this.w0.size();
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = this.w0.get(i6);
            if (hVar.f) {
                int iMax = Math.max(Math.min(((int) Math.ceil((i2 - hVar.c) / ((hVar.d - hVar.c) / Math.max(hVar.e.size(), 1)))) - 1, hVar.e.size() - 1), 0);
                for (int i7 = 0; i7 < hVar.e.size(); i7++) {
                    int i8 = hVar.e.get(i7).g;
                    if (this.b1.get(i8).b) {
                        i4 = i6;
                        i5 = i8;
                    }
                    if (i7 >= iMax && i4 != -1) {
                        break;
                    }
                }
            } else if (this.b1.get(hVar.g).b) {
                i5 = hVar.g;
                i4 = i6;
            }
            if ((i2 >= hVar.c && i2 <= hVar.d && i4 != -1) || (i2 <= (i3 = hVar.d) && i4 != -1)) {
                int[] iArr = this.t0;
                iArr[0] = i4;
                iArr[1] = i5;
                return;
            } else {
                if (i6 < size - 1 && i2 > i3 && i2 < this.w0.get(i6 + 1).c) {
                    return;
                }
            }
        }
    }

    public final int L(int i2, int i3) {
        i iVarG;
        if (i2 == 6 || (iVarG = G(i2)) == null) {
            return 0;
        }
        int size = this.b1.size();
        if (!this.y0) {
            size--;
        }
        int i4 = size - iVarG.c;
        int i5 = iVarG.b;
        double d2 = i4 + i5;
        int i6 = (int) (d2 / i5);
        return d2 % ((double) i5) == AudioStats.AUDIO_AMPLITUDE_NONE ? i6 : d2 % ((double) i5) == 1.0d ? i3 == i5 + (-1) ? i6 + 1 : i6 : i3 >= i5 - iVarG.e ? i6 + 1 : i6;
    }

    public final int M(int i2) {
        for (int i3 = 0; i3 < this.Z0.size(); i3++) {
            i iVar = this.Z0.get(i3);
            if (i2 >= iVar.d) {
                return iVar.a;
            }
        }
        return 6;
    }

    public final i N(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8 = i2 - i3;
        if (!z(i8) && i5 != 0) {
            return null;
        }
        double d2 = i8 - 1;
        if (i5 == 0) {
            return new i(i5, 0, i2, (this.Y0 * i2) + i4, -1);
        }
        if (i5 == 1) {
            if (d2 % (i5 + 1) == AudioStats.AUDIO_AMPLITUDE_NONE) {
                i7 = 2;
                i6 = 1;
            } else {
                i6 = 1;
                i7 = 1;
            }
            int i9 = i2 - i7;
            return y(i5, ((i9 - i3) - i6) / 2, i9, (this.Y0 * i9) + i4, i7, i3);
        }
        if (i5 == 2 || i5 == 3 || i5 == 4) {
            double d3 = i5 + 1;
            int i10 = (int) (d2 % d3);
            int i11 = (int) (d2 / d3);
            int i12 = ((i2 - (i11 * i5)) + i11) - i10;
            return y(i5, i11, i12, (this.Y0 * i12) + i4, i10, i3);
        }
        if (i5 != 5) {
            return null;
        }
        int i13 = i3 + 8;
        return y(i5, 6, i13, (this.Y0 * i13) + i4, (int) ((d2 - 1.0d) % 6.0d), i3);
    }

    public final int O(CharSequence charSequence) {
        if (!this.P0) {
            for (int i2 = 0; i2 < this.w0.size(); i2++) {
                h hVar = this.w0.get(i2);
                if (hVar.i.equals(charSequence.toString())) {
                    int i3 = hVar.c;
                    return i3 + ((hVar.d - i3) / 2);
                }
            }
            return -1;
        }
        for (int i4 = 0; i4 < this.w0.size(); i4++) {
            h hVar2 = this.w0.get(i4);
            if (hVar2.f) {
                double dMax = (hVar2.d - hVar2.c) / Math.max(hVar2.e.size(), 1);
                for (int i5 = 0; i5 < hVar2.e.size(); i5++) {
                    if (charSequence.toString().equals(hVar2.e.get(i5).i)) {
                        return (int) Math.min(hVar2.c + (dMax * (i5 + 1)), hVar2.d);
                    }
                }
            } else if (charSequence.toString().equals(hVar2.i)) {
                int i6 = hVar2.c;
                return i6 + ((hVar2.d - i6) / 2);
            }
        }
        return -1;
    }

    public void P(int i2, Drawable drawable) {
        int[] iArrH = H(i2);
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(iArrH);
    }

    public final void Q(Context context) {
        j jVar = new j(this);
        this.m1 = jVar;
        ViewCompat.setAccessibilityDelegate(this, jVar);
        ViewCompat.setImportantForAccessibility(this, 1);
        this.m1.invalidateRoot();
        this.n1 = ViewConfiguration.get(context).getScaledTouchSlop();
        setFocusableInTouchMode(true);
    }

    public final void R(Context context) {
        this.r1 = (AccessibilityManager) context.getApplicationContext().getSystemService("accessibility");
        this.p1 = new d();
        this.q1 = new e();
        this.r1.addAccessibilityStateChangeListener(this.p1);
        this.r1.addTouchExplorationStateChangeListener(this.q1);
    }

    public final void S(Resources resources, Context context, TypedArray typedArray) {
        this.w = typedArray.getInt(R$styleable.COUITouchSearchView_couiBackgroundAlignMode, 0);
        this.x = typedArray.getDimensionPixelOffset(R$styleable.COUITouchSearchView_couiMarginLeft, 0);
        this.y = typedArray.getDimensionPixelOffset(R$styleable.COUITouchSearchView_couiMarginRigh, 0);
        this.E = typedArray.getDimensionPixelOffset(R$styleable.COUITouchSearchView_couiPopupWinFirstHeight, resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_popup_first_default_height));
        this.F = typedArray.getDimensionPixelOffset(R$styleable.COUITouchSearchView_couiPopupWinFirstWidth, resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_popup_first_default_width));
        this.G = typedArray.getDimensionPixelOffset(R$styleable.COUITouchSearchView_couiPopupWinSecondHeight, this.E);
        this.H = typedArray.getDimensionPixelOffset(R$styleable.COUITouchSearchView_couiPopupWinSecondWidth, this.F);
        this.C = typedArray.getDimensionPixelOffset(R$styleable.COUITouchSearchView_couiPopupWinSecondOffset, resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_popupwin_default_offset));
        this.D = typedArray.getDimensionPixelOffset(R$styleable.COUITouchSearchView_couiPopupWinSecondMargin, resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_popupwin_second_marginEnd));
        this.U0 = typedArray.getInteger(R$styleable.COUITouchSearchView_couiTouchSearchVibrateLevel, 0);
        this.W = typedArray.getInteger(R$styleable.COUITouchSearchView_couiPopupWinMinTop, resources.getInteger(R$integer.coui_touchsearch_popupwin_default_top_mincoordinate));
        this.R = typedArray.getDimensionPixelSize(R$styleable.COUITouchSearchView_couiPopupWinSecondTextSize, context.getResources().getDimensionPixelSize(R$dimen.coui_touchsearch_popupwin_second_textsize));
        this.e0 = resources.getDimensionPixelSize(R$dimen.coui_touchsearch_popupname_max_height);
        this.f0 = typedArray.getDimensionPixelSize(R$styleable.COUITouchSearchView_couiPopupWinFirstTextSize, resources.getDimensionPixelSize(R$dimen.coui_touchsearch_popupwin_first_textsize));
        this.i0 = typedArray.getColor(R$styleable.COUITouchSearchView_couiPopupWinFirstTextColor, zb2.a(context, R$attr.couiColorPrimaryNeutral));
        this.v0 = jib.b(context, typedArray, R$styleable.COUITouchSearchView_couiKeyCollect);
        this.u0 = jib.b(context, typedArray, R$styleable.COUITouchSearchView_couiPopupCollect);
        this.z0 = jib.a(context, typedArray, R$styleable.COUITouchSearchView_couiKeyTextColor);
        this.y0 = typedArray.getBoolean(R$styleable.COUITouchSearchView_couiFirstIsCharacter, false);
        this.Q0 = typedArray.getBoolean(R$styleable.COUITouchSearchView_couiAdaptiveVibrator, true);
        this.D0 = typedArray.getDimensionPixelSize(R$styleable.COUITouchSearchView_couiKeyTextSize, resources.getDimensionPixelSize(R$dimen.coui_touchsearch_key_textsize));
        this.W0 = typedArray.getBoolean(R$styleable.COUITouchSearchView_couiFirstMarginTop, this.W0);
    }

    public final void T(Resources resources, Context context) {
        this.y += resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_right_margin);
        this.d0 = resources.getDimensionPixelSize(R$dimen.coui_touchsearch_popupwin_right_margin);
        this.H0 = resources.getDimensionPixelSize(R$dimen.coui_touchsearch_item_spacing);
        this.l = resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_each_item_height);
        this.g0 = resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_touch_end_gap);
        this.I0 = resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_touch_padding_start);
        this.J0 = resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_touch_padding_end);
        this.h0 = resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_popup_first_layout_width);
        this.q = context.getDrawable(R$drawable.coui_touch_search_popup_bg);
        this.E0 = resources.getDimensionPixelSize(R$dimen.coui_touchsearch_key_dot_textsize);
        this.C0 = ContextCompat.getColorStateList(context, R$color.coui_touchsearchview_dot_color);
        this.l0 = resources.getDimensionPixelOffset(R$dimen.coui_touchsearch_background_width);
        setPaddingRelative(0, context.getResources().getDimensionPixelSize(R$dimen.coui_touchsearch_padding_top), 0, context.getResources().getDimensionPixelSize(R$dimen.coui_touchsearch_padding_bottom));
    }

    public final void U() {
        this.Z0.clear();
        int size = this.b1.size();
        if (!this.y0) {
            size--;
        }
        int i2 = 1;
        if (TextUtils.isEmpty(this.a1)) {
            ArrayList<g> arrayList = this.b1;
            if (arrayList.get(arrayList.size() - 1).a.equals(this.a1)) {
                i2 = 0;
            }
        }
        int i3 = !this.y0 ? this.p : 0;
        for (int i4 = 0; i4 < 6; i4++) {
            i iVarN = N(size, i2, i3, i4);
            if (iVarN == null) {
                i iVarN2 = N(size, i2, i3, 5);
                if (iVarN2 != null) {
                    this.Z0.add(iVarN2);
                    return;
                }
                return;
            }
            this.Z0.add(iVarN);
        }
    }

    public final void V(Resources resources) {
        String[] stringArray = !this.y0 ? resources.getStringArray(R$array.normal_touchsearch_keys) : resources.getStringArray(R$array.special_touchsearch_keys);
        ArrayList<g> arrayList = new ArrayList<>();
        for (String str : stringArray) {
            g gVar = new g();
            gVar.a = str;
            gVar.b = false;
            arrayList.add(gVar);
        }
        o0(arrayList, "#");
    }

    public final void W() {
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker == null) {
            this.S0 = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    public final void X(Context context) throws Resources.NotFoundException {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f104r0 = layoutInflater;
        View viewInflate = layoutInflater.inflate(R$layout.coui_touchsearch_poppup_firstkey, (ViewGroup) null);
        this.o0 = (TextView) viewInflate.findViewById(R$id.touchsearch_popup_content_textview);
        this.m0 = (LinearLayout) viewInflate.findViewById(R$id.touchsearch_popup_content_framelayout);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.touchsearch_popup_content_imageview);
        this.n0 = imageView;
        imageView.setImageDrawable(this.u0);
        int iG = (int) ua2.g(this.f0, context.getResources().getConfiguration().fontScale, 4);
        this.f0 = iG;
        this.o0.setTextSize(0, iG);
        ViewGroup.LayoutParams layoutParams = this.m0.getLayoutParams();
        layoutParams.height = this.E;
        layoutParams.width = this.F;
        this.m0.setLayoutParams(layoutParams);
        this.m0.setBackground(this.q);
        o8i.g(this.m0, 2, context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_five), this.k.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_for_touch_search_lowerP), zb2.h(context, com.support.poplist.R$color.coui_popup_outline_spot_shadow_color_touch_search));
        int i2 = androidx.appcompat.R.attr.popupWindowStyle;
        int i3 = R$style.Widget_COUI_PopupWindow;
        this.z = new PopupWindow(context, (AttributeSet) null, i2, i3);
        cc2.c(this.o0, false);
        this.z.setWidth(this.h0);
        this.z.setHeight(this.E);
        this.z.setBackgroundDrawable(null);
        this.z.setContentView(viewInflate);
        this.z.setAnimationStyle(0);
        viewInflate.setOnApplyWindowInsetsListener(new f());
        this.z.setFocusable(false);
        this.z.setOutsideTouchable(false);
        this.z.setTouchable(false);
        this.z.setClippingEnabled(false);
        View viewInflate2 = this.f104r0.inflate(R$layout.coui_touchsearch_second_name, (ViewGroup) null);
        this.p0 = (ScrollView) viewInflate2.findViewById(R$id.touchsearch_popup_content_scrollview);
        this.q0 = (ViewGroup) viewInflate2.findViewById(R$id.touchsearch_popup_content_name);
        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, i2, i3);
        this.A = popupWindow;
        popupWindow.setWidth(this.F);
        this.A.setContentView(viewInflate2);
        this.A.setAnimationStyle(0);
        this.A.setBackgroundDrawable(null);
        this.A.setFocusable(false);
        this.A.setOutsideTouchable(false);
        this.z.setEnterTransition(null);
        this.z.setExitTransition(null);
        this.A.setEnterTransition(null);
        this.A.setExitTransition(null);
    }

    public final ValueAnimator Y(View view, boolean z) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(s1);
        if (z) {
            valueAnimator.setDuration(300L);
            valueAnimator.addListener(new b(valueAnimator));
        } else {
            valueAnimator.setDuration(350L);
        }
        valueAnimator.addUpdateListener(new c(z, view));
        return valueAnimator;
    }

    public final void Z() {
        if (this.S0 == null) {
            this.S0 = VelocityTracker.obtain();
        }
    }

    public final void a0(int i2, boolean z) {
        String str;
        COUITouchSearchView cOUITouchSearchView;
        int i3;
        if (this.P0) {
            K(i2);
            int[] iArr = this.t0;
            int i4 = iArr[0];
            if (i4 < 0 || (i3 = iArr[1]) < 0) {
                return;
            }
            this.s0 = i4;
            str = this.b1.get(i3).a;
        } else {
            int I = I(i2);
            if (I < 0) {
                return;
            }
            this.s0 = I;
            str = this.b1.get(I).a;
        }
        if (F(str)) {
            h hVar = this.w0.get(this.s0);
            if (this.o1) {
                cOUITouchSearchView = this;
            } else {
                cOUITouchSearchView = this;
                cOUITouchSearchView.d0(str.toString(), hVar.b() - this.n, hVar.c(), this.s0, z);
            }
            String string = str.toString();
            cOUITouchSearchView.v = string;
            k kVar = cOUITouchSearchView.r;
            if (kVar != null) {
                kVar.m8(string);
                cOUITouchSearchView.r.m4(hVar.a, hVar.b, hVar.d, cOUITouchSearchView.v);
            }
            cOUITouchSearchView.b0();
        }
    }

    public final void b0() {
        int i2 = this.s0;
        if (i2 != this.x0 && -1 != i2) {
            g0();
        }
        x();
    }

    public int[] c0(int i2, int i3) {
        int iIntValue = this.i.get(i2).intValue();
        int i4 = (this.i.get(i2).intValue() & 16384) != 0 ? 16 : 0;
        if ((iIntValue & 32) == 0) {
            i4 |= 8;
        }
        if (hasWindowFocus()) {
            i4 |= 1;
        }
        int[] iArr = u1[i2][i4];
        if (i3 == 0) {
            return iArr;
        }
        if (iArr == null) {
            return new int[i3];
        }
        int[] iArr2 = new int[iArr.length + i3];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public final void d0(CharSequence charSequence, int i2, int i3, int i4, boolean z) {
        if (this.z == null) {
            return;
        }
        sd2.a("COUITouchSearchView", "onKeyChanged --- display = " + ((Object) charSequence));
        if (this.y0 || !this.b1.get(0).a.equals(charSequence.toString())) {
            this.n0.setVisibility(8);
            this.o0.setText(charSequence);
            this.o0.setVisibility(0);
            this.d1 = (this.k1[1] - (this.E / 2)) + i3 + ((this.w0.get(i4).d - i3) / 2);
        } else {
            this.n0.setVisibility(0);
            this.o0.setVisibility(8);
            this.d1 = (this.k1[1] - (this.E / 2)) + this.v0.getBounds().top + (this.p / 2);
        }
        if (this.W0) {
            this.d1 = this.k1[1] + getPaddingTop();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.m0.getLayoutParams();
        marginLayoutParams.topMargin = this.d1;
        this.m0.setLayoutParams(marginLayoutParams);
        if (z) {
            this.g1 = 1.0f;
        }
        q0();
        sendAccessibilityEvent(8192);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!this.o1) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return this.m1.dispatchHoverEvent(motionEvent) | super.dispatchHoverEvent(motionEvent);
    }

    public final void e0(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        int pointerId = motionEvent.getPointerId(action);
        sd2.a("COUITouchSearchView", "onSecondaryPointerUp --- pointerId = " + pointerId);
        sd2.a("COUITouchSearchView", "onSecondaryPointerUp --- mActivePointerId = " + this.j0);
        if (pointerId == this.j0) {
            int i2 = action == 0 ? 1 : 0;
            this.j0 = motionEvent.getPointerId(i2);
            sd2.a("COUITouchSearchView", "onSecondaryPointerUp --- newPointerIndex = " + i2);
        }
    }

    public final boolean f0() {
        VelocityTracker velocityTracker;
        if (this.T0 == null) {
            LinearmotorVibrator linearmotorVibratorE = hdo.e(getContext());
            this.T0 = linearmotorVibratorE;
            this.R0 = linearmotorVibratorE != null;
        }
        if (this.T0 == null || (velocityTracker = this.S0) == null) {
            return false;
        }
        velocityTracker.computeCurrentVelocity(this.K0, this.L0);
        int iAbs = (int) Math.abs(this.S0.getYVelocity());
        hdo.k((LinearmotorVibrator) this.T0, iAbs > this.N0 ? 0 : 1, iAbs, this.L0, zzfjm.zzo, 1600, this.U0, this.V0);
        return true;
    }

    public final void g0() {
        if ((this.R0 && this.Q0 && f0()) || performHapticFeedback(308)) {
            return;
        }
        performHapticFeedback(302);
    }

    public PopupWindow getPopupWindow() {
        return this.z;
    }

    public k getTouchSearchActionListener() {
        return this.r;
    }

    public final void h0() {
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
    }

    public final void i0() {
        ColorStateList colorStateList;
        int size = this.w0.size();
        for (int i2 = 0; i2 < size; i2++) {
            int[][][] iArr = u1;
            int[][] iArr2 = v1;
            int[][] iArr3 = new int[iArr2.length][];
            iArr[i2] = iArr3;
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        }
        for (int i3 = 0; i3 < size; i3++) {
            this.j.add(new int[w1]);
            this.i.add(0);
            h hVar = this.w0.get(i3);
            j0(i3, hVar.a());
            if (!hVar.f || (colorStateList = this.C0) == null) {
                ColorStateList colorStateList2 = this.B0;
                if (colorStateList2 != null) {
                    hVar.j.setColor(colorStateList2.getColorForState(H(i3), this.B0.getDefaultColor()));
                }
            } else {
                hVar.j.setColor(colorStateList.getColorForState(H(i3), this.C0.getDefaultColor()));
            }
        }
    }

    public void j0(int i2, Drawable drawable) {
        this.i.set(i2, Integer.valueOf(this.i.get(i2).intValue() | 1024));
        P(i2, drawable);
    }

    public final void k0() {
        this.w0.clear();
        this.j.clear();
        this.i.clear();
        int[] iArr = this.t0;
        iArr[0] = -1;
        iArr[1] = -1;
    }

    public final void l0() {
        this.g1 = 0.0f;
        this.f103h1 = 0.8f;
    }

    public void m0(ColorStateList colorStateList, boolean z) {
        if (colorStateList != null) {
            this.A0 = colorStateList;
        }
        if (z) {
            s0();
        }
    }

    public final void n0(int i2, boolean z) {
        int iIntValue = this.i.get(i2).intValue();
        this.i.set(i2, Integer.valueOf(z ? iIntValue | 16384 : iIntValue & (-16385)));
    }

    public void o0(ArrayList<g> arrayList, String str) {
        if (arrayList.isEmpty()) {
            sd2.a("COUITouchSearchView", "setKeys indexIndicationKeys is null");
            return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (TextUtils.isEmpty(arrayList.get(i2).a)) {
                sd2.a("COUITouchSearchView", "setKeys," + i2 + " the value.keyText is null");
                return;
            }
        }
        this.a1 = str;
        this.b1 = arrayList;
        U();
        sd2.a("COUITouchSearchView", "setKeys,the KEYS is " + this.b1.toString());
        s0();
        invalidate();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hdo.i(getContext());
        R(getContext());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.r.o1(((TextView) view).getText());
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener;
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener;
        super.onDetachedFromWindow();
        E();
        hdo.l();
        AccessibilityManager accessibilityManager = this.r1;
        if (accessibilityManager != null && (accessibilityStateChangeListener = this.p1) != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
        }
        AccessibilityManager accessibilityManager2 = this.r1;
        if (accessibilityManager2 == null || (touchExplorationStateChangeListener = this.q1) == null) {
            return;
        }
        accessibilityManager2.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.X0 == 6) {
            return;
        }
        if (!this.y0 && this.w0.size() > 0) {
            h hVar = this.w0.get(0);
            if (hVar.a() != null) {
                int iB = hVar.b();
                int iC = hVar.c();
                this.v0.setBounds(iB, iC, this.o + iB, this.p + iC);
                this.v0.draw(canvas);
            }
        }
        int size = this.w0.size();
        for (int characterStartIndex = getCharacterStartIndex(); characterStartIndex < size; characterStartIndex++) {
            h hVar2 = this.w0.get(characterStartIndex);
            TextPaint textPaint = hVar2.j;
            String str = hVar2.i;
            if (str != null) {
                canvas.drawText(str, hVar2.b() + ((this.o - ((int) textPaint.measureText(str))) / 2), (((hVar2.d - hVar2.c()) / 2) - ((textPaint.descent() + textPaint.ascent()) / 2.0f)) + hVar2.c(), textPaint);
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        sd2.d("COUITouchSearchView", "onLayout left= " + i2 + " top= " + i3 + " right= " + i4 + " bottom= " + i5 + " mFrameChanged= " + this.t + " mFirstLayout= " + this.s);
        if (this.s || this.t) {
            t0();
            s0();
            if (this.s) {
                this.s = false;
            }
            if (this.t) {
                this.t = false;
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        this.t = true;
        super.onSizeChanged(i2, i3, i4, i5);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() == 8) {
            if (this.c1) {
                this.c1 = false;
                D();
            }
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.c1 = true;
        } else if (action == 3 || action == 1) {
            this.c1 = false;
        }
        if (this.Q0) {
            B(action, motionEvent);
        }
        return C(motionEvent);
    }

    public final void p0() {
        this.j1.postDelayed(this.i1, 1000L);
    }

    public final void q0() {
        if (!this.z.isShowing()) {
            if (ViewUtils.isLayoutRtl(this)) {
                this.z.showAtLocation(this, 0, this.I + this.I0 + this.g0, 0);
            } else {
                this.z.showAtLocation(this, 0, (this.I + this.I0) - this.g0, 0);
            }
        }
        this.j1.removeCallbacks(this.i1);
        if (this.e1.isRunning()) {
            return;
        }
        setPopupWindowAnimatorValues(false);
        this.e1.start();
    }

    public final void r0() {
        ValueAnimator valueAnimator = this.e1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.e1.cancel();
        }
        ValueAnimator valueAnimator2 = this.f1;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            return;
        }
        this.f1.cancel();
    }

    public final void s0() {
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        sd2.a("COUITouchSearchView", "update getHeight():" + getHeight() + ",getPaddingTop():" + getPaddingTop() + ",getPaddingBottom():" + getPaddingBottom());
        k0();
        u0(height);
        i0();
        sendAccessibilityEvent(4);
    }

    public void setBackgroundAlignMode(int i2) {
        this.w = i2;
    }

    public void setBackgroundLeftMargin(int i2) {
        this.x = i2;
    }

    public void setBackgroundRightMargin(int i2) {
        this.y = i2;
    }

    public void setCharTextColor(ColorStateList colorStateList) {
        m0(colorStateList, false);
    }

    public void setCharTextSize(int i2) {
        if (i2 != 0) {
            this.F0 = i2;
            this.O0.setTextSize(i2);
        }
    }

    public void setDefaultTextColor(ColorStateList colorStateList) {
        ColorStateList colorStateList2;
        this.B0 = colorStateList;
        for (int i2 = 0; i2 < this.w0.size(); i2++) {
            this.j.add(new int[w1]);
            this.i.add(new Integer(0));
            j0(i2, this.w0.get(i2).a());
            h hVar = this.w0.get(i2);
            if (!hVar.f || (colorStateList2 = this.C0) == null) {
                ColorStateList colorStateList3 = this.B0;
                if (colorStateList3 != null) {
                    hVar.j.setColor(colorStateList3.getColorForState(H(i2), this.B0.getDefaultColor()));
                }
            } else {
                hVar.j.setColor(colorStateList2.getColorForState(H(i2), this.C0.getDefaultColor()));
            }
        }
        invalidate();
    }

    public void setDefaultTextSize(int i2) {
        if (i2 > 0) {
            this.D0 = i2;
            int i3 = this.H0;
            int i4 = i2 + i3;
            this.l = i4;
            this.Y0 = i4 + i3;
        }
    }

    public void setEnableAdaptiveVibrator(boolean z) {
        this.Q0 = z;
    }

    public void setFirstKeyIsCharacter(boolean z) {
        if (z == this.y0) {
            return;
        }
        this.y0 = z;
        U();
    }

    public void setFirstKeyPopupDrawable(Drawable drawable) {
        if (drawable != null) {
            this.o0.setText((CharSequence) null);
            this.m0.setBackground(drawable);
        } else {
            this.o0.setText(this.w0.get(this.s0).i);
            this.m0.setBackground(this.q);
        }
    }

    public void setIsFirstMarginTop(boolean z) {
        this.W0 = z;
    }

    public void setItemSpacing(int i2) {
        if (i2 > 0) {
            this.H0 = i2;
            int i3 = this.D0 + i2;
            this.l = i3;
            this.Y0 = i3 + i2;
        }
    }

    public void setKeyCollectDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        this.v0 = drawable;
    }

    public void setName(String[] strArr) {
        int length = strArr == null ? 0 : strArr.length;
        if (length == 0) {
            return;
        }
        int childCount = this.q0.getChildCount();
        if (length > childCount) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(this.F, this.E);
            for (int i2 = 0; i2 < length - childCount; i2++) {
                TextView textView = (TextView) this.f104r0.inflate(R$layout.coui_touchsearch_popup_content_item, (ViewGroup) null);
                textView.setTextSize(0, (int) ua2.g(this.R, this.k.getResources().getConfiguration().fontScale, 4));
                this.q0.addView(textView, layoutParams);
                textView.setOnClickListener(this);
            }
        } else {
            for (int i3 = 0; i3 < childCount - length; i3++) {
                this.q0.removeViewAt((childCount - i3) - 1);
            }
        }
        for (int i4 = 0; i4 < length; i4++) {
            ((TextView) this.q0.getChildAt(i4)).setText(strArr[i4]);
        }
        int i5 = ((ViewGroup.MarginLayoutParams) this.m0.getLayoutParams()).topMargin;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.p0.getLayoutParams();
        int i6 = length * this.G;
        this.B = i6;
        int iMin = Math.min(i6, this.e0);
        this.B = iMin;
        marginLayoutParams.height = iMin;
        this.p0.setLayoutParams(marginLayoutParams);
        this.Q = (this.L + i5) - ((this.B - this.E) / 2);
        int height = this.k1[1] + getHeight();
        int i7 = this.C;
        int i8 = (height + i7) - this.B;
        int i9 = this.k1[1] - i7;
        int i10 = this.Q;
        if (i10 < i9) {
            this.Q = i9;
        } else if (i10 > i8) {
            this.Q = i8;
        }
        w0();
    }

    public void setPopupSecondTextHeight(int i2) {
        this.G = i2;
    }

    public void setPopupSecondTextViewSize(int i2) {
        this.R = i2;
    }

    public void setPopupSecondTextWidth(int i2) {
        this.H = i2;
    }

    public void setPopupTextView(String str) {
        r0();
        q0();
        setTouchBarSelectedText(str);
    }

    public void setPopupWindowFirstTextSize(int i2) {
        if (this.f0 != i2) {
            this.f0 = i2;
            this.o0.setTextSize(0, i2);
        }
    }

    public void setPopupWindowTextColor(int i2) {
        if (this.i0 != i2) {
            this.i0 = i2;
            this.o0.setTextColor(i2);
            invalidate();
        }
    }

    public void setPopupWindowTopMinCoordinate(int i2) {
        if (this.W != i2) {
            this.W = i2;
        }
    }

    public void setSecondPopupMargin(int i2) {
        this.D = i2;
    }

    public void setSecondPopupOffset(int i2) {
        this.C = i2;
    }

    public void setTextPaintFontFace(Typeface typeface) {
        if (typeface != null) {
            this.G0 = typeface;
        }
    }

    public void setTouchBarSelectedText(String str) {
        this.o0.setText(str);
        this.x0 = this.s0;
        this.s0 = J(str);
        this.v = str;
        if (str.equals("#")) {
            this.s0 = 1;
        }
        int size = this.w0.size();
        int i2 = this.s0;
        if (i2 < 0 || i2 > size - 1) {
            return;
        }
        b0();
    }

    public void setTouchSearchActionListener(k kVar) {
        this.r = kVar;
    }

    public void setVibrateIntensity(float f2) {
        this.V0 = f2;
    }

    public void setVibrateLevel(int i2) {
        this.U0 = i2;
    }

    public final void t0() {
        int i2;
        int width;
        int i3 = this.w;
        if (i3 == 0) {
            int width2 = getWidth();
            int i4 = this.l0;
            i2 = (width2 - i4) / 2;
            width = i4 + i2;
        } else if (i3 == 2) {
            width = getWidth() - this.y;
            i2 = width - this.l0;
        } else {
            i2 = this.x;
            width = i2 + this.l0;
        }
        this.k0 = new Rect(i2, 0, width, getBottom() - getTop());
    }

    public final void u0(int i2) {
        Drawable drawable;
        boolean z;
        Drawable drawable2;
        int size = this.b1.size();
        int paddingTop = getPaddingTop();
        int defaultLimitHeight = getDefaultLimitHeight();
        Rect rect = this.k0;
        if (rect != null) {
            int i3 = rect.left;
            int i4 = i3 + (((rect.right - i3) - this.o) / 2);
            int i5 = this.I0;
            this.n = (i4 + i5) - ((i5 + this.J0) / 2);
        }
        sd2.a("COUITouchSearchView", "updateKeys exactHeight:" + i2 + ",totalItemHeight:" + defaultLimitHeight + ",getHeight():" + getHeight() + ",mFirstIsCharacter:" + this.y0);
        if (defaultLimitHeight > i2) {
            boolean z2 = true;
            this.P0 = true;
            int iM = M(i2);
            this.X0 = iM;
            if (iM == 6) {
                return;
            }
            i iVarG = G(iM);
            if (iVarG == null) {
                sd2.c("COUITouchSearchView", "updateKeys letterLimitLevelInfo is null");
                return;
            }
            if (!this.y0 && (drawable2 = this.v0) != null) {
                h hVar = new h(drawable2, this.b1.get(0).a);
                hVar.d(this.n);
                hVar.e(paddingTop);
                hVar.c = paddingTop;
                hVar.d = this.p + paddingTop;
                hVar.g = 0;
                this.w0.add(hVar);
                paddingTop += this.p;
            }
            int defaultColor = this.C0.getDefaultColor();
            int characterStartIndex = getCharacterStartIndex();
            int i6 = 0;
            int i7 = 0;
            while (characterStartIndex < size) {
                h hVar2 = new h(null, null);
                hVar2.d(this.n);
                hVar2.e(paddingTop);
                if (i6 == 0 || i7 >= iVarG.b) {
                    z = z2;
                    hVar2.g = characterStartIndex;
                    hVar2.i = this.b1.get(characterStartIndex).a;
                    hVar2.c = paddingTop;
                    int i8 = this.l;
                    int i9 = this.H0;
                    hVar2.d = paddingTop + i8 + i9;
                    i6++;
                    paddingTop += i8 + i9;
                    this.w0.add(hVar2);
                } else {
                    hVar2.f = z2;
                    hVar2.i = this.u.toString();
                    hVar2.j.setColor(defaultColor);
                    hVar2.j.setTextSize(this.E0);
                    hVar2.c = paddingTop;
                    hVar2.d = this.l + paddingTop + this.H0;
                    hVar2.e = new ArrayList();
                    int iL = L(this.X0, i7);
                    i7++;
                    i6 = this.X0 >= 5 ? i6 + 1 : 0;
                    int i10 = 0;
                    while (i10 < iL) {
                        h hVar3 = new h();
                        hVar3.g = characterStartIndex;
                        hVar3.i = this.b1.get(characterStartIndex).a;
                        hVar2.e.add(hVar3);
                        i10++;
                        z2 = z2;
                        characterStartIndex++;
                    }
                    z = z2;
                    characterStartIndex--;
                    paddingTop += this.l + this.H0;
                    this.w0.add(hVar2);
                }
                characterStartIndex++;
                z2 = z;
            }
        } else {
            this.X0 = 0;
            this.P0 = false;
            if (!this.y0 && (drawable = this.v0) != null) {
                h hVar4 = new h(drawable, this.b1.get(0).a);
                hVar4.d(this.n);
                hVar4.e(paddingTop);
                hVar4.c = paddingTop;
                hVar4.d = this.p + paddingTop;
                hVar4.g = 0;
                this.w0.add(hVar4);
                paddingTop += this.p;
            }
            for (int characterStartIndex2 = getCharacterStartIndex(); characterStartIndex2 < size; characterStartIndex2++) {
                h hVar5 = new h(null, this.b1.get(characterStartIndex2).a);
                hVar5.d(this.n);
                hVar5.e(paddingTop);
                hVar5.c = paddingTop;
                hVar5.d = this.l + paddingTop + this.H0;
                hVar5.g = characterStartIndex2;
                this.w0.add(hVar5);
                paddingTop += this.l + this.H0;
            }
        }
        this.m = defaultLimitHeight;
    }

    public final void v0() {
        if (this.w0.size() < 1) {
            return;
        }
        if (ViewUtils.isLayoutRtl(this)) {
            int measuredWidth = this.k1[0] + getMeasuredWidth() + this.d0;
            this.I = measuredWidth;
            this.M = measuredWidth + this.F + this.D;
        } else {
            int i2 = (this.k1[0] - this.d0) - this.h0;
            this.I = i2;
            this.M = (i2 - this.D) - this.H;
        }
        int height = getRootView().getHeight();
        sd2.d("COUITouchSearchView", "location in screen : " + this.k1[1] + "  key size : " + this.w0.size() + "  cell height = " + this.l + " " + height);
        this.L = this.k1[1] - ((height - getHeight()) / 2);
        if (this.z.isShowing() && this.z.getHeight() != height) {
            this.z.update(this.I, this.L, this.h0, height);
        } else if (!this.z.isShowing()) {
            this.z.setWidth(this.h0);
            this.z.setHeight(height);
        }
        sd2.d("COUITouchSearchView", "first x : " + this.I + "  first y : " + this.L + "  second x : " + this.M + "  second y : " + this.Q);
        if (this.A.isShowing()) {
            w0();
        }
    }

    public final void w0() {
        if (this.A.isShowing()) {
            this.A.update(this.M, this.Q, this.H, this.B);
            return;
        }
        this.A.setWidth(this.H);
        this.A.setHeight(this.B);
        this.A.showAtLocation(this, 0, this.M, this.Q);
    }

    public final void x() {
        ColorStateList colorStateList;
        int i2 = this.s0;
        if (i2 != -1) {
            n0(i2, true);
            h hVar = this.w0.get(this.s0);
            j0(this.s0, hVar.a());
            if (!hVar.f || (colorStateList = this.C0) == null) {
                ColorStateList colorStateList2 = this.B0;
                if (colorStateList2 != null) {
                    hVar.j.setColor(colorStateList2.getColorForState(H(this.s0), this.B0.getDefaultColor()));
                    invalidate();
                }
            } else {
                hVar.j.setColor(colorStateList.getColorForState(H(this.s0), this.C0.getDefaultColor()));
            }
        }
        int i3 = this.x0;
        if (-1 != i3 && this.s0 != i3 && i3 < this.w0.size()) {
            setItemRestore(this.x0);
        }
        this.x0 = this.s0;
    }

    public final int x0(int i2) {
        int i3;
        if (!this.P0) {
            int I = I(i2);
            if (I < 0) {
                return -1;
            }
            return I;
        }
        K(i2);
        int[] iArr = this.t0;
        if (iArr[0] < 0 || (i3 = iArr[1]) < 0) {
            return -1;
        }
        return i3;
    }

    public final i y(int i2, int i3, int i4, int i5, int i6, int i7) {
        if (i4 - i7 < 8) {
            return null;
        }
        return new i(i2, i3, i4, i5, i6);
    }

    public final boolean z(int i2) {
        return i2 >= 8;
    }

    public COUITouchSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.touchsearchview.R$attr.couiTouchSearchViewStyle);
    }

    public COUITouchSearchView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, com.support.touchsearchview.R$style.Widget_COUI_COUITouchSearchView);
    }

    public class h {
        public int a;
        public int b;
        public int c;
        public int d;
        public List<h> e;
        public boolean f;
        public int g;
        public Drawable h;
        public String i;
        public TextPaint j;

        public h() {
            this.h = null;
            this.i = null;
            this.j = null;
        }

        public Drawable a() {
            Drawable drawable = this.h;
            if (drawable != null) {
                return drawable;
            }
            return null;
        }

        public int b() {
            return this.a;
        }

        public int c() {
            return this.b;
        }

        public void d(int i) {
            this.a = i;
        }

        public void e(int i) {
            this.b = i;
        }

        public h(Drawable drawable, String str) {
            this.j = null;
            this.h = drawable;
            this.i = str;
            this.j = new TextPaint(1);
            this.j.setTextSize(COUITouchSearchView.this.F0 == 0 ? COUITouchSearchView.this.D0 : r3);
            COUITouchSearchView.this.B0 = COUITouchSearchView.this.A0;
            if (COUITouchSearchView.this.B0 == null) {
                COUITouchSearchView.this.B0 = COUITouchSearchView.this.z0;
            }
            if (COUITouchSearchView.this.G0 != null) {
                this.j.setTypeface(COUITouchSearchView.this.G0);
            }
        }
    }

    public COUITouchSearchView(Context context, AttributeSet attributeSet, int i2, int i3) throws Resources.NotFoundException {
        super(context, attributeSet, i2);
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.s = true;
        this.t = false;
        this.v = "";
        this.j0 = -1;
        this.s0 = -1;
        this.t0 = new int[]{-1, -1};
        this.u0 = null;
        this.v0 = null;
        this.w0 = new ArrayList<>();
        this.x0 = -1;
        this.y0 = false;
        this.z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
        this.D0 = 0;
        this.E0 = 0;
        this.F0 = 0;
        this.G0 = null;
        this.K0 = 1000;
        this.L0 = 8000;
        this.M0 = 3000;
        this.N0 = 6000;
        this.Q0 = true;
        this.R0 = true;
        this.T0 = null;
        this.V0 = 1.0f;
        this.W0 = false;
        this.X0 = 0;
        this.Y0 = uxn.d(getContext(), 16.0f);
        this.Z0 = new ArrayList<>();
        this.b1 = new ArrayList<>();
        this.g1 = 0.0f;
        this.f103h1 = 0.8f;
        this.i1 = new a();
        this.k1 = new int[2];
        cc2.c(this, false);
        this.k = context;
        this.j1 = new Handler(Looper.getMainLooper());
        Resources resources = getResources();
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.l1 = attributeSet.getStyleAttribute();
        } else {
            this.l1 = i3;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUITouchSearchView, i2, i3);
        S(resources, context, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        T(resources, context);
        this.u = resources.getString(R$string.coui_touchsearch_dot);
        this.R0 = hdo.h(context);
        Drawable drawable = this.v0;
        if (drawable != null) {
            this.o = drawable.getIntrinsicWidth();
            this.p = this.v0.getIntrinsicHeight();
        }
        V(resources);
        TextPaint textPaint = new TextPaint(1);
        this.O0 = textPaint;
        textPaint.setTextSize(this.D0);
        X(context);
        this.G0 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        this.o1 = i92.c(getContext());
        Q(context);
        this.e1 = Y(this.m0, false);
        this.f1 = Y(this.m0, true);
    }
}
