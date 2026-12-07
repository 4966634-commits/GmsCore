package com.heytap.health.base.view.recyclercard;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.R$layout;
import com.heytap.health.base.view.recyclercard.a;
import com.oplus.aiunit.vision.f2b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class RecyclerCardController {
    public WeakReference<Context> b;
    public RecyclerView f;
    public final String a = getClass().getSimpleName();
    public List<com.heytap.health.base.view.recyclercard.a> d = new ArrayList();
    public Map<com.heytap.health.base.view.recyclercard.a, View> e = new HashMap();
    public d g = new a();
    public c c = new c();

    public final class CardHolder extends RecyclerView.ViewHolder {
        public com.heytap.health.base.view.recyclercard.a i;

        public CardHolder(@NonNull View view) {
            super(view);
        }

        public void G(com.heytap.health.base.view.recyclercard.a aVar) {
            this.i = aVar;
        }

        public void H() {
            com.heytap.health.base.view.recyclercard.a aVar = this.i;
            if (aVar != null) {
                aVar.i();
            }
        }

        public void I() {
            com.heytap.health.base.view.recyclercard.a aVar = this.i;
            if (aVar != null) {
                aVar.h();
            }
        }

        public void J(boolean z) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.itemView.getLayoutParams();
            if (z) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
                this.itemView.setVisibility(0);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                this.itemView.setVisibility(8);
            }
            this.itemView.setLayoutParams(layoutParams);
        }
    }

    public class a extends d {
        public a() {
        }

        @Override // com.heytap.health.base.view.recyclercard.RecyclerCardController.d
        public void a(com.heytap.health.base.view.recyclercard.a aVar, a.C0326a c0326a) {
            super.a(aVar, c0326a);
            RecyclerCardController.this.d.indexOf(aVar);
            if (RecyclerCardController.this.f.isComputingLayout()) {
                return;
            }
            RecyclerCardController.this.c.notifyDataSetChanged();
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            for (com.heytap.health.base.view.recyclercard.a aVar : RecyclerCardController.this.d) {
                if (aVar.d()) {
                    aVar.h();
                }
                aVar.g();
                aVar.m(RecyclerCardController.this.g);
            }
        }
    }

    public final class c extends RecyclerView.Adapter<CardHolder> {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return RecyclerCardController.this.d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return i < RecyclerCardController.this.d.size() ? ((com.heytap.health.base.view.recyclercard.a) RecyclerCardController.this.d.get(i)).b() : super.getItemViewType(i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull CardHolder cardHolder, int i) {
            f2b.c(RecyclerCardController.this.a, "onBindViewHolder: " + cardHolder);
            com.heytap.health.base.view.recyclercard.a aVar = (com.heytap.health.base.view.recyclercard.a) RecyclerCardController.this.d.get(i);
            cardHolder.G(aVar);
            View viewInflate = (View) RecyclerCardController.this.e.get(aVar);
            if (viewInflate == null) {
                viewInflate = View.inflate((Context) RecyclerCardController.this.b.get(), aVar.e(), null);
                aVar.j(RecyclerCardController.this.g);
                aVar.k((Context) RecyclerCardController.this.b.get(), viewInflate);
                RecyclerCardController.this.e.put(aVar, viewInflate);
            }
            cardHolder.J(aVar.c());
            ((ViewGroup) cardHolder.itemView).removeAllViews();
            ViewParent parent = viewInflate.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(viewInflate);
            }
            ((ViewGroup) cardHolder.itemView).addView(viewInflate);
            aVar.f((Context) RecyclerCardController.this.b.get(), cardHolder.itemView, viewInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public CardHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            CardHolder cardHolder = RecyclerCardController.this.new CardHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.lib_base_recycler_card_layout, viewGroup, false));
            f2b.c(RecyclerCardController.this.a, "onCreateViewHolder: " + cardHolder);
            return cardHolder;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public void onViewAttachedToWindow(@NonNull CardHolder cardHolder) {
            super.onViewAttachedToWindow(cardHolder);
            f2b.c(RecyclerCardController.this.a, "onViewAttachedToWindow: " + cardHolder);
            cardHolder.H();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public void onViewDetachedFromWindow(@NonNull CardHolder cardHolder) {
            super.onViewDetachedFromWindow(cardHolder);
            f2b.c(RecyclerCardController.this.a, "onViewDetachedFromWindow: " + cardHolder);
            cardHolder.I();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(@NonNull CardHolder cardHolder) {
            super.onViewRecycled(cardHolder);
            f2b.c(RecyclerCardController.this.a, "onViewRecycled: " + cardHolder);
            ((ViewGroup) cardHolder.itemView).removeAllViews();
        }
    }

    public static abstract class d {
        public void a(com.heytap.health.base.view.recyclercard.a aVar, a.C0326a c0326a) {
        }
    }

    public RecyclerCardController(Context context, RecyclerView recyclerView) {
        this.b = new WeakReference<>(context);
        this.f = recyclerView;
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.b.get()));
        }
        recyclerView.setAdapter(this.c);
        recyclerView.addOnAttachStateChangeListener(new b());
    }

    public void h(com.heytap.health.base.view.recyclercard.a aVar) {
        this.d.add(aVar);
        this.c.notifyDataSetChanged();
    }

    public void i(com.heytap.health.base.view.recyclercard.a aVar, int i) {
        this.d.add(i, aVar);
        this.c.notifyDataSetChanged();
    }

    public void j(List<com.heytap.health.base.view.recyclercard.a> list) {
        this.d.clear();
        this.d.addAll(list);
        this.c.notifyDataSetChanged();
    }

    public List<com.heytap.health.base.view.recyclercard.a> k() {
        return this.d;
    }

    public RecyclerView l() {
        return this.f;
    }

    public void m(com.heytap.health.base.view.recyclercard.a aVar) {
        this.d.remove(aVar);
        this.c.notifyDataSetChanged();
    }
}
