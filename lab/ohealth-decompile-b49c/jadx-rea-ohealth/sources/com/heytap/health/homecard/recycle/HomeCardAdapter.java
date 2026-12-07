package com.heytap.health.homecard.recycle;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.homecard.viewholder.HomeCardViewHolder;
import com.heytap.health.main.card.common.HealthBaseCard;
import java.util.List;

/* loaded from: classes10.dex */
public class HomeCardAdapter extends MultiLayoutAdapter {
    public ItemTouchHelper k;

    public HomeCardAdapter(Context context, List<HealthBaseCard> list) {
        super(context, list);
    }

    public void A(ItemTouchHelper itemTouchHelper) {
        this.k = itemTouchHelper;
    }

    @Override // com.heytap.health.base.view.adapter.MultiLayoutAdapter
    public List<HealthBaseCard> s() {
        return super.s();
    }

    public void setOnCardClickListener(HealthBaseCard.a aVar) {
    }

    @Override // com.heytap.health.base.view.adapter.MultiLayoutAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t */
    public void onBindViewHolder(@NonNull final MultiLayoutAdapter.GeneralViewHolder generalViewHolder, int i) {
        super.onBindViewHolder(generalViewHolder, i);
        if (generalViewHolder instanceof HomeCardViewHolder) {
            ((HomeCardViewHolder) generalViewHolder).I((HealthBaseCard) this.i.get(i));
        }
        generalViewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.cf9
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.i.z(generalViewHolder, view);
            }
        });
    }

    @Override // com.heytap.health.base.view.adapter.MultiLayoutAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: v */
    public MultiLayoutAdapter.GeneralViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new HomeCardViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
    }

    public boolean y(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof HomeCardViewHolder) {
            return ((HomeCardViewHolder) viewHolder).G().draggable;
        }
        return false;
    }

    public final /* synthetic */ boolean z(MultiLayoutAdapter.GeneralViewHolder generalViewHolder, View view) {
        if (this.k == null || !y(generalViewHolder)) {
            return false;
        }
        this.k.startDrag(generalViewHolder);
        return true;
    }
}
