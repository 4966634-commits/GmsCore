package com.heytap.health.watch.music.transfer.add;

import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.watch.music.R$id;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$plurals;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicIndexAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<Pair<String, Integer>> i = new ArrayList();
    public final b j;

    public static class a extends RecyclerView.ViewHolder {
        public View i;
        public TextView j;
        public TextView k;

        public a(@NonNull View view) {
            super(view);
            this.i = view.findViewById(R$id.itemRootView);
            this.j = (TextView) view.findViewById(R$id.titleTv);
            this.k = (TextView) view.findViewById(R$id.subTitleTv);
        }
    }

    public interface b {
        void d(String str);
    }

    public MusicIndexAdapter(b bVar) {
        this.j = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        final Pair<String, Integer> pair = this.i.get(i);
        aVar.j.setText((CharSequence) pair.first);
        aVar.k.setText(BaseApplication.a().getResources().getQuantityString(R$plurals.watch_music_num_songs, ((Integer) pair.second).intValue(), pair.second));
        aVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vmc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.t(pair, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_music_add_item_layout, viewGroup, false));
    }

    public final /* synthetic */ void t(Pair pair, View view) {
        b bVar = this.j;
        if (bVar != null) {
            bVar.d((String) pair.first);
        }
    }

    public void u(List<Pair<String, Integer>> list) {
        this.i.clear();
        this.i.addAll(list);
        notifyDataSetChanged();
    }
}
