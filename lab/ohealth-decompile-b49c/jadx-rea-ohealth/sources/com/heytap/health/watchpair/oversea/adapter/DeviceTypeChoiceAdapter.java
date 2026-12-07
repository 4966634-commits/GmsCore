package com.heytap.health.watchpair.oversea.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.devicemanager.processor.bean.DeviceTypeChoiceBean;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.ta6;
import com.oplus.aiunit.vision.xyg;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class DeviceTypeChoiceAdapter extends RecyclerView.Adapter<b> {
    public ArrayList<DeviceTypeChoiceBean> i = new ArrayList<>();
    public c j;

    public class a implements View.OnClickListener {
        public final /* synthetic */ DeviceTypeChoiceBean i;
        public final /* synthetic */ int j;

        public a(DeviceTypeChoiceBean deviceTypeChoiceBean, int i) {
            this.i = deviceTypeChoiceBean;
            this.j = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceTypeChoiceAdapter.this.j != null) {
                DeviceTypeChoiceAdapter.this.j.G2(this.i, this.j);
            }
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public TextView i;
        public ImageView j;

        public b(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.title);
            ImageView imageView = (ImageView) view.findViewById(R$id.icon);
            this.j = imageView;
            ml0.v(imageView, false);
        }
    }

    public interface c {
        void G2(DeviceTypeChoiceBean deviceTypeChoiceBean, int i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    public void refreshAllData(List<DeviceTypeChoiceBean> list) {
        this.i.clear();
        this.i.addAll(list);
        notifyDataSetChanged();
        gp4.a("DeviceTypeChoiceAdapter", "refresh all datas :" + list);
    }

    public void setOnItemClick(c cVar) {
        this.j = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i) {
        DeviceTypeChoiceBean deviceTypeChoiceBean = this.i.get(i);
        bVar.i.setText(deviceTypeChoiceBean.getTitle());
        if (deviceTypeChoiceBean.getImageResId() != 0) {
            bVar.j.setBackgroundResource(deviceTypeChoiceBean.getImageResId());
        } else {
            m3a.f(bVar.itemView.getContext(), deviceTypeChoiceBean.getImageUrl(), bVar.j, new xyg().f(ta6.c));
        }
        bVar.itemView.setOnClickListener(new a(deviceTypeChoiceBean, i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_device_type_choice, viewGroup, false));
    }
}
