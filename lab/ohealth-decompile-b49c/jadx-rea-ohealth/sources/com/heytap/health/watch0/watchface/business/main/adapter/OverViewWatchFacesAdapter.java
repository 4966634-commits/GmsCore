package com.heytap.health.watch0.watchface.business.main.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch0.watchface.view.FlexWfPreviewView;
import com.heytap.health.watch0.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.ara;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.m4a;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.t51;
import java.util.List;

/* loaded from: classes2.dex */
public class OverViewWatchFacesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<? extends BaseWatchFaceBean> i = rnp.j().f();
    public Proto.DeviceInfo j = rnp.j().e();
    public b k;

    public class WatchFaceHolder extends RecyclerView.ViewHolder implements View.OnLongClickListener, View.OnClickListener {
        public FlexWfPreviewView i;
        public TextView j;
        public TextView k;

        public WatchFaceHolder(@NonNull View view) {
            super(view);
            this.i = (FlexWfPreviewView) view.findViewById(R$id.iv_watch_face);
            this.j = (TextView) view.findViewById(R$id.tv_watch_face_name);
            this.k = (TextView) view.findViewById(R$id.tv_small_tag);
            G(this.i, OverViewWatchFacesAdapter.this.j);
            this.i.setOnLongClickListener(this);
            this.i.setOnClickListener(this);
        }

        public final void G(FlexWfPreviewView flexWfPreviewView, Proto.DeviceInfo deviceInfo) {
            if (deviceInfo != null) {
                flexWfPreviewView.setDeviceInfo(OverViewWatchFacesAdapter.this.j);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (OverViewWatchFacesAdapter.this.k != null) {
                int adapterPosition = getAdapterPosition();
                int i = adapterPosition - 1;
                if (adapterPosition == -1 || i < 0 || i > OverViewWatchFacesAdapter.this.i.size() - 1) {
                    return;
                }
                OverViewWatchFacesAdapter.this.k.Z4(adapterPosition, (BaseWatchFaceBean) OverViewWatchFacesAdapter.this.i.get(i));
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (OverViewWatchFacesAdapter.this.k != null) {
                int adapterPosition = getAdapterPosition();
                int i = adapterPosition - 1;
                if (adapterPosition != -1 && i >= 0 && i <= OverViewWatchFacesAdapter.this.i.size() - 1) {
                    OverViewWatchFacesAdapter.this.k.K9(OverViewWatchFacesAdapter.this.y(), i, (BaseWatchFaceBean) OverViewWatchFacesAdapter.this.i.get(i));
                }
            }
            return true;
        }
    }

    public class a extends RecyclerView.ViewHolder implements View.OnClickListener {
        public TextView i;
        public WatchFaceView j;
        public TextView k;
        public TextView l;

        public a(View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_watch_watch_face_name);
            this.j = (WatchFaceView) view.findViewById(R$id.wfv_watch);
            this.k = (TextView) view.findViewById(R$id.tv_edit);
            this.l = (TextView) view.findViewById(R$id.tv_face_size);
            this.k.setOnClickListener(this);
            this.j.setWatchFaceInfo(OverViewWatchFacesAdapter.this.j);
            view.findViewById(R$id.iv_discover).setOnClickListener(this);
            view.findViewById(R$id.iv_outfit).setOnClickListener(this);
            view.findViewById(R$id.iv_photos).setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (OverViewWatchFacesAdapter.this.k != null) {
                OverViewWatchFacesAdapter.this.k.onSelectClickListener(view);
            }
        }
    }

    public interface b {
        void K9(int i, int i2, BaseWatchFaceBean baseWatchFaceBean);

        void Z4(int i, BaseWatchFaceBean baseWatchFaceBean);

        void onSelectClickListener(View view);
    }

    private String x() {
        t51 t51VarD = rnp.j().d();
        int maxCount = t51VarD.c().getMaxCount();
        return "(" + ara.a(t51VarD.c().getWatchFaceCount()) + "/" + ara.a(maxCount) + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int y() {
        for (int i = 0; i < this.i.size(); i++) {
            if (this.i.get(i).isCurrent()) {
                return i;
            }
        }
        return -1;
    }

    public void A(BaseWatchFaceBean baseWatchFaceBean) {
        this.i.get(y()).setCurrent(false);
        baseWatchFaceBean.setCurrent(true);
        notifyItemChanged(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<? extends BaseWatchFaceBean> list = this.i;
        return (list == null ? 0 : list.size()) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i < 1 ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        List<? extends BaseWatchFaceBean> list = this.i;
        if (list == null || list.size() == 0) {
            return;
        }
        if (!(viewHolder instanceof a)) {
            if (viewHolder instanceof WatchFaceHolder) {
                BaseWatchFaceBean baseWatchFaceBean = this.i.get(i - 1);
                WatchFaceHolder watchFaceHolder = (WatchFaceHolder) viewHolder;
                watchFaceHolder.j.setText(baseWatchFaceBean.getWfName());
                watchFaceHolder.k.setVisibility(baseWatchFaceBean.isCurrent() ? 0 : 8);
                m4a.h(watchFaceHolder.i, baseWatchFaceBean);
                return;
            }
            return;
        }
        BaseWatchFaceBean baseWatchFaceBeanW = w(this.i);
        hnp.a("OverViewWatchFacesAdapter", "--> currentWf " + baseWatchFaceBeanW);
        if (baseWatchFaceBeanW == null) {
            hnp.b("OverViewWatchFacesAdapter", "[onBindViewHolder] --> currentWf==null");
            return;
        }
        a aVar = (a) viewHolder;
        aVar.i.setText(baseWatchFaceBeanW.getWfName());
        aVar.l.setText(x());
        m4a.h(aVar.j.getIvWatchFaceImage(), baseWatchFaceBeanW);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_op_item_main_head, viewGroup, false));
        }
        if (i == 1) {
            return new WatchFaceHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_op_item_main_selected, viewGroup, false));
        }
        return null;
    }

    public void setOnItemClickListener(b bVar) {
        this.k = bVar;
    }

    public final BaseWatchFaceBean w(List<? extends BaseWatchFaceBean> list) {
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            if (baseWatchFaceBean.isCurrent()) {
                return baseWatchFaceBean;
            }
        }
        return null;
    }

    public boolean z(int i) {
        return i < 1;
    }
}
