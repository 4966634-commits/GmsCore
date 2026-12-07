package com.heytap.health.watch.music.transfer.manage;

import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.watch.music.R$id;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$plurals;
import com.heytap.health.watch.music.transfer.manage.PlaylistAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PlaylistAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<Pair<String, Integer>> i = new ArrayList();
    public final List<String> j = new ArrayList();
    public boolean k;
    public final a l;

    public interface a {
        void M(String str, boolean z);

        void d(String str);

        void e();
    }

    public static class b extends RecyclerView.ViewHolder {
        public View i;
        public View j;
        public TextView k;
        public TextView l;
        public ImageView m;
        public COUICheckBox n;

        public b(@NonNull View view) {
            super(view);
            this.i = view.findViewById(R$id.headerRootView);
            this.j = view.findViewById(R$id.itemRootView);
            this.k = (TextView) view.findViewById(R$id.titleTv);
            this.l = (TextView) view.findViewById(R$id.subTitleTv);
            this.m = (ImageView) view.findViewById(R$id.arrowIcon);
            this.n = (COUICheckBox) view.findViewById(R$id.checkbox);
        }
    }

    public PlaylistAdapter(a aVar) {
        this.l = aVar;
    }

    public static /* synthetic */ void u(b bVar, View view) {
        bVar.n.setPressed(true);
        COUICheckBox cOUICheckBox = bVar.n;
        cOUICheckBox.setChecked(true ^ cOUICheckBox.isChecked());
        bVar.n.setPressed(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(View view) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.e();
        }
    }

    public void A(boolean z) {
        this.k = z;
        notifyDataSetChanged();
    }

    public void B(List<Pair<String, Integer>> list) {
        this.i.clear();
        this.i.addAll(list);
        notifyDataSetChanged();
    }

    public void C(List<String> list) {
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        final b bVar = (b) viewHolder;
        if (i == 0) {
            bVar.i.setVisibility(0);
            bVar.j.setVisibility(8);
            if (this.k) {
                bVar.i.setAlpha(0.2f);
                bVar.i.setOnClickListener(null);
                return;
            } else {
                bVar.i.setAlpha(1.0f);
                bVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kpe
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.i.x(view);
                    }
                });
                return;
            }
        }
        final Pair<String, Integer> pair = this.i.get(i - 1);
        bVar.i.setVisibility(8);
        bVar.j.setVisibility(0);
        bVar.k.setText((CharSequence) pair.first);
        bVar.l.setText(BaseApplication.a().getResources().getQuantityString(R$plurals.watch_music_num_songs, ((Integer) pair.second).intValue(), pair.second));
        if (!this.k) {
            bVar.m.setVisibility(0);
            bVar.n.setVisibility(8);
            bVar.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.npe
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.z(pair, view);
                }
            });
        } else {
            bVar.m.setVisibility(8);
            bVar.n.setVisibility(0);
            bVar.n.setChecked(this.j.contains(pair.first));
            bVar.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lpe
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlaylistAdapter.u(bVar, view);
                }
            });
            bVar.n.setOnStateChangeListener(new COUICheckBox.c() { // from class: com.oplus.aiunit.vision.mpe
                @Override // com.coui.appcompat.checkbox.COUICheckBox.c
                public final void a(COUICheckBox cOUICheckBox, int i2) {
                    this.a.y(pair, bVar, cOUICheckBox, i2);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_music_playlist_item_layout, viewGroup, false));
    }

    public List<String> w() {
        ArrayList arrayList = new ArrayList();
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            arrayList.add((String) this.i.get(i).first);
        }
        return arrayList;
    }

    public final /* synthetic */ void y(Pair pair, b bVar, COUICheckBox cOUICheckBox, int i) {
        a aVar;
        if (cOUICheckBox.isPressed() && (aVar = this.l) != null) {
            aVar.M((String) pair.first, bVar.n.isChecked());
        }
    }

    public final /* synthetic */ void z(Pair pair, View view) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.d((String) pair.first);
        }
    }
}
