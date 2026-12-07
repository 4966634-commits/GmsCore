package com.coui.appcompat.expandable;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.ic2;
import com.oplus.aiunit.vision.v87;
import com.oplus.aiunit.vision.yd2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public class ExpandableRecyclerConnector extends RecyclerView.Adapter {
    public int n;
    public COUIExpandableRecyclerView q;
    public SparseArray<h> i = new SparseArray<>();
    public SparseArray<g> j = new SparseArray<>();
    public SparseArray<List<RecyclerView.ViewHolder>> k = new SparseArray<>();
    public SparseArray<List<RecyclerView.ViewHolder>> l = new SparseArray<>();
    public int o = Integer.MAX_VALUE;
    public final RecyclerView.AdapterDataObserver p = new MyDataSetObserver();
    public SparseArray<Integer> r = new SparseArray<>();
    public ArrayList<GroupMetadata> m = new ArrayList<>();

    public static class GroupMetadata implements Parcelable, Comparable<GroupMetadata> {
        public static final Parcelable.Creator<GroupMetadata> CREATOR = new a();
        static final int REFRESH = -1;
        int flPos;
        long gId;
        int gPos;
        int lastChildFlPos;

        public class a implements Parcelable.Creator<GroupMetadata> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public GroupMetadata createFromParcel(Parcel parcel) {
                return GroupMetadata.obtain(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public GroupMetadata[] newArray(int i) {
                return new GroupMetadata[i];
            }
        }

        private GroupMetadata() {
        }

        public static GroupMetadata obtain(int i, int i2, int i3, long j) {
            GroupMetadata groupMetadata = new GroupMetadata();
            groupMetadata.flPos = i;
            groupMetadata.lastChildFlPos = i2;
            groupMetadata.gPos = i3;
            groupMetadata.gId = j;
            return groupMetadata;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.flPos);
            parcel.writeInt(this.lastChildFlPos);
            parcel.writeInt(this.gPos);
            parcel.writeLong(this.gId);
        }

        @Override // java.lang.Comparable
        public int compareTo(GroupMetadata groupMetadata) {
            if (groupMetadata != null) {
                return this.gPos - groupMetadata.gPos;
            }
            throw new IllegalArgumentException();
        }
    }

    public class a implements View.OnClickListener {
        public final /* synthetic */ int i;
        public final /* synthetic */ ExpandableRecyclerConnector j;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.j.q.l(view, this.i);
        }
    }

    public class b extends f {
        public final /* synthetic */ e i;
        public final /* synthetic */ int j;
        public final /* synthetic */ int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, int i, int i2) {
            super(null);
            this.i = eVar;
            this.j = i;
            this.k = i2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e eVar = this.i;
            if (eVar != null) {
                eVar.a();
                ExpandableRecyclerConnector.this.Q(this.j);
                ExpandableRecyclerConnector.this.L(true, true);
                ExpandableRecyclerConnector expandableRecyclerConnector = ExpandableRecyclerConnector.this;
                expandableRecyclerConnector.notifyItemRangeChanged(this.k - 1, (expandableRecyclerConnector.getItemCount() - this.k) + 1);
                g gVar = (g) ExpandableRecyclerConnector.this.j.get(this.j);
                if (gVar != null) {
                    gVar.k = 0;
                }
            }
        }
    }

    public class c extends f {
        public final /* synthetic */ e i;
        public final /* synthetic */ int j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(e eVar, int i) {
            super(null);
            this.i = eVar;
            this.j = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e eVar = this.i;
            if (eVar != null) {
                eVar.a();
                ExpandableRecyclerConnector.this.Q(this.j);
                ExpandableRecyclerConnector.this.x(this.j);
                g gVar = (g) ExpandableRecyclerConnector.this.j.get(this.j);
                if (gVar != null) {
                    gVar.k = 0;
                }
            }
        }
    }

    public static class d extends RecyclerView.ViewHolder implements COUIRecyclerView.ICOUIDividerDecorationInterface {
        public d(View view) {
            super(view);
            view.setLayoutParams(new AbsListView.LayoutParams(-1, 0));
        }
    }

    public static class e extends View {
        public List<View> i;
        public List<RecyclerView.ViewHolder> j;
        public COUIExpandableRecyclerView k;

        public e(Context context, COUIExpandableRecyclerView cOUIExpandableRecyclerView) {
            super(context);
            this.i = new ArrayList();
            this.j = new ArrayList();
            this.k = cOUIExpandableRecyclerView;
            cc2.c(this, false);
        }

        public void a() {
            this.i.clear();
            this.j.clear();
        }

        @Override // android.view.View
        public void dispatchDraw(Canvas canvas) {
            canvas.save();
            int size = this.i.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                View view = this.i.get(i2);
                canvas.save();
                int measuredHeight = view.getMeasuredHeight();
                i += measuredHeight;
                canvas.clipRect(0, 0, getWidth(), measuredHeight);
                view.draw(canvas);
                if (i2 != size - 1) {
                    int itemDecorationCount = this.k.getItemDecorationCount();
                    for (int i3 = 0; i3 < itemDecorationCount; i3++) {
                        RecyclerView.ItemDecoration itemDecorationAt = this.k.getItemDecorationAt(i3);
                        if (itemDecorationAt instanceof COUIRecyclerView.COUIDividerItemDecoration) {
                            ((COUIRecyclerView.COUIDividerItemDecoration) itemDecorationAt).drawExpandableDivider(canvas, this.j.get(i2));
                        }
                    }
                }
                canvas.restore();
                canvas.translate(0.0f, measuredHeight);
                if (i > canvas.getHeight()) {
                    break;
                }
            }
            canvas.restore();
        }

        @Override // android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            int i5 = i4 - i2;
            int size = this.i.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                View view = this.i.get(i7);
                int measuredHeight = view.getMeasuredHeight();
                i6 += measuredHeight;
                view.layout(i, i2, view.getMeasuredWidth() + i, measuredHeight + i2);
                if (i6 > i5) {
                    return;
                }
            }
        }
    }

    public static abstract class f implements Animator.AnimatorListener {
        public f() {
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

        public /* synthetic */ f(a aVar) {
            this();
        }
    }

    public static class g extends ValueAnimator {
        public WeakReference<COUIExpandableRecyclerView> i;
        public boolean j;
        public int k;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ boolean i;
            public final /* synthetic */ int j;
            public final /* synthetic */ boolean k;
            public final /* synthetic */ View l;
            public final /* synthetic */ h m;

            public a(boolean z, int i, boolean z2, View view, h hVar) {
                this.i = z;
                this.j = i;
                this.k = z2;
                this.l = view;
                this.m = hVar;
            }

            public final void a(int i) {
                int i2 = this.m.c;
                if (i2 == 0) {
                    return;
                }
                this.l.setAlpha(i / i2);
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i;
                COUIExpandableRecyclerView cOUIExpandableRecyclerView = (COUIExpandableRecyclerView) g.this.i.get();
                if (cOUIExpandableRecyclerView == null) {
                    g.this.f();
                    return;
                }
                int iFindFirstVisibleItemPosition = ((COUILinearLayoutManager) cOUIExpandableRecyclerView.getLayoutManager()).findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = ((COUILinearLayoutManager) cOUIExpandableRecyclerView.getLayoutManager()).findLastVisibleItemPosition();
                if (!g.this.j && !this.i && (iFindFirstVisibleItemPosition > (i = this.j) || iFindLastVisibleItemPosition < i)) {
                    Log.d("ExpandRecyclerConnector", "onAnimationUpdate1: " + iFindFirstVisibleItemPosition + Consistents.CONTACT_DOS + iFindLastVisibleItemPosition + Consistents.CONTACT_DOS + this.j);
                    g.this.f();
                    return;
                }
                if (!g.this.j && !this.i && this.k && this.j == iFindLastVisibleItemPosition) {
                    Log.d("ExpandRecyclerConnector", "onAnimationUpdate2: " + iFindLastVisibleItemPosition + Consistents.CONTACT_DOS + this.j);
                    g.this.f();
                    return;
                }
                if (this.l == null) {
                    Log.d("ExpandRecyclerConnector", "onAnimationUpdate4: view == null");
                    g.this.f();
                    return;
                }
                if (g.this.j || !this.i || !this.k || this.l.getBottom() <= cOUIExpandableRecyclerView.getBottom()) {
                    g.this.j = false;
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    this.m.e = iIntValue;
                    this.l.getLayoutParams().height = iIntValue;
                    a(iIntValue);
                    cOUIExpandableRecyclerView.requestLayout();
                    return;
                }
                Log.d("ExpandRecyclerConnector", "onAnimationUpdate3: " + this.l.getBottom() + Consistents.CONTACT_DOS + cOUIExpandableRecyclerView.getBottom());
                g.this.f();
            }
        }

        public g(COUIExpandableRecyclerView cOUIExpandableRecyclerView, long j, TimeInterpolator timeInterpolator) {
            this.i = new WeakReference<>(cOUIExpandableRecyclerView);
            setDuration(j);
            setInterpolator(timeInterpolator);
        }

        public final void f() {
            removeAllUpdateListeners();
            end();
        }

        public void g(boolean z, boolean z2, int i, View view, h hVar, int i2, int i3) {
            Log.d("ExpandRecyclerConnector", "setParam: " + z + ", isLastChild:" + z2 + " ,flatPos:" + i + " ,start:" + i2 + " ,end:" + i3);
            Math.abs(i3 - i2);
            this.j = true;
            setIntValues(i2, i3);
            removeAllUpdateListeners();
            addUpdateListener(new a(z2, i, z, view, hVar));
        }
    }

    public static class i {
        public static ArrayList<i> d = new ArrayList<>(5);
        public v87 a;
        public GroupMetadata b;
        public int c;

        public static i a() {
            synchronized (d) {
                if (d.size() <= 0) {
                    return new i();
                }
                i iVarRemove = d.remove(0);
                iVarRemove.e();
                return iVarRemove;
            }
        }

        public static i c(int i, int i2, int i3, int i4, GroupMetadata groupMetadata, int i5) {
            i iVarA = a();
            iVarA.a = v87.b(i2, i3, i4, i);
            iVarA.b = groupMetadata;
            iVarA.c = i5;
            return iVarA;
        }

        public boolean b() {
            return this.b != null;
        }

        public void d() {
            e();
            synchronized (d) {
                try {
                    if (d.size() < 5) {
                        d.add(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void e() {
            v87 v87Var = this.a;
            if (v87Var != null) {
                v87Var.c();
                this.a = null;
            }
            this.b = null;
            this.c = 0;
        }
    }

    public ExpandableRecyclerConnector(ic2 ic2Var, COUIExpandableRecyclerView cOUIExpandableRecyclerView) {
        this.q = cOUIExpandableRecyclerView;
        N(ic2Var);
    }

    public final void A(e eVar, int i2, int i3, int i4) {
        Log.d("ExpandRecyclerConnector", "expandAnimationStart:" + i2 + " ,groupPos:" + i3 + " , height:" + i4);
        h hVarI = I(i3);
        g gVar = this.j.get(i3);
        if (gVar == null) {
            gVar = new g(this.q, 400L, new yd2());
            this.j.put(i3, gVar);
        } else {
            gVar.removeAllListeners();
            gVar.cancel();
            int i5 = hVarI.c;
            if (i5 != 0 && i4 > 0) {
                gVar.setDuration((long) ((i4 / i5) * 400.0f));
            }
        }
        g gVar2 = gVar;
        boolean z = i2 == getItemCount() - 1;
        int i6 = hVarI.e;
        gVar2.g(true, z, i2, eVar, hVarI, i6 == -1 ? 0 : i6, i4);
        gVar2.addListener(new b(eVar, i3, i2));
        gVar2.k = 1;
        gVar2.start();
    }

    public boolean B(int i2) {
        v87 v87VarB = v87.b(2, i2, -1, -1);
        i iVarH = H(v87VarB);
        v87VarB.c();
        if (iVarH == null) {
            return false;
        }
        return C(iVarH);
    }

    public boolean C(i iVar) {
        if (iVar.a.a < 0) {
            throw new RuntimeException("Need group");
        }
        if (this.o == 0 || iVar.b != null) {
            return false;
        }
        if (this.m.size() >= this.o) {
            GroupMetadata groupMetadata = this.m.get(0);
            int iIndexOf = this.m.indexOf(groupMetadata);
            x(groupMetadata.gPos);
            int i2 = iVar.c;
            if (i2 > iIndexOf) {
                iVar.c = i2 - 1;
            }
        }
        int i3 = iVar.a.a;
        throw null;
    }

    public int D(long j, int i2) {
        return -1;
    }

    public final int E(boolean z, int i2, e eVar, int i3) {
        int childCount = this.q.getLayoutManager().getChildCount();
        if (childCount > 0) {
            this.q.getLayoutManager().getChildAt(childCount - 1).getBottom();
        }
        View.MeasureSpec.makeMeasureSpec(this.q.getWidth(), 1073741824);
        View.MeasureSpec.makeMeasureSpec(0, 0);
        if (z && this.q.getLayoutParams().height == -2) {
            int i4 = this.q.getContext().getResources().getDisplayMetrics().heightPixels;
        } else {
            this.q.getBottom();
        }
        throw null;
    }

    public int F(int i2) {
        if (I(i2).a) {
            return 1;
        }
        throw null;
    }

    public ArrayList<GroupMetadata> G() {
        return this.m;
    }

    public i H(v87 v87Var) {
        ArrayList<GroupMetadata> arrayList = this.m;
        int size = arrayList.size();
        int i2 = size - 1;
        if (size == 0) {
            int i3 = v87Var.a;
            return i.c(i3, v87Var.d, i3, v87Var.b, null, 0);
        }
        int i4 = 0;
        int i5 = 0;
        while (i5 <= i2) {
            int i6 = ((i2 - i5) / 2) + i5;
            GroupMetadata groupMetadata = arrayList.get(i6);
            int i7 = v87Var.a;
            int i8 = groupMetadata.gPos;
            if (i7 > i8) {
                i5 = i6 + 1;
            } else if (i7 < i8) {
                i2 = i6 - 1;
            } else if (i7 == i8) {
                int i9 = v87Var.d;
                if (i9 == 2) {
                    return i.c(groupMetadata.flPos, i9, i7, v87Var.b, groupMetadata, i6);
                }
                if (i9 != 1) {
                    return null;
                }
                int i10 = groupMetadata.flPos;
                int i11 = v87Var.b;
                return i.c(i10 + i11 + 1, i9, i7, i11, groupMetadata, i6);
            }
            i4 = i6;
        }
        if (v87Var.d != 2) {
            return null;
        }
        if (i5 > i4) {
            GroupMetadata groupMetadata2 = arrayList.get(i5 - 1);
            int i12 = groupMetadata2.lastChildFlPos;
            int i13 = v87Var.a;
            return i.c(i12 + (i13 - groupMetadata2.gPos), v87Var.d, i13, v87Var.b, null, i5);
        }
        if (i2 >= i4) {
            return null;
        }
        int i14 = i2 + 1;
        GroupMetadata groupMetadata3 = arrayList.get(i14);
        int i15 = groupMetadata3.flPos;
        int i16 = groupMetadata3.gPos;
        int i17 = v87Var.a;
        return i.c(i15 - (i16 - i17), v87Var.d, i17, v87Var.b, null, i14);
    }

    public final h I(int i2) {
        h hVar = this.i.get(i2);
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(null);
        this.i.put(i2, hVar2);
        return hVar2;
    }

    public final int J(int i2, int i3) {
        throw null;
    }

    public i K(int i2) {
        int i3;
        ArrayList<GroupMetadata> arrayList = this.m;
        int size = arrayList.size();
        int i4 = size - 1;
        if (size == 0) {
            return i.c(i2, 2, i2, -1, null, 0);
        }
        int i5 = 0;
        int i6 = i4;
        int i7 = 0;
        while (i5 <= i6) {
            int i8 = ((i6 - i5) / 2) + i5;
            GroupMetadata groupMetadata = arrayList.get(i8);
            int i9 = groupMetadata.lastChildFlPos;
            if (i2 > i9) {
                i5 = i8 + 1;
            } else {
                int i10 = groupMetadata.flPos;
                if (i2 < i10) {
                    i6 = i8 - 1;
                } else {
                    if (i2 == i10) {
                        return i.c(i2, 2, groupMetadata.gPos, -1, groupMetadata, i8);
                    }
                    if (i2 <= i9) {
                        return i.c(i2, 1, groupMetadata.gPos, i2 - (i10 + 1), groupMetadata, i8);
                    }
                }
            }
            i7 = i8;
        }
        if (i5 > i7) {
            GroupMetadata groupMetadata2 = arrayList.get(i5 - 1);
            i3 = (i2 - groupMetadata2.lastChildFlPos) + groupMetadata2.gPos;
        } else {
            if (i6 >= i7) {
                throw new RuntimeException("Unknown state");
            }
            i5 = i6 + 1;
            GroupMetadata groupMetadata3 = arrayList.get(i5);
            i3 = groupMetadata3.gPos - (groupMetadata3.flPos - i2);
        }
        return i.c(i2, 2, i3, -1, null, i5);
    }

    public final void L(boolean z, boolean z2) {
        ArrayList<GroupMetadata> arrayList = this.m;
        int size = arrayList.size();
        int i2 = 0;
        this.n = 0;
        if (z2) {
            boolean z3 = false;
            for (int i3 = size - 1; i3 >= 0; i3--) {
                GroupMetadata groupMetadata = arrayList.get(i3);
                int iD = D(groupMetadata.gId, groupMetadata.gPos);
                if (iD != groupMetadata.gPos) {
                    if (iD == -1) {
                        arrayList.remove(i3);
                        size--;
                    }
                    groupMetadata.gPos = iD;
                    if (!z3) {
                        z3 = true;
                    }
                }
            }
            if (z3) {
                Collections.sort(arrayList);
            }
        }
        int i4 = 0;
        int i5 = 0;
        while (i2 < size) {
            GroupMetadata groupMetadata2 = arrayList.get(i2);
            int i6 = groupMetadata2.lastChildFlPos;
            int iF = (i6 == -1 || z) ? F(groupMetadata2.gPos) : i6 - groupMetadata2.flPos;
            this.n += iF;
            int i7 = groupMetadata2.gPos;
            int i8 = i4 + (i7 - i5);
            groupMetadata2.flPos = i8;
            i4 = i8 + iF;
            groupMetadata2.lastChildFlPos = i4;
            i2++;
            i5 = i7;
        }
    }

    public final void M() {
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            List<RecyclerView.ViewHolder> listValueAt = this.l.valueAt(i2);
            int iKeyAt = this.l.keyAt(i2);
            List<RecyclerView.ViewHolder> arrayList = this.k.get(iKeyAt);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.k.put(iKeyAt, arrayList);
            }
            arrayList.addAll(listValueAt);
        }
        this.l.clear();
    }

    public void N(ic2 ic2Var) {
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public void O(ArrayList<GroupMetadata> arrayList) {
    }

    public boolean P(int i2) {
        e eVar;
        v87 v87VarB = v87.b(2, i2, -1, -1);
        i iVarH = H(v87VarB);
        v87VarB.c();
        View viewFindViewByPosition = iVarH != null ? ((COUILinearLayoutManager) this.q.getLayoutManager()).findViewByPosition(iVarH.a.c) : null;
        if (viewFindViewByPosition != null && viewFindViewByPosition.getBottom() >= this.q.getHeight() - this.q.getPaddingBottom()) {
            GroupMetadata groupMetadata = iVarH.b;
            int i3 = groupMetadata.flPos;
            this.m.remove(groupMetadata);
            L(false, false);
            notifyItemChanged(i3);
            int i4 = iVarH.b.gPos;
            throw null;
        }
        h hVarI = I(i2);
        boolean z = hVarI.a;
        if (z && hVarI.b) {
            hVarI.b = false;
            if (iVarH != null && (eVar = hVarI.d) != null) {
                w(eVar, iVarH.b.flPos, i2, hVarI.e);
            }
            return false;
        }
        if (!z || hVarI.b) {
            hVarI.a = true;
            hVarI.b = false;
            return true;
        }
        if (iVarH != null) {
            A(hVarI.d, iVarH.b.flPos, i2, hVarI.c);
        }
        hVarI.b = true;
        return false;
    }

    public final void Q(int i2) {
        h hVarI = I(i2);
        hVarI.a = false;
        hVarI.e = -1;
        M();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i2) {
        int i3 = K(i2).a.a;
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        i iVarK = K(i2);
        v87 v87Var = iVarK.a;
        if (v87Var.d == 2) {
            throw null;
        }
        int iJ = I(v87Var.a).a ? Integer.MIN_VALUE : J(v87Var.a, v87Var.b);
        this.r.put(iJ, Integer.valueOf(v87Var.d));
        iVarK.d();
        return iJ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
        i iVarK = K(i2);
        int i3 = iVarK.a.a;
        h hVarI = I(i3);
        viewHolder.itemView.setOnClickListener(null);
        v87 v87Var = iVarK.a;
        int i4 = v87Var.d;
        if (i4 == 2) {
            iVarK.b();
            throw null;
        }
        if (!hVarI.a) {
            if (i4 != 1) {
                throw new RuntimeException("Flat list position is of unknown type");
            }
            int i5 = iVarK.b.lastChildFlPos;
            int i6 = v87Var.b;
            throw null;
        }
        e eVar = (e) viewHolder.itemView;
        eVar.a();
        int iE = E(hVarI.b, i3, eVar, i2);
        hVarI.c = iE;
        hVarI.d = eVar;
        if (hVarI.b) {
            A(eVar, i2, i3, iE);
        } else {
            w(eVar, i2, i3, iE);
        }
        iVarK.d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Integer num = this.r.get(i2);
        int iIntValue = num != null ? num.intValue() : 0;
        if (i2 == Integer.MIN_VALUE) {
            return new d(new e(viewGroup.getContext(), this.q));
        }
        if (iIntValue == 2 || iIntValue == 1) {
            throw null;
        }
        throw new RuntimeException("Flat list position is of unknown type");
    }

    public final void w(e eVar, int i2, int i3, int i4) {
        Log.d("ExpandRecyclerConnector", "collapseAnimationStart:" + i2 + " ,groupPos:" + i3 + " , height:" + i4);
        h hVarI = I(i3);
        g gVar = this.j.get(i3);
        if (gVar == null) {
            gVar = new g(this.q, 400L, new yd2());
            this.j.put(i3, gVar);
        } else {
            gVar.removeAllListeners();
            gVar.cancel();
            int i5 = hVarI.c;
            if (i5 != 0 && i4 > 0) {
                gVar.setDuration((long) ((i4 / i5) * 400.0f));
            }
        }
        g gVar2 = gVar;
        boolean z = i2 == getItemCount() - 1;
        int i6 = hVarI.e;
        gVar2.g(false, z, i2, eVar, hVarI, i6 == -1 ? i4 : i6, 0);
        gVar2.addListener(new c(eVar, i3));
        gVar2.k = 2;
        gVar2.start();
    }

    public boolean x(int i2) {
        v87 v87VarB = v87.b(2, i2, -1, -1);
        i iVarH = H(v87VarB);
        v87VarB.c();
        if (iVarH == null) {
            return false;
        }
        return y(iVarH);
    }

    public boolean y(i iVar) {
        GroupMetadata groupMetadata = iVar.b;
        if (groupMetadata == null) {
            return false;
        }
        this.m.remove(groupMetadata);
        L(false, false);
        notifyItemRangeChanged(0, getItemCount());
        int i2 = iVar.b.gPos;
        throw null;
    }

    public void z() {
        L(true, true);
        notifyItemRangeChanged(0, getItemCount());
    }

    public class MyDataSetObserver extends RecyclerView.AdapterDataObserver {
        public MyDataSetObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            ExpandableRecyclerConnector.this.L(true, true);
            ExpandableRecyclerConnector.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2) {
            ExpandableRecyclerConnector.this.L(true, true);
            ExpandableRecyclerConnector.this.notifyItemRangeChanged(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            ExpandableRecyclerConnector.this.L(true, true);
            ExpandableRecyclerConnector.this.notifyItemRangeInserted(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            ExpandableRecyclerConnector.this.L(true, true);
            ExpandableRecyclerConnector.this.notifyItemMoved(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            ExpandableRecyclerConnector.this.L(true, true);
            ExpandableRecyclerConnector.this.notifyItemRangeRemoved(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2, Object obj) {
            onItemRangeChanged(i, i2);
        }
    }

    public static class h {
        public boolean a;
        public boolean b;
        public int c;
        public e d;
        public int e;

        public h() {
            this.a = false;
            this.b = false;
            this.c = -1;
            this.e = -1;
        }

        public /* synthetic */ h(a aVar) {
            this();
        }
    }
}
