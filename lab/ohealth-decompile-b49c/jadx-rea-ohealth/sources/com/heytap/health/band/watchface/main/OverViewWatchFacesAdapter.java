package com.heytap.health.band.watchface.main;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.band.R$color;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.bean.DialOnlineBean;
import com.heytap.health.band.watchface.view.BandDeviceView;
import com.heytap.health.band.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.agi;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.e86;
import com.oplus.aiunit.vision.nwo;
import com.oplus.aiunit.vision.u11;
import com.oplus.aiunit.vision.v11;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class OverViewWatchFacesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final String i;
    public List<cto> j = new ArrayList();
    public d k;
    public Context l;

    public class WatchFaceHolder extends RecyclerView.ViewHolder implements View.OnLongClickListener {
        public WatchFaceView i;
        public TextView j;
        public TextView k;
        public agi l;

        public class a extends agi {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.agi
            public void a(View view) {
                int i;
                if (OverViewWatchFacesAdapter.this.k != null) {
                    int adapterPosition = WatchFaceHolder.this.getAdapterPosition();
                    if (OverViewWatchFacesAdapter.this.j == null || adapterPosition - 1 < 0 || i >= OverViewWatchFacesAdapter.this.j.size()) {
                        return;
                    }
                    OverViewWatchFacesAdapter.this.k.A5(adapterPosition, (cto) OverViewWatchFacesAdapter.this.j.get(i));
                }
            }
        }

        public WatchFaceHolder(@NonNull View view) {
            super(view);
            this.l = new a();
            this.i = (WatchFaceView) view.findViewById(R$id.iv_watch_face);
            this.j = (TextView) view.findViewById(R$id.tv_watch_face_name);
            this.k = (TextView) view.findViewById(R$id.tv_small_tag);
            this.i.setOnLongClickListener(this);
            this.i.setOnClickListener(this.l);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (OverViewWatchFacesAdapter.this.k != null) {
                view.setTag(Integer.valueOf(getAdapterPosition()));
                boolean z = OverViewWatchFacesAdapter.this.z() == getAdapterPosition() - 1;
                int i = z ? R$string.band_face_already_current_watch_face : R$string.band_face_set_it_as_cur_watch_face;
                int i2 = z ? R$color.band_gray : R$color.band_green;
                SpannableString spannableString = new SpannableString(OverViewWatchFacesAdapter.this.l.getResources().getString(i));
                spannableString.setSpan(new ForegroundColorSpan(OverViewWatchFacesAdapter.this.l.getResources().getColor(i2)), 0, spannableString.length(), 17);
            }
            return true;
        }
    }

    public class a implements v11.g {
        public final /* synthetic */ c a;
        public final /* synthetic */ cto b;

        public a(c cVar, cto ctoVar) {
            this.a = cVar;
            this.b = ctoVar;
        }

        @Override // com.oplus.aiunit.vision.v11.g
        public void a(int i, DialOnlineBean dialOnlineBean, String str) {
            if (dialOnlineBean == null) {
                return;
            }
            if (i == 0) {
                if (this.a.i.getTag().equals(dialOnlineBean.dialKey)) {
                    this.a.i.setText(dialOnlineBean.getName());
                    this.a.j.b(OverViewWatchFacesAdapter.this.i, this.b);
                    return;
                }
                return;
            }
            if (this.a.i.getTag().equals(dialOnlineBean.dialKey)) {
                this.a.j.b(OverViewWatchFacesAdapter.this.i, this.b);
                this.a.i.setText("");
            }
        }
    }

    public class b implements v11.g {
        public final /* synthetic */ WatchFaceHolder a;
        public final /* synthetic */ cto b;

        public b(WatchFaceHolder watchFaceHolder, cto ctoVar) {
            this.a = watchFaceHolder;
            this.b = ctoVar;
        }

        @Override // com.oplus.aiunit.vision.v11.g
        public void a(int i, DialOnlineBean dialOnlineBean, String str) {
            if (i == 0) {
                if (this.a.j.getTag().equals(dialOnlineBean.dialKey)) {
                    this.a.j.setText(dialOnlineBean.getName());
                    this.a.i.setOnlineView(dialOnlineBean.getPreviewImg());
                    return;
                }
                return;
            }
            if (this.a.j.getTag().equals(dialOnlineBean.dialKey)) {
                this.a.i.d(OverViewWatchFacesAdapter.this.i, this.b);
                this.a.j.setText("");
            }
        }
    }

    public class c extends RecyclerView.ViewHolder implements View.OnClickListener {
        public TextView i;
        public BandDeviceView j;
        public TextView k;
        public TextView l;

        public c(View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_watch_watch_face_name);
            this.j = (BandDeviceView) view.findViewById(R$id.wfv_watch);
            this.k = (TextView) view.findViewById(R$id.tv_edit);
            this.l = (TextView) view.findViewById(R$id.tv_face_size);
            this.k.setOnClickListener(this);
            view.findViewById(R$id.iv_online).setOnClickListener(this);
            view.findViewById(R$id.iv_album).setOnClickListener(this);
            view.findViewById(R$id.iv_clock).setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (OverViewWatchFacesAdapter.this.k != null) {
                OverViewWatchFacesAdapter.this.k.onSelectClickListener(view);
            }
        }
    }

    public interface d {
        void A5(int i, cto ctoVar);

        void onSelectClickListener(View view);
    }

    public OverViewWatchFacesAdapter(String str, Context context) {
        this.l = context;
        this.i = str;
    }

    public boolean A(int i) {
        return i < 1;
    }

    public final void B(c cVar, cto ctoVar) {
        String watchDialId = ctoVar.j().getWatchDialId();
        cVar.i.setTag(watchDialId);
        int type = ctoVar.j().getType();
        if (type == 0) {
            e86.a().d(this.i, watchDialId, this.l, new a(cVar, ctoVar));
            return;
        }
        if (type == 1) {
            cVar.j.b(this.i, ctoVar);
            cVar.i.setText(nwo.a());
        } else {
            if (type != 2) {
                return;
            }
            cVar.j.b(this.i, ctoVar);
            cVar.i.setText(nwo.b());
        }
    }

    public final void C(cto ctoVar, WatchFaceHolder watchFaceHolder) {
        String watchDialId = ctoVar.j().getWatchDialId();
        watchFaceHolder.k.setVisibility(ctoVar.r() ? 0 : 4);
        watchFaceHolder.j.setTag(watchDialId);
        int type = ctoVar.j().getType();
        if (type == 0) {
            e86.a().d(this.i, watchDialId, this.l, new b(watchFaceHolder, ctoVar));
            return;
        }
        if (type == 1) {
            watchFaceHolder.i.setAblumView(ctoVar);
            watchFaceHolder.j.setText(nwo.a());
        } else {
            if (type != 2) {
                return;
            }
            watchFaceHolder.i.setWorldView(ctoVar);
            watchFaceHolder.j.setText(nwo.b());
        }
    }

    public void D(List<cto> list) {
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<cto> list = this.j;
        return (list == null ? 0 : list.size()) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i < 1 ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        List<cto> list = this.j;
        if (list == null || list.size() == 0) {
            return;
        }
        if (!(viewHolder instanceof c)) {
            if (viewHolder instanceof WatchFaceHolder) {
                C(this.j.get(i - 1), (WatchFaceHolder) viewHolder);
            }
        } else {
            cto ctoVarX = x(this.j);
            if (ctoVarX != null) {
                c cVar = (c) viewHolder;
                cVar.l.setText(y());
                B(cVar, ctoVarX);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_face_main_item_head, viewGroup, false));
        }
        if (i == 1) {
            return new WatchFaceHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_face_main_item, viewGroup, false));
        }
        return null;
    }

    public void setOnItemClickListener(d dVar) {
        this.k = dVar;
    }

    public final cto x(List<cto> list) {
        for (cto ctoVar : list) {
            if (ctoVar.r()) {
                return ctoVar;
            }
        }
        return null;
    }

    public final String y() {
        return "(" + u11.v(this.i).q() + "/" + u11.v(this.i).w() + ")";
    }

    public final int z() {
        for (int i = 0; i < this.j.size(); i++) {
            if (this.j.get(i).r()) {
                return i;
            }
        }
        return -1;
    }
}
