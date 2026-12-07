package com.heytap.health.watch0.watchface.business.online.business;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.datamanager.rswatch.bean.DialOnlineBean;
import com.heytap.health.watch0.watchface.view.FlexWfPreviewView;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.mto;
import com.oplus.aiunit.vision.yqa;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchFaceOnlineAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Context k;
    public b m;
    public String n;
    public View o;
    public int i = 1;
    public boolean j = false;
    public List<DialOnlineBean> l = new ArrayList();

    public class WatchFaceHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        public FlexWfPreviewView i;
        public TextView j;
        public TextView k;

        public WatchFaceHolder(@NonNull View view) {
            super(view);
            this.i = (FlexWfPreviewView) view.findViewById(R$id.iv_watch_face);
            this.j = (TextView) view.findViewById(R$id.tv_small_tag);
            this.k = (TextView) view.findViewById(R$id.tv_watch_face_name);
            this.i.setHWScale(1.0f);
            this.i.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition;
            if (WatchFaceOnlineAdapter.this.m == null || (adapterPosition = getAdapterPosition()) < 0) {
                return;
            }
            DialOnlineBean dialOnlineBean = (DialOnlineBean) WatchFaceOnlineAdapter.this.l.get(adapterPosition);
            if (view instanceof ImageView) {
                WatchFaceOnlineAdapter.this.m.C(adapterPosition, dialOnlineBean, ((ImageView) view).getDrawable());
            } else {
                WatchFaceOnlineAdapter.this.m.C(adapterPosition, dialOnlineBean, null);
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
        void C(int i, DialOnlineBean dialOnlineBean, Drawable drawable);
    }

    public WatchFaceOnlineAdapter(Context context, String str) {
        this.k = context;
        this.n = str;
    }

    private void u(List<DialOnlineBean> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.l.addAll(list);
    }

    public void A() {
        View view = this.o;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DialOnlineBean> list = this.l;
        return (list == null ? 0 : list.size()) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i >= this.l.size() ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        List<DialOnlineBean> list = this.l;
        if (list == null || list.size() == 0) {
            return;
        }
        if (!(viewHolder instanceof a)) {
            if (viewHolder instanceof WatchFaceHolder) {
                WatchFaceHolder watchFaceHolder = (WatchFaceHolder) viewHolder;
                DialOnlineBean dialOnlineBean = this.l.get(i);
                m3a.e(this.k, dialOnlineBean.getPreviewImg(), watchFaceHolder.i);
                watchFaceHolder.k.setText(yqa.a(this.k) ? dialOnlineBean.getChineseName() : dialOnlineBean.getEnglishName());
                watchFaceHolder.j.setVisibility(mto.a(dialOnlineBean) ? 0 : 8);
                return;
            }
            return;
        }
        int i2 = this.i;
        if (i2 == 1) {
            View view = this.o;
            if (view != null) {
                view.setVisibility(8);
            }
            a aVar = (a) viewHolder;
            aVar.i.setVisibility(8);
            aVar.j.setVisibility(0);
            return;
        }
        if (i2 == 2) {
            View view2 = this.o;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            a aVar2 = (a) viewHolder;
            aVar2.i.setVisibility(8);
            aVar2.j.setVisibility(0);
            return;
        }
        if (i2 == 3) {
            View view3 = this.o;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            a aVar3 = (a) viewHolder;
            aVar3.i.setVisibility(0);
            aVar3.j.setVisibility(8);
            return;
        }
        if (i2 != 4) {
            return;
        }
        View view4 = this.o;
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
        if (i != 1) {
            return new WatchFaceHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_op_online_adpter_item, viewGroup, false));
        }
        this.o = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_op_online_adpter_foot_load_more, viewGroup, false);
        return new a(this.o);
    }

    public void setOnItemClickListener(b bVar) {
        this.m = bVar;
    }

    public int v() {
        return this.i;
    }

    public boolean w(int i) {
        return getItemViewType(i) == 1;
    }

    public boolean x() {
        return this.j;
    }

    public void y(boolean z, boolean z2, List<DialOnlineBean> list) {
        hnp.a("WatchFaceOnlineAdapter", "[loadMore] isError " + z + " allLoaded " + z2 + " dialOnlineBeans " + list);
        if (z) {
            this.i = 4;
            notifyItemChanged(this.l.size());
            return;
        }
        if (z2) {
            this.i = 3;
            u(list);
            notifyDataSetChanged();
            return;
        }
        this.i = 2;
        if (list == null || list.isEmpty()) {
            notifyItemChanged(this.l.size());
        } else {
            u(list);
            notifyDataSetChanged();
        }
    }

    public void z(boolean z) {
        this.j = z;
    }
}
