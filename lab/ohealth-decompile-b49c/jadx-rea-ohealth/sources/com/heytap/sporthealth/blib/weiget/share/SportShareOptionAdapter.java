package com.heytap.sporthealth.blib.weiget.share;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.health.ui.R$string;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.weiget.share.SportShareOptionAdapter;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u0016R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001c¨\u0006&"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/share/SportShareOptionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "list", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "", "viewClickListener", "<init>", "(Ljava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "v", "(Landroid/view/ViewGroup;I)Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "getItemCount", "()I", "dataTypes", "", "w", "(Ljava/util/List;)V", "holder", "position", "t", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "getList", "()Ljava/util/List;", "setList", "j", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "getViewClickListener", "()Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "k", "selectList", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportShareOptionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportShareOptionAdapter.kt\ncom/heytap/sporthealth/blib/weiget/share/SportShareOptionAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1869#2,2:86\n*S KotlinDebug\n*F\n+ 1 SportShareOptionAdapter.kt\ncom/heytap/sporthealth/blib/weiget/share/SportShareOptionAdapter\n*L\n36#1:86,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SportShareOptionAdapter extends RecyclerView.Adapter<JViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<DataType> list;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final OnViewClickListener<Object> viewClickListener;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<DataType> selectList;

    public SportShareOptionAdapter(@NotNull List<DataType> list, @Nullable OnViewClickListener<Object> onViewClickListener) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        this.viewClickListener = onViewClickListener;
        this.selectList = new ArrayList();
    }

    public static final void u(SportShareOptionAdapter sportShareOptionAdapter, int i, JViewHolder jViewHolder, View view) {
        boolean selected = sportShareOptionAdapter.list.get(i).getSelected();
        if (sportShareOptionAdapter.selectList.size() < 3) {
            sportShareOptionAdapter.list.get(i).i(!selected);
            if (sportShareOptionAdapter.list.get(i).getSelected()) {
                sportShareOptionAdapter.selectList.add(sportShareOptionAdapter.list.get(i));
            } else if (sportShareOptionAdapter.selectList.contains(sportShareOptionAdapter.list.get(i))) {
                sportShareOptionAdapter.selectList.remove(sportShareOptionAdapter.list.get(i));
            }
        } else {
            sportShareOptionAdapter.list.get(i).i(false);
            f2b.o("SportShareOptionAdapter", "selectList.size = " + sportShareOptionAdapter.selectList.size());
            if (!selected) {
                iin.e(w0h.j(R$string.lib_ui_select_more_three_data));
            }
        }
        int i2 = R$id.share_option_text;
        jViewHolder.setText(i2, sportShareOptionAdapter.list.get(i).getName()).G(i2, sportShareOptionAdapter.list.get(i).getSelected());
        OnViewClickListener<Object> onViewClickListener = sportShareOptionAdapter.viewClickListener;
        if (onViewClickListener != null) {
            onViewClickListener.onItemClicked(view, sportShareOptionAdapter.list.get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SuspiciousIndentation"})
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final JViewHolder holder, @SuppressLint({"RecyclerView"}) final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        f2b.o("SportShareOptionAdapter", "onBindViewHolder");
        if (this.list.isEmpty()) {
            return;
        }
        int i = R$id.share_option_text;
        holder.setText(i, this.list.get(position).getName()).G(i, this.list.get(position).getSelected());
        holder.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jpk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportShareOptionAdapter.u(this.i, position, holder, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public JViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new JViewHolder(LayoutInflater.from(parent.getContext()).inflate(R$layout.lib_ui_share_options_item_text, parent, false));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void w(@NotNull List<DataType> dataTypes) {
        Intrinsics.checkNotNullParameter(dataTypes, "dataTypes");
        f2b.o("SportShareOptionAdapter", "refreshData");
        this.list = dataTypes;
        this.selectList.clear();
        for (DataType dataType : this.list) {
            if (dataType.getSelected()) {
                this.selectList.add(dataType);
            }
        }
        notifyDataSetChanged();
    }
}
