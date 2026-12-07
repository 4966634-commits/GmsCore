package com.heytap.health.watch.music.transfer.watch2;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.watch.music.R$id;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$plurals;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.watch2.MusicSong2Adapter;
import com.oplus.aiunit.vision.wmc;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicSong2Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public int k;
    public int l;
    public int m;
    public boolean n;
    public final a p;
    public final List<wmc> i = new ArrayList();
    public final List<wmc> j = new ArrayList();
    public int o = 0;

    public interface a {
        void c0();

        void e();

        void s(wmc wmcVar, boolean z);
    }

    public static class b extends RecyclerView.ViewHolder {
        public View i;
        public TextView j;
        public TextView k;
        public COUICheckBox l;
        public View m;
        public TextView n;
        public TextView o;
        public ImageView p;
        public COUIButton q;

        public b(@NonNull View view) {
            super(view);
            this.i = view.findViewById(R$id.itemRootView);
            this.j = (TextView) view.findViewById(R$id.titleTv);
            this.k = (TextView) view.findViewById(R$id.artistTv);
            this.l = (COUICheckBox) view.findViewById(R$id.checkbox);
            this.m = view.findViewById(R$id.headerView);
            this.n = (TextView) view.findViewById(R$id.headerTitleTv);
            this.o = (TextView) view.findViewById(R$id.rightTv);
            this.p = (ImageView) view.findViewById(R$id.rightArrowIv);
            this.q = (COUIButton) view.findViewById(R$id.guideBtn);
        }
    }

    public MusicSong2Adapter(a aVar) {
        this.p = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(View view) {
        a aVar = this.p;
        if (aVar != null) {
            aVar.e();
        }
    }

    public static /* synthetic */ void v(b bVar, View view) {
        bVar.l.setPressed(true);
        COUICheckBox cOUICheckBox = bVar.l;
        cOUICheckBox.setChecked(true ^ cOUICheckBox.isChecked());
        bVar.l.setPressed(false);
    }

    public final /* synthetic */ void B(View view) {
        a aVar = this.p;
        if (aVar != null) {
            aVar.c0();
        }
    }

    public final /* synthetic */ void C(wmc wmcVar, b bVar, COUICheckBox cOUICheckBox, int i) {
        a aVar;
        if (cOUICheckBox.isPressed() && (aVar = this.p) != null) {
            aVar.s(wmcVar, bVar.l.isChecked());
        }
    }

    public void D(boolean z) {
        this.n = z;
        notifyDataSetChanged();
    }

    public void E(List<wmc> list) {
        this.i.clear();
        this.i.addAll(list);
        notifyDataSetChanged();
    }

    public void F(List<wmc> list) {
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }

    public void G(boolean z) {
        if (z) {
            this.o = 2;
            notifyItemChanged(0);
        } else if (this.m > 0) {
            this.o = 1;
            notifyItemChanged(0);
        }
    }

    public void H(int i) {
        this.l = i;
        if (this.o == 2) {
            notifyItemChanged(0);
        }
    }

    public void I() {
        this.o = 0;
        this.m = 0;
        this.l = 0;
        this.k = 0;
        notifyDataSetChanged();
    }

    public void J(int i) {
        this.o = 3;
        this.m = 0;
        this.l = 0;
        this.k = i;
        notifyItemChanged(0);
    }

    public void K(int i) {
        this.m = i;
        int i2 = this.o;
        if (i2 == 1) {
            notifyItemChanged(0);
        } else if (i2 != 2) {
            this.o = 1;
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return x() ? this.i.size() + 1 : this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        b bVar = (b) viewHolder;
        if (!x()) {
            z(bVar, this.i.get(i));
        } else if (i == 0) {
            y(bVar);
        } else {
            z(bVar, this.i.get(i - 1));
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

    public final boolean x() {
        int i = this.o;
        return i == 1 || i == 2 || i == 3;
    }

    public final void y(b bVar) {
        bVar.i.setVisibility(8);
        bVar.m.setVisibility(0);
        if (this.n) {
            bVar.n.setAlpha(0.3f);
            bVar.o.setAlpha(0.3f);
            bVar.p.setAlpha(0.3f);
            bVar.m.setOnClickListener(null);
            bVar.q.setClickable(false);
            bVar.q.setEnabled(false);
            bVar.q.setOnClickListener(null);
        } else {
            bVar.n.setAlpha(1.0f);
            bVar.o.setAlpha(1.0f);
            bVar.p.setAlpha(1.0f);
            bVar.m.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.coc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.A(view);
                }
            });
            bVar.q.setClickable(true);
            bVar.q.setEnabled(true);
            bVar.q.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.doc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.B(view);
                }
            });
        }
        int i = this.o;
        if (i == 2) {
            bVar.n.setText(R$string.watch_music_add_list);
            TextView textView = bVar.o;
            Resources resources = BaseApplication.a().getResources();
            int i2 = R$plurals.watch_music_add_failed_with_number;
            int i3 = this.l;
            textView.setText(resources.getQuantityString(i2, i3, Integer.valueOf(i3)));
            bVar.o.setTextColor(Color.parseColor("#FFEA3447"));
            bVar.p.setVisibility(0);
            bVar.q.setVisibility(8);
            return;
        }
        if (i == 1) {
            bVar.n.setText(R$string.watch_music_add_list);
            TextView textView2 = bVar.o;
            Resources resources2 = BaseApplication.a().getResources();
            int i4 = R$plurals.watch_music_adding_with_number;
            int i5 = this.m;
            textView2.setText(resources2.getQuantityString(i4, i5, Integer.valueOf(i5)));
            bVar.o.setTextColor(Color.parseColor("#4D000000"));
            bVar.p.setVisibility(0);
            bVar.q.setVisibility(8);
            return;
        }
        if (i == 3) {
            TextView textView3 = bVar.n;
            Resources resources3 = BaseApplication.a().getResources();
            int i6 = R$plurals.watch_music_add_success_with_number;
            int i7 = this.k;
            textView3.setText(resources3.getQuantityString(i6, i7, Integer.valueOf(i7)));
            bVar.o.setText("");
            bVar.p.setVisibility(8);
            bVar.q.setVisibility(0);
            bVar.m.setOnClickListener(null);
        }
    }

    public final void z(final b bVar, final wmc wmcVar) {
        bVar.i.setVisibility(0);
        bVar.m.setVisibility(8);
        bVar.j.setText(wmcVar.n());
        bVar.k.setText(wmcVar.c());
        if (!this.n) {
            bVar.l.setVisibility(8);
            bVar.i.setOnClickListener(null);
        } else {
            bVar.l.setVisibility(0);
            bVar.l.setChecked(this.j.contains(wmcVar));
            bVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MusicSong2Adapter.v(bVar, view);
                }
            });
            bVar.l.setOnStateChangeListener(new COUICheckBox.c() { // from class: com.oplus.aiunit.vision.foc
                @Override // com.coui.appcompat.checkbox.COUICheckBox.c
                public final void a(COUICheckBox cOUICheckBox, int i) {
                    this.a.C(wmcVar, bVar, cOUICheckBox, i);
                }
            });
        }
    }
}
