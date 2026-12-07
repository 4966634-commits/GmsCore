package com.heytap.health.watchpair.oversea.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watchpair.R$color;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.controller.BTDevice;
import com.oplus.aiunit.vision.gp4;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class BondNodeListAdapter extends RecyclerView.Adapter<a> {
    public ArrayList<BTDevice> i = new ArrayList<>();
    public c j;
    public b k;

    public static class a extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public ImageView k;

        public a(@NonNull View view) {
            super(view);
            this.k = (ImageView) view.findViewById(R$id.iv_fail_icon);
            this.i = (TextView) view.findViewById(R$id.title);
            this.j = (TextView) view.findViewById(R$id.description);
        }
    }

    public interface b {
        void G9();
    }

    public interface c {
        void t2(BTDevice bTDevice, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(View view) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.G9();
        }
    }

    public void A(String str) {
        ArrayList<BTDevice> arrayList;
        gp4.a("BondNodeListAdapter", "[refreshOnclickListItem] nodeId:" + str);
        if (TextUtils.isEmpty(str) || (arrayList = this.i) == null || arrayList.isEmpty()) {
            notifyDataSetChanged();
            return;
        }
        for (int i = 0; i < this.i.size(); i++) {
            BTDevice bTDevice = this.i.get(i);
            bTDevice.setAddFail(false);
            bTDevice.setClickble(false);
            if (TextUtils.equals(bTDevice.getMac(), str)) {
                bTDevice.setAdding(true);
            } else {
                bTDevice.setAdding(false);
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    public void setOnIconClick(b bVar) {
        this.k = bVar;
    }

    public void setOnItemClick(c cVar) {
        this.j = cVar;
    }

    public final /* synthetic */ void v(BTDevice bTDevice, int i, View view) {
        c cVar = this.j;
        if (cVar != null) {
            cVar.t2(bTDevice, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, final int i) {
        final BTDevice bTDevice = this.i.get(i);
        Context context = aVar.itemView.getContext();
        aVar.i.setText(bTDevice.getName());
        gp4.a("BondNodeListAdapter", "[onBindViewHolder] data:" + bTDevice.toString());
        if (bTDevice.isAddFail()) {
            aVar.k.setVisibility(0);
            aVar.i.setTextColor(context.getResources().getColor(R$color.oobe_fail_to_pair_node));
            aVar.j.setVisibility(8);
        } else if (bTDevice.isAdding()) {
            aVar.k.setVisibility(8);
            aVar.i.setTextColor(context.getResources().getColor(R$color.oobe_no_device_notice));
            aVar.j.setVisibility(0);
        } else {
            aVar.k.setVisibility(8);
            aVar.i.setTextColor(context.getResources().getColor(R$color.black));
            aVar.j.setVisibility(8);
        }
        if (!bTDevice.isClickble()) {
            aVar.itemView.setOnClickListener(null);
        } else {
            aVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ny1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.u(view);
                }
            });
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.oy1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.v(bTDevice, i, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_bond_node_list, viewGroup, false));
    }

    public void y(List<BTDevice> list, String str) {
        gp4.a("BondNodeListAdapter", "[refreshAllList] nodeId:" + str);
        this.i.clear();
        this.i.addAll(list);
        A(str);
    }

    public void z(String str) {
        ArrayList<BTDevice> arrayList;
        gp4.a("BondNodeListAdapter", "[refreshOnAddFail] nodeId:" + str);
        if (TextUtils.isEmpty(str) || (arrayList = this.i) == null || arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.i.size(); i++) {
            BTDevice bTDevice = this.i.get(i);
            bTDevice.setClickble(true);
            bTDevice.setAdding(false);
            if (TextUtils.equals(bTDevice.getMac(), str)) {
                bTDevice.setAddFail(true);
            } else {
                bTDevice.setAddFail(false);
            }
        }
        notifyDataSetChanged();
    }
}
