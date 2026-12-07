package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.utn;
import com.oplus.aiunit.vision.vji;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeCategoryAdapter extends RecyclerView.Adapter<ActionHolder> {
    public Context i;
    public List<WatchFaceHomeCard.CategoryItem> j;
    public b k;

    public class ActionHolder extends RecyclerView.ViewHolder {
        public View i;
        public TextView j;
        public TextView k;

        public ActionHolder(@NonNull View view) {
            super(view);
            this.i = view.findViewById(R$id.watch_face_layout);
            this.j = (TextView) view.findViewById(R$id.tv_category_name);
            this.k = (TextView) view.findViewById(R$id.tv_category_sub_name);
        }
    }

    public class a extends vji<Bitmap> {
        public final /* synthetic */ ActionHolder l;

        public a(ActionHolder actionHolder) {
            this.l = actionHolder;
        }

        @Override // com.oplus.aiunit.vision.ikm
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void f(@NonNull Bitmap bitmap, @Nullable utn<? super Bitmap> utnVar) {
            View view = this.l.i;
            if (view != null) {
                view.setBackground(in1.c(bitmap));
            }
        }
    }

    public interface b {
        void a(int i, String str);
    }

    public HomeCategoryAdapter(Context context, List<WatchFaceHomeCard.CategoryItem> list) {
        this.i = context;
        this.j = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<WatchFaceHomeCard.CategoryItem> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setOnClickListener(b bVar) {
        this.k = bVar;
    }

    public final /* synthetic */ void t(WatchFaceHomeCard.CategoryItem categoryItem, View view) {
        hnp.a("HomeCategoryAdapter", "mRoot " + categoryItem);
        b bVar = this.k;
        if (bVar != null) {
            bVar.a(categoryItem.getActionType(), categoryItem.getActionParam());
        }
    }

    public final void u(@NonNull ActionHolder actionHolder, int i) {
        final WatchFaceHomeCard.CategoryItem categoryItem = this.j.get(i);
        hnp.a("HomeCategoryAdapter", "onBindWatchFaceItemView item " + categoryItem);
        if (categoryItem == null) {
            return;
        }
        if (!TextUtils.isEmpty(categoryItem.getName())) {
            actionHolder.j.setText(categoryItem.getName());
        }
        if (!TextUtils.isEmpty(categoryItem.getSubName())) {
            actionHolder.k.setText(categoryItem.getSubName());
        }
        if8.f(this.i, categoryItem.getBackgroundImage(), R$drawable.watch_face_home_shape_round_corner_r18, new a(actionHolder));
        actionHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.of9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.t(categoryItem, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ActionHolder actionHolder, int i) {
        List<WatchFaceHomeCard.CategoryItem> list = this.j;
        if (list == null || list.size() == 0) {
            hnp.g("HomeCategoryAdapter", "[onBindViewHolder] mItemList is empty.");
        } else {
            u(actionHolder, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public ActionHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ActionHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_home_item_category, viewGroup, false));
    }
}
