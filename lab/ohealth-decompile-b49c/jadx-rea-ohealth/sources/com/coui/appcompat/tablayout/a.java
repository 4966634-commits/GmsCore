package com.coui.appcompat.tablayout;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.yd2;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class a {
    public static Method n;
    public static Method o;

    @NonNull
    public final COUITabLayout a;

    @NonNull
    public final COUIViewPager2 b;
    public final boolean c;
    public final InterfaceC0183a d;
    public RecyclerView.Adapter e;
    public boolean f;
    public c g;
    public COUITabLayout.c h;
    public RecyclerView.AdapterDataObserver i;
    public SparseIntArray j;
    public Map<Integer, String> k;
    public int l;
    public int m;

    /* renamed from: com.coui.appcompat.tablayout.a$a, reason: collision with other inner class name */
    public interface InterfaceC0183a {
        void a(@NonNull fh2 fh2Var, int i);
    }

    public class b extends RecyclerView.AdapterDataObserver {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            a.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2) {
            a.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            a.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            a.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            a.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
            a.this.c();
        }
    }

    public static class c extends ViewPager2.OnPageChangeCallback {
        public final WeakReference<COUITabLayout> i;
        public final WeakReference<COUIViewPager2> j;
        public int k;
        public int l;

        public c(COUITabLayout cOUITabLayout, COUIViewPager2 cOUIViewPager2) {
            this.i = new WeakReference<>(cOUITabLayout);
            this.j = new WeakReference<>(cOUIViewPager2);
            reset();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i) {
            this.k = this.l;
            this.l = i;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            COUIViewPager2 cOUIViewPager2 = this.j.get();
            COUITabLayout cOUITabLayout = this.i.get();
            if (cOUITabLayout == null || cOUIViewPager2 == null || cOUIViewPager2.l()) {
                return;
            }
            int i3 = this.l;
            boolean z = true;
            boolean z2 = i3 != 2 || this.k == 1;
            if (i3 == 2 && this.k == 0) {
                z = false;
            }
            if (i3 == 0 && this.k == 0 && f != 0.0f) {
                ((RecyclerView) cOUIViewPager2.getChildAt(0)).scrollBy(i2, 0);
                cOUITabLayout.b0(cOUITabLayout.U(i));
            } else {
                a.e(cOUITabLayout, i, f, z2, z);
            }
            if (f != 0.0f || i == cOUITabLayout.getSelectedTabPosition()) {
                return;
            }
            cOUITabLayout.b0(cOUITabLayout.U(i));
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            COUITabLayout cOUITabLayout = this.i.get();
            if (cOUITabLayout == null || cOUITabLayout.getSelectedTabPosition() == i || i >= cOUITabLayout.getTabCount()) {
                return;
            }
            int i2 = this.l;
            a.d(cOUITabLayout, cOUITabLayout.U(i), i2 == 0 || (i2 == 2 && this.k == 0));
        }

        public void reset() {
            this.l = 0;
            this.k = 0;
        }
    }

    public static class d implements COUITabLayout.c {
        public final COUIViewPager2 a;
        public int[] b = new int[2];
        public PathInterpolator c = new yd2();

        public d(COUIViewPager2 cOUIViewPager2) {
            this.a = cOUIViewPager2;
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void a(fh2 fh2Var) {
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void b(fh2 fh2Var) {
            RecyclerView.Adapter adapter;
            if (fh2Var.b.getSelectedByClick() && (adapter = this.a.getAdapter()) != null && adapter.getItemCount() > 0) {
                int iMin = Math.min(Math.max(fh2Var.d(), 0), adapter.getItemCount() - 1);
                if (this.a.getChildAt(0) instanceof RecyclerView) {
                    this.a.setCurrentItemWithoutAnimation(iMin);
                    RecyclerView recyclerView = (RecyclerView) this.a.getChildAt(0);
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                    if (linearLayoutManager == null) {
                        return;
                    }
                    d(linearLayoutManager, recyclerView, iMin);
                    this.a.i();
                    int[] iArr = this.b;
                    recyclerView.smoothScrollBy(iArr[0], 0, this.c, iArr[1]);
                }
            }
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.c
        public void c(fh2 fh2Var) {
        }

        public final void d(LinearLayoutManager linearLayoutManager, RecyclerView recyclerView, int i) {
            View viewFindViewByPosition;
            int[] iArr = this.b;
            iArr[0] = 0;
            iArr[1] = 0;
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == -1 || (viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition)) == null) {
                return;
            }
            int leftDecorationWidth = linearLayoutManager.getLeftDecorationWidth(viewFindViewByPosition);
            int rightDecorationWidth = linearLayoutManager.getRightDecorationWidth(viewFindViewByPosition);
            ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                leftDecorationWidth += marginLayoutParams.leftMargin;
                rightDecorationWidth += marginLayoutParams.rightMargin;
            }
            int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
            int left = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - recyclerView.getPaddingLeft();
            if (linearLayoutManager.getLayoutDirection() == 1) {
                width = -width;
            }
            int i2 = ((i - iFindFirstVisibleItemPosition) * width) + left;
            int[] iArr2 = this.b;
            iArr2[0] = i2;
            iArr2[1] = e(Math.abs(i2), Math.abs(width));
        }

        public final int e(int i, int i2) {
            float f = i2 * 3;
            if (i <= i2) {
                return 350;
            }
            float f2 = i;
            if (f2 > f) {
                return 650;
            }
            return (int) (((f2 / f) * 300.0f) + 350.0f);
        }
    }

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Class cls3 = Boolean.TYPE;
            Method declaredMethod = COUITabLayout.class.getDeclaredMethod("g0", cls, cls2, cls3, cls3);
            n = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = COUITabLayout.class.getDeclaredMethod("c0", fh2.class, cls3);
            o = declaredMethod2;
            declaredMethod2.setAccessible(true);
        } catch (NoSuchMethodException unused) {
            throw new IllegalStateException("Can't reflect into method TabLayout.setScrollPosition(int, float, boolean, boolean)");
        }
    }

    public a(@NonNull COUITabLayout cOUITabLayout, @NonNull COUIViewPager2 cOUIViewPager2, @NonNull InterfaceC0183a interfaceC0183a) {
        this(cOUITabLayout, cOUIViewPager2, true, interfaceC0183a);
    }

    public static void d(COUITabLayout cOUITabLayout, fh2 fh2Var, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = o;
            if (method != null) {
                method.invoke(cOUITabLayout, fh2Var, Boolean.valueOf(z));
            } else {
                g("TabLayout.selectTab(TabLayout.Tab, boolean)");
            }
        } catch (Exception unused) {
            f("TabLayout.selectTab(TabLayout.Tab, boolean)");
        }
    }

    public static void e(COUITabLayout cOUITabLayout, int i, float f, boolean z, boolean z2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = n;
            if (method != null) {
                method.invoke(cOUITabLayout, Integer.valueOf(i), Float.valueOf(f), Boolean.valueOf(z), Boolean.valueOf(z2));
            } else {
                g("TabLayout.setScrollPosition(int, float, boolean, boolean)");
            }
        } catch (Exception unused) {
            f("TabLayout.setScrollPosition(int, float, boolean, boolean)");
        }
    }

    public static void f(String str) {
        throw new IllegalStateException("Couldn't invoke method " + str);
    }

    public static void g(String str) {
        throw new IllegalStateException("Method " + str + " not found");
    }

    public void a() {
        if (this.f) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.Adapter adapter = this.b.getAdapter();
        this.e = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.f = true;
        c cVar = new c(this.a, this.b);
        this.g = cVar;
        this.b.p(cVar);
        d dVar = new d(this.b);
        this.h = dVar;
        this.a.addOnTabSelectedListener(dVar);
        if (this.c) {
            b bVar = new b();
            this.i = bVar;
            this.e.registerAdapterDataObserver(bVar);
        }
        c();
        this.a.f0(this.b.getCurrentItem(), 0.0f, true);
    }

    public void b() {
        if (this.c) {
            this.e.unregisterAdapterDataObserver(this.i);
        }
        this.a.removeOnTabSelectedListener(this.h);
        this.b.x(this.g);
        this.i = null;
        this.h = null;
        this.g = null;
        this.f = false;
    }

    public void c() {
        this.a.Y();
        RecyclerView.Adapter adapter = this.e;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                fh2 fh2VarW = this.a.W();
                int i2 = this.m;
                if (i2 != 1) {
                    if (i2 == 2) {
                        fh2VarW.m(this.l);
                    }
                } else if (this.j.get(i, -1) != -1) {
                    fh2VarW.m(this.j.get(i));
                }
                String str = this.k.get(Integer.valueOf(i));
                if (str != null) {
                    fh2VarW.l(str);
                }
                this.d.a(fh2VarW, i);
                this.a.B(fh2VarW, false);
            }
            if (itemCount > 0) {
                int currentItem = this.b.getCurrentItem();
                fh2 fh2VarU = this.a.U(currentItem);
                if (currentItem == this.a.getSelectedTabPosition() || fh2VarU == null) {
                    return;
                }
                fh2VarU.j();
            }
        }
    }

    public a(@NonNull COUITabLayout cOUITabLayout, @NonNull COUIViewPager2 cOUIViewPager2, boolean z, @NonNull InterfaceC0183a interfaceC0183a) {
        this.a = cOUITabLayout;
        cOUITabLayout.setUpdateindicatorposition(true);
        this.b = cOUIViewPager2;
        this.c = z;
        this.d = interfaceC0183a;
        this.m = 0;
        this.j = new SparseIntArray();
        this.k = new HashMap();
    }
}
