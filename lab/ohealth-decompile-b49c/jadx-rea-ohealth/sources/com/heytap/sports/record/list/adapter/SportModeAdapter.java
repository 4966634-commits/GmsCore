package com.heytap.sports.record.list.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.record.list.adapter.SportModeAdapter;
import com.heytap.sports.record.list.bean.SportModeSelectNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B>\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R2\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/heytap/sports/record/list/adapter/SportModeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/sports/record/list/adapter/SportModeAdapter$ViewHolder;", "Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", "allItemNodes", "", "selectType", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "sportType", "", "onClickItem", "<init>", "(Lcom/heytap/sports/record/list/bean/SportModeSelectNode;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "itemNode", "w", "(Lcom/heytap/sports/record/list/bean/SportModeSelectNode;Ljava/lang/Integer;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "v", "(Landroid/view/ViewGroup;I)Lcom/heytap/sports/record/list/adapter/SportModeAdapter$ViewHolder;", "holder", "position", "t", "(Lcom/heytap/sports/record/list/adapter/SportModeAdapter$ViewHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", "j", "Ljava/lang/Integer;", "getSelectType", "()Ljava/lang/Integer;", "setSelectType", "(Ljava/lang/Integer;)V", "k", "Lkotlin/jvm/functions/Function1;", "getOnClickItem", "()Lkotlin/jvm/functions/Function1;", "ViewHolder", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportModeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportModeAdapter.kt\ncom/heytap/sports/record/list/adapter/SportModeAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
/* loaded from: classes7.dex */
public final class SportModeAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public SportModeSelectNode allItemNodes;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Integer selectType;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function1<SportModeSelectNode, Unit> onClickItem;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/record/list/adapter/SportModeAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/coui/appcompat/button/COUIButton;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/button/COUIButton;", "G", "()Lcom/coui/appcompat/button/COUIButton;", "setMButton", "(Lcom/coui/appcompat/button/COUIButton;)V", "mButton", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public COUIButton mButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mButton = (COUIButton) viewFindViewById;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final COUIButton getMButton() {
            return this.mButton;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SportModeAdapter(@NotNull SportModeSelectNode allItemNodes, @Nullable Integer num, @NotNull Function1<? super SportModeSelectNode, Unit> onClickItem) {
        Intrinsics.checkNotNullParameter(allItemNodes, "allItemNodes");
        Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
        this.allItemNodes = allItemNodes;
        this.selectType = num;
        this.onClickItem = onClickItem;
    }

    public static final void u(SportModeSelectNode sportModeSelectNode, SportModeAdapter sportModeAdapter, View view) {
        if (sportModeSelectNode != null) {
            sportModeAdapter.onClickItem.invoke(sportModeSelectNode);
        }
        sportModeAdapter.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.allItemNodes.getSize();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        String name;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final SportModeSelectNode nodeByPosition = this.allItemNodes.getNodeByPosition(position);
        COUIButton mButton = holder.getMButton();
        if (nodeByPosition == null || (name = nodeByPosition.getName()) == null) {
            name = "";
        }
        mButton.setText(name);
        holder.getMButton().setSelected(Intrinsics.areEqual(nodeByPosition != null ? Integer.valueOf(nodeByPosition.getType()) : null, this.selectType));
        holder.getMButton().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cfk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportModeAdapter.u(nodeByPosition, this, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.sports_sport_mode_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(viewInflate);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void w(@NotNull SportModeSelectNode itemNode, @Nullable Integer selectType) {
        Intrinsics.checkNotNullParameter(itemNode, "itemNode");
        this.allItemNodes = itemNode;
        this.selectType = selectType;
        notifyDataSetChanged();
    }
}
