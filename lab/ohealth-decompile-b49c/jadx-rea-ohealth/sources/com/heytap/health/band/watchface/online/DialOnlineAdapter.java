package com.heytap.health.band.watchface.online;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.bean.DialOnlineBean;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.u11;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class DialOnlineAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public b j;
    public Context k;
    public String l;
    public View m;
    public List<DialOnlineBean> i = new ArrayList();
    public int n = 1;
    public boolean o = false;

    public class WatchFaceHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        public ImageView i;
        public TextView j;

        public WatchFaceHolder(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_watch_face);
            TextView textView = (TextView) view.findViewById(R$id.tv_small_tag);
            this.j = textView;
            textView.setText(R$string.band_face_main_choosed);
            this.i.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition;
            if (DialOnlineAdapter.this.j == null || (adapterPosition = getAdapterPosition()) < 0) {
                return;
            }
            DialOnlineBean dialOnlineBean = (DialOnlineBean) DialOnlineAdapter.this.i.get(adapterPosition);
            if (view instanceof ImageView) {
                DialOnlineAdapter.this.j.D(adapterPosition, dialOnlineBean, ((ImageView) view).getDrawable());
            } else {
                DialOnlineAdapter.this.j.D(adapterPosition, dialOnlineBean, null);
            }
        }
    }

    public class a extends RecyclerView.ViewHolder {
        public View i;
        public View j;

        public a(View view) {
            super(view);
            this.i = view.findViewById(R$id.rl_nomore);
            this.j = view.findViewById(R$id.pb_load);
        }
    }

    public interface b {
        void D(int i, DialOnlineBean dialOnlineBean, Drawable drawable);
    }

    public DialOnlineAdapter(String str, Context context) {
        this.k = context;
        this.l = str;
    }

    private void u(List<? extends DialOnlineBean> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            DialOnlineBean dialOnlineBean = list.get(i);
            if (u11.v(this.l).D(dialOnlineBean.dialKey)) {
                dialOnlineBean.hasChoosed = true;
            } else {
                dialOnlineBean.hasChoosed = false;
            }
        }
        this.i.addAll(list);
    }

    public void A() {
        View view = this.m;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public void B() {
        for (int i = 0; i < this.i.size(); i++) {
            DialOnlineBean dialOnlineBean = this.i.get(i);
            if (u11.v(this.l).D(dialOnlineBean.dialKey)) {
                dialOnlineBean.hasChoosed = true;
            } else {
                dialOnlineBean.hasChoosed = false;
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DialOnlineBean> list = this.i;
        return (list == null ? 0 : list.size()) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i >= this.i.size() ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        List<DialOnlineBean> list = this.i;
        if (list == null || list.size() == 0) {
            return;
        }
        if (!(viewHolder instanceof a)) {
            if (viewHolder instanceof WatchFaceHolder) {
                WatchFaceHolder watchFaceHolder = (WatchFaceHolder) viewHolder;
                DialOnlineBean dialOnlineBean = this.i.get(i);
                m3a.e(this.k, dialOnlineBean.getPreviewImg(), watchFaceHolder.i);
                if (dialOnlineBean.hasChoosed) {
                    watchFaceHolder.j.setVisibility(0);
                    return;
                } else {
                    watchFaceHolder.j.setVisibility(4);
                    return;
                }
            }
            return;
        }
        int i2 = this.n;
        if (i2 == 1) {
            View view = this.m;
            if (view != null) {
                view.setVisibility(8);
            }
            a aVar = (a) viewHolder;
            aVar.i.setVisibility(8);
            aVar.j.setVisibility(0);
            return;
        }
        if (i2 == 2) {
            View view2 = this.m;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            a aVar2 = (a) viewHolder;
            aVar2.i.setVisibility(8);
            aVar2.j.setVisibility(0);
            return;
        }
        if (i2 == 3) {
            View view3 = this.m;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            a aVar3 = (a) viewHolder;
            aVar3.i.setVisibility(this.i.size() < 16 ? 8 : 0);
            aVar3.j.setVisibility(8);
            return;
        }
        if (i2 != 4) {
            return;
        }
        View view4 = this.m;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        a aVar4 = (a) viewHolder;
        aVar4.i.setVisibility(8);
        aVar4.j.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_face_foot_loadmore, viewGroup, false));
        }
        if (i != 0) {
            return null;
        }
        this.m = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_face_online_item, viewGroup, false);
        return new WatchFaceHolder(this.m);
    }

    public void setOnItemClickListener(b bVar) {
        this.j = bVar;
    }

    public int v() {
        return this.n;
    }

    public boolean w(int i) {
        return getItemViewType(i) == 1;
    }

    public boolean x() {
        return this.o;
    }

    public void y(boolean z, boolean z2, List<? extends DialOnlineBean> list) {
        if (z) {
            this.n = 4;
            notifyItemChanged(this.i.size());
            return;
        }
        if (z2) {
            this.n = 3;
            u(list);
            notifyDataSetChanged();
            return;
        }
        this.n = 2;
        if (list == null || list.isEmpty()) {
            notifyItemChanged(this.i.size());
        } else {
            u(list);
            notifyDataSetChanged();
        }
    }

    public void z(boolean z) {
        this.o = z;
    }
}
