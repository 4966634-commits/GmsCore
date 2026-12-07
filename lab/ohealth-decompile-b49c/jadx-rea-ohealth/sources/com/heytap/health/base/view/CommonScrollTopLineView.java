package com.heytap.health.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.R$styleable;
import com.heytap.health.base.view.ScrollListenerView;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class CommonScrollTopLineView extends View {
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public ViewGroup.LayoutParams o;
    public int p;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        private int mLocationY;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mLocationY);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.mLocationY = 0;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.mLocationY = 0;
            this.mLocationY = parcel.readInt();
        }
    }

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            CommonScrollTopLineView commonScrollTopLineView = CommonScrollTopLineView.this;
            int i3 = commonScrollTopLineView.n + i2;
            commonScrollTopLineView.n = i3;
            commonScrollTopLineView.w(i3);
        }
    }

    public CommonScrollTopLineView(Context context) {
        this(context, null);
    }

    private void setScrollListener(NestedScrollView nestedScrollView) {
        nestedScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.vi3
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                this.a.u(view, i, i2, i3, i4);
            }
        });
    }

    private void setScrollListenerByReflect(View view) {
        try {
            Method method = view.getClass().getMethod("setOnScrollChangeListener", View.OnScrollChangeListener.class);
            method.setAccessible(true);
            method.invoke(view, new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.ui3
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view2, int i, int i2, int i3, int i4) {
                    this.a.v(view2, i, i2, i3, i4);
                }
            });
        } catch (Throwable th) {
            f2b.f("setScrollListenerByReflect fail: " + view.getClass() + Consistents.CONTACT_DOS + th.getMessage());
        }
    }

    public final void j(int i, boolean z) {
        View viewFindViewById = getRootView().findViewById(i);
        if (viewFindViewById == null) {
            f2b.g("CommonScrollTopLineView", "error to bindView " + i + ",was the resId really exists in this rootView?");
            return;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            m(getContext(), (NestedScrollView) viewFindViewById);
            return;
        }
        if (viewFindViewById instanceof ScrollListenerView) {
            o(getContext(), (ScrollListenerView) viewFindViewById);
            return;
        }
        if (!(viewFindViewById instanceof RecyclerView)) {
            setScrollListenerByReflect(viewFindViewById);
            return;
        }
        n(getContext(), (RecyclerView) viewFindViewById);
        if (z) {
            setScrollListenerByReflect(viewFindViewById);
        }
    }

    public View.OnScrollChangeListener k() {
        return new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.zi3
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                this.a.q(view, i, i2, i3, i4);
            }
        };
    }

    public void l(Context context, ScrollView scrollView) {
        scrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.yi3
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                this.a.r(view, i, i2, i3, i4);
            }
        });
    }

    public void m(Context context, NestedScrollView nestedScrollView) {
        setScrollListener(nestedScrollView);
    }

    public void n(Context context, RecyclerView recyclerView) {
        recyclerView.addOnScrollListener(new a());
        int i = this.n;
        if (i > 0) {
            w(i);
        }
    }

    public void o(Context context, ScrollListenerView scrollListenerView) {
        scrollListenerView.setOnScrollListener(new ScrollListenerView.a() { // from class: com.oplus.aiunit.vision.xi3
            @Override // com.heytap.health.base.view.ScrollListenerView.a
            public final void a(int i, int i2, int i3, int i4) {
                this.a.s(i, i2, i3, i4);
            }
        });
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        if (parcelable instanceof SavedState) {
            this.n = ((SavedState) parcelable).mLocationY;
        }
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mLocationY = this.n;
        return savedState;
    }

    public void p(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.lib_base_CommonScrollTopLineView, i, 0);
        try {
            final int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.lib_base_CommonScrollTopLineView_lib_base_bind_view, 0);
            final boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.lib_base_CommonScrollTopLineView_lib_base_recycler_view_over_scroll, false);
            post(new Runnable() { // from class: com.oplus.aiunit.vision.wi3
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.t(resourceId, z);
                }
            });
            setNestedScrollingEnabled(true);
            ml0.v(this, false);
            if (ml0.o(context)) {
                setBackgroundColor(Color.parseColor("#1E000000"));
            }
        } catch (Exception e) {
            f2b.g("CommonScrollTopLineView", e.getMessage());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final /* synthetic */ void q(View view, int i, int i2, int i3, int i4) {
        w(i2);
    }

    public final /* synthetic */ void r(View view, int i, int i2, int i3, int i4) {
        w(i2);
    }

    public final /* synthetic */ void s(int i, int i2, int i3, int i4) {
        w(i2);
    }

    public final /* synthetic */ void t(int i, boolean z) {
        this.o = getLayoutParams();
        this.p = oth.e(getContext());
        if (i != 0) {
            j(i, z);
        }
    }

    public final /* synthetic */ void u(View view, int i, int i2, int i3, int i4) {
        w(i2);
    }

    public final /* synthetic */ void v(View view, int i, int i2, int i3, int i4) {
        w(i2);
    }

    public final void w(int i) {
        int i2 = this.j;
        if (i > i2) {
            this.i = i2 / 2;
        } else if (i < i2 / 2) {
            this.i = 0;
        } else {
            this.i = i - (i2 / 2);
        }
        this.m = this.i;
        setAlpha(Math.abs(r0) / (this.j / 2));
        int i3 = this.j;
        if (i < i3) {
            this.i = 0;
        } else if (i > this.l) {
            this.i = i3 / 2;
        } else {
            this.i = i - i3;
        }
        this.m = this.i;
        float fAbs = Math.abs(r5) / (this.j / 2);
        ViewGroup.LayoutParams layoutParams = this.o;
        if (layoutParams != null) {
            layoutParams.width = (int) (this.p - ((this.k * 2) * (1.0f - fAbs)));
            setLayoutParams(layoutParams);
        }
    }

    public CommonScrollTopLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CommonScrollTopLineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0;
        this.j = oth.a(jf8.a(), 50.0f);
        this.k = oth.a(jf8.a(), 24.0f);
        this.l = oth.a(jf8.a(), 150.0f);
        this.n = 0;
        p(context, attributeSet, i);
    }
}
