package com.heytap.health.settings.watch.aboutwatch.law;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.watchpair.R$string;
import com.heytap.sporthealth.blib.weiget.COUISwitchEx;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import java.util.List;

/* loaded from: classes11.dex */
public class LawInfoAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public f i;
    public boolean j = false;
    public List<Integer> k;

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
        public b() {
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            if (LawInfoAdapter.this.i != null) {
                LawInfoAdapter.this.i.M2(!LawInfoAdapter.this.j);
            }
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public class c implements CompoundButton.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            dxg.h("610132", z ? "0" : "1");
        }
    }

    public static class d extends RecyclerView.ViewHolder {
        public TextView i;
        public ImageView j;

        public d(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (ImageView) view.findViewById(R$id.iv_warn);
            view.findViewById(R$id.tv_detail).setVisibility(8);
        }
    }

    public static class e extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public TextView k;
        public COUISwitch l;

        public e(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_description);
            this.k = (TextView) view.findViewById(R$id.tv_detail);
            this.l = (COUISwitch) view.findViewById(R$id.cl_switch);
        }
    }

    public interface f {
        void M2(boolean z);

        void S6();

        void a(int i);
    }

    public LawInfoAdapter(List<Integer> list) {
        this.k = list;
    }

    public void A(boolean z) {
        this.j = z;
        int iW = w(3);
        f2b.c("LawInfoAdapter", "updateUserExperienceState:" + iW + ", state:" + z);
        if (iW != -1) {
            notifyItemChanged(iW, 1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (bwa.a(this.k)) {
            return 0;
        }
        return this.k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.k.get(i).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull List<Object> list) throws Resources.NotFoundException {
        if (list.isEmpty()) {
            super.onBindViewHolder(viewHolder, i, list);
            return;
        }
        if (getItemViewType(i) != 3) {
            return;
        }
        e eVar = (e) viewHolder;
        eVar.l.setLoadingStyle(true);
        COUISwitchEx.INSTANCE.a(eVar.l);
        if (eVar.l.isChecked() != this.j) {
            eVar.l.toggle();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 2) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_more_settings_item_divider, viewGroup, false));
        }
        if (i == 3) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_law_info_item_description, viewGroup, false));
        }
        final d dVar = new d(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_more_settings_item_common, viewGroup, false));
        dVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.asa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.y(dVar, view);
            }
        });
        return dVar;
    }

    public void setonItemClickListener(f fVar) {
        this.i = fVar;
    }

    public int w(int i) {
        if (bwa.a(this.k)) {
            return -1;
        }
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            if (this.k.get(i2).intValue() == i) {
                return i2;
            }
        }
        return -1;
    }

    public final /* synthetic */ void x(View view) {
        f fVar = this.i;
        if (fVar != null) {
            fVar.S6();
        }
    }

    public final /* synthetic */ void y(d dVar, View view) {
        f fVar = this.i;
        if (fVar != null) {
            fVar.a(getItemViewType(dVar.getLayoutPosition()));
        }
    }

    public void z() {
        int iW = w(3);
        if (iW != -1) {
            notifyItemChanged(iW, 1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        int itemViewType = getItemViewType(i);
        if (viewHolder instanceof d) {
            d dVar = (d) viewHolder;
            dVar.j.setVisibility(8);
            if (itemViewType == 0) {
                dVar.i.setText(R$string.oobe_clause_user_agreement);
                return;
            }
            if (itemViewType == 1) {
                dVar.i.setText(R$string.oobe_clause_privacy);
                return;
            }
            if (itemViewType == 4) {
                dVar.i.setText(R$string.settings_open_source_statement);
                return;
            } else if (itemViewType == 5) {
                dVar.i.setText(com.heytap.health.settings.R$string.settings_open_source_licenses_watch);
                return;
            } else {
                if (itemViewType != 6) {
                    return;
                }
                dVar.i.setText(R$string.settings_machine_open_source_statement);
                return;
            }
        }
        if (viewHolder instanceof e) {
            e eVar = (e) viewHolder;
            if (itemViewType == 3) {
                eVar.l.setLoadingStyle(true);
                COUISwitchEx.INSTANCE.a(eVar.l);
                eVar.i.setText(R$string.oobe_clause_experience_title);
                eVar.j.setText(com.heytap.health.settings.R$string.settings_about_watch_user_joinin_info);
                eVar.k.setText(com.heytap.health.settings.R$string.settings_about_watch_user_joinin_detail);
                eVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zra
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.i.x(view);
                    }
                });
                if (eVar.l.isChecked() != this.j) {
                    eVar.l.toggle();
                }
                eVar.l.setOnLoadingStateChangedListener(new b());
                eVar.l.setOnCheckedChangeListener(new c());
            }
        }
    }
}
