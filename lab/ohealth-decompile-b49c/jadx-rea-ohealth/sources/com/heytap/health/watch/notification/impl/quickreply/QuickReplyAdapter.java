package com.heytap.health.watch.notification.impl.quickreply;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.notification.impl.R$id;
import com.heytap.health.watch.notification.impl.R$layout;
import com.heytap.health.watch.notification.impl.quickreply.QuickReplyAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004WXYZB#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0014J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u001b\u0010\u0012J\u001d\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0014J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0006H\u0017¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u00101J'\u00106\u001a\u00020\u000e2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u0018H\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020.0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR$\u0010H\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\u001aR$\u0010P\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010RR\u0016\u0010U\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010F¨\u0006["}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter$b;", "listener", "Lkotlin/Function1;", "", "", "termTextProvider", "<init>", "(Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter$b;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;", "newItems", "", "P", "(Ljava/util/List;)V", "B", "()Ljava/util/List;", "z", "()V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "M", "y", "", "D", "()Z", "C", "fromPosition", "toPosition", "L", "(II)V", "K", "position", "getItemViewType", "(I)I", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "itemId", UserInfo.SEX_OTHER, "(JI)V", "Landroid/view/View;", "view", "isFirst", "isLast", "x", "(Landroid/view/View;ZZ)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter$b;", "j", "Lkotlin/jvm/functions/Function1;", "", "k", "Ljava/util/List;", "items", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/Set;", "selectedIds", "value", CmcdData.OBJECT_TYPE_MANIFEST, "Z", ExifInterface.LONGITUDE_EAST, "isEditMode", "Landroidx/recyclerview/widget/ItemTouchHelper;", "n", "Landroidx/recyclerview/widget/ItemTouchHelper;", "getItemTouchHelper", "()Landroidx/recyclerview/widget/ItemTouchHelper;", "N", "(Landroidx/recyclerview/widget/ItemTouchHelper;)V", "itemTouchHelper", "o", "I", TtmlNode.TAG_P, "q", "firstPosition", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "ItemViewHolder", "AddViewHolder", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickReplyAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickReplyAdapter.kt\ncom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1869#2,2:229\n774#2:231\n865#2,2:232\n*S KotlinDebug\n*F\n+ 1 QuickReplyAdapter.kt\ncom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter\n*L\n72#1:229,2\n86#1:231\n86#1:232,2\n*E\n"})
/* loaded from: classes2.dex */
public final class QuickReplyAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final b listener;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<Integer, String> termTextProvider;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<QuickReplyItem> items;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Set<Long> selectedIds;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isEditMode;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public ItemTouchHelper itemTouchHelper;

    /* renamed from: o, reason: from kotlin metadata */
    public int fromPosition;

    /* renamed from: p, reason: from kotlin metadata */
    public int toPosition;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean firstPosition;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter$AddViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AddViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/widget/CheckBox;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/CheckBox;", "G", "()Landroid/widget/CheckBox;", "cbSelect", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "I", "()Landroid/widget/TextView;", "tvContent", "Landroid/widget/ImageView;", "k", "Landroid/widget/ImageView;", "H", "()Landroid/widget/ImageView;", "ivDragHandle", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ItemViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final CheckBox cbSelect;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final TextView tvContent;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final ImageView ivDragHandle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R$id.cb_select);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.cbSelect = (CheckBox) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.tv_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvContent = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.iv_drag_handle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ivDragHandle = (ImageView) viewFindViewById3;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final CheckBox getCbSelect() {
            return this.cbSelect;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final ImageView getIvDragHandle() {
            return this.ivDragHandle;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final TextView getTvContent() {
            return this.tvContent;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H&¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter$b;", "", "", "position", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;", "item", "", "V5", "(ILcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;)V", "Y1", "()V", "selectedCount", "onSelectionChanged", "(I)V", "t6", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void V5(int position, @NotNull QuickReplyItem item);

        void Y1();

        void onSelectionChanged(int selectedCount);

        void t6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QuickReplyAdapter(@NotNull b listener, @NotNull Function1<? super Integer, String> termTextProvider) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(termTextProvider, "termTextProvider");
        this.listener = listener;
        this.termTextProvider = termTextProvider;
        this.items = new ArrayList();
        this.selectedIds = new LinkedHashSet();
        this.fromPosition = -1;
        this.toPosition = -1;
    }

    public static final void F(QuickReplyAdapter quickReplyAdapter, QuickReplyItem quickReplyItem, RecyclerView.ViewHolder viewHolder, View view) {
        quickReplyAdapter.O(quickReplyItem.getId(), ((ItemViewHolder) viewHolder).getAdapterPosition());
    }

    public static final void G(QuickReplyAdapter quickReplyAdapter, QuickReplyItem quickReplyItem, RecyclerView.ViewHolder viewHolder, View view) {
        quickReplyAdapter.O(quickReplyItem.getId(), ((ItemViewHolder) viewHolder).getAdapterPosition());
    }

    public static final void H(QuickReplyAdapter quickReplyAdapter, RecyclerView.ViewHolder viewHolder, QuickReplyItem quickReplyItem, View view) {
        quickReplyAdapter.listener.V5(((ItemViewHolder) viewHolder).getAdapterPosition(), quickReplyItem);
    }

    public static final boolean I(QuickReplyAdapter quickReplyAdapter, RecyclerView.ViewHolder viewHolder, View view, MotionEvent motionEvent) {
        ItemTouchHelper itemTouchHelper;
        if (motionEvent.getActionMasked() != 0 || quickReplyAdapter.isEditMode || (itemTouchHelper = quickReplyAdapter.itemTouchHelper) == null) {
            return false;
        }
        itemTouchHelper.startDrag(viewHolder);
        return false;
    }

    public static final void J(QuickReplyAdapter quickReplyAdapter, View view) {
        quickReplyAdapter.listener.Y1();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void A() {
        this.isEditMode = false;
        this.selectedIds.clear();
        notifyDataSetChanged();
    }

    @NotNull
    public final List<QuickReplyItem> B() {
        return CollectionsKt.toList(this.items);
    }

    @NotNull
    public final List<QuickReplyItem> C() {
        List<QuickReplyItem> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.selectedIds.contains(Long.valueOf(((QuickReplyItem) obj).getId()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean D() {
        return this.selectedIds.size() == this.items.size() && !this.items.isEmpty();
    }

    /* renamed from: E, reason: from getter */
    public final boolean getIsEditMode() {
        return this.isEditMode;
    }

    public final void K() {
        if (this.fromPosition == 0 || this.toPosition == 0) {
            notifyItemRangeChanged(0, 2);
            this.fromPosition = -1;
            this.toPosition = -1;
        }
        if (this.firstPosition) {
            notifyItemChanged(0);
            notifyItemChanged(this.toPosition);
            this.firstPosition = false;
        }
        this.listener.t6();
    }

    public final void L(int fromPosition, int toPosition) {
        if (fromPosition < 0 || toPosition < 0 || fromPosition >= this.items.size() || toPosition >= this.items.size()) {
            return;
        }
        if (this.fromPosition == -1 && this.toPosition == -1 && fromPosition == 0) {
            this.firstPosition = true;
        }
        this.fromPosition = fromPosition;
        this.toPosition = toPosition;
        Collections.swap(this.items, fromPosition, toPosition);
        notifyItemMoved(fromPosition, toPosition);
    }

    public final void M() {
        this.selectedIds.clear();
        Iterator<T> it = this.items.iterator();
        while (it.hasNext()) {
            this.selectedIds.add(Long.valueOf(((QuickReplyItem) it.next()).getId()));
        }
        notifyItemRangeChanged(0, this.items.size());
        this.listener.onSelectionChanged(this.selectedIds.size());
    }

    public final void N(@Nullable ItemTouchHelper itemTouchHelper) {
        this.itemTouchHelper = itemTouchHelper;
    }

    public final void O(long itemId, int position) {
        if (this.selectedIds.contains(Long.valueOf(itemId))) {
            this.selectedIds.remove(Long.valueOf(itemId));
        } else {
            this.selectedIds.add(Long.valueOf(itemId));
        }
        notifyItemChanged(position);
        this.listener.onSelectionChanged(this.selectedIds.size());
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void P(@NotNull List<QuickReplyItem> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        this.items.clear();
        this.items.addAll(newItems);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position < this.items.size() ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ClickableViewAccessibility"})
    public void onBindViewHolder(@NotNull final RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ItemViewHolder) {
            final QuickReplyItem quickReplyItem = this.items.get(position);
            ItemViewHolder itemViewHolder = (ItemViewHolder) holder;
            itemViewHolder.getTvContent().setText(quickReplyItem.getDisplayText(this.termTextProvider));
            itemViewHolder.getCbSelect().setVisibility(this.isEditMode ? 0 : 8);
            itemViewHolder.getCbSelect().setChecked(this.selectedIds.contains(Long.valueOf(quickReplyItem.getId())));
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            x(itemView, position == 0, false);
            if (this.isEditMode) {
                holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j7f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        QuickReplyAdapter.F(this.i, quickReplyItem, holder, view);
                    }
                });
                itemViewHolder.getCbSelect().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k7f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        QuickReplyAdapter.G(this.i, quickReplyItem, holder, view);
                    }
                });
            } else {
                holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.l7f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        QuickReplyAdapter.H(this.i, holder, quickReplyItem, view);
                    }
                });
            }
            itemViewHolder.getIvDragHandle().setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.m7f
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return QuickReplyAdapter.I(this.i, holder, view, motionEvent);
                }
            });
            return;
        }
        if (holder instanceof AddViewHolder) {
            View itemView2 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            x(itemView2, this.items.isEmpty(), true);
            if (this.isEditMode) {
                holder.itemView.setClickable(false);
                holder.itemView.setEnabled(false);
                holder.itemView.setAlpha(0.55f);
                holder.itemView.setOnClickListener(null);
                return;
            }
            holder.itemView.setClickable(true);
            holder.itemView.setEnabled(true);
            holder.itemView.setAlpha(1.0f);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.n7f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QuickReplyAdapter.J(this.i, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 1) {
            View viewInflate = layoutInflaterFrom.inflate(R$layout.item_quick_reply_add, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new AddViewHolder(viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R$layout.item_quick_reply, parent, false);
        Intrinsics.checkNotNull(viewInflate2);
        return new ItemViewHolder(viewInflate2);
    }

    public final void x(View view, boolean isFirst, boolean isLast) {
        float f = 12 * view.getContext().getResources().getDisplayMetrics().density;
        float[] fArr = new float[8];
        if (isFirst) {
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
        }
        if (isLast) {
            fArr[4] = f;
            fArr[5] = f;
            fArr[6] = f;
            fArr[7] = f;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setColor(view.getContext().getColor(R.color.white));
        view.setBackground(gradientDrawable);
    }

    public final void y() {
        this.selectedIds.clear();
        notifyItemRangeChanged(0, this.items.size());
        this.listener.onSelectionChanged(0);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void z() {
        this.isEditMode = true;
        this.selectedIds.clear();
        notifyDataSetChanged();
    }
}
