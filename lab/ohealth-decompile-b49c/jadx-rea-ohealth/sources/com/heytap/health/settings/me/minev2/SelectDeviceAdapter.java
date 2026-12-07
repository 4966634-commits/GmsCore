package com.heytap.health.settings.me.minev2;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.processor.bean.VirtualAccountData;
import com.heytap.health.settings.R$dimen;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.watchpair.view.WatchView;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.wq5;
import java.util.List;

/* loaded from: classes11.dex */
public class SelectDeviceAdapter extends RecyclerView.Adapter<ViewHolder> {
    public List<wq5> i;
    public int j;
    public String k;

    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public TextView k;
        public RadioButton l;
        public final ImageView m;
        public final WatchView n;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.n = (WatchView) view.findViewById(R$id.watchview);
            this.m = (ImageView) view.findViewById(R$id.iv_device_thirdparty_img);
            this.i = (TextView) view.findViewById(R$id.tv_device_owner);
            this.j = (TextView) view.findViewById(R$id.tv_watch_name);
            this.k = (TextView) view.findViewById(R$id.tv_sku_name);
            this.l = (RadioButton) view.findViewById(R$id.cb_select);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ozh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.i.J(view2);
                }
            });
        }

        public final /* synthetic */ void J(View view) {
            this.l.setChecked(true);
            SelectDeviceAdapter.this.u(getLayoutPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<wq5> list = this.i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        Context context = viewHolder.itemView.getContext();
        wq5 wq5Var = this.i.get(i);
        boolean z = this.j == i;
        if (z) {
            this.k = wq5Var.e();
        }
        viewHolder.l.setChecked(z);
        if (wq5Var.d()) {
            viewHolder.n.setVisibility(0);
            viewHolder.m.setVisibility(8);
            v(viewHolder, i, context, wq5Var.a().b());
        } else {
            viewHolder.n.setVisibility(8);
            viewHolder.m.setVisibility(0);
            viewHolder.i.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_item_select_device, viewGroup, false));
    }

    public void u(int i) {
        if (bwa.a(this.i)) {
            gp4.e("SelectDeviceAdapter", "List is null or empty");
        } else if (i < 0 || i >= this.i.size()) {
            gp4.e("SelectDeviceAdapter", "Index is invalid");
        } else {
            this.j = i;
            notifyDataSetChanged();
        }
    }

    public final void v(@NonNull ViewHolder viewHolder, int i, Context context, UserDeviceInfo userDeviceInfo) throws Resources.NotFoundException {
        gp4.a("SelectDeviceAdapter", "onBindViewHolder:" + i + ", deviceType:" + userDeviceInfo.getDeviceType());
        if (viewHolder.i != null) {
            VirtualAccountData virtualAccountData = userDeviceInfo.getVirtualAccountData();
            if (virtualAccountData != null) {
                String nikcName = virtualAccountData.getNikcName();
                if (TextUtils.isEmpty(nikcName)) {
                    viewHolder.i.setVisibility(8);
                } else {
                    viewHolder.i.setVisibility(0);
                    viewHolder.i.setText(nikcName);
                }
            } else {
                viewHolder.i.setVisibility(8);
            }
        }
        viewHolder.n.E(userDeviceInfo.getMac(), userDeviceInfo.getModel());
        viewHolder.n.L(context.getResources().getDimension(R$dimen.settings_46dp), 0.0f);
    }
}
