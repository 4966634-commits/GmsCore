package com.heytap.health.settings.me.setting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.accessory.file.model.Constant;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class CacheAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<Map<String, Object>> i;
    public b j;
    public WeakReference<Context> k;

    public class a implements View.OnClickListener {
        public final /* synthetic */ RecyclerView.ViewHolder i;

        public a(RecyclerView.ViewHolder viewHolder) {
            this.i = viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CacheAdapter.this.j == null || this.i.getAdapterPosition() == -1) {
                return;
            }
            CacheAdapter.this.j.a(this.i.getAdapterPosition());
        }
    }

    public interface b {
        void a(int i);
    }

    public CacheAdapter(Context context, List<Map<String, Object>> list) {
        this.k = new WeakReference<>(context);
        this.i = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Map<String, Object>> list = this.i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        viewHolder.itemView.setOnClickListener(new a(viewHolder));
        CacheAdapterContentHolder cacheAdapterContentHolder = (CacheAdapterContentHolder) viewHolder;
        cacheAdapterContentHolder.i.setText(R$string.settings_others);
        cacheAdapterContentHolder.j.setText((String) this.i.get(i).get(Constant.FILE_SIZE));
        cacheAdapterContentHolder.k.setText((String) this.i.get(i).get("fileUnit"));
        if (((Boolean) this.i.get(i).get("isLoadingShow")).booleanValue()) {
            cacheAdapterContentHolder.l.setVisibility(0);
        } else {
            cacheAdapterContentHolder.l.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new CacheAdapterContentHolder(LayoutInflater.from(this.k.get()).inflate(R$layout.settings_clean_cache_item, viewGroup, false));
    }

    public void setOnItemClickListener(b bVar) {
        this.j = bVar;
    }
}
