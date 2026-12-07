package com.heytap.health.settings.me.settings2;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.compose.foundation.BasicTooltipDefaults;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.base.R$color;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.me.settings2.SettingAdapter;
import com.heytap.health.watchpair.R$string;
import com.heytap.sporthealth.blib.weiget.COUISwitchEx;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i7i;
import com.oplus.aiunit.vision.u1;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes11.dex */
public class SettingAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public WeakReference<Context> i;
    public Animation j;
    public List<i7i> k;
    public int l;

    public class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
        public String toString() {
            return super.toString();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ RecyclerView.ViewHolder i;
        public final /* synthetic */ int j;

        public b(RecyclerView.ViewHolder viewHolder, int i) {
            this.i = viewHolder;
            this.j = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SettingAdapter.v(SettingAdapter.this);
        }
    }

    public class c implements COUISwitch.d {
        public final /* synthetic */ SettingUserExperiencePlanHolder a;

        public c(SettingUserExperiencePlanHolder settingUserExperiencePlanHolder) {
            this.a = settingUserExperiencePlanHolder;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            COUISwitchEx.INSTANCE.a(this.a.l);
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public interface d {
    }

    private void A(View view) {
        Animation animation = this.j;
        if (animation != null) {
            animation.cancel();
            this.j.reset();
        }
        view.setAnimation(null);
    }

    public static /* synthetic */ void s(SettingAdapterSwitchHolder settingAdapterSwitchHolder, View view) {
        if (settingAdapterSwitchHolder.j.isChecked()) {
            hnh.l().z("notch_flag", 1);
        } else {
            hnh.l().z("notch_flag", 0);
        }
    }

    public static /* synthetic */ void t(CompoundButton compoundButton, boolean z) {
        hnh.l().z("key_user_experience_plan", z ? 2 : 0);
        dxg.e();
    }

    public static /* bridge */ /* synthetic */ d v(SettingAdapter settingAdapter) {
        settingAdapter.getClass();
        return null;
    }

    private void w() {
        if (this.j == null) {
            this.j = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.j.setInterpolator(new LinearInterpolator());
            this.j.setDuration(BasicTooltipDefaults.TooltipDuration);
            this.j.setRepeatCount(-1);
            this.j.setFillAfter(true);
            this.j.setStartOffset(10L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(View view) {
        z();
    }

    private void y(View view) {
        w();
        Animation animation = this.j;
        if (animation != null) {
            animation.reset();
            this.j.start();
            view.setAnimation(this.j);
        }
    }

    private void z() {
        u1.c().a("/app/UserExperiencePlanActivity").navigation();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<i7i> list = this.k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.k.get(i).f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder.getItemViewType() == -1) {
            ((SettingAdapterAccountHolder) viewHolder).N();
        }
        viewHolder.itemView.setOnClickListener(new b(viewHolder, i));
        if (viewHolder.getItemViewType() == 5) {
            SettingUserExperiencePlanHolder settingUserExperiencePlanHolder = (SettingUserExperiencePlanHolder) viewHolder;
            settingUserExperiencePlanHolder.i.setText(R$string.oobe_clause_experience_title);
            settingUserExperiencePlanHolder.j.setText(com.heytap.health.settings.R$string.settings_about_watch_user_joinin_info);
            settingUserExperiencePlanHolder.k.setText(com.heytap.health.settings.R$string.settings_about_watch_user_joinin_detail);
            settingUserExperiencePlanHolder.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j6i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.x(view);
                }
            });
            settingUserExperiencePlanHolder.l.setLoadingStyle(true);
            settingUserExperiencePlanHolder.l.setChecked(hnh.l().p("key_user_experience_plan", 0) != 0);
            settingUserExperiencePlanHolder.l.setOnLoadingStateChangedListener(new c(settingUserExperiencePlanHolder));
            settingUserExperiencePlanHolder.l.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.k6i
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    SettingAdapter.t(compoundButton, z);
                }
            });
            return;
        }
        if (viewHolder.getItemViewType() == 0) {
            SettingAdapterSettingHolder settingAdapterSettingHolder = (SettingAdapterSettingHolder) viewHolder;
            i7i i7iVar = this.k.get(i);
            settingAdapterSettingHolder.i.setText(i7iVar.e());
            settingAdapterSettingHolder.j.setText(i7iVar.c());
            settingAdapterSettingHolder.l.setVisibility(i7iVar.j() ? 0 : 8);
            settingAdapterSettingHolder.k.setVisibility(i7iVar.g() ? 0 : 8);
            settingAdapterSettingHolder.l.setPointNumber(this.l);
            if (TextUtils.isEmpty(i7iVar.d())) {
                return;
            }
            settingAdapterSettingHolder.i.setTextColor(Color.parseColor(i7iVar.d()));
            return;
        }
        if (viewHolder.getItemViewType() == 2) {
            SettingAdapterSettingHolder settingAdapterSettingHolder2 = (SettingAdapterSettingHolder) viewHolder;
            settingAdapterSettingHolder2.i.setText(this.k.get(i).e());
            settingAdapterSettingHolder2.i.setTextColor(viewHolder.itemView.getResources().getColor(R$color.lib_base_color_webview_refresh_button_text));
            return;
        }
        if (viewHolder.getItemViewType() == 3) {
            SettingAdapterVersionHolder settingAdapterVersionHolder = (SettingAdapterVersionHolder) viewHolder;
            i7i i7iVar2 = this.k.get(i);
            settingAdapterVersionHolder.j.setText(i7iVar2.e());
            settingAdapterVersionHolder.k.setText(i7iVar2.a());
            settingAdapterVersionHolder.l.setText(i7iVar2.c());
            if (i7iVar2.i()) {
                y(settingAdapterVersionHolder.m);
                settingAdapterVersionHolder.l.setVisibility(8);
                settingAdapterVersionHolder.m.setVisibility(0);
                return;
            } else {
                A(settingAdapterVersionHolder.m);
                settingAdapterVersionHolder.m.setVisibility(8);
                settingAdapterVersionHolder.l.setVisibility(0);
                return;
            }
        }
        if (viewHolder.getItemViewType() == 4) {
            final SettingAdapterSwitchHolder settingAdapterSwitchHolder = (SettingAdapterSwitchHolder) viewHolder;
            settingAdapterSwitchHolder.itemView.setEnabled(false);
            settingAdapterSwitchHolder.i.setText(this.k.get(i).e());
            int iO = hnh.l().o("notch_flag");
            if (iO == 0) {
                settingAdapterSwitchHolder.j.setChecked(false);
            } else if (iO == 1) {
                settingAdapterSwitchHolder.j.setChecked(true);
            } else {
                hnh.l().z("notch_flag", 1);
                settingAdapterSwitchHolder.j.setChecked(true);
            }
            settingAdapterSwitchHolder.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.l6i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SettingAdapter.s(settingAdapterSwitchHolder, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i == -1 ? new SettingAdapterAccountHolder(LayoutInflater.from(this.i.get()).inflate(R$layout.settings_header_item, viewGroup, false)) : i == 0 ? new SettingAdapterSettingHolder(LayoutInflater.from(this.i.get()).inflate(R$layout.settings_agreeprivacyclean_item, viewGroup, false)) : i == 1 ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_setting_item_divider, viewGroup, false)) : i == 2 ? new SettingAdapterSettingHolder(LayoutInflater.from(this.i.get()).inflate(R$layout.settings_agreeprivacyclean_item, viewGroup, false)) : i == 3 ? new SettingAdapterVersionHolder(LayoutInflater.from(this.i.get()).inflate(R$layout.settings_activity_version_item, viewGroup, false)) : i == 5 ? new SettingUserExperiencePlanHolder(LayoutInflater.from(this.i.get()).inflate(R$layout.settings_watch_law_info_item_description, viewGroup, false)) : i == 6 ? new SettingAdapterSettingHolder(LayoutInflater.from(this.i.get()).inflate(R$layout.settings_contact_us_item, viewGroup, false)) : new SettingAdapterSwitchHolder(LayoutInflater.from(this.i.get()).inflate(R$layout.settings_switch_item, viewGroup, false));
    }

    public void setOnItemClickListener(d dVar) {
    }
}
