package com.heytap.sports.record.details.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sports.R$drawable;
import com.heytap.sports.record.details.adapter.SkiFieldAdapter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kqi;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.qxn;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001e\u001fB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001c\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/heytap/sports/record/details/adapter/SkiFieldAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/sports/record/details/adapter/SkiFieldAdapter$ViewHolder;", "", "Lcom/oplus/aiunit/vision/kqi;", "itemList", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "v", "(Landroid/view/ViewGroup;I)Lcom/heytap/sports/record/details/adapter/SkiFieldAdapter$ViewHolder;", "holder", "position", "", "u", "(Lcom/heytap/sports/record/details/adapter/SkiFieldAdapter$ViewHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "j", "I", "t", "x", "(I)V", "selectedPosition", "k", "ViewHolder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SkiFieldAdapter extends RecyclerView.Adapter<ViewHolder> {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<kqi> itemList;

    /* renamed from: j, reason: from kotlin metadata */
    public int selectedPosition;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B4\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\b*\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/sports/record/details/adapter/SkiFieldAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "root", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "v", "", "onClickListener", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/kqi;", "data", "", "position", "", "selected", "I", "(Lcom/oplus/aiunit/vision/kqi;IZ)V", "Landroid/widget/ImageView;", "", "darkIcon", "lightIcon", "H", "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "nameTV", "j", "Landroid/widget/ImageView;", "icon", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @Nullable
        public TextView nameTV;

        /* renamed from: j, reason: from kotlin metadata */
        @Nullable
        public ImageView icon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View root, @NotNull final Function1<? super View, Unit> onClickListener) {
            super(root);
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
            View view = this.itemView;
            this.nameTV = (TextView) view.findViewById(R$id.share_option_sticker_text);
            this.icon = (ImageView) view.findViewById(R$id.share_option_sticker_icon);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jqi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SkiFieldAdapter.ViewHolder.G(onClickListener, view2);
                }
            });
        }

        public static void G(Function1 function1, View view) {
            function1.invoke(view);
        }

        public final void H(ImageView imageView, String str, String str2) {
            if (!ml0.o(imageView.getContext())) {
                str = str2;
            }
            qxn.h(imageView, str, R$drawable.sports_icon_ski_field_default);
        }

        public final void I(@NotNull kqi data, int position, boolean selected) {
            Intrinsics.checkNotNullParameter(data, "data");
            TextView textView = this.nameTV;
            if (textView != null) {
                textView.setText(data.getName());
            }
            ImageView imageView = this.icon;
            if (imageView != null) {
                H(imageView, data.getDarkIcon(), data.getLightIcon());
            }
            this.itemView.setSelected(selected);
            this.itemView.setTag(Integer.valueOf(position));
        }
    }

    public SkiFieldAdapter(@NotNull List<kqi> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.itemList = itemList;
        this.selectedPosition = -1;
    }

    public static final Unit w(SkiFieldAdapter skiFieldAdapter, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag();
        if (tag instanceof Integer) {
            skiFieldAdapter.selectedPosition = (tag != null && skiFieldAdapter.selectedPosition == ((Number) tag).intValue()) ? -1 : ((Number) tag).intValue();
            skiFieldAdapter.notifyDataSetChanged();
        }
        f2b.o("SkiFieldAdapter", "click item:" + tag);
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemList.size();
    }

    /* renamed from: t, reason: from getter */
    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.I(this.itemList.get(position), position, position == this.selectedPosition);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.lib_ui_share_options_item_sticker, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(viewInflate, new Function1() { // from class: com.oplus.aiunit.vision.iqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkiFieldAdapter.w(this.i, (View) obj);
            }
        });
    }

    public final void x(int i) {
        this.selectedPosition = i;
    }
}
