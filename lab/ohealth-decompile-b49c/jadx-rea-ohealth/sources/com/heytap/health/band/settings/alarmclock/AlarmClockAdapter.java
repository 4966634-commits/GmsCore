package com.heytap.health.band.settings.alarmclock;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class AlarmClockAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context i;
    public d j;
    public ArrayList<AlarmClockBean> k = new ArrayList<>();

    public class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
        public String toString() {
            return super.toString();
        }
    }

    public class b implements COUISwitch.d {
        public final /* synthetic */ int a;
        public final /* synthetic */ AlarmClockBean b;

        public b(int i, AlarmClockBean alarmClockBean) {
            this.a = i;
            this.b = alarmClockBean;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            if (AlarmClockAdapter.this.j != null) {
                AlarmClockAdapter.this.j.w0(this.a, !this.b.isEnable());
            }
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public static class c extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public COUISwitch k;
        public View l;

        public c(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_des);
            this.k = (COUISwitch) view.findViewById(R$id.cswitch);
            this.l = view.findViewById(R$id.ll_container);
        }
    }

    public interface d {
        void a(int i);

        void w0(int i, boolean z);
    }

    public AlarmClockAdapter(Context context) {
        this.i = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i, View view) {
        d dVar = this.j;
        if (dVar != null) {
            dVar.a(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<AlarmClockBean> arrayList = this.k;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        ArrayList<AlarmClockBean> arrayList = this.k;
        return i != (arrayList == null ? 0 : arrayList.size()) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i) throws Resources.NotFoundException {
        if (getItemViewType(i) == 0) {
            AlarmClockBean alarmClockBean = this.k.get(i);
            c cVar = (c) viewHolder;
            cVar.k.setLoadingStyle(true);
            cVar.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.oz
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.u(i, view);
                }
            });
            cVar.i.setText(alarmClockBean.buildTimeString());
            cVar.j.setText(alarmClockBean.buildRepeatLableString());
            cVar.k.H();
            cVar.k.setOnLoadingStateChangedListener(new b(i, alarmClockBean));
            if (alarmClockBean.isEnable() != cVar.k.isChecked()) {
                cVar.k.toggle();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i != 0 ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_alarmclock_bottom_toast, viewGroup, false)) : new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_alarmclock_item, viewGroup, false));
    }

    public void setOnItemClickListener(d dVar) {
        this.j = dVar;
    }

    public void v() {
        notifyItemRangeChanged(0, this.k.size());
    }

    public void w(List<AlarmClockBean> list) {
        this.k.clear();
        this.k.addAll(list);
        notifyDataSetChanged();
    }
}
