package com.heytap.health.settings.me.setting;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import androidx.annotation.NonNull;
import androidx.compose.foundation.BasicTooltipDefaults;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.R$color;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.me.setting.a;
import com.oplus.aiunit.vision.f2b;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes11.dex */
public class SettingAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String m = "SettingAdapter";
    public b i;
    public WeakReference<Context> j;
    public Animation k;
    public List<com.heytap.health.settings.me.setting.a> l;

    public class a implements View.OnClickListener {
        public final /* synthetic */ RecyclerView.ViewHolder i;
        public final /* synthetic */ int j;

        public a(RecyclerView.ViewHolder viewHolder, int i) {
            this.i = viewHolder;
            this.j = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SettingAdapter.this.i == null || this.i.getAdapterPosition() == -1) {
                return;
            }
            f2b.c(SettingAdapter.m, "onClick : " + this.j);
            SettingAdapter.this.i.a(this.i.getAdapterPosition());
        }
    }

    public interface b {
        void a(int i);
    }

    public SettingAdapter(Context context, List<com.heytap.health.settings.me.setting.a> list) {
        this.j = new WeakReference<>(context);
        this.l = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.heytap.health.settings.me.setting.a> list = this.l;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.l.get(i).c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        viewHolder.itemView.setOnClickListener(new a(viewHolder, i));
        if (viewHolder.getItemViewType() == 0) {
            ((SettingAdapterSettingHolder) viewHolder).i.setText(this.l.get(i).b());
            return;
        }
        if (viewHolder.getItemViewType() == 2) {
            SettingAdapterSettingHolder settingAdapterSettingHolder = (SettingAdapterSettingHolder) viewHolder;
            settingAdapterSettingHolder.i.setText(this.l.get(i).b());
            settingAdapterSettingHolder.i.setTextColor(viewHolder.itemView.getResources().getColor(R$color.lib_base_color_webview_refresh_button_text));
            settingAdapterSettingHolder.j.setVisibility(8);
            return;
        }
        if (viewHolder.getItemViewType() == 1) {
            SettingAdapterVersionHolder settingAdapterVersionHolder = (SettingAdapterVersionHolder) viewHolder;
            com.heytap.health.settings.me.setting.a aVar = this.l.get(i);
            if (!(aVar instanceof a.C0379a)) {
                settingAdapterVersionHolder.k.setText(aVar.b());
                return;
            }
            a.C0379a c0379a = (a.C0379a) aVar;
            settingAdapterVersionHolder.j.setText(c0379a.b());
            settingAdapterVersionHolder.k.setText(c0379a.h());
            settingAdapterVersionHolder.l.setText(c0379a.g());
            if (c0379a.i()) {
                v(settingAdapterVersionHolder.m);
                settingAdapterVersionHolder.l.setVisibility(8);
                settingAdapterVersionHolder.m.setVisibility(0);
            } else {
                w(settingAdapterVersionHolder.m);
                settingAdapterVersionHolder.m.setVisibility(8);
                settingAdapterVersionHolder.l.setVisibility(0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i != 0 && i != 2) {
            return new SettingAdapterVersionHolder(LayoutInflater.from(this.j.get()).inflate(R$layout.settings_activity_version_item, viewGroup, false));
        }
        return new SettingAdapterSettingHolder(LayoutInflater.from(this.j.get()).inflate(R$layout.settings_agreeprivacyclean_item, viewGroup, false));
    }

    public void setOnItemClickListener(b bVar) {
        this.i = bVar;
    }

    public final void u() {
        if (this.k == null) {
            this.k = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.k.setInterpolator(new LinearInterpolator());
            this.k.setDuration(BasicTooltipDefaults.TooltipDuration);
            this.k.setRepeatCount(-1);
            this.k.setFillAfter(true);
            this.k.setStartOffset(10L);
        }
    }

    public final void v(View view) {
        u();
        Animation animation = this.k;
        if (animation != null) {
            animation.reset();
            this.k.start();
            view.setAnimation(this.k);
        }
    }

    public final void w(View view) {
        Animation animation = this.k;
        if (animation != null) {
            animation.cancel();
            this.k.reset();
        }
        view.setAnimation(null);
    }

    public void x(com.heytap.health.settings.me.setting.a aVar) {
        List<com.heytap.health.settings.me.setting.a> list = this.l;
        if (list != null) {
            notifyItemChanged(list.indexOf(aVar));
        }
    }

    public void y(List<com.heytap.health.settings.me.setting.a> list) {
        List<com.heytap.health.settings.me.setting.a> list2 = this.l;
        if (list2 == null) {
            this.l = list;
        } else {
            list2.clear();
            this.l.addAll(list);
        }
        notifyDataSetChanged();
    }
}
