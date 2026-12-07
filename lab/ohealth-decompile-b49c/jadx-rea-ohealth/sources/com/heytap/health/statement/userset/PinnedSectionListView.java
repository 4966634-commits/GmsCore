package com.heytap.health.statement.userset;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SectionIndexer;

/* loaded from: classes11.dex */
public class PinnedSectionListView extends ListView {
    public final Rect i;
    public final PointF j;
    public int k;
    public View l;
    public MotionEvent m;
    public GradientDrawable n;
    public int o;
    public int p;
    public AbsListView.OnScrollListener q;
    public d r;
    public d s;
    public int t;
    public boolean u;
    public final AbsListView.OnScrollListener v;
    public final DataSetObserver w;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PinnedSectionListView.this.m();
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PinnedSectionListView.this.m();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            PinnedSectionListView.this.m();
        }
    }

    public class c implements AbsListView.OnScrollListener {
        public c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            AbsListView.OnScrollListener onScrollListener = PinnedSectionListView.this.q;
            if (onScrollListener != null) {
                onScrollListener.onScroll(absListView, i, i2, i3);
            }
            ListAdapter adapter = PinnedSectionListView.this.getAdapter();
            if (adapter == null || i2 == 0) {
                return;
            }
            if (PinnedSectionListView.i(adapter, adapter.getItemViewType(i))) {
                if (PinnedSectionListView.this.getChildAt(0).getTop() == PinnedSectionListView.this.getPaddingTop()) {
                    PinnedSectionListView.this.c();
                    return;
                } else {
                    PinnedSectionListView.this.d(i, i, i2);
                    return;
                }
            }
            int iE = PinnedSectionListView.this.e(i);
            if (iE > -1) {
                PinnedSectionListView.this.d(iE, i, i2);
            } else {
                PinnedSectionListView.this.c();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            AbsListView.OnScrollListener onScrollListener = PinnedSectionListView.this.q;
            if (onScrollListener != null) {
                onScrollListener.onScrollStateChanged(absListView, i);
            }
        }
    }

    public static class d {
        public View a;
        public int b;
        public long c;
    }

    public interface e extends ListAdapter {
        boolean a(int i);
    }

    public PinnedSectionListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new Rect();
        this.j = new PointF();
        this.u = true;
        this.v = new c();
        this.w = new b();
        h();
    }

    public static boolean i(ListAdapter listAdapter, int i) {
        if (listAdapter instanceof HeaderViewListAdapter) {
            listAdapter = ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        }
        return ((e) listAdapter).a(i);
    }

    public final void a() {
        this.l = null;
        MotionEvent motionEvent = this.m;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.m = null;
        }
    }

    public void b(int i) {
        d dVar = this.r;
        this.r = null;
        if (dVar == null) {
            dVar = new d();
        }
        View view = getAdapter().getView(i, dVar.a, this);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
            view.setLayoutParams(layoutParams);
        }
        int mode = View.MeasureSpec.getMode(layoutParams.height);
        int size = View.MeasureSpec.getSize(layoutParams.height);
        if (mode == 0) {
            mode = 1073741824;
        }
        int height = (getHeight() - getListPaddingTop()) - getListPaddingBottom();
        if (size > height) {
            size = height;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getWidth() - getListPaddingLeft()) - getListPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec(size, mode));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        this.t = 0;
        dVar.a = view;
        dVar.b = i;
        dVar.c = getAdapter().getItemId(i);
        this.s = dVar;
    }

    public void c() {
        d dVar = this.s;
        if (dVar != null) {
            this.r = dVar;
            this.s = null;
        }
    }

    public void d(int i, int i2, int i3) {
        if (i3 < 2) {
            c();
            return;
        }
        d dVar = this.s;
        if (dVar != null && dVar.b != i) {
            c();
        }
        if (this.s == null) {
            b(i);
        }
        int i4 = i + 1;
        if (i4 < getCount()) {
            int iF = f(i4, i3 - (i4 - i2));
            if (iF <= -1) {
                this.t = 0;
                this.o = Integer.MAX_VALUE;
                return;
            }
            View childAt = getChildAt(iF - i2);
            int top = childAt.getTop() - (this.s.a.getBottom() + getPaddingTop());
            this.o = top;
            if (top < 0) {
                this.t = top;
            } else {
                this.t = 0;
            }
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        d dVar;
        super.dispatchDraw(canvas);
        if (getAdapter() == null || (dVar = this.s) == null || !this.u || dVar == null) {
            return;
        }
        int listPaddingLeft = getListPaddingLeft();
        int listPaddingTop = getListPaddingTop();
        View view = this.s.a;
        canvas.save();
        canvas.clipRect(listPaddingLeft, listPaddingTop, view.getWidth() + listPaddingLeft, view.getHeight() + (this.n == null ? 0 : Math.min(this.p, this.o)) + listPaddingTop);
        canvas.translate(listPaddingLeft, listPaddingTop + this.t);
        drawChild(canvas, this.s.a, getDrawingTime());
        GradientDrawable gradientDrawable = this.n;
        if (gradientDrawable != null && this.o > 0) {
            gradientDrawable.setBounds(this.s.a.getLeft(), this.s.a.getBottom(), this.s.a.getRight(), this.s.a.getBottom() + this.p);
            this.n.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        d dVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0 && this.l == null && (dVar = this.s) != null && k(dVar.a, x, y)) {
            this.l = this.s.a;
            PointF pointF = this.j;
            pointF.x = x;
            pointF.y = y;
            this.m = MotionEvent.obtain(motionEvent);
        }
        View view = this.l;
        if (view == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (k(view, x, y)) {
            this.l.dispatchTouchEvent(motionEvent);
        }
        if (action == 1) {
            super.dispatchTouchEvent(motionEvent);
            l();
            a();
        } else if (action == 3) {
            a();
        } else if (action == 2 && Math.abs(y - this.j.y) > this.k) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            this.l.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            super.dispatchTouchEvent(this.m);
            super.dispatchTouchEvent(motionEvent);
            a();
        }
        return true;
    }

    public int e(int i) {
        ListAdapter adapter = getAdapter();
        if (i >= adapter.getCount()) {
            return -1;
        }
        if (adapter instanceof SectionIndexer) {
            SectionIndexer sectionIndexer = (SectionIndexer) adapter;
            int positionForSection = sectionIndexer.getPositionForSection(sectionIndexer.getSectionForPosition(i));
            if (i(adapter, adapter.getItemViewType(positionForSection))) {
                return positionForSection;
            }
        }
        while (i >= 0) {
            if (i(adapter, adapter.getItemViewType(i))) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public int f(int i, int i2) {
        ListAdapter adapter = getAdapter();
        int count = adapter.getCount();
        if (getLastVisiblePosition() >= count) {
            return -1;
        }
        if (i + i2 >= count) {
            i2 = count - i;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            if (i(adapter, adapter.getItemViewType(i4))) {
                return i4;
            }
        }
        return -1;
    }

    public void g(boolean z) {
        if (z) {
            if (this.n == null) {
                this.n = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#ffa0a0a0"), Color.parseColor("#50a0a0a0"), Color.parseColor("#00a0a0a0")});
                this.p = (int) (getResources().getDisplayMetrics().density * 8.0f);
                return;
            }
            return;
        }
        if (this.n != null) {
            this.n = null;
            this.p = 0;
        }
    }

    public final void h() {
        setOnScrollListener(this.v);
        this.k = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        g(true);
    }

    public boolean j() {
        return this.u;
    }

    public final boolean k(View view, float f, float f2) {
        view.getHitRect(this.i);
        Rect rect = this.i;
        int i = rect.top;
        int i2 = this.t;
        rect.top = i + i2;
        rect.bottom += i2 + getPaddingTop();
        this.i.left += getPaddingLeft();
        this.i.right -= getPaddingRight();
        return this.i.contains((int) f, (int) f2);
    }

    public final boolean l() {
        AdapterView.OnItemClickListener onItemClickListener;
        if (this.s == null || (onItemClickListener = getOnItemClickListener()) == null || !getAdapter().isEnabled(this.s.b)) {
            return false;
        }
        View view = this.s.a;
        playSoundEffect(0);
        if (view != null) {
            view.sendAccessibilityEvent(1);
        }
        d dVar = this.s;
        onItemClickListener.onItemClick(this, view, dVar.b, dVar.c);
        return true;
    }

    public void m() {
        int firstVisiblePosition;
        int iE;
        c();
        ListAdapter adapter = getAdapter();
        if (adapter == null || adapter.getCount() <= 0 || (iE = e((firstVisiblePosition = getFirstVisiblePosition()))) == -1) {
            return;
        }
        d(iE, firstVisiblePosition, getLastVisiblePosition() - firstVisiblePosition);
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.s == null || ((i3 - i) - getPaddingLeft()) - getPaddingRight() == this.s.a.getWidth()) {
            return;
        }
        m();
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        post(new a());
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        if (onScrollListener == this.v) {
            super.setOnScrollListener(onScrollListener);
        } else {
            this.q = onScrollListener;
        }
    }

    public void setPinnedSectionEnable(boolean z) {
        this.u = z;
    }

    public void setShadowVisible(boolean z) {
        g(z);
        d dVar = this.s;
        if (dVar != null) {
            View view = dVar.a;
            invalidate(view.getLeft(), view.getTop(), view.getRight(), view.getBottom() + this.p);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        if (listAdapter != null) {
            if (!(listAdapter instanceof e)) {
                throw new IllegalArgumentException("Does your adapter implement PinnedSectionListAdapter?");
            }
            if (listAdapter.getViewTypeCount() < 2) {
                throw new IllegalArgumentException("Does your adapter handle at least two types of views in getViewTypeCount() method: items and sections?");
            }
        }
        ListAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.unregisterDataSetObserver(this.w);
        }
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.w);
        }
        if (adapter != listAdapter) {
            c();
        }
        super.setAdapter(listAdapter);
    }

    public PinnedSectionListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new Rect();
        this.j = new PointF();
        this.u = true;
        this.v = new c();
        this.w = new b();
        h();
    }
}
