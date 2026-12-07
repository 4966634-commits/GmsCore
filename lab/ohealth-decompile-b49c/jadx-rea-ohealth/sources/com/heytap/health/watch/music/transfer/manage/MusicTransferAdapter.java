package com.heytap.health.watch.music.transfer.manage;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.watch.music.R$id;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$string;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.yn7;
import com.oplus.aiunit.vision.znc;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicTransferAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final b l;
    public final List<wmc> i = new ArrayList();
    public final List<wmc> j = new ArrayList();
    public yn7 k = null;
    public final DecimalFormat m = new DecimalFormat("0.0MB");
    public final DecimalFormat n = new DecimalFormat(" / 0.0MB");

    public static class a extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public TextView k;
        public COUIHorizontalProgressBar l;
        public ImageView m;

        public a(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.titleTv);
            this.j = (TextView) view.findViewById(R$id.processTv);
            this.k = (TextView) view.findViewById(R$id.subTitleTv);
            this.l = (COUIHorizontalProgressBar) view.findViewById(R$id.progressBar);
            this.m = (ImageView) view.findViewById(R$id.deleteIconIv);
        }
    }

    public interface b {
        void aa(wmc wmcVar);
    }

    public MusicTransferAdapter(b bVar) {
        this.l = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        final wmc wmcVar = this.i.get(i);
        aVar.i.setText(wmcVar.n());
        aVar.m.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.toc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.t(wmcVar, view);
            }
        });
        String strD = znc.d(wmcVar.e(), wmcVar.i());
        yn7 yn7Var = this.k;
        if (yn7Var == null || !yn7Var.b().equalsIgnoreCase(strD)) {
            x(aVar, wmcVar);
        } else {
            w(aVar, wmcVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_music_transfer_item_layout, viewGroup, false));
    }

    public final /* synthetic */ void t(wmc wmcVar, View view) {
        b bVar = this.l;
        if (bVar != null) {
            bVar.aa(wmcVar);
        }
    }

    public void u(List<wmc> list) {
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }

    public void v(List<wmc> list) {
        this.i.clear();
        this.i.addAll(list);
        notifyDataSetChanged();
    }

    public final void w(a aVar, wmc wmcVar) {
        aVar.l.setProgress(this.k.f());
        aVar.l.setVisibility(0);
        if (this.k.d() == 0) {
            aVar.j.setText(this.m.format((wmcVar.m() / 1048576.0d) * (this.k.f() / 100.0d)));
        } else {
            aVar.j.setText(this.m.format(this.k.d() / 1048576.0d));
        }
        aVar.k.setText(this.n.format(wmcVar.m() / 1048576.0d));
        aVar.k.setTextColor(Color.parseColor("#4D000000"));
    }

    public final void x(a aVar, wmc wmcVar) {
        aVar.l.setVisibility(8);
        aVar.l.setProgress(0);
        aVar.j.setText("");
        if (this.j.contains(wmcVar)) {
            aVar.k.setText(BaseApplication.a().getString(R$string.watch_music_transfer_fail));
            aVar.k.setTextColor(Color.parseColor("#FFEA3447"));
        } else {
            aVar.k.setText(wmcVar.c());
            aVar.k.setTextColor(Color.parseColor("#4D000000"));
        }
    }

    public void y(yn7 yn7Var) {
        this.k = yn7Var;
        if (yn7Var == null) {
            return;
        }
        int size = this.i.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            wmc wmcVar = this.i.get(i);
            if (TextUtils.equals(yn7Var.b(), znc.d(wmcVar.e(), wmcVar.i()))) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            notifyItemChanged(i, 1);
        } else {
            lo4.devicePrimary.fileApi.cancelFile(yn7Var.h());
            f2b.o("MusicInfoRepository", "fileTaskInfo is not in the transferring list");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(viewHolder, i, list);
        } else {
            if (this.k == null) {
                return;
            }
            w((a) viewHolder, this.i.get(i));
        }
    }
}
