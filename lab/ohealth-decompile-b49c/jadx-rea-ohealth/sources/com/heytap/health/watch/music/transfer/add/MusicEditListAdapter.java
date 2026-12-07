package com.heytap.health.watch.music.transfer.add;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.health.watch.music.R$id;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.transfer.add.MusicEditListAdapter;
import com.oplus.aiunit.vision.ulc;
import com.oplus.aiunit.vision.wmc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class MusicEditListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<wmc> i = new ArrayList();
    public final List<wmc> j = new ArrayList();
    public final List<wmc> k = new ArrayList();
    public final b l;
    public String m;
    public boolean n;

    public static class a extends RecyclerView.ViewHolder {
        public View i;
        public TextView j;
        public TextView k;
        public COUICheckBox l;
        public View m;
        public TextView n;

        public a(@NonNull View view) {
            super(view);
            this.i = view.findViewById(R$id.itemRootView);
            this.j = (TextView) view.findViewById(R$id.titleTv);
            this.k = (TextView) view.findViewById(R$id.subTitleTv);
            this.l = (COUICheckBox) view.findViewById(R$id.checkbox);
            this.m = view.findViewById(R$id.itemFormatView);
            this.n = (TextView) view.findViewById(R$id.formatTipTv);
        }
    }

    public interface b {
        void s(wmc wmcVar, boolean z);
    }

    public MusicEditListAdapter(String str, boolean z, b bVar) {
        this.m = str;
        this.n = z;
        this.l = bVar;
    }

    public static /* synthetic */ void s(a aVar, View view) {
        aVar.l.setPressed(true);
        COUICheckBox cOUICheckBox = aVar.l;
        cOUICheckBox.setChecked(true ^ cOUICheckBox.isChecked());
        aVar.l.setPressed(false);
    }

    public static /* synthetic */ void u(a aVar, View view) {
        aVar.l.setPressed(true);
        COUICheckBox cOUICheckBox = aVar.l;
        cOUICheckBox.setChecked(true ^ cOUICheckBox.isChecked());
        aVar.l.setPressed(false);
    }

    public static /* synthetic */ void v(a aVar, View view) {
        aVar.l.setPressed(true);
        COUICheckBox cOUICheckBox = aVar.l;
        cOUICheckBox.setChecked(true ^ cOUICheckBox.isChecked());
        aVar.l.setPressed(false);
    }

    public static /* synthetic */ void w(a aVar, View view) {
        aVar.l.setPressed(true);
        COUICheckBox cOUICheckBox = aVar.l;
        cOUICheckBox.setChecked(true ^ cOUICheckBox.isChecked());
        aVar.l.setPressed(false);
    }

    public final /* synthetic */ void A(wmc wmcVar, a aVar, COUICheckBox cOUICheckBox, int i) {
        b bVar;
        if (cOUICheckBox.isPressed() && cOUICheckBox.isEnabled() && (bVar = this.l) != null) {
            bVar.s(wmcVar, aVar.l.isChecked());
        }
    }

    public void B(List<wmc> list) {
        this.i.clear();
        this.i.addAll(list);
        notifyDataSetChanged();
    }

    public void C(List<wmc> list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator<wmc> it = this.j.iterator();
        while (it.hasNext()) {
            map.put(it.next(), 1);
        }
        for (wmc wmcVar : list) {
            Integer num = (Integer) map.get(wmcVar);
            if (num != null) {
                map.put(wmcVar, Integer.valueOf(num.intValue() + 1));
            } else {
                map.put(wmcVar, 1);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (((Integer) entry.getValue()).intValue() == 1) {
                arrayList.add((wmc) entry.getKey());
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIndexOf = this.i.indexOf((wmc) it2.next());
            if (iIndexOf >= 0) {
                if (this.n) {
                    notifyItemChanged(iIndexOf + 1, 1);
                } else {
                    notifyItemChanged(iIndexOf, 1);
                }
            }
        }
        this.j.clear();
        this.j.addAll(list);
    }

    public void D(List<wmc> list) {
        this.k.clear();
        this.k.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!this.n) {
            return this.i.size();
        }
        if (this.i.isEmpty()) {
            return 0;
        }
        return this.i.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        final a aVar = (a) viewHolder;
        boolean z = this.n;
        if (z && i == 0) {
            aVar.m.setVisibility(0);
            aVar.i.setVisibility(8);
            aVar.n.setText(ulc.a(this.m).q());
            return;
        }
        final wmc wmcVar = z ? this.i.get(i - 1) : this.i.get(i);
        aVar.m.setVisibility(8);
        aVar.i.setVisibility(0);
        aVar.j.setText(wmcVar.n());
        aVar.k.setText(wmcVar.c());
        aVar.l.setVisibility(0);
        if (this.k.contains(wmcVar)) {
            aVar.l.setEnabled(false);
            aVar.l.setChecked(true);
            aVar.i.setOnClickListener(null);
        } else if (this.j.contains(wmcVar)) {
            aVar.l.setEnabled(true);
            aVar.l.setChecked(true);
            aVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.smc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MusicEditListAdapter.v(aVar, view);
                }
            });
        } else {
            aVar.l.setEnabled(true);
            aVar.l.setChecked(false);
            aVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tmc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MusicEditListAdapter.w(aVar, view);
                }
            });
        }
        aVar.l.setOnStateChangeListener(new COUICheckBox.c() { // from class: com.oplus.aiunit.vision.umc
            @Override // com.coui.appcompat.checkbox.COUICheckBox.c
            public final void a(COUICheckBox cOUICheckBox, int i2) {
                this.a.A(wmcVar, aVar, cOUICheckBox, i2);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_music_list_item_layout, viewGroup, false));
    }

    public List<wmc> x() {
        return new ArrayList(this.k);
    }

    public List<wmc> y() {
        return new ArrayList(this.i);
    }

    public List<wmc> z() {
        return new ArrayList(this.j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull List<Object> list) {
        wmc wmcVar;
        super.onBindViewHolder(viewHolder, i, list);
        if (list.isEmpty()) {
            return;
        }
        final a aVar = (a) viewHolder;
        if (this.n) {
            wmcVar = this.i.get(i - 1);
        } else {
            wmcVar = this.i.get(i);
        }
        if (this.k.contains(wmcVar)) {
            aVar.l.setEnabled(false);
            aVar.l.setChecked(true);
            aVar.i.setOnClickListener(null);
        } else if (this.j.contains(wmcVar)) {
            aVar.l.setEnabled(true);
            aVar.l.setChecked(true);
            aVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qmc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MusicEditListAdapter.u(aVar, view);
                }
            });
        } else {
            aVar.l.setEnabled(true);
            aVar.l.setChecked(false);
            aVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rmc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MusicEditListAdapter.s(aVar, view);
                }
            });
        }
    }
}
