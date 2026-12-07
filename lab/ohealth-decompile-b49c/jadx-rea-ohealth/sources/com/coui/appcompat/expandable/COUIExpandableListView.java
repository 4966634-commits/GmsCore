package com.coui.appcompat.expandable;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.HeterogeneousExpandableList;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.yd2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class COUIExpandableListView extends ExpandableListView {
    public ExpandableListView.OnGroupClickListener i;
    public f j;

    public class a implements ExpandableListView.OnGroupClickListener {
        public a() {
        }

        @Override // android.widget.ExpandableListView.OnGroupClickListener
        public boolean onGroupClick(ExpandableListView expandableListView, View view, int i, long j) {
            ExpandableListView expandableListView2;
            int i2;
            if (COUIExpandableListView.this.i != null) {
                expandableListView2 = expandableListView;
                i2 = i;
                if (!COUIExpandableListView.this.i.onGroupClick(expandableListView2, view, i2, j)) {
                }
                return true;
            }
            expandableListView2 = expandableListView;
            i2 = i;
            COUIExpandableListView cOUIExpandableListView = COUIExpandableListView.this;
            if (ExpandableListView.getPackedPositionGroup(cOUIExpandableListView.getExpandableListPosition(cOUIExpandableListView.getLastVisiblePosition())) == i2) {
                COUIExpandableListView cOUIExpandableListView2 = COUIExpandableListView.this;
                if (cOUIExpandableListView2.getChildAt(cOUIExpandableListView2.getChildCount() - 1).getBottom() >= COUIExpandableListView.this.getHeight() - COUIExpandableListView.this.getListPaddingBottom() && !expandableListView2.isGroupExpanded(i2)) {
                    return false;
                }
            }
            COUIExpandableListView.this.playSoundEffect(0);
            if (expandableListView2.isGroupExpanded(i2)) {
                COUIExpandableListView.this.collapseGroup(i2);
            } else {
                COUIExpandableListView.this.expandGroup(i2);
            }
            return true;
        }
    }

    public static class b extends View {
        public List<View> i;
        public Drawable j;
        public int k;
        public int l;

        public b(Context context) {
            super(context);
            this.i = new ArrayList();
            cc2.c(this, false);
        }

        public void a(View view) {
            this.i.add(view);
        }

        public void b() {
            this.i.clear();
        }

        public void c(Drawable drawable, int i, int i2) {
            if (drawable != null) {
                this.j = drawable;
                this.k = i;
                this.l = i2;
                drawable.setBounds(0, 0, i, i2);
            }
        }

        @Override // android.view.View
        public void dispatchDraw(Canvas canvas) {
            canvas.save();
            Drawable drawable = this.j;
            if (drawable != null) {
                drawable.setBounds(0, 0, this.k, this.l);
            }
            int size = this.i.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                View view = this.i.get(i2);
                canvas.save();
                int measuredHeight = view.getMeasuredHeight();
                i += measuredHeight;
                canvas.clipRect(0, 0, getWidth(), measuredHeight);
                view.draw(canvas);
                canvas.restore();
                Drawable drawable2 = this.j;
                if (drawable2 != null) {
                    i += this.l;
                    drawable2.draw(canvas);
                    canvas.translate(0.0f, this.l);
                }
                canvas.translate(0.0f, measuredHeight);
                if (i > canvas.getHeight()) {
                    break;
                }
            }
            canvas.restore();
        }

        @Override // android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            int i5 = i4 - i2;
            int size = this.i.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                View view = this.i.get(i7);
                int measuredHeight = view.getMeasuredHeight();
                view.layout(i, i2, view.getMeasuredWidth() + i, measuredHeight + i2);
                i6 = i6 + measuredHeight + this.l;
                if (i6 > i5) {
                    return;
                }
            }
        }
    }

    public static abstract class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    public static class d extends ValueAnimator {
        public WeakReference<COUIExpandableListView> i;
        public boolean j;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ boolean i;
            public final /* synthetic */ int j;
            public final /* synthetic */ boolean k;
            public final /* synthetic */ View l;
            public final /* synthetic */ e m;

            public a(boolean z, int i, boolean z2, View view, e eVar) {
                this.i = z;
                this.j = i;
                this.k = z2;
                this.l = view;
                this.m = eVar;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i;
                COUIExpandableListView cOUIExpandableListView = (COUIExpandableListView) d.this.i.get();
                if (cOUIExpandableListView == null) {
                    Log.e("COUIExpandableListView", "onAnimationUpdate: expandable list is null");
                    d.this.e();
                    return;
                }
                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(cOUIExpandableListView.getExpandableListPosition(cOUIExpandableListView.getFirstVisiblePosition()));
                long expandableListPosition = cOUIExpandableListView.getExpandableListPosition(cOUIExpandableListView.getLastVisiblePosition());
                int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(expandableListPosition);
                int packedPositionChild = ExpandableListView.getPackedPositionChild(expandableListPosition);
                if (!d.this.j && !this.i && (packedPositionGroup > (i = this.j) || packedPositionGroup2 < i)) {
                    Log.d("COUIExpandableListView", "onAnimationUpdate: all is screen out, first:" + packedPositionGroup + ",groupPos:" + this.j + ",last:" + packedPositionGroup2);
                    d.this.e();
                    return;
                }
                if (!d.this.j && !this.i && this.k && packedPositionGroup2 == this.j && packedPositionChild == 0) {
                    Log.d("COUIExpandableListView", "onAnimationUpdate: expand is screen over, last:" + packedPositionGroup2);
                    d.this.e();
                    return;
                }
                if (d.this.j || !this.i || !this.k || this.l.getBottom() <= cOUIExpandableListView.getBottom()) {
                    d.this.j = false;
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    this.m.f = iIntValue;
                    this.l.getLayoutParams().height = iIntValue;
                    this.l.requestLayout();
                    return;
                }
                Log.d("COUIExpandableListView", "onAnimationUpdate3: " + this.l.getBottom() + Consistents.CONTACT_DOS + cOUIExpandableListView.getBottom());
                d.this.e();
            }
        }

        public d(COUIExpandableListView cOUIExpandableListView, long j, TimeInterpolator timeInterpolator) {
            this.i = new WeakReference<>(cOUIExpandableListView);
            setDuration(j);
            setInterpolator(timeInterpolator);
        }

        public final void e() {
            removeAllUpdateListeners();
            end();
        }

        public void f(boolean z, boolean z2, int i, View view, e eVar, int i2, int i3) {
            this.j = true;
            setIntValues(i2, i3);
            removeAllUpdateListeners();
            addUpdateListener(new a(z2, i, z, view, eVar));
        }
    }

    public static class f extends BaseExpandableListAdapter {
        public COUIExpandableListView b;
        public ExpandableListAdapter f;
        public final DataSetObserver g;
        public SparseArray<e> a = new SparseArray<>();
        public SparseArray<d> c = new SparseArray<>();
        public SparseArray<List<View>> d = new SparseArray<>();
        public SparseArray<List<View>> e = new SparseArray<>();

        public class a extends c {
            public final /* synthetic */ b i;
            public final /* synthetic */ int j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, int i) {
                super(null);
                this.i = bVar;
                this.j = i;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.i.b();
                f.this.q(this.j);
                f.this.notifyDataSetChanged();
                this.i.setTag(0);
            }
        }

        public class b extends c {
            public final /* synthetic */ b i;
            public final /* synthetic */ int j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(b bVar, int i) {
                super(null);
                this.i = bVar;
                this.j = i;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.i.b();
                f.this.q(this.j);
                f.this.b.d(this.j);
                this.i.setTag(0);
            }
        }

        public class c extends DataSetObserver {
            public c() {
            }

            @Override // android.database.DataSetObserver
            public void onChanged() {
                f.this.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                f.this.notifyDataSetInvalidated();
            }
        }

        public f(ExpandableListAdapter expandableListAdapter, COUIExpandableListView cOUIExpandableListView) {
            c cVar = new c();
            this.g = cVar;
            this.b = cOUIExpandableListView;
            ExpandableListAdapter expandableListAdapter2 = this.f;
            if (expandableListAdapter2 != null) {
                expandableListAdapter2.unregisterDataSetObserver(cVar);
            }
            this.f = expandableListAdapter;
            expandableListAdapter.registerDataSetObserver(cVar);
        }

        public final void e(View view, int i, int i2) {
            int iM = m(i, i2);
            List<View> arrayList = this.e.get(iM);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(view);
            this.e.put(iM, arrayList);
        }

        public final void f(b bVar, int i, boolean z, int i2) {
            e eVarL = l(i);
            d dVar = this.c.get(i);
            if (dVar == null) {
                dVar = new d(this.b, 400L, new yd2());
                this.c.put(i, dVar);
            } else {
                dVar.removeAllListeners();
                dVar.cancel();
            }
            int i3 = eVarL.f;
            dVar.f(false, z, i, bVar, eVarL, i3 == -1 ? i2 : i3, 0);
            dVar.addListener(new b(bVar, i));
            dVar.start();
            bVar.setTag(2);
        }

        public final void g(b bVar, int i, boolean z, int i2) {
            e eVarL = l(i);
            d dVar = this.c.get(i);
            if (dVar == null) {
                dVar = new d(this.b, 400L, new yd2());
                this.c.put(i, dVar);
            } else {
                dVar.removeAllListeners();
                dVar.cancel();
            }
            int i3 = eVarL.f;
            if (i3 == -1) {
                i3 = 0;
            }
            dVar.f(true, z, i, bVar, eVarL, i3, i2);
            dVar.addListener(new a(bVar, i));
            dVar.start();
            bVar.setTag(1);
        }

        @Override // android.widget.ExpandableListAdapter
        public Object getChild(int i, int i2) {
            return this.f.getChild(i, i);
        }

        @Override // android.widget.ExpandableListAdapter
        public long getChildId(int i, int i2) {
            return this.f.getChildId(i, i2);
        }

        @Override // android.widget.BaseExpandableListAdapter, android.widget.HeterogeneousExpandableList
        public final int getChildType(int i, int i2) {
            if (l(i).a) {
                return Integer.MIN_VALUE;
            }
            return m(i, i2);
        }

        @Override // android.widget.BaseExpandableListAdapter, android.widget.HeterogeneousExpandableList
        public final int getChildTypeCount() {
            ExpandableListAdapter expandableListAdapter = this.f;
            if (expandableListAdapter instanceof HeterogeneousExpandableList) {
                return ((HeterogeneousExpandableList) expandableListAdapter).getChildTypeCount() + 1;
            }
            return 2;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
        @Override // android.widget.ExpandableListAdapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
            boolean z2;
            e eVarL = l(i);
            eVarL.c = z;
            if (!eVarL.a) {
                return this.f.getChildView(i, i2, z, view, viewGroup);
            }
            if (z) {
                z2 = i == getGroupCount() - 1;
            }
            return i(i, z2, view);
        }

        @Override // android.widget.ExpandableListAdapter
        public final int getChildrenCount(int i) {
            if (l(i).a) {
                return 1;
            }
            return this.f.getChildrenCount(i);
        }

        @Override // android.widget.ExpandableListAdapter
        public Object getGroup(int i) {
            return this.f.getGroup(i);
        }

        @Override // android.widget.ExpandableListAdapter
        public int getGroupCount() {
            return this.f.getGroupCount();
        }

        @Override // android.widget.ExpandableListAdapter
        public long getGroupId(int i) {
            return this.f.getGroupId(i);
        }

        @Override // android.widget.ExpandableListAdapter
        public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
            return this.f.getGroupView(i, z, view, viewGroup);
        }

        public ViewGroup.LayoutParams h() {
            return new AbsListView.LayoutParams(-1, -2, 0);
        }

        @Override // android.widget.ExpandableListAdapter
        public boolean hasStableIds() {
            return this.f.hasStableIds();
        }

        public final View i(int i, boolean z, View view) {
            e eVarL = l(i);
            if (!(view instanceof b)) {
                view = new b(this.b.getContext());
                view.setLayoutParams(new AbsListView.LayoutParams(-1, 0));
            }
            b bVar = (b) view;
            bVar.b();
            bVar.c(this.b.getDivider(), this.b.getMeasuredWidth(), this.b.getDividerHeight());
            int iK = k(eVarL.b, i, bVar);
            eVarL.d = bVar;
            eVarL.e = iK;
            Object tag = bVar.getTag();
            int iIntValue = tag != null ? ((Integer) tag).intValue() : 0;
            boolean z2 = eVarL.b;
            if (z2 && iIntValue != 1) {
                g(bVar, i, z, iK);
                return view;
            }
            if (!z2 && iIntValue != 2) {
                f(bVar, i, z, iK);
                return view;
            }
            Log.e("COUIExpandableListView", "getAnimationView: state is no match:" + iIntValue);
            return view;
        }

        @Override // android.widget.ExpandableListAdapter
        public boolean isChildSelectable(int i, int i2) {
            if (l(i).a) {
                return false;
            }
            return this.f.isChildSelectable(i, i2);
        }

        public final View j(int i, int i2) {
            List<View> list = this.d.get(m(i, i2));
            if (list == null || list.isEmpty()) {
                return null;
            }
            return list.remove(0);
        }

        public final int k(boolean z, int i, b bVar) {
            this.b.getChildCount();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.b.getWidth(), 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int bottom = (z && this.b.getLayoutParams().height == -2) ? this.b.getContext().getResources().getDisplayMetrics().heightPixels : this.b.getBottom();
            int childrenCount = this.f.getChildrenCount(i);
            int i2 = 0;
            int measuredHeight = 0;
            while (i2 < childrenCount) {
                View childView = this.f.getChildView(i, i2, i2 == childrenCount + (-1), j(i, i2), this.b);
                e(childView, i, i2);
                AbsListView.LayoutParams layoutParams = (AbsListView.LayoutParams) childView.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = (AbsListView.LayoutParams) h();
                    childView.setLayoutParams(layoutParams);
                }
                int i3 = layoutParams.height;
                int iMakeMeasureSpec3 = i3 > 0 ? View.MeasureSpec.makeMeasureSpec(i3, 1073741824) : iMakeMeasureSpec2;
                childView.setLayoutDirection(this.b.getLayoutDirection());
                childView.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                measuredHeight += childView.getMeasuredHeight();
                bVar.a(childView);
                if ((!z && measuredHeight > bottom) || (z && measuredHeight > bottom * 2)) {
                    return measuredHeight;
                }
                i2++;
            }
            return measuredHeight;
        }

        public final e l(int i) {
            e eVar = this.a.get(i);
            if (eVar != null) {
                return eVar;
            }
            e eVar2 = new e(null);
            this.a.put(i, eVar2);
            return eVar2;
        }

        public final int m(int i, int i2) {
            ExpandableListAdapter expandableListAdapter = this.f;
            if (!(expandableListAdapter instanceof HeterogeneousExpandableList)) {
                return 1;
            }
            int childType = ((HeterogeneousExpandableList) expandableListAdapter).getChildType(i, i2) + 1;
            if (childType >= 0) {
                return childType;
            }
            throw new RuntimeException("getChildType must is greater than 0");
        }

        public final void n() {
            for (int i = 0; i < this.e.size(); i++) {
                List<View> listValueAt = this.e.valueAt(i);
                int iKeyAt = this.e.keyAt(i);
                List<View> arrayList = this.d.get(iKeyAt);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.d.put(iKeyAt, arrayList);
                }
                arrayList.addAll(listValueAt);
            }
            this.e.clear();
        }

        public final boolean o(int i) {
            b bVar;
            b bVar2;
            e eVarL = l(i);
            boolean z = eVarL.a;
            if (z && eVarL.b && (bVar2 = eVarL.d) != null) {
                eVarL.b = false;
                f(bVar2, i, eVarL.c, eVarL.f);
                return false;
            }
            if (!z || eVarL.b || (bVar = eVarL.d) == null) {
                eVarL.a = true;
                eVarL.b = false;
                return true;
            }
            g(bVar, i, eVarL.c, eVarL.e);
            eVarL.b = true;
            return false;
        }

        public final boolean p(int i) {
            e eVarL = l(i);
            if (eVarL.a && eVarL.b) {
                return false;
            }
            eVarL.a = true;
            eVarL.b = true;
            return true;
        }

        public final void q(int i) {
            e eVarL = l(i);
            eVarL.f = -1;
            eVarL.a = false;
            n();
        }
    }

    public COUIExpandableListView(Context context) {
        this(context, null);
    }

    public final void c() {
        setDivider(null);
        setChildDivider(null);
        setGroupIndicator(null);
        super.setOnGroupClickListener(new a());
    }

    @Override // android.widget.ExpandableListView
    public boolean collapseGroup(int i) {
        boolean zO = this.j.o(i);
        if (zO) {
            this.j.notifyDataSetChanged();
        }
        return zO;
    }

    public final void d(int i) {
        super.collapseGroup(i);
    }

    @Override // android.widget.ExpandableListView
    public boolean expandGroup(int i) {
        if (!this.j.p(i)) {
            return false;
        }
        boolean zExpandGroup = super.expandGroup(i);
        if (!zExpandGroup) {
            this.j.q(i);
        }
        return zExpandGroup;
    }

    @Override // android.widget.ExpandableListView
    public void setAdapter(ExpandableListAdapter expandableListAdapter) {
        f fVar = new f(expandableListAdapter, this);
        this.j = fVar;
        super.setAdapter(fVar);
    }

    @Override // android.widget.ExpandableListView
    public void setChildDivider(Drawable drawable) {
        if (drawable != null) {
            throw new RuntimeException("cannot set childDivider.");
        }
        super.setChildDivider(null);
    }

    @Override // android.widget.ListView
    public void setDivider(Drawable drawable) {
        if (drawable != null) {
            throw new RuntimeException("cannot set divider");
        }
        super.setDivider(null);
    }

    @Override // android.widget.ExpandableListView
    public void setGroupIndicator(Drawable drawable) {
        if (drawable != null) {
            throw new RuntimeException("cannot set groupIndicator.");
        }
        super.setGroupIndicator(null);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams.height == -2) {
            throw new RuntimeException("cannot set wrap_content");
        }
        super.setLayoutParams(layoutParams);
    }

    @Override // android.widget.ExpandableListView
    public void setOnGroupClickListener(ExpandableListView.OnGroupClickListener onGroupClickListener) {
        this.i = onGroupClickListener;
    }

    public COUIExpandableListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    public COUIExpandableListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }

    public static class e {
        public boolean a;
        public boolean b;
        public boolean c;
        public b d;
        public int e;
        public int f;

        public e() {
            this.a = false;
            this.b = false;
            this.c = false;
            this.f = -1;
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }
}
