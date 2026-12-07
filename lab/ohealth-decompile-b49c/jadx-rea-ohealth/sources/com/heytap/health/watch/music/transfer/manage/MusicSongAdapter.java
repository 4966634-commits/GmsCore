package com.heytap.health.watch.music.transfer.manage;

import android.content.res.Resources;
import android.graphics.Color;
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
import com.heytap.health.watch.music.transfer.manage.MusicSongAdapter;
import com.oplus.aiunit.vision.wmc;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicSongAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<wmc> i = new ArrayList();
    public final List<wmc> j = new ArrayList();
    public boolean k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public final a p;

    public interface a {
        void a7(wmc wmcVar);

        void e();

        void s(wmc wmcVar, boolean z);
    }

    public static class b extends RecyclerView.ViewHolder {
        public View i;
        public TextView j;
        public TextView k;
        public ImageView l;
        public COUICheckBox m;
        public View n;
        public TextView o;
        public TextView p;

        public b(@NonNull View view) {
            super(view);
            this.i = view.findViewById(R$id.itemRootView);
            this.j = (TextView) view.findViewById(R$id.titleTv);
            this.k = (TextView) view.findViewById(R$id.artistTv);
            this.l = (ImageView) view.findViewById(R$id.editIv);
            this.m = (COUICheckBox) view.findViewById(R$id.checkbox);
            this.n = view.findViewById(R$id.headerView);
            this.o = (TextView) view.findViewById(R$id.headerTitleTv);
            this.p = (TextView) view.findViewById(R$id.rightTv);
        }
    }

    public MusicSongAdapter(a aVar) {
        this.p = aVar;
    }

    public static /* synthetic */ void s(b bVar, View view) {
        bVar.m.setPressed(true);
        COUICheckBox cOUICheckBox = bVar.m;
        cOUICheckBox.setChecked(true ^ cOUICheckBox.isChecked());
        bVar.m.setPressed(false);
    }

    public final /* synthetic */ void A(wmc wmcVar, View view) {
        a aVar = this.p;
        if (aVar != null) {
            aVar.a7(wmcVar);
        }
    }

    public final /* synthetic */ void B(wmc wmcVar, b bVar, COUICheckBox cOUICheckBox, int i) {
        a aVar;
        if (cOUICheckBox.isPressed() && (aVar = this.p) != null) {
            aVar.s(wmcVar, bVar.m.isChecked());
        }
    }

    public void C(boolean z) {
        this.o = z;
        notifyDataSetChanged();
    }

    public void D(List<wmc> list) {
        this.i.clear();
        this.i.addAll(list);
        notifyDataSetChanged();
    }

    public void E(List<wmc> list) {
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }

    public void F(boolean z, int i) {
        this.k = z;
        this.l = i;
        notifyDataSetChanged();
    }

    public void G(boolean z) {
        this.n = z;
        if (z) {
            notifyItemChanged(0);
        }
    }

    public void H(int i) {
        this.m = i;
        if (this.k) {
            notifyItemChanged(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.k ? this.i.size() + 1 : this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        b bVar = (b) viewHolder;
        if (!this.k) {
            y(bVar, this.i.get(i));
        } else if (i == 0) {
            x(bVar);
        } else {
            y(bVar, this.i.get(i - 1));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_music_song_item_layout, viewGroup, false));
    }

    public List<wmc> w() {
        return new ArrayList(this.i);
    }

    public final void x(b bVar) {
        bVar.i.setVisibility(8);
        bVar.n.setVisibility(0);
        if (this.n) {
            TextView textView = bVar.p;
            Resources resources = BaseApplication.a().getResources();
            int i = R$plurals.watch_music_add_failed_with_number;
            int i2 = this.m;
            textView.setText(resources.getQuantityString(i, i2, Integer.valueOf(i2)));
            bVar.p.setTextColor(Color.parseColor("#FFEA3447"));
        } else {
            TextView textView2 = bVar.p;
            Resources resources2 = BaseApplication.a().getResources();
            int i3 = R$plurals.watch_music_adding_with_number;
            int i4 = this.l;
            textView2.setText(resources2.getQuantityString(i3, i4, Integer.valueOf(i4)));
            bVar.p.setTextColor(Color.parseColor("#4D000000"));
        }
        if (this.o) {
            bVar.n.setAlpha(0.2f);
            bVar.n.setOnClickListener(null);
        } else {
            bVar.n.setAlpha(1.0f);
            bVar.n.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.joc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.z(view);
                }
            });
        }
    }

    public final void y(final b bVar, final wmc wmcVar) {
        bVar.i.setVisibility(0);
        bVar.n.setVisibility(8);
        bVar.j.setText(wmcVar.n());
        bVar.k.setText(wmcVar.c());
        bVar.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.goc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.A(wmcVar, view);
            }
        });
        if (!this.o) {
            bVar.m.setVisibility(8);
            bVar.l.setVisibility(0);
            bVar.i.setOnClickListener(null);
        } else {
            bVar.m.setVisibility(0);
            bVar.l.setVisibility(8);
            bVar.m.setChecked(this.j.contains(wmcVar));
            bVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MusicSongAdapter.s(bVar, view);
                }
            });
            bVar.m.setOnStateChangeListener(new COUICheckBox.c() { // from class: com.oplus.aiunit.vision.ioc
                @Override // com.coui.appcompat.checkbox.COUICheckBox.c
                public final void a(COUICheckBox cOUICheckBox, int i) {
                    this.a.B(wmcVar, bVar, cOUICheckBox, i);
                }
            });
        }
    }

    public final /* synthetic */ void z(View view) {
        a aVar = this.p;
        if (aVar != null) {
            aVar.e();
        }
    }
}
