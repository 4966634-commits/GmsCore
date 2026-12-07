package com.heytap.health.band.settings.about;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.base.router.SettingRouterService;
import com.oplus.aiunit.vision.e5;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.u1;
import java.util.List;

/* loaded from: classes8.dex */
public class AboutBandAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public c i;
    public e5 j;
    public List<a> k;

    public static class a {
        public final int a;

        public a(int i) {
            this.a = i;
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public ImageView k;

        public b(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_desc);
            this.k = (ImageView) view.findViewById(R$id.img_arrow);
        }
    }

    public interface c {
    }

    public AboutBandAdapter(List<a> list) {
        this.k = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.k.get(i).a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull final RecyclerView.ViewHolder viewHolder, final int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 0) {
            b bVar = (b) viewHolder;
            bVar.i.setText(R$string.band_about_sn);
            e5 e5Var = this.j;
            if (e5Var != null && e5Var.c() != null) {
                bVar.j.setText(this.j.c());
            }
            bVar.k.setVisibility(8);
            return;
        }
        if (itemViewType == 1) {
            b bVar2 = (b) viewHolder;
            bVar2.i.setText(R$string.band_about_mac);
            e5 e5Var2 = this.j;
            if (e5Var2 != null && e5Var2.a() != null) {
                bVar2.j.setText(this.j.a());
            }
            bVar2.k.setVisibility(8);
            return;
        }
        if (itemViewType == 2) {
            SettingRouterService settingRouterService = (SettingRouterService) u1.c().a("/settings/SettingRounterSevicesImpl").navigation();
            UserExperiencePlanHolder userExperiencePlanHolder = (UserExperiencePlanHolder) viewHolder;
            TextView textView = userExperiencePlanHolder.j;
            textView.setText(settingRouterService.H(textView.getContext()));
            TextView textView2 = userExperiencePlanHolder.k;
            textView2.setText(settingRouterService.m0(textView2.getContext()));
            userExperiencePlanHolder.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.c5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.u(view);
                }
            });
            userExperiencePlanHolder.l.setChecked(w());
            userExperiencePlanHolder.l.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.d5
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.i.v(viewHolder, i, compoundButton, z);
                }
            });
            return;
        }
        if (itemViewType != 3) {
            return;
        }
        b bVar3 = (b) viewHolder;
        int identifier = jf8.a().getResources().getIdentifier("settings_about_watch_type", TypedValues.Custom.S_STRING, jf8.a().getPackageName());
        if (identifier != 0) {
            bVar3.i.setText(identifier);
        }
        e5 e5Var3 = this.j;
        if (e5Var3 != null && e5Var3.b() != null) {
            bVar3.j.setText(this.j.b());
        }
        bVar3.k.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i == 2 ? new UserExperiencePlanHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_law_info_item_description, viewGroup, false)) : new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_about_item_comment, viewGroup, false));
    }

    public void setOnLawItemClickListener(c cVar) {
        this.i = cVar;
    }

    public final /* synthetic */ void u(View view) {
        x();
    }

    public final /* synthetic */ void v(RecyclerView.ViewHolder viewHolder, int i, CompoundButton compoundButton, boolean z) {
        if (this.j != null) {
            hnh.m("preference_oobe").D("key_band_report_enable_" + this.j.a(), z);
        }
        Log.d("AboutBandAdapter", "onBindViewHolder() called with: holder = [" + viewHolder + "], position = [" + i + "]");
    }

    public boolean w() {
        if (this.j == null) {
            return false;
        }
        boolean zG = hnh.m("preference_oobe").g("key_band_report_enable_" + this.j.a());
        Log.d("AboutBandAdapter", "needReport() called report=" + zG);
        return zG;
    }

    public final void x() {
        u1.c().a("/app/UserExperiencePlanActivity").navigation();
    }

    public void y(e5 e5Var) {
        this.j = e5Var;
        notifyDataSetChanged();
    }
}
