package com.heytap.health.watch.music.transfer.manage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.music.R$id;
import com.heytap.health.watch.music.R$layout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class SimplePlaylistAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<String> i = new ArrayList();
    public a j;

    public interface a {
        void d(String str);

        void e();
    }

    public static class b extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;

        public b(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.newPlaylistTv);
            this.j = (TextView) view.findViewById(R$id.titleTv);
        }
    }

    public SimplePlaylistAdapter(@NonNull a aVar) {
        this.j = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(View view) {
        a aVar = this.j;
        if (aVar != null) {
            aVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(int i, View view) {
        a aVar = this.j;
        if (aVar != null) {
            aVar.d(this.i.get(i - 1));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i) {
        b bVar = (b) viewHolder;
        if (i == 0) {
            bVar.i.setVisibility(0);
            bVar.j.setVisibility(8);
            bVar.i.setAlpha(1.0f);
            bVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qji
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.v(view);
                }
            });
            return;
        }
        bVar.i.setVisibility(8);
        bVar.j.setVisibility(0);
        bVar.j.setText(this.i.get(i - 1));
        bVar.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rji
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.w(i, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_music_simple_playlist_item_layout, viewGroup, false));
    }

    public List<String> u() {
        return this.i;
    }

    public void x(@NonNull List<String> list) {
        this.i = list;
        notifyDataSetChanged();
    }
}
