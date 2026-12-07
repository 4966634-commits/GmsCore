package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watchface.business.creation.category.template.fragment.DataSourceCategorySheetAdapter;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetAdapter$ViewHolder;", "Lkotlin/Function1;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetItem;", "", "onItemClick", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "list", "submitList", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetAdapter$ViewHolder;", "holder", "position", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetAdapter$ViewHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "", "j", "Ljava/util/List;", "items", "ViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class DataSourceCategorySheetAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<DataSourceCategorySheetItem, Unit> onItemClick;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<DataSourceCategorySheetItem> items;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "Lkotlin/Function1;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetItem;", "", "onItemClick", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "item", "I", "(Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetItem;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "iconView", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "labelView", "Landroid/widget/RadioButton;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/RadioButton;", "indicator", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCategorySheetItem;", "currentItem", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Function1<DataSourceCategorySheetItem, Unit> onItemClick;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ImageView iconView;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final TextView labelView;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final RadioButton indicator;

        /* renamed from: m, reason: from kotlin metadata */
        @Nullable
        public DataSourceCategorySheetItem currentItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ViewHolder(@NotNull View itemView, @NotNull Function1<? super DataSourceCategorySheetItem, Unit> onItemClick) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
            this.onItemClick = onItemClick;
            View viewFindViewById = itemView.findViewById(R$id.iv_data_source_category_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.iconView = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_data_source_category_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.labelView = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.rb_data_source_category_indicator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.indicator = (RadioButton) viewFindViewById3;
            itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.b25
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DataSourceCategorySheetAdapter.ViewHolder.H(this.i, view);
                }
            });
        }

        public static final void H(ViewHolder viewHolder, View view) {
            DataSourceCategorySheetItem dataSourceCategorySheetItem = viewHolder.currentItem;
            if (dataSourceCategorySheetItem != null) {
                viewHolder.onItemClick.invoke(dataSourceCategorySheetItem);
            }
        }

        public final void I(@NotNull DataSourceCategorySheetItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.currentItem = item;
            this.labelView.setText(item.getTitle());
            this.indicator.setChecked(item.getSelected());
            String iconPath = item.getIconPath();
            if (StringsKt.isBlank(iconPath)) {
                com.bumptech.glide.a.u(this.iconView).l(this.iconView);
                this.iconView.setVisibility(8);
            } else {
                this.iconView.setVisibility(0);
                com.bumptech.glide.a.u(this.iconView).u(new File(iconPath)).I0(this.iconView);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DataSourceCategorySheetAdapter(@NotNull Function1<? super DataSourceCategorySheetItem, Unit> onItemClick) {
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.onItemClick = onItemClick;
        this.items = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.I(this.items.get(position));
    }

    public final void submitList(@NotNull List<DataSourceCategorySheetItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.items.clear();
        this.items.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_template_data_source_category, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate, this.onItemClick);
    }
}
