package com.heytap.health.statement.userset;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.international.R;
import com.oplus.aiunit.vision.e8o;
import java.util.List;

/* loaded from: classes11.dex */
public class UserSetRegionAdapter extends RecyclerView.Adapter<UserSetRegionListViewHolder> {
    public Context i;
    public List<e8o> j;
    public final View.OnClickListener k;

    public static class UserSetRegionListViewHolder extends RecyclerView.ViewHolder {
        public final UserSetRegionListItemView i;

        public UserSetRegionListViewHolder(UserSetRegionListItemView userSetRegionListItemView, View.OnClickListener onClickListener) {
            super(userSetRegionListItemView);
            this.i = userSetRegionListItemView;
            userSetRegionListItemView.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<e8o> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull UserSetRegionListViewHolder userSetRegionListViewHolder, int i) {
        userSetRegionListViewHolder.i.a(this.j.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public UserSetRegionListViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new UserSetRegionListViewHolder((UserSetRegionListItemView) LayoutInflater.from(this.i).inflate(R.layout.app_user_set_region_list_item_view, viewGroup, false), this.k);
    }
}
