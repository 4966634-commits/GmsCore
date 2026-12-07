package com.heytap.health.watch.contactsync.ui.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.health.watch.contactsync.R$drawable;
import com.heytap.health.watch.contactsync.R$id;
import com.heytap.health.watch.contactsync.R$layout;
import com.heytap.health.watch.contactsync.ui.bean.ContactItemBean;
import com.heytap.health.watch.contactsync.ui.model.ContactSelectViewModel;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ContactSelectAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<ContactItemBean> i = new ArrayList();
    public ContactSelectViewModel j;

    public static class CommonHolder extends RecyclerView.ViewHolder {
        public final TextView i;
        public final COUICheckBox j;

        public CommonHolder(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_contactsync_name);
            COUICheckBox cOUICheckBox = (COUICheckBox) view.findViewById(R$id.cb_contactsync);
            this.j = cOUICheckBox;
            view.findViewById(R$id.iv_contactsync_move).setVisibility(8);
            if (cOUICheckBox.getVisibility() == 8) {
                cOUICheckBox.setVisibility(0);
            }
        }
    }

    public class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    public ContactSelectAdapter(ContactSelectViewModel contactSelectViewModel) {
        this.j = contactSelectViewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.i.get(i).getItemType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 1) {
            CommonHolder commonHolder = (CommonHolder) viewHolder;
            commonHolder.i.setText(this.i.get(i).getName());
            COUICheckBox cOUICheckBox = commonHolder.j;
            cOUICheckBox.setChecked(this.i.get(i).isSelect());
            cOUICheckBox.setEnabled(!this.i.get(i).isPreSelect());
            commonHolder.itemView.setEnabled(!this.i.get(i).isPreSelect());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 1) {
            final CommonHolder commonHolder = new CommonHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_contactsync_item_result, viewGroup, false));
            final COUICheckBox cOUICheckBox = commonHolder.j;
            cOUICheckBox.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m24
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.u(commonHolder, cOUICheckBox, view);
                }
            });
            commonHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.n24
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.v(cOUICheckBox, commonHolder, view);
                }
            });
            return commonHolder;
        }
        a aVar = new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_contactsync_contactselect_noresult, viewGroup, false));
        TextView textView = (TextView) aVar.itemView.findViewById(R$id.tv_contactselect_noresult);
        Context context = viewGroup.getContext();
        Drawable drawable = ContextCompat.getDrawable(context, R$drawable.watch_contactsync_search_noresult);
        if (ml0.o(context)) {
            drawable.setAlpha(102);
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        return aVar;
    }

    public final /* synthetic */ void u(CommonHolder commonHolder, COUICheckBox cOUICheckBox, View view) {
        x(commonHolder.getLayoutPosition(), cOUICheckBox.isChecked());
    }

    public final /* synthetic */ void v(COUICheckBox cOUICheckBox, CommonHolder commonHolder, View view) {
        cOUICheckBox.setChecked(!cOUICheckBox.isChecked());
        x(commonHolder.getLayoutPosition(), cOUICheckBox.isChecked());
    }

    public void w(List<ContactItemBean> list) {
        this.i.clear();
        this.i.addAll(list);
        notifyDataSetChanged();
    }

    public final void x(int i, boolean z) {
        List<ContactItemBean> value = this.j.x().getValue();
        ContactItemBean contactItemBean = this.i.get(i);
        if (z) {
            value.add(contactItemBean);
        } else {
            value.remove(contactItemBean);
        }
        contactItemBean.setSelect(z);
        this.j.x().postValue(value);
        this.i.get(i).setSelect(z);
    }
}
