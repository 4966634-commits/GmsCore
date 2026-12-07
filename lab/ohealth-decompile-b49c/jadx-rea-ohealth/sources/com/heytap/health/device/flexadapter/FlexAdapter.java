package com.heytap.health.device.flexadapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.device_settings.impl.R$id;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.ow7;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\n\b\u0017\u0018\u0000*\u0010\b\u0000\u0010\u0002*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00012\u0010\u0012\f\u0012\n0\u0004R\u0006\u0012\u0002\b\u00030\u00000\u0003:\u0001 B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0016\u001a\n0\u0004R\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001b¨\u0006!"}, d2 = {"Lcom/heytap/health/device/flexadapter/FlexAdapter;", "Lcom/oplus/aiunit/vision/ow7;", "D", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/device/flexadapter/FlexAdapter$FlexHolder;", "", "tag", "", "dataList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/device/flexadapter/FlexAdapter$FlexHolder;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/device/flexadapter/FlexAdapter$FlexHolder;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "j", "Ljava/util/List;", "k", "TAG", "FlexHolder", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlexAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexAdapter.kt\ncom/heytap/health/device/flexadapter/FlexAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
/* loaded from: classes10.dex */
public class FlexAdapter<D extends ow7<?, ?>> extends RecyclerView.Adapter<FlexAdapter<?>.FlexHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<D> dataList;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/device/flexadapter/FlexAdapter$FlexHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Lcom/heytap/health/device/flexadapter/FlexAdapter;Landroid/view/View;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class FlexHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ FlexAdapter<D> i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlexHolder(@NotNull FlexAdapter flexAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.i = flexAdapter;
        }
    }

    public FlexAdapter(@NotNull String tag, @NotNull List<D> dataList) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.tag = tag;
        this.dataList = dataList;
        this.TAG = "FlexAdapter";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.dataList.get(position).r();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull FlexAdapter<?>.FlexHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        D d = this.dataList.get(position);
        f2b.o(this.TAG, this.tag + " onBindViewHolder: position:" + position + " absItemView:" + d + " holder:" + holder);
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        d.R(itemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public FlexAdapter<D>.FlexHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Object next;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Iterator<T> it = this.dataList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ow7) next).r() == viewType) {
                break;
            }
        }
        ow7 ow7Var = (ow7) next;
        if (ow7Var == null) {
            f2b.g(this.TAG, this.tag + " onCreateViewHolder not find " + viewType + " find:" + ow7Var + " dataList:" + this.dataList);
            ImageView imageView = new ImageView(parent.getContext());
            imageView.setId(R$id.device_settings_flex_empty_id);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new FlexHolder(this, imageView);
        }
        if (!ow7Var.getActivate()) {
            ow7Var.i();
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(ow7Var.O(), parent, false);
        ml0.v(viewInflate, false);
        Intrinsics.checkNotNull(viewInflate);
        ow7Var.U(viewInflate);
        FlexAdapter<D>.FlexHolder flexHolder = new FlexHolder(this, viewInflate);
        f2b.c(this.TAG, this.tag + " onCreateViewHolder: " + ow7Var.getMTag() + " holder:" + flexHolder);
        return flexHolder;
    }
}
