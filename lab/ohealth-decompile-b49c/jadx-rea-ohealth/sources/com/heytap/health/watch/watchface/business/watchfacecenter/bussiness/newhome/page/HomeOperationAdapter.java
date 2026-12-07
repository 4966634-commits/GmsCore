package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.if8;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeOperationAdapter extends RecyclerView.Adapter<ActionHolder> {
    public Context i;
    public List<WatchFaceHomeCard.MenuItem> j;
    public a k;

    public class ActionHolder extends RecyclerView.ViewHolder {
        public View i;
        public COUIRoundImageView j;
        public TextView k;
        public TextView l;

        public ActionHolder(@NonNull View view) {
            super(view);
            this.i = view;
            this.j = (COUIRoundImageView) view.findViewById(R$id.civ_img);
            this.k = (TextView) view.findViewById(R$id.tv_action_name);
            this.l = (TextView) view.findViewById(R$id.tv_small_tag);
        }
    }

    public interface a {
        void a(String str, int i, String str2);
    }

    public HomeOperationAdapter(Context context, List<WatchFaceHomeCard.MenuItem> list) {
        this.i = context;
        this.j = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<WatchFaceHomeCard.MenuItem> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setOnClickListener(a aVar) {
        this.k = aVar;
    }

    public final /* synthetic */ void t(WatchFaceHomeCard.MenuItem menuItem, View view) {
        a aVar = this.k;
        if (aVar != null) {
            aVar.a(menuItem.getId(), menuItem.getActionType(), menuItem.getActionParam());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ActionHolder actionHolder, int i) {
        List<WatchFaceHomeCard.MenuItem> list = this.j;
        if (list == null || list.size() == 0) {
            hnp.g("HomeOperationAdapter", "[onBindViewHolder] mItemList is empty.");
        } else {
            v(actionHolder, i);
        }
    }

    public final void v(@NonNull ActionHolder actionHolder, int i) {
        final WatchFaceHomeCard.MenuItem menuItem = this.j.get(i);
        if (menuItem != null) {
            actionHolder.k.setText(menuItem.getName());
            String tagName = menuItem.getTagName();
            if (TextUtils.isEmpty(tagName)) {
                actionHolder.l.setVisibility(8);
            } else {
                actionHolder.l.setVisibility(0);
                actionHolder.l.setText(tagName);
            }
            if8.e(this.i, menuItem.getIconUrl(), R$drawable.watch_face_default_bg, actionHolder.j);
            actionHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lg9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.t(menuItem, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public ActionHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ActionHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_home_item_action, viewGroup, false));
    }
}
