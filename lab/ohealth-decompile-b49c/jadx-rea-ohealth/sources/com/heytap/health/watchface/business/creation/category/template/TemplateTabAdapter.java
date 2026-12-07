package com.heytap.health.watchface.business.creation.category.template;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watchface.business.creation.category.template.TemplateTabAdapter;
import com.oplus.aiunit.vision.TemplateTabConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001cJ#\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/TemplateTabAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateTabAdapter$TabViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "u", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watchface/business/creation/category/template/TemplateTabAdapter$TabViewHolder;", "holder", "position", "", "t", "(Lcom/heytap/health/watchface/business/creation/category/template/TemplateTabAdapter$TabViewHolder;I)V", "getItemCount", "()I", "Lkotlin/Function1;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "onTabClick", "", "Lcom/oplus/aiunit/vision/b2n;", "j", "Ljava/util/List;", "tabConfigs", "k", "I", "selectedPosition", "TabViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateTabAdapter extends RecyclerView.Adapter<TabViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, Unit> onTabClick;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<TemplateTabConfig> tabConfigs;

    /* renamed from: k, reason: from kotlin metadata */
    public int selectedPosition;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/TemplateTabAdapter$TabViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/TextView;", "tabTextView", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/TemplateTabAdapter;Landroid/widget/TextView;)V", "Lcom/oplus/aiunit/vision/b2n;", DBTableConstants.BreathRateTable.CONFIG, "", "isSelected", "", "H", "(Lcom/oplus/aiunit/vision/b2n;Z)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TabViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView tabTextView;
        public final /* synthetic */ TemplateTabAdapter j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabViewHolder(@NotNull TemplateTabAdapter templateTabAdapter, TextView tabTextView) {
            super(tabTextView);
            Intrinsics.checkNotNullParameter(tabTextView, "tabTextView");
            this.j = templateTabAdapter;
            this.tabTextView = tabTextView;
        }

        public static final void I(TemplateTabAdapter templateTabAdapter, TabViewHolder tabViewHolder, View view) {
            templateTabAdapter.onTabClick.invoke(Integer.valueOf(tabViewHolder.getBindingAdapterPosition()));
        }

        public final void H(@NotNull TemplateTabConfig config, boolean isSelected) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.tabTextView.setText(config.getTitle());
            int i = isSelected ? R$color.watch_face_template_tab_text_selected : R$color.watch_face_template_tab_text_unselected;
            TextView textView = this.tabTextView;
            textView.setTextColor(textView.getContext().getColor(i));
            this.tabTextView.setBackgroundResource(isSelected ? R$drawable.watch_face_template_tab_selected_bg : R$drawable.watch_face_template_tab_unselected_bg);
            TextView textView2 = this.tabTextView;
            final TemplateTabAdapter templateTabAdapter = this.j;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.a2n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TemplateTabAdapter.TabViewHolder.I(templateTabAdapter, this, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.tabConfigs.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull TabViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.H(this.tabConfigs.get(position), position == this.selectedPosition);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public TabViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_template_tab_item, parent, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        return new TabViewHolder(this, (TextView) viewInflate);
    }
}
