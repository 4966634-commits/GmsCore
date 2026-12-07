package com.heytap.health.settings.me.orderManage.util;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.compose.foundation.BasicTooltipDefaults;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.op9;
import java.util.List;

/* loaded from: classes11.dex */
public class OrderManageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static String[] l;
    public boolean i;
    public Context j;
    public List<OrderItemBean> k;

    public class a extends RecyclerView.ViewHolder {
        public ImageView i;

        public a(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_order_manage_empty);
        }
    }

    public class b extends RecyclerView.ViewHolder {
        public ImageView i;
        public TextView j;
        public Animation k;

        public b(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_order_manage_loading);
            this.j = (TextView) view.findViewById(R$id.tv_order_manage_loading);
            G();
        }

        private void G() {
            this.k = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.k.setInterpolator(new LinearInterpolator());
            this.k.setDuration(BasicTooltipDefaults.TooltipDuration);
            this.k.setRepeatCount(-1);
            this.k.setFillAfter(true);
            this.k.setStartOffset(10L);
        }

        public void H(boolean z) {
            if (this.k == null) {
                return;
            }
            if (z) {
                this.j.setText(R$string.settings_order_manage_loading_more);
                this.i.setVisibility(0);
                this.k.reset();
                this.i.setAnimation(this.k);
                this.k.start();
                return;
            }
            this.j.setText(R$string.settings_order_manage_no_more_content);
            this.i.setVisibility(8);
            this.k.cancel();
            this.k.reset();
            this.i.setAnimation(null);
        }
    }

    public class c extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public TextView k;
        public TextView l;
        public TextView m;
        public COUIButton n;

        public c(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_order_item_name);
            this.j = (TextView) view.findViewById(R$id.tv_order_item_number);
            this.k = (TextView) view.findViewById(R$id.tv_order_item_business_time);
            this.l = (TextView) view.findViewById(R$id.tv_order_item_money);
            this.m = (TextView) view.findViewById(R$id.tv_order_item_state);
            this.n = (COUIButton) view.findViewById(R$id.btn_order_item_pay);
        }
    }

    private boolean t() {
        return this.k.isEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (t()) {
            return 1;
        }
        return this.k.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (t()) {
            return 2147483646;
        }
        return i == getItemCount() - 1 ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder.getItemViewType() == 2147483646) {
            ((Animatable) ((a) viewHolder).i.getDrawable()).start();
            return;
        }
        if (viewHolder.getItemViewType() != 0) {
            if (viewHolder.getItemViewType() == 1) {
                ((b) viewHolder).H(this.i);
                return;
            }
            return;
        }
        c cVar = (c) viewHolder;
        final OrderItemBean orderItemBean = this.k.get(i);
        cVar.i.setText(orderItemBean.getProductName());
        cVar.j.setText(orderItemBean.getMerchantOrderId());
        cVar.k.setText(op9.d(orderItemBean.getCreateTime(), "yyyy/MM/dd HH:mm"));
        cVar.l.setText(this.j.getString(R$string.settings_order_manage_amount_of_money_content, Float.valueOf(orderItemBean.getOriginalPrice() / 100.0f)));
        cVar.m.setText(l[orderItemBean.getPayStatus()]);
        if (orderItemBean.getPayStatus() != 0) {
            cVar.n.setVisibility(8);
        } else {
            cVar.n.setVisibility(0);
            cVar.n.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.spd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.u(orderItemBean, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i == 2147483646 ? new a(LayoutInflater.from(this.j).inflate(R$layout.settings_activity_order_manage_empty_layout, viewGroup, false)) : i == 0 ? new c(LayoutInflater.from(this.j).inflate(R$layout.settings_item_order_manage_layout, viewGroup, false)) : new b(LayoutInflater.from(this.j).inflate(R$layout.settings_loading_order_manage_layout, viewGroup, false));
    }

    public final /* synthetic */ void u(OrderItemBean orderItemBean, View view) {
        orderItemBean.getMerchantOrderId();
        orderItemBean.getOriginalPrice();
        orderItemBean.getProductName();
        orderItemBean.getProductDesc();
        orderItemBean.getCallbackUrl();
        throw null;
    }
}
