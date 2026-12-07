package com.coui.appcompat.chip;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.chip.b;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.sd2;
import com.support.chip.R$attr;
import com.support.chip.R$dimen;
import com.support.chip.R$drawable;
import com.support.chip.R$id;
import com.support.chip.R$style;
import com.support.chip.R$styleable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public class COUIChipGroup extends ViewGroup {
    public static final boolean k0;
    public static final int l0;
    public int A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean L;
    public boolean M;
    public boolean Q;
    public boolean R;
    public boolean W;
    public COUIChip d0;
    public COUIChip e0;
    public ArrayList<View> f0;
    public com.coui.appcompat.animation.dynamicanimation.b g0;
    public com.coui.appcompat.animation.dynamicanimation.b h0;

    @NonNull
    public final h i;
    public COUIEditText i0;
    public final int j;
    public Configuration j0;
    public final int[] k;
    public final ArrayList<COUIChip> l;
    public final HashSet<COUIChip> m;
    public final ArrayList<COUIChip> n;
    public final ArrayList<COUIChip> o;
    public final com.coui.appcompat.chip.b<COUIChip> p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public class a extends FloatPropertyCompat<COUIChipGroup> {
        public a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(COUIChipGroup cOUIChipGroup) {
            return cOUIChipGroup.getAnimatingHeight();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(COUIChipGroup cOUIChipGroup, float f) {
            cOUIChipGroup.setAnimatingHeight(f);
        }
    }

    public class b extends FloatPropertyCompat<COUIChipGroup> {
        public b(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(COUIChipGroup cOUIChipGroup) {
            return cOUIChipGroup.getAnimatingWidth();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(COUIChipGroup cOUIChipGroup, float f) {
            cOUIChipGroup.setAnimatingWidth(f);
        }
    }

    public interface c {
    }

    public interface d {
        void a(boolean z, boolean z2);

        void b();

        boolean c();

        void e(COUIChipGroup cOUIChipGroup);

        void h();

        void i(int i, int i2, int i3, int i4, boolean z);
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public e(int i, int i2) {
            super(i, i2);
        }
    }

    public interface f {
    }

    public interface g {
    }

    public class h implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroup.OnHierarchyChangeListener i;

        public h() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            COUIChipGroup cOUIChipGroup = COUIChipGroup.this;
            if (view == cOUIChipGroup && (view2 instanceof COUIChip) && view2 != cOUIChipGroup.d0 && view2 != COUIChipGroup.this.e0) {
                if (view2.getId() == -1) {
                    view2.setId(ViewCompat.generateViewId());
                }
                COUIChipGroup.this.p.b((COUIChip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.i;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            COUIChipGroup cOUIChipGroup = COUIChipGroup.this;
            if (view == cOUIChipGroup && (view2 instanceof COUIChip) && view2 != cOUIChipGroup.d0 && view2 != COUIChipGroup.this.e0) {
                COUIChipGroup.this.p.k((COUIChip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.i;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }

        public /* synthetic */ h(COUIChipGroup cOUIChipGroup, a aVar) {
            this();
        }
    }

    static {
        k0 = sd2.b || sd2.e("COUIChipGroup", 3);
        l0 = R$style.Widget_COUI_COUIChipGroup;
    }

    public COUIChipGroup(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(COUIChipGroup cOUIChipGroup, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f2, float f3) {
        if (cOUIChipGroup.getAnimatingWidth() != cOUIChipGroup.getWidth()) {
            cOUIChipGroup.E = true;
            cOUIChipGroup.requestLayout();
        }
    }

    public static /* synthetic */ void c(COUIChipGroup cOUIChipGroup, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f2, float f3) {
        if (cOUIChipGroup.getAnimatingHeight() != cOUIChipGroup.getHeight()) {
            cOUIChipGroup.F = true;
            cOUIChipGroup.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getAnimatingHeight() {
        return this.u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getAnimatingWidth() {
        return this.v;
    }

    private int getRtlCoefficient() {
        return C() ? -1 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnimatingHeight(float f2) {
        this.u = (int) f2;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnimatingWidth(float f2) {
        this.v = (int) f2;
        invalidate();
    }

    public static int t(int i, int i2, int i3) {
        return i2 != Integer.MIN_VALUE ? i2 != 1073741824 ? i3 : i : Math.min(i3, i);
    }

    public boolean A() {
        return this.D;
    }

    public boolean B() {
        return this.D && this.G;
    }

    public final boolean C() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    public boolean D() {
        return this.H;
    }

    public boolean E() {
        return this.p.i();
    }

    public final void F(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.COUIChipGroup, i, i2);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChipGroup_chipSpacing, 0);
        setChipSpacingVertical(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChipGroup_chipSpacingVertical, dimensionPixelSize));
        setChipSpacingHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIChipGroup_chipSpacingHorizontal, dimensionPixelSize));
        setSingleLine(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIChipGroup_singleLine, false));
        setSingleSelection(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIChipGroup_singleSelection, false));
        setSelectionRequired(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIChipGroup_selectionRequired, false));
        this.w = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIChipGroup_checkedChip, -1);
        setIsCollapsable(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIChipGroup_isCollapsable, false));
        setIsCollapsed(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIChipGroup_isCollapsed, false));
        setCollapsedMaxRows(typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIChipGroup_collapsedMaxRows, 3));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void G(d dVar) {
        if (dVar instanceof COUIChip) {
            o((COUIChip) dVar);
            dVar.h();
            if (this.l.contains(dVar)) {
                return;
            }
            dVar.b();
        }
    }

    public void H(d dVar) {
        if (dVar.c() || !(dVar instanceof COUIChip)) {
            return;
        }
        o((COUIChip) dVar);
    }

    public final void I() {
        this.G = true;
        requestLayout();
    }

    public final void J() {
        this.G = false;
        requestLayout();
    }

    public final boolean K(COUIChip cOUIChip, int i, ViewGroup.LayoutParams layoutParams) {
        if ((cOUIChip != this.d0 || this.I) && ((cOUIChip != this.e0 || this.L) && !this.m.remove(cOUIChip))) {
            return false;
        }
        o(cOUIChip);
        addViewInLayout(cOUIChip, i, layoutParams, true);
        return true;
    }

    public final void L(COUIChip cOUIChip) {
        if (this.f0 == null) {
            this.f0 = new ArrayList<>();
        }
        if (this.f0.contains(cOUIChip)) {
            return;
        }
        this.f0.add(cOUIChip);
        startViewTransition(cOUIChip);
    }

    public final void M(COUIChip cOUIChip) {
        if (cOUIChip != null) {
            cOUIChip.i(cOUIChip.getLeft(), cOUIChip.getTop(), cOUIChip.getRight(), cOUIChip.getBottom(), N());
        }
    }

    public final boolean N() {
        if (this.W) {
            return false;
        }
        return this.R;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        COUIEditText cOUIEditText;
        if (this.Q && view == (cOUIEditText = this.i0)) {
            super.addView(cOUIEditText, i, layoutParams);
        }
        if (!(view instanceof COUIChip)) {
            sd2.c("COUIChipGroup", "Child must be a COUIChip!");
            return;
        }
        if (this.l.contains(view)) {
            sd2.c("COUIChipGroup", "addView: chip already exists!");
            return;
        }
        if (i > this.l.size() || i < 0) {
            i = this.l.size();
        }
        COUIChip cOUIChip = (COUIChip) view;
        this.l.add(i, cOUIChip);
        cOUIChip.e(this);
        if (this.m.contains(view)) {
            i = w(i);
        }
        int i2 = this.x;
        if (i2 != -1 && i > i2) {
            this.m.add(cOUIChip);
            view.setLayoutParams(layoutParams);
        } else {
            super.addView(view, i, layoutParams);
            if (this.Q) {
                bringChildToFront(this.i0);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        this.W = false;
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.p.h();
    }

    @NonNull
    public List<Integer> getCheckedChipIds() {
        return this.p.g(this);
    }

    public int getChipCount() {
        return this.l.size();
    }

    public int getChipSpacingHorizontal() {
        return this.r;
    }

    public int getChipSpacingVertical() {
        return this.q;
    }

    public int getCollapsedMaxRows() {
        return this.t;
    }

    @Nullable
    public EditText getEdittext() {
        return this.i0;
    }

    public int getRowCount() {
        return this.s;
    }

    public final void m() {
        if (this.D && !this.G) {
            I();
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ChipGroup can not collapse: ");
        sb.append(this.D ? "Already collapse!" : "Not collapsable!");
        sd2.g("COUIChipGroup", sb.toString());
    }

    public final COUIChip n(boolean z) throws Resources.NotFoundException {
        int i;
        COUIChip cOUIChip = new COUIChip(getContext(), null, R$attr.couiChipStyle, R$style.Widget_COUI_Chip_Suggestion_Collapsable);
        cOUIChip.setId(z ? R$id.coui_chip_group_collapse_button : R$id.coui_chip_group_expand_button);
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), z ? R$drawable.ic_chip_collapse : R$drawable.ic_chip_expand, getContext().getTheme());
        if (drawable != null && (i = this.B) != Integer.MAX_VALUE) {
            drawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        int i2 = this.C;
        if (i2 != Integer.MAX_VALUE) {
            cOUIChip.setUncheckedBackgroundColor(i2);
        }
        cOUIChip.setChipIcon(drawable);
        cOUIChip.setChipIconVisible(true);
        cOUIChip.e(this);
        cOUIChip.setOnClickListener(z ? new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eb2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.I();
            }
        } : new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fb2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.J();
            }
        });
        return cOUIChip;
    }

    public final void o(COUIChip cOUIChip) {
        if (this.f0 == null) {
            this.f0 = new ArrayList<>();
        }
        this.f0.remove(cOUIChip);
        endViewTransition(cOUIChip);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.j0;
        int iDiff = configuration2 != null ? configuration2.diff(configuration) : 0;
        if ((iDiff & 128) != 0 || (iDiff & 1024) != 0) {
            this.W = true;
        }
        super.onConfigurationChanged(configuration);
        this.j0 = configuration;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.w;
        if (i != -1) {
            this.p.c(i);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(getRowCount(), D() ? getChipCount() : -1, false, E() ? 1 : 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int marginEnd;
        int marginStart;
        int i6 = 0;
        this.F = false;
        this.E = false;
        int i7 = 1;
        if (getChildCount() == 0) {
            this.s = 0;
        } else {
            this.s = 1;
        }
        boolean z2 = ViewCompat.getLayoutDirection(this) == 1;
        ArrayList<COUIChip> arrayList = this.o;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<COUIChip> it = this.o.iterator();
            while (it.hasNext()) {
                COUIChip next = it.next();
                if (!K(next, x(next), next.getLayoutParams())) {
                    it.remove();
                }
            }
        }
        ArrayList<COUIChip> arrayList2 = this.n;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<COUIChip> it2 = this.n.iterator();
            while (it2.hasNext()) {
                COUIChip next2 = it2.next();
                if (z2) {
                    next2.layout(next2.getRight() - r(next2), next2.getTop(), next2.getRight(), next2.getBottom());
                } else {
                    next2.layout(next2.getLeft(), next2.getTop(), next2.getLeft() + r(next2), next2.getBottom());
                }
                if (!v(next2)) {
                    it2.remove();
                }
            }
        }
        int paddingRight = z2 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z2 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i8 = i3 - i;
        int i9 = i8 - paddingLeft;
        int childCount = getChildCount();
        int i10 = 0;
        int iR = paddingRight;
        int i11 = paddingTop;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt == this.i0) {
                i5 = i7;
            } else if (childAt.getVisibility() == 8) {
                childAt.setTag(R$id.row_index_key, -1);
                i5 = i7;
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof e) {
                    e eVar = (e) layoutParams;
                    marginStart = MarginLayoutParamsCompat.getMarginStart(eVar);
                    marginEnd = MarginLayoutParamsCompat.getMarginEnd(eVar);
                } else {
                    marginEnd = i6;
                    marginStart = marginEnd;
                }
                int iR2 = iR + marginStart + r(childAt);
                if (!D() && iR2 > i9) {
                    paddingTop = i11 + this.q;
                    this.s += i7;
                    iR = paddingRight;
                }
                childAt.setTag(R$id.row_index_key, Integer.valueOf(this.s - i7));
                int i12 = iR + marginStart;
                int measuredWidth = childAt.getMeasuredWidth() + i12;
                i5 = i7;
                int measuredHeight = paddingTop + childAt.getMeasuredHeight();
                if (z2) {
                    childAt.layout(i8 - measuredWidth, paddingTop, (i8 - iR) - marginStart, measuredHeight);
                } else {
                    childAt.layout(i12, paddingTop, measuredWidth, measuredHeight);
                }
                if (childAt instanceof COUIChip) {
                    M((COUIChip) childAt);
                }
                iR += marginStart + marginEnd + r(childAt) + this.r;
                i11 = measuredHeight;
            }
            i10++;
            i7 = i5;
            i6 = 0;
        }
        boolean z3 = i7;
        if (this.D && this.j + iR > i9) {
            this.s++;
        }
        if (this.Q) {
            if (!z2) {
                if (this.M) {
                    COUIEditText cOUIEditText = this.i0;
                    cOUIEditText.layout(paddingRight, this.q + i11, cOUIEditText.getMeasuredWidth() + paddingRight, i11 + this.q + this.i0.getMeasuredHeight());
                } else {
                    COUIEditText cOUIEditText2 = this.i0;
                    cOUIEditText2.layout(iR, paddingTop, cOUIEditText2.getMeasuredWidth() + iR, this.i0.getMeasuredHeight() + paddingTop);
                }
                COUIEditText cOUIEditText3 = this.i0;
                ((COUIChipGroupEditText) cOUIEditText3).i(cOUIEditText3.getLeft(), this.i0.getTop(), this.i0.getRight(), this.i0.getBottom(), N());
            } else if (this.M) {
                COUIEditText cOUIEditText4 = this.i0;
                cOUIEditText4.layout(paddingLeft, i11 + this.q, paddingLeft - cOUIEditText4.getMeasuredWidth(), paddingTop + this.i0.getMeasuredHeight());
            } else {
                COUIEditText cOUIEditText5 = this.i0;
                int i13 = i9 - iR;
                cOUIEditText5.layout(i13, paddingTop, cOUIEditText5.getMeasuredWidth() + i13, this.i0.getMeasuredHeight() + paddingTop);
            }
        }
        ArrayList<COUIChip> arrayList3 = this.o;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator<COUIChip> it3 = this.o.iterator();
            while (it3.hasNext()) {
                it3.next().a(z3, N());
            }
            this.o.clear();
        }
        ArrayList<COUIChip> arrayList4 = this.n;
        if (arrayList4 == null || arrayList4.isEmpty()) {
            return;
        }
        Iterator<COUIChip> it4 = this.n.iterator();
        while (it4.hasNext()) {
            it4.next().a(false, N());
        }
        this.n.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0368 A[PHI: r1 r3
  0x0368: PHI (r1v31 int) = (r1v30 int), (r1v30 int), (r1v35 int) binds: [B:125:0x0271, B:127:0x0279, B:149:0x0364] A[DONT_GENERATE, DONT_INLINE]
  0x0368: PHI (r3v3 int) = (r3v2 int), (r3v2 int), (r3v25 int) binds: [B:125:0x0271, B:127:0x0279, B:149:0x0364] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v74, types: [int] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [int] */
    /* JADX WARN: Type inference failed for: r21v4 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int i3;
        boolean z;
        COUIChip cOUIChipS;
        int i4;
        int i5;
        boolean z2;
        int measuredHeight;
        int i6;
        int i7;
        ?? r21;
        int i8;
        COUIChip cOUIChip;
        int i9;
        int i10;
        int i11;
        boolean z3;
        int i12;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i13 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i13 - getPaddingRight();
        this.x = -1;
        boolean z4 = true;
        int chipCount = getChipCount() - 1;
        while (true) {
            i3 = 8;
            if (chipCount < 0) {
                z = z4;
                cOUIChipS = null;
                break;
            }
            cOUIChipS = s(chipCount);
            z = z4;
            if (cOUIChipS.getVisibility() != 8) {
                break;
            }
            chipCount--;
            z4 = z;
        }
        int iR = paddingLeft;
        int i14 = paddingTop;
        boolean z5 = z;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        boolean z6 = false;
        while (true) {
            if (i15 >= getChipCount()) {
                i4 = paddingTop;
                i5 = i15;
                break;
            }
            int i18 = i15;
            COUIChip cOUIChipS2 = s(i18);
            if (cOUIChipS2.getVisibility() == i3) {
                int i19 = paddingTop;
                i10 = paddingRight;
                i12 = i19;
                i5 = i18;
                cOUIChip = cOUIChipS;
            } else {
                cOUIChipS2.forceLayout();
                measureChild(cOUIChipS2, i, i2);
                ViewGroup.LayoutParams layoutParams = cOUIChipS2.getLayoutParams();
                if (layoutParams instanceof e) {
                    e eVar = (e) layoutParams;
                    int i20 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                    int i21 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
                    i7 = i20;
                    i6 = i21;
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                int i22 = paddingRight;
                if (this.D && this.G && z5 == this.t) {
                    int i23 = iR + i7;
                    r21 = z5;
                    i8 = i6;
                    cOUIChip = cOUIChipS;
                    i9 = i7;
                    i5 = i18;
                    i4 = paddingTop;
                    i10 = i22;
                    if (!z(i23, i8, i10, cOUIChipS2, cOUIChip)) {
                        iR += this.j + this.r;
                        z6 = z;
                        break;
                    } else {
                        this.x = i5;
                        i17 = iR + this.j;
                    }
                } else {
                    r21 = z5;
                    i8 = i6;
                    cOUIChip = cOUIChipS;
                    i9 = i7;
                    i5 = i18;
                    i4 = paddingTop;
                    i10 = i22;
                }
                if (iR + i9 + r(cOUIChipS2) <= i10 || D()) {
                    i11 = i8;
                    z3 = r21;
                } else {
                    ?? r1 = r21 + 1;
                    i11 = i8;
                    if (r1 > this.t) {
                        z6 = z;
                    }
                    iR = getPaddingLeft();
                    i14 = i4 + this.q;
                    z3 = r1;
                }
                int iR2 = iR + i9 + r(cOUIChipS2);
                boolean z7 = z3;
                int iMax = Math.max(i14 + cOUIChipS2.getMeasuredHeight(), i4);
                if (iR2 > i16) {
                    i16 = iR2;
                }
                iR += i9 + i11 + r(cOUIChipS2) + this.r;
                if (i5 == getChipCount() - 1) {
                    if (this.D && !this.G && z6) {
                        int i24 = this.j;
                        if (iR + i24 <= i10) {
                            i16 = iR + i24;
                            iR += this.r + i24;
                        } else {
                            int iMax2 = Math.max(i16 + i11, i24);
                            iMax += this.q + this.j;
                            iR = getPaddingLeft() + this.j + this.r;
                            i16 = iMax2;
                        }
                    } else {
                        i16 += i11;
                    }
                }
                if (indexOfChild(cOUIChipS2) == -1 && this.m.contains(cOUIChipS2) && !this.o.contains(cOUIChipS2) && this.D) {
                    this.o.add(cOUIChipS2);
                }
                i12 = iMax;
                z5 = z7;
            }
            i15 = i5 + 1;
            int i25 = i10;
            paddingTop = i12;
            paddingRight = i25;
            cOUIChipS = cOUIChip;
            i3 = 8;
        }
        if (A() && !B() && z6) {
            if (this.d0.getLayoutParams() == null) {
                this.d0.setLayoutParams(q());
            }
            measureChild(this.d0, i, i2);
            if (this.L && !this.n.contains(this.e0)) {
                this.n.add(this.e0);
            }
            if (!this.I && !this.o.contains(this.d0)) {
                this.o.add(this.d0);
            }
        } else if (A() && B() && z6) {
            if (this.e0.getLayoutParams() == null) {
                this.e0.setLayoutParams(q());
            }
            measureChild(this.e0, i, i2);
            if (!this.L && !this.o.contains(this.e0)) {
                this.o.add(this.e0);
            }
            if (this.I && !this.n.contains(this.d0)) {
                this.n.add(this.d0);
            }
        } else {
            if (this.L && !this.n.contains(this.e0)) {
                this.n.add(this.e0);
            }
            if (this.I && !this.n.contains(this.d0)) {
                this.n.add(this.d0);
            }
        }
        int i26 = this.x;
        int i27 = i26 == -1 ? i5 : i26 + 1;
        int iMax3 = Math.max(i16, i17) + getPaddingRight();
        int paddingBottom = i4 + getPaddingBottom();
        int iT = t(size, mode, iMax3);
        if (this.Q && this.i0.isAttachedToWindow()) {
            int width = this.i0.getWidth();
            this.M = false;
            ((COUIChipGroupEditText) this.i0).Y();
            this.i0.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE));
            if (D()) {
                iT += this.r + this.i0.getMeasuredWidth();
                if (this.l.isEmpty()) {
                    measuredHeight = this.i0.getMeasuredHeight();
                    paddingBottom += measuredHeight;
                }
                if (width != this.i0.getMeasuredWidth()) {
                    z2 = true;
                }
            } else if (this.i0.getMeasuredWidth() > ((iT - getPaddingRight()) - iR) - ((COUIChipGroupEditText) this.i0).getEdittextMinWidth()) {
                if (Build.VERSION.SDK_INT > 29 && this.i0.isSingleLine()) {
                    this.i0.setSingleLine(false);
                    this.i0.setMinHeight(this.A);
                }
                this.i0.measure(View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE));
                this.M = z;
                measuredHeight = this.i0.getMeasuredHeight() + this.q;
                paddingBottom += measuredHeight;
                if (width != this.i0.getMeasuredWidth()) {
                }
            } else {
                if (Build.VERSION.SDK_INT > 29 && !this.i0.isSingleLine()) {
                    this.i0.setSingleLine(true);
                    this.i0.setMinHeight(this.A);
                }
                this.i0.measure(View.MeasureSpec.makeMeasureSpec((iT - getPaddingRight()) - iR, 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE));
                if (width != this.i0.getMeasuredWidth()) {
                }
            }
        } else {
            z2 = false;
        }
        int iT2 = t(size2, mode2, paddingBottom);
        if (N()) {
            if (getAnimatingHeight() == -1.0f) {
                setAnimatingHeight(iT2);
            } else if (this.z != iT2) {
                this.g0.x(iT2);
            }
            this.z = iT2;
            if (getAnimatingWidth() == -1.0f || z2) {
                setAnimatingWidth(iT);
            } else if (this.y != iT) {
                this.h0.x(iT);
            }
            this.y = iT;
        }
        if (this.F || this.E) {
            setMeasuredDimension(iT, iT2);
            return;
        }
        for (int chipCount2 = getChipCount() - 1; chipCount2 >= i27; chipCount2--) {
            COUIChip cOUIChipS3 = s(chipCount2);
            if (cOUIChipS3.getVisibility() != 8 && !this.m.contains(cOUIChipS3)) {
                this.n.add(0, cOUIChipS3);
            }
        }
        if (!N()) {
            setMeasuredDimension(iT, iT2);
            return;
        }
        if (iT2 < getHeight()) {
            iT2 = getHeight();
        }
        if (iT < getWidth()) {
            iT = getWidth();
        }
        setMeasuredDimension(iT, iT2);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view == this.d0) {
            this.I = true;
        }
        if (view == this.e0) {
            this.L = true;
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((view instanceof COUIChip) && !this.m.contains(view)) {
            this.l.remove(view);
        }
        if (view == this.d0) {
            this.I = false;
        }
        if (view == this.e0) {
            this.L = false;
        }
    }

    public final void p() {
        if (this.D && this.G) {
            J();
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ChipGroup can not expand: ");
        sb.append(this.D ? "Already expanded!" : "Not collapsable!");
        sd2.g("COUIChipGroup", sb.toString());
    }

    public ViewGroup.LayoutParams q() {
        int i = this.j;
        return new e(i, i);
    }

    public final int r(View view) {
        if (!(view instanceof COUIChip)) {
            return view.getMeasuredWidth();
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.width >= 0) {
            return view.getMeasuredWidth();
        }
        com.coui.appcompat.chip.c chipDrawable = ((COUIChip) view).getChipDrawable();
        if (chipDrawable != null) {
            chipDrawable.q0(this.k);
        }
        return this.k[0];
    }

    public COUIChip s(int i) {
        return this.l.get(i);
    }

    public void setChipGroupAnimationsEnabled(boolean z) {
        this.R = z;
    }

    public void setChipGroupLayoutAnimationCallback(c cVar) {
    }

    public void setChipSpacing(@Dimension int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(@Dimension int i) {
        if (this.r != i) {
            this.r = i;
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(@DimenRes int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(@DimenRes int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(@Dimension int i) {
        if (this.q != i) {
            this.q = i;
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(@DimenRes int i) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i));
    }

    public void setCollapsableButtonBackgroundColor(@ColorInt int i) {
        this.C = i;
        COUIChip cOUIChip = this.e0;
        if (cOUIChip != null) {
            cOUIChip.setUncheckedBackgroundColor(i);
        }
        COUIChip cOUIChip2 = this.d0;
        if (cOUIChip2 != null) {
            cOUIChip2.setUncheckedBackgroundColor(this.C);
        }
    }

    public void setCollapsableButtonIconTint(@ColorInt int i) {
        this.B = i;
        COUIChip cOUIChip = this.e0;
        if (cOUIChip != null && cOUIChip.getChipIcon() != null) {
            this.e0.getChipIcon().setColorFilter(this.B, PorterDuff.Mode.SRC_IN);
        }
        COUIChip cOUIChip2 = this.d0;
        if (cOUIChip2 == null || cOUIChip2.getChipIcon() == null) {
            return;
        }
        this.d0.getChipIcon().setColorFilter(this.B, PorterDuff.Mode.SRC_IN);
    }

    public void setCollapsedMaxRows(@IntRange(from = 1) int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("collapsedMaxRows must be greater than 0");
        }
        if (this.t != i) {
            this.t = i;
            if (this.D) {
                requestLayout();
            }
        }
    }

    public void setIsCollapsable(boolean z) {
        if (D()) {
            sd2.c("COUIChipGroup", "Single line mode! Cannot set collapsable mode!");
            return;
        }
        if (this.D != z) {
            this.D = z;
            if (z) {
                if (this.e0 == null) {
                    this.e0 = n(false);
                }
                if (this.d0 == null) {
                    this.d0 = n(true);
                }
            }
            requestLayout();
        }
    }

    public void setIsCollapsed(boolean z) {
        if (z != this.G) {
            if (z) {
                m();
                return;
            } else {
                p();
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ChipGroup already ");
        sb.append(this.G ? "collapsed!" : "expanded");
        sd2.g("COUIChipGroup", sb.toString());
    }

    public void setOnCheckedStateChangeListener(@Nullable f fVar) {
    }

    public void setOnChipGroupCollapsableButtonClickListener(g gVar) {
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.i.i = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.p.l(z);
    }

    public void setSingleLine(boolean z) {
        if (A()) {
            sd2.c("COUIChipGroup", "collapsable mode!");
        } else if (this.H != z) {
            this.H = z;
            requestLayout();
        }
    }

    public void setSingleSelection(boolean z) {
        this.p.m(z);
    }

    public int u(@NonNull View view) {
        Object tag = view.getTag(R$id.row_index_key);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    public final boolean v(COUIChip cOUIChip) {
        if ((cOUIChip != this.d0 || !this.I) && ((cOUIChip != this.e0 || !this.L) && !this.m.add(cOUIChip))) {
            return false;
        }
        L(cOUIChip);
        removeViewInLayout(cOUIChip);
        return true;
    }

    public final int w(int i) {
        if (!this.D || !this.G || this.m.isEmpty()) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            while (i2 < this.l.size() && this.l.get(i2) != getChildAt(i3)) {
                i2++;
            }
            if (i2 == this.l.size()) {
                return i2;
            }
            if (i2 >= i) {
                break;
            }
        }
        if (i2 != i) {
            sd2.g("COUIChipGroup", "addView index changed from " + i + " to " + i2);
        }
        return i2;
    }

    public int x(COUIChip cOUIChip) {
        return this.l.indexOf(cOUIChip);
    }

    public final void y() {
        a aVar = new a("ChipGroupAnimatorImpl");
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.l(0.35f);
        cVar.i(0.0f);
        com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, aVar);
        this.g0 = bVar;
        bVar.E(cVar);
        this.g0.a(new COUIDynamicAnimation.q() { // from class: com.oplus.aiunit.vision.gb2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f2, float f3) {
                COUIChipGroup.c(this.a, cOUIDynamicAnimation, z, f2, f3);
            }
        });
        b bVar2 = new b("ChipGroupAnimatorImpl");
        com.coui.appcompat.animation.dynamicanimation.c cVar2 = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar2.l(0.35f);
        cVar2.i(0.0f);
        com.coui.appcompat.animation.dynamicanimation.b bVar3 = new com.coui.appcompat.animation.dynamicanimation.b(this, bVar2);
        this.h0 = bVar3;
        bVar3.E(cVar2);
        this.h0.a(new COUIDynamicAnimation.q() { // from class: com.oplus.aiunit.vision.hb2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f2, float f3) {
                COUIChipGroup.a(this.a, cOUIDynamicAnimation, z, f2, f3);
            }
        });
    }

    public final boolean z(int i, int i2, int i3, View view, View view2) {
        return view == view2 ? i + r(view) <= i3 : (((i + r(view)) + i2) + this.r) + this.j <= i3;
    }

    public COUIChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiChipGroupStyle);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public COUIChipGroup(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, l0);
    }

    public COUIChipGroup(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        h hVar = new h(this, null);
        this.i = hVar;
        this.k = new int[2];
        this.l = new ArrayList<>();
        this.m = new HashSet<>();
        this.n = new ArrayList<>();
        this.o = new ArrayList<>();
        com.coui.appcompat.chip.b<COUIChip> bVar = new com.coui.appcompat.chip.b<>();
        this.p = bVar;
        this.u = -1;
        this.v = -1;
        this.x = -1;
        this.A = 0;
        this.B = Integer.MAX_VALUE;
        this.C = Integer.MAX_VALUE;
        this.E = false;
        this.F = false;
        this.I = false;
        this.L = false;
        this.M = false;
        this.Q = false;
        this.R = true;
        this.W = false;
        this.i0 = null;
        this.j0 = null;
        F(context, attributeSet, i, i2);
        y();
        this.j = getResources().getDimensionPixelSize(R$dimen.coui_chip_group_collapsable_button_size);
        bVar.setOnCheckedStateChangeListener(new b.a() { // from class: com.oplus.aiunit.vision.db2
            @Override // com.coui.appcompat.chip.b.a
            public final void onCheckedStateChanged(Set set) {
                this.a.getClass();
            }
        });
        super.setOnHierarchyChangeListener(hVar);
        ViewCompat.setImportantForAccessibility(this, 1);
        cc2.c(this, false);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        if (this.Q) {
            this.i0 = new COUIChipGroupEditText(context);
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_chip_suggest_style_height);
            this.A = dimensionPixelOffset;
            this.i0.setMinHeight(dimensionPixelOffset);
            addView(this.i0);
        }
        this.j0 = getResources().getConfiguration();
    }
}
