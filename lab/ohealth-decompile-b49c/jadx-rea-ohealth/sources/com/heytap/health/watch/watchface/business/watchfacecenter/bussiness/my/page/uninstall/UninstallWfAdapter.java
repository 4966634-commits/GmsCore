package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.uninstall;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.uninstall.UninstallWfAdapter;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WfPreviewImageView;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.onp;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002()B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\f2\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter$UninstallViewHolder;", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter$a;", "onItemClickListener", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter$a;)V", "", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "favorites", "", "x", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "w", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter$UninstallViewHolder;", "holder", "position", "u", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter$UninstallViewHolder;I)V", "getItemCount", "()I", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "mCurrentDeviceInfo", "j", "Ljava/util/List;", "mFavorites", "k", "Landroid/content/Context;", "mContext", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter$a;", "mOnItemClickListener", "UninstallViewHolder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class UninstallWfAdapter extends RecyclerView.Adapter<UninstallViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Proto.DeviceInfo mCurrentDeviceInfo;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public List<? extends BaseWatchFaceBean> mFavorites;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Context mContext;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public a mOnItemClickListener;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R*\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0016\u001a\n \u0007*\u0004\u0018\u00010\u000f0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u001e\u001a\n \u0007*\u0004\u0018\u00010\u00170\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter$UninstallViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter;Landroid/view/View;)V", "Lcom/heytap/health/watch/watchface/view/WfPreviewImageView;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/view/WfPreviewImageView;", "H", "()Lcom/heytap/health/watch/watchface/view/WfPreviewImageView;", "setMIvWatchFace", "(Lcom/heytap/health/watch/watchface/view/WfPreviewImageView;)V", "mIvWatchFace", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "I", "()Landroid/widget/TextView;", "setMTvName", "(Landroid/widget/TextView;)V", "mTvName", "Landroid/widget/ImageView;", "k", "Landroid/widget/ImageView;", "G", "()Landroid/widget/ImageView;", "setMIvDel", "(Landroid/widget/ImageView;)V", "mIvDel", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class UninstallViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        public WfPreviewImageView mIvWatchFace;

        /* renamed from: j, reason: from kotlin metadata */
        public TextView mTvName;

        /* renamed from: k, reason: from kotlin metadata */
        public ImageView mIvDel;
        public final /* synthetic */ UninstallWfAdapter l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UninstallViewHolder(@NotNull UninstallWfAdapter uninstallWfAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.l = uninstallWfAdapter;
            this.mIvWatchFace = (WfPreviewImageView) itemView.findViewById(R$id.iv_watch_face);
            this.mTvName = (TextView) itemView.findViewById(R$id.tv_name);
            this.mIvDel = (ImageView) itemView.findViewById(R$id.iv_del);
            if (uninstallWfAdapter.mCurrentDeviceInfo != null) {
                this.mIvWatchFace.setDeviceInfo(uninstallWfAdapter.mCurrentDeviceInfo);
            }
        }

        /* renamed from: G, reason: from getter */
        public final ImageView getMIvDel() {
            return this.mIvDel;
        }

        /* renamed from: H, reason: from getter */
        public final WfPreviewImageView getMIvWatchFace() {
            return this.mIvWatchFace;
        }

        /* renamed from: I, reason: from getter */
        public final TextView getMTvName() {
            return this.mTvName;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallWfAdapter$a;", "", "", "position", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "bean", "", "H0", "(ILcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void H0(int position, @NotNull BaseWatchFaceBean bean);
    }

    public UninstallWfAdapter(@NotNull Context context, @NotNull a onItemClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.mContext = context;
        this.mOnItemClickListener = onItemClickListener;
        this.mCurrentDeviceInfo = onp.l().h();
    }

    public static final void v(UninstallWfAdapter uninstallWfAdapter, int i, BaseWatchFaceBean baseWatchFaceBean, View view) {
        uninstallWfAdapter.mOnItemClickListener.H0(i, baseWatchFaceBean);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<? extends BaseWatchFaceBean> list = this.mFavorites;
        if (list == null) {
            return 0;
        }
        Intrinsics.checkNotNull(list);
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull UninstallViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends BaseWatchFaceBean> list = this.mFavorites;
        Intrinsics.checkNotNull(list);
        final BaseWatchFaceBean baseWatchFaceBean = list.get(position);
        holder.getMTvName().setText(baseWatchFaceBean.getWfName());
        l4a.t(this.mContext, this.mCurrentDeviceInfo, holder.getMIvWatchFace(), baseWatchFaceBean);
        holder.getMIvDel().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zzn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UninstallWfAdapter.v(this.i, position, baseWatchFaceBean, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public UninstallViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_edit_uninstall, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new UninstallViewHolder(this, viewInflate);
    }

    public final void x(@Nullable List<? extends BaseWatchFaceBean> favorites) {
        this.mFavorites = favorites;
    }
}
