package com.heytap.sporthealth.blib.weiget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.CheckedTextView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes10.dex */
public class ZFlowLayout extends ViewGroup implements View.OnClickListener {
    public ColorStateList A;
    public List<String> B;
    public String[] C;
    public String[] D;
    public float i;
    public float j;
    public boolean k;
    public float l;
    public final List<Line> m;
    public Line n;
    public int o;
    public boolean p;
    public Checkable q;
    public OnItemSelectedListener r;
    public int s;
    public boolean t;
    public int u;
    public ViewGroup.LayoutParams v;
    public float w;
    public int x;
    public int y;
    public boolean z;

    /* renamed from: com.heytap.sporthealth.blib.weiget.ZFlowLayout$1, reason: invalid class name */
    class AnonymousClass1 extends DiffUtil.Callback {
        public final /* synthetic */ ZFlowLayout a;

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areContentsTheSame(int i, int i2) {
            ZFlowLayout zFlowLayout = this.a;
            return Objects.equals(zFlowLayout.C[i], zFlowLayout.D[i2]);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areItemsTheSame(int i, int i2) {
            ZFlowLayout zFlowLayout = this.a;
            return Objects.equals(zFlowLayout.C[i], zFlowLayout.D[i2]);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        @Nullable
        public Object getChangePayload(int i, int i2) {
            return this.a.D[i2];
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getNewListSize() {
            return this.a.D.length;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getOldListSize() {
            return this.a.C.length;
        }
    }

    /* renamed from: com.heytap.sporthealth.blib.weiget.ZFlowLayout$2, reason: invalid class name */
    class AnonymousClass2 implements ListUpdateCallback {
        public final /* synthetic */ List i;
        public final /* synthetic */ ZFlowLayout j;

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onChanged(int i, int i2, @Nullable Object obj) {
            ((TextView) this.j.getChildAt(i)).setText(obj.toString());
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onInserted(int i, int i2) {
            int size = this.i.size() - i2;
            if (size < 0) {
                return;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                i += i3;
                if (i >= this.j.getChildCount()) {
                    this.j.e((String) this.i.get(size));
                } else {
                    this.j.d(i, (String) this.i.get(size));
                }
                this.i.remove(size);
            }
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onMoved(int i, int i2) {
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onRemoved(int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                this.j.removeViewAt(i);
            }
        }
    }

    public class Line {
        public int a = 0;
        public int b = 0;
        public List<View> c = new ArrayList();

        public Line() {
        }

        public void a(View view) {
            this.c.add(view);
            this.a += view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = this.b;
            if (i >= measuredHeight) {
                measuredHeight = i;
            }
            this.b = measuredHeight;
        }

        public int b() {
            return this.c.size();
        }

        public void c(int i, int i2) {
            int i3 = i;
            int iB = b();
            int measuredWidth = (ZFlowLayout.this.getMeasuredWidth() - ZFlowLayout.this.getPaddingLeft()) - ZFlowLayout.this.getPaddingRight();
            if ((measuredWidth - this.a) - (ZFlowLayout.this.i * (iB - 1)) < 0.0f) {
                if (iB == 1) {
                    View view = this.c.get(0);
                    view.layout(i3, i2, view.getMeasuredWidth() + i3, view.getMeasuredHeight() + i2);
                    return;
                }
                return;
            }
            double d = 0.5d;
            int i4 = (int) ((r5 / iB) + 0.5d);
            int i5 = 0;
            while (i5 < iB) {
                View view2 = this.c.get(i5);
                int measuredWidth2 = view2.getMeasuredWidth();
                int measuredHeight = view2.getMeasuredHeight();
                int i6 = (int) (((this.b - measuredHeight) / 2.0d) + d);
                if (i6 < 0) {
                    i6 = 0;
                }
                if (ZFlowLayout.this.t) {
                    measuredWidth2 = (int) ((measuredWidth - (ZFlowLayout.this.i * (ZFlowLayout.this.s - 1))) / ZFlowLayout.this.s);
                    view2.getLayoutParams().width = measuredWidth2;
                    if (i4 > 0) {
                        view2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
                    }
                }
                int i7 = i2 + i6;
                view2.layout(i3, i7, i3 + measuredWidth2, measuredHeight + i7);
                i3 = (int) (i3 + measuredWidth2 + ZFlowLayout.this.i);
                i5++;
                d = 0.5d;
            }
        }
    }

    public interface OnItemSelectedListener {
        void a(View view, int i);
    }

    public ZFlowLayout(Context context) {
        super(context);
        this.i = 0.0f;
        this.j = 20.0f;
        this.k = true;
        this.l = 0.0f;
        this.m = new ArrayList();
        this.n = null;
        this.o = Integer.MAX_VALUE;
        this.s = 3;
        this.t = true;
        this.u = ViewCompat.MEASURED_STATE_MASK;
        this.v = new ViewGroup.LayoutParams(-2, f(28.0f));
        this.w = 13.0f;
        this.x = -1;
        this.y = 17;
        this.z = true;
        this.B = Collections.EMPTY_LIST;
        this.C = new String[0];
        this.D = new String[0];
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        if (this.z && (view instanceof TextView)) {
            ((TextView) view).setOnClickListener(this);
        }
    }

    public CheckedTextView d(int i, String str) {
        CheckedTextView checkedTextViewG = g(str);
        addView(checkedTextViewG, i);
        return checkedTextViewG;
    }

    public CheckedTextView e(String str) {
        CheckedTextView checkedTextViewG = g(str);
        addView(checkedTextViewG);
        return checkedTextViewG;
    }

    public int f(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public CheckedTextView g(String str) {
        CheckedTextView checkedTextView = new CheckedTextView(getContext());
        if (this.B.contains(str)) {
            checkedTextView.setChecked(true);
        }
        ColorStateList colorStateList = this.A;
        if (colorStateList == null) {
            checkedTextView.setTextColor(this.u);
        } else {
            checkedTextView.setTextColor(colorStateList);
        }
        checkedTextView.setLayoutParams(this.v);
        int i = this.x;
        if (i != -1) {
            checkedTextView.setBackgroundResource(i);
        }
        checkedTextView.setTextSize(this.w);
        checkedTextView.setText(str);
        checkedTextView.setTextAlignment(1);
        checkedTextView.setGravity(this.y);
        return checkedTextView;
    }

    public ArrayList<Integer> getSelectedIndexs() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < getChildCount(); i++) {
            if (((Checkable) getChildAt(i)).isChecked()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public final boolean h() {
        this.m.add(this.n);
        if (this.m.size() >= this.o) {
            return false;
        }
        this.n = new Line();
        this.l = 0.0f;
        return true;
    }

    public final void i() {
        if (isAttachedToWindow()) {
            requestLayout();
        }
    }

    public final void j() {
        this.m.clear();
        this.n = new Line();
        this.l = 0.0f;
    }

    public ZFlowLayout k(boolean z) {
        this.z = z;
        return this;
    }

    public ZFlowLayout l(float f) {
        if (this.i != f) {
            this.i = f;
            i();
        }
        return this;
    }

    public ZFlowLayout m(int i) {
        this.s = i;
        return this;
    }

    public ZFlowLayout n(boolean z) {
        this.t = z;
        return this;
    }

    public ZFlowLayout o(float f) {
        if (this.j != f) {
            this.j = f;
            i();
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof Checkable) {
            Checkable checkable = (Checkable) view;
            checkable.setChecked(!checkable.isChecked());
            if (this.p && checkable.isChecked()) {
                Checkable checkable2 = this.q;
                if (checkable2 != null) {
                    checkable2.setChecked(false);
                }
                this.q = checkable;
            } else {
                this.q = null;
            }
            OnItemSelectedListener onItemSelectedListener = this.r;
            if (onItemSelectedListener != null) {
                onItemSelectedListener.a(view, indexOfChild(view));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.k || z) {
            this.k = false;
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int size = this.m.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.m.get(i5).c(paddingLeft, paddingTop);
                paddingTop = (int) (paddingTop + r6.b + this.j);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (getChildCount() == 0) {
            super.onMeasure(i, i2);
            setMeasuredDimension(getWidth(), getMinimumHeight());
            return;
        }
        int size = (View.MeasureSpec.getSize(i) - getPaddingRight()) - getPaddingLeft();
        int size2 = (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        j();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, mode == 1073741824 ? Integer.MIN_VALUE : mode), View.MeasureSpec.makeMeasureSpec(size2, mode2 != 1073741824 ? mode2 : Integer.MIN_VALUE));
                if (this.n == null) {
                    this.n = new Line();
                }
                float measuredWidth = childAt.getMeasuredWidth();
                float f = this.l + measuredWidth;
                this.l = f;
                float f2 = size;
                if (f <= f2 && this.n.b() < this.s) {
                    this.n.a(childAt);
                    float f3 = this.l + this.i;
                    this.l = f3;
                    if (f3 >= f2 && !h()) {
                        break;
                    }
                } else if (this.n.b() == 0) {
                    this.n.a(childAt);
                    if (!h()) {
                        break;
                    }
                } else {
                    if (!h()) {
                        break;
                    }
                    this.n.a(childAt);
                    this.l += measuredWidth + this.i;
                }
            }
        }
        Line line = this.n;
        if (line != null && line.b() > 0 && !this.m.contains(this.n)) {
            this.m.add(this.n);
        }
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = this.m.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size4; i5++) {
            i4 += this.m.get(i5).b;
        }
        setMeasuredDimension(size3, View.resolveSize(((int) (i4 + (this.j * (size4 - 1)))) + getPaddingTop() + getPaddingBottom(), i2));
    }

    public void setOrigin(String[] strArr) {
        if (strArr != null) {
            this.B = Arrays.asList(strArr);
        }
    }

    public ZFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 0.0f;
        this.j = 20.0f;
        this.k = true;
        this.l = 0.0f;
        this.m = new ArrayList();
        this.n = null;
        this.o = Integer.MAX_VALUE;
        this.s = 3;
        this.t = true;
        this.u = ViewCompat.MEASURED_STATE_MASK;
        this.v = new ViewGroup.LayoutParams(-2, f(28.0f));
        this.w = 13.0f;
        this.x = -1;
        this.y = 17;
        this.z = true;
        this.B = Collections.EMPTY_LIST;
        this.C = new String[0];
        this.D = new String[0];
    }
}
