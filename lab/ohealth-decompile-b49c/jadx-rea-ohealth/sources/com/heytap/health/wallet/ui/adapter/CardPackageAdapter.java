package com.heytap.health.wallet.ui.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.wallet.R$id;
import com.heytap.health.wallet.R$layout;
import com.heytap.health.wallet.bean.CardPackageListBean;
import com.heytap.health.wallet.bean.CardPackageRspVo;
import com.heytap.health.wallet.entrance.ui.activities.AccessCardEntryActivity;
import com.heytap.health.wallet.web.FullScreenWebActivity;
import com.heytap.health.wallet.widget.CircleNetworkImageView;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.rw2;
import com.oplus.aiunit.vision.y1b;
import com.oppo.lib.common.R;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

/* loaded from: classes10.dex */
public class CardPackageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String l = oi.b.d() + "KaBaoQuestionAndHelp/index.html#/?page=QuestionList&questionBagIndex=2";
    public Context j;
    public final String i = "CardPackageAdapter";
    public List<CardPackageListBean> k = new CopyOnWriteArrayList();

    public static class CardListViewHolder extends RecyclerView.ViewHolder {
        public RecyclerView i;

        public CardListViewHolder(View view) {
            super(view);
            this.i = (RecyclerView) view.findViewById(R.id.rvList);
        }
    }

    public static class EmptyViewHolder extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public CircleNetworkImageView k;
        public RelativeLayout l;
        public FrameLayout m;

        public EmptyViewHolder(View view) {
            super(view);
            this.k = (CircleNetworkImageView) view.findViewById(R$id.ivEmptyView);
            this.i = (TextView) view.findViewById(R$id.tvName);
            this.j = (TextView) view.findViewById(R$id.tvDescription);
            this.l = (RelativeLayout) view.findViewById(R$id.rlEmptyRoot);
            this.m = (FrameLayout) view.findViewById(R$id.flEmptyRoot);
        }
    }

    public class a extends RecyclerView.ItemDecoration {
        public final /* synthetic */ RecyclerView.ViewHolder a;

        public a(RecyclerView.ViewHolder viewHolder) {
            this.a = viewHolder;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
            super.getItemOffsets(rect, i, recyclerView);
            if (i == 0) {
                rect.top = bc6.a(CardPackageAdapter.this.j, 10.0f);
            } else {
                if (i != ((CardListViewHolder) this.a).i.getAdapter().getItemCount() - 1) {
                    return;
                }
                rect.bottom = bc6.a(CardPackageAdapter.this.j, 14.0f);
            }
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public ImageView k;
        public ConstraintLayout l;

        public b(@NonNull View view) {
            super(view);
            this.l = (ConstraintLayout) view.findViewById(R$id.faq_layout);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_content);
            this.k = (ImageView) view.findViewById(R$id.img_arrow);
        }
    }

    public static class c extends RecyclerView.ViewHolder {
        public TextView i;

        public c(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.title);
        }

        public void G(String str) {
            this.i.setText(str);
        }
    }

    public CardPackageAdapter(Context context) {
        this.j = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(View view) {
        Intent intent = new Intent(this.j, (Class<?>) FullScreenWebActivity.class);
        intent.putExtra("webUrl", l);
        this.j.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(View view) {
        x();
    }

    public final /* synthetic */ void A(List list, int i, CardPackageListBean cardPackageListBean) {
        if (((CardPackageListBean) list.get(i)).getCardType().equals(cardPackageListBean.getCardType())) {
            this.k.remove(cardPackageListBean);
        }
    }

    public void B(List<CardPackageRspVo> list) {
        final List<CardPackageListBean> listC = C(rw2.a(list));
        boolean z = false;
        for (final int i = 0; i < listC.size(); i++) {
            if (listC.get(i).getPayCardInfos() != null && !listC.get(i).getPayCardInfos().isEmpty()) {
                z = true;
            }
            this.k.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.qw2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.i.A(listC, i, (CardPackageListBean) obj);
                }
            });
        }
        for (int size = this.k.size() - 1; size >= 0; size--) {
            if (this.k.get(size).getViewType() == 5) {
                this.k.remove(size);
            }
        }
        String string = jf8.a().getString(z ? R.string.wallet_card_type_title : R.string.wallet_card_activation_title);
        CardPackageListBean cardPackageListBean = new CardPackageListBean();
        cardPackageListBean.setViewType(5);
        cardPackageListBean.setTitle(string);
        this.k.add(cardPackageListBean);
        this.k.addAll(listC);
        w();
        notifyDataSetChanged();
    }

    public final List<CardPackageListBean> C(List<CardPackageListBean> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != null && (list.get(i).getPayCardInfos() == null || list.get(i).getPayCardInfos().isEmpty())) {
                arrayList.add(list.get(i));
            }
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2) != null && list.get(i2).getPayCardInfos() != null && !list.get(i2).getPayCardInfos().isEmpty()) {
                arrayList.add(list.get(i2));
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.k.get(i).getViewType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        viewHolder.itemView.getContext();
        int itemViewType = getItemViewType(i);
        CardPackageListBean cardPackageListBean = this.k.get(i);
        if (itemViewType == 1) {
            EmptyViewHolder emptyViewHolder = (EmptyViewHolder) viewHolder;
            emptyViewHolder.k.setImageResource(R.drawable.wallet_cardpackage_door_imag);
            emptyViewHolder.j.setText(cardPackageListBean.getSubName());
            emptyViewHolder.i.setText(cardPackageListBean.getName());
            emptyViewHolder.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pw2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.z(view);
                }
            });
            return;
        }
        if (itemViewType == 2) {
            CardListViewHolder cardListViewHolder = (CardListViewHolder) viewHolder;
            CardPackageDetailAdapter cardPackageDetailAdapter = (CardPackageDetailAdapter) cardListViewHolder.i.getAdapter();
            if (cardPackageDetailAdapter == null) {
                cardPackageDetailAdapter = new CardPackageDetailAdapter(this.j);
                cardPackageDetailAdapter.A(cardPackageListBean.getCardType());
                cardListViewHolder.i.setLayoutManager(new LinearLayoutManager(this.j));
                cardListViewHolder.i.addItemDecoration(new a(viewHolder));
                cardListViewHolder.i.setAdapter(cardPackageDetailAdapter);
            }
            cardPackageDetailAdapter.A(cardPackageListBean.getCardType());
            cardPackageDetailAdapter.w(cardPackageListBean.getPayCardInfos());
            return;
        }
        if (itemViewType == 5 || itemViewType == 6) {
            c cVar = (c) viewHolder;
            String title = this.k.get(i).getTitle();
            if (TextUtils.isEmpty(title)) {
                return;
            }
            cVar.G(title);
            return;
        }
        if (itemViewType != 7) {
            return;
        }
        b bVar = (b) viewHolder;
        bVar.i.setText(R.string.wallet_common_questions);
        bVar.j.setVisibility(8);
        bVar.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ow2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.y(view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new EmptyViewHolder(LayoutInflater.from(this.j).inflate(R$layout.item_empty_view, viewGroup, false));
        }
        if (i != 2) {
            return i == 7 ? new b(LayoutInflater.from(this.j).inflate(R$layout.item_common, viewGroup, false)) : new c(LayoutInflater.from(this.j).inflate(R$layout.item_title, viewGroup, false));
        }
        View viewInflate = LayoutInflater.from(this.j).inflate(R.layout.item_card_list, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.item_bg_radius);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewInflate.getLayoutParams();
        if (marginLayoutParams != null) {
            Resources resources = this.j.getResources();
            int i2 = R.dimen.wallet_main_10dp;
            marginLayoutParams.setMargins(resources.getDimensionPixelSize(i2), this.j.getResources().getDimensionPixelSize(i2), this.j.getResources().getDimensionPixelSize(i2), this.j.getResources().getDimensionPixelSize(R.dimen.wallet_main_0dp));
            viewInflate.setLayoutParams(marginLayoutParams);
        }
        ml0.v(viewInflate, false);
        return new CardListViewHolder(viewInflate);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void w() {
        int size = this.k.size();
        y1b.b("CardPackageAdapter", " setHeaderCard  dataSize = " + size);
        while (true) {
            size--;
            if (size < 0) {
                int size2 = this.k.size();
                CardPackageListBean cardPackageListBean = new CardPackageListBean();
                cardPackageListBean.setViewType(6);
                cardPackageListBean.setTitle(jf8.a().getString(R.string.wallet_other));
                this.k.add(size2, cardPackageListBean);
                CardPackageListBean cardPackageListBean2 = new CardPackageListBean();
                cardPackageListBean2.setViewType(7);
                this.k.add(size2 + 1, cardPackageListBean2);
                return;
            }
            int viewType = this.k.get(size).getViewType();
            if (viewType == 6 || viewType == 7) {
                this.k.remove(size);
            }
        }
    }

    public final void x() {
        this.j.startActivity(new Intent(this.j, (Class<?>) AccessCardEntryActivity.class));
    }
}
