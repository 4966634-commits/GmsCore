package com.heytap.health.homev4.cards.health_setting;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.home.impl.R$id;
import com.heytap.health.home.impl.R$layout;
import com.heytap.health.homev4.cards.health_setting.SettingCardItemAdapter;
import com.heytap.health.homev4.cards.health_setting.bean.HealthSettingType;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.sga;
import com.oplus.aiunit.vision.vz8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002./B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00060"}, d2 = {"Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter$SettingCardItemViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "z", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter$SettingCardItemViewHolder;", "getItemCount", "()I", "", "Lcom/oplus/aiunit/vision/vz8;", "newData", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/List;)V", "Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "dataType", "", "B", "(Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;)Z", "holder", "position", "w", "(Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter$SettingCardItemViewHolder;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "u", "()Ljava/util/List;", "data", "Lcom/oplus/aiunit/vision/sga;", "j", "Lcom/oplus/aiunit/vision/sga;", "v", "()Lcom/oplus/aiunit/vision/sga;", "C", "(Lcom/oplus/aiunit/vision/sga;)V", "itemClickListener", "", "k", "J", "clickTime", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SettingCardItemViewHolder", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SettingCardItemAdapter extends RecyclerView.Adapter<SettingCardItemViewHolder> {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<vz8> data = new ArrayList();

    /* renamed from: j, reason: from kotlin metadata */
    public sga itemClickListener;

    /* renamed from: k, reason: from kotlin metadata */
    public long clickTime;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter$SettingCardItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "J", "()Landroid/widget/ImageView;", "ivClose", "j", "I", "icon", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "K", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, CmcdData.STREAM_TYPE_LIVE, "H", DBHealthReviewPlan.DESC, "Lcom/coui/appcompat/button/COUIButton;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/coui/appcompat/button/COUIButton;", "G", "()Lcom/coui/appcompat/button/COUIButton;", "button", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SettingCardItemViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final ImageView ivClose;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ImageView icon;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final TextView title;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final TextView desc;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final COUIButton button;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SettingCardItemViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.ic_close);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivClose = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_setting_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.icon = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_card_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.title = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_card_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.desc = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.btn_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.button = (COUIButton) viewFindViewById5;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final COUIButton getButton() {
            return this.button;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getDesc() {
            return this.desc;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final ImageView getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: J, reason: from getter */
        public final ImageView getIvClose() {
            return this.ivClose;
        }

        @NotNull
        /* renamed from: K, reason: from getter */
        public final TextView getTitle() {
            return this.title;
        }
    }

    public static final void x(SettingCardItemAdapter settingCardItemAdapter, int i, vz8 vz8Var, View view) {
        if (System.currentTimeMillis() - settingCardItemAdapter.clickTime > 100) {
            settingCardItemAdapter.clickTime = System.currentTimeMillis();
            settingCardItemAdapter.v().B(i, vz8Var);
        }
    }

    public static final void y(SettingCardItemAdapter settingCardItemAdapter, int i, vz8 vz8Var, View view) {
        settingCardItemAdapter.v().h(i, vz8Var);
    }

    public final void A(@NotNull List<vz8> newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.data.clear();
        this.data.addAll(newData);
        notifyDataSetChanged();
    }

    public final boolean B(@NotNull HealthSettingType dataType) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        f2b.o("SettingCardItemAdapter", "removeBean");
        int size = this.data.size();
        for (int i = 0; i < size; i++) {
            if (this.data.get(i).d() == dataType) {
                f2b.o("SettingCardItemAdapter", "removeBean position is " + i);
                this.data.remove(i);
                notifyItemRemoved(i);
                notifyItemRangeChanged(i, this.data.size() - i);
                return true;
            }
        }
        return false;
    }

    public final void C(@NotNull sga sgaVar) {
        Intrinsics.checkNotNullParameter(sgaVar, "<set-?>");
        this.itemClickListener = sgaVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.data.size() > 2) {
            return 2;
        }
        return this.data.size();
    }

    @NotNull
    public final List<vz8> u() {
        return this.data;
    }

    @NotNull
    public final sga v() {
        sga sgaVar = this.itemClickListener;
        if (sgaVar != null) {
            return sgaVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemClickListener");
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull SettingCardItemViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (position >= this.data.size()) {
            f2b.g("SettingCardItemAdapter", "onBindViewHolder Error is position >= data.size,position = " + position + ",data size = " + this.data.size());
            return;
        }
        f2b.o("SettingCardItemAdapter", "onBindViewHolder position is " + position);
        final vz8 vz8Var = this.data.get(position);
        holder.getButton().setText(vz8Var.c());
        holder.getTitle().setText(vz8Var.i());
        holder.getDesc().setText(vz8Var.e());
        int iF = vz8Var.f();
        if (-1 == iF) {
            holder.getIcon().setVisibility(8);
        } else {
            holder.getIcon().setVisibility(0);
            holder.getIcon().setImageResource(iF);
        }
        holder.getIvClose().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p6i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingCardItemAdapter.x(this.i, position, vz8Var, view);
            }
        });
        holder.getButton().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q6i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingCardItemAdapter.y(this.i, position, vz8Var, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public SettingCardItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.home_adapter_setting_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new SettingCardItemViewHolder(viewInflate);
    }
}
