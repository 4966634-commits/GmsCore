package com.heytap.health.watch.records.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.heytap.health.watch.records.R$id;
import com.heytap.health.watch.records.R$layout;
import com.heytap.health.watch.records.bean.BtnStatus;
import com.heytap.health.watch.records.ui.RecordFileStatusAdapter;
import com.heytap.health.watch.records.view.BaseAdapter;
import com.oplus.aiunit.vision.RecordFileInfoWrap;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.rfl;
import com.oplus.aiunit.vision.xpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003$%&B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter;", "Lcom/heytap/health/watch/records/view/BaseAdapter;", "Lcom/oplus/aiunit/vision/hjg;", "Landroid/content/Context;", "context", "", "datas", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "data", "d0", "(ILcom/oplus/aiunit/vision/hjg;)I", "Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter$b;", "onItemClickListener", "setOnItemClickListener", "(Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter$b;)V", "Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter$ContentViewHolder;", "", "isVisible", "i0", "(Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter$ContentViewHolder;Z)V", "z", "Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter$b;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "ContentViewHolder", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecordFileStatusAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordFileStatusAdapter.kt\ncom/heytap/health/watch/records/ui/RecordFileStatusAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
/* loaded from: classes2.dex */
public final class RecordFileStatusAdapter extends BaseAdapter<RecordFileInfoWrap> {

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public b onItemClickListener;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010 \u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter$ContentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "K", "()Landroid/widget/TextView;", "mTvFileName", "j", "J", "mTvFileDesc", "k", "L", "mTvTransferStatus", "Lcom/coui/appcompat/progressbar/COUIInstallLoadProgress;", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/progressbar/COUIInstallLoadProgress;", "G", "()Lcom/coui/appcompat/progressbar/COUIInstallLoadProgress;", "mBtnProcess", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/widget/ImageView;", "H", "()Landroid/widget/ImageView;", "mIvFileInfo", "n", "I", "mIvShareIcon", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ContentViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView mTvFileName;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final TextView mTvFileDesc;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final TextView mTvTransferStatus;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final COUIInstallLoadProgress mBtnProcess;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final ImageView mIvFileInfo;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public final ImageView mIvShareIcon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_file_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mTvFileName = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_file_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mTvFileDesc = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_file_transfer_status);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.mTvTransferStatus = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.nip_progress);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.mBtnProcess = (COUIInstallLoadProgress) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.iv_info_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.mIvFileInfo = (ImageView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.iv_share_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.mIvShareIcon = (ImageView) viewFindViewById6;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final COUIInstallLoadProgress getMBtnProcess() {
            return this.mBtnProcess;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final ImageView getMIvFileInfo() {
            return this.mIvFileInfo;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final ImageView getMIvShareIcon() {
            return this.mIvShareIcon;
        }

        @NotNull
        /* renamed from: J, reason: from getter */
        public final TextView getMTvFileDesc() {
            return this.mTvFileDesc;
        }

        @NotNull
        /* renamed from: K, reason: from getter */
        public final TextView getMTvFileName() {
            return this.mTvFileName;
        }

        @NotNull
        /* renamed from: L, reason: from getter */
        public final TextView getMTvTransferStatus() {
            return this.mTvTransferStatus;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/records/ui/RecordFileStatusAdapter$b;", "", "", "position", "Lcom/oplus/aiunit/vision/hjg;", "recordFileInfo", "", "t", "(ILcom/oplus/aiunit/vision/hjg;)V", ExifInterface.LONGITUDE_WEST, "x", "z", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void W(int position, @NotNull RecordFileInfoWrap recordFileInfo);

        void t(int position, @NotNull RecordFileInfoWrap recordFileInfo);

        void x(int position, @NotNull RecordFileInfoWrap recordFileInfo);

        void z(int position, @NotNull RecordFileInfoWrap recordFileInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFileStatusAdapter(@NotNull Context context, @Nullable List<RecordFileInfoWrap> list) {
        super(context, list, true, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void e0(RecordFileStatusAdapter recordFileStatusAdapter, int i, RecordFileInfoWrap recordFileInfoWrap, View view) {
        b bVar = recordFileStatusAdapter.onItemClickListener;
        if (bVar != null) {
            Intrinsics.checkNotNull(recordFileInfoWrap);
            bVar.t(i, recordFileInfoWrap);
        }
    }

    public static final void f0(RecordFileStatusAdapter recordFileStatusAdapter, int i, RecordFileInfoWrap recordFileInfoWrap, View view) {
        b bVar = recordFileStatusAdapter.onItemClickListener;
        if (bVar != null) {
            Intrinsics.checkNotNull(recordFileInfoWrap);
            bVar.W(i, recordFileInfoWrap);
        }
    }

    public static final void g0(RecordFileStatusAdapter recordFileStatusAdapter, int i, RecordFileInfoWrap recordFileInfoWrap, View view) {
        b bVar = recordFileStatusAdapter.onItemClickListener;
        if (bVar != null) {
            Intrinsics.checkNotNull(recordFileInfoWrap);
            bVar.x(i, recordFileInfoWrap);
        }
    }

    public static final void h0(RecordFileInfoWrap recordFileInfoWrap, RecordFileStatusAdapter recordFileStatusAdapter, int i, View view) {
        b bVar;
        if (TextUtils.isEmpty(recordFileInfoWrap.getRecordFileInfo().getPath()) || (bVar = recordFileStatusAdapter.onItemClickListener) == null) {
            return;
        }
        Intrinsics.checkNotNull(recordFileInfoWrap);
        bVar.z(i, recordFileInfoWrap);
    }

    @Override // com.heytap.health.watch.records.view.BaseAdapter
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public int M(int position, @Nullable RecordFileInfoWrap data) {
        return 0;
    }

    public final void i0(ContentViewHolder holder, boolean isVisible) {
        holder.getMBtnProcess().setVisibility(isVisible ? 8 : 0);
        holder.getMIvFileInfo().setVisibility(isVisible ? 0 : 8);
        holder.getMIvShareIcon().setVisibility(isVisible ? 0 : 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ContentViewHolder) {
            final RecordFileInfoWrap recordFileInfoWrap = J().get(position);
            a4h.a("RecordFileStatusAdapter", "onBindViewHolder " + position + " -> " + recordFileInfoWrap);
            ContentViewHolder contentViewHolder = (ContentViewHolder) holder;
            contentViewHolder.getMTvFileName().setText(recordFileInfoWrap.getRecordFileInfo().getFileName());
            contentViewHolder.getMTvFileDesc().setText(xpl.a.b(recordFileInfoWrap.getRecordFileInfo().getModifyTime()) + " | " + rfl.a.a(recordFileInfoWrap.getRecordFileInfo().getFileSize()));
            i0(contentViewHolder, TextUtils.isEmpty(recordFileInfoWrap.getRecordFileInfo().getPath()) ^ true);
            contentViewHolder.getMTvTransferStatus().setVisibility(8);
            if (recordFileInfoWrap.getBtnStatus() == BtnStatus.PROCESS) {
                if (contentViewHolder.getMBtnProcess().getState() == 0) {
                    contentViewHolder.getMBtnProcess().setState(1);
                }
                contentViewHolder.getMBtnProcess().setProgress(recordFileInfoWrap.getProcess());
                String btnStr = recordFileInfoWrap.getBtnStr();
                if (btnStr != null) {
                    contentViewHolder.getMBtnProcess().setText(btnStr);
                }
                contentViewHolder.getMBtnProcess().setEnabled(recordFileInfoWrap.getBtnEnable());
            } else {
                if (recordFileInfoWrap.getBtnStatus() == BtnStatus.EXCEPTION && !TextUtils.isEmpty(recordFileInfoWrap.getExceptionTips())) {
                    contentViewHolder.getMTvTransferStatus().setVisibility(0);
                    contentViewHolder.getMTvTransferStatus().setText(recordFileInfoWrap.getExceptionTips());
                }
                if (contentViewHolder.getMBtnProcess().getState() == 1) {
                    contentViewHolder.getMBtnProcess().setState(0);
                }
                contentViewHolder.getMBtnProcess().setProgress(0);
                String btnStr2 = recordFileInfoWrap.getBtnStr();
                if (btnStr2 != null) {
                    contentViewHolder.getMBtnProcess().setText(btnStr2);
                }
                contentViewHolder.getMBtnProcess().setEnabled(true);
            }
            contentViewHolder.getMBtnProcess().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.yjg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RecordFileStatusAdapter.e0(this.i, position, recordFileInfoWrap, view);
                }
            });
            contentViewHolder.getMIvFileInfo().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zjg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RecordFileStatusAdapter.f0(this.i, position, recordFileInfoWrap, view);
                }
            });
            contentViewHolder.getMIvShareIcon().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.akg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RecordFileStatusAdapter.g0(this.i, position, recordFileInfoWrap, view);
                }
            });
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bkg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RecordFileStatusAdapter.h0(recordFileInfoWrap, this, position, view);
                }
            });
        }
    }

    @Override // com.heytap.health.watch.records.view.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(this.i).inflate(R$layout.record_manager_item_file_status_info, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new ContentViewHolder(viewInflate);
        }
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
        Intrinsics.checkNotNull(viewHolderOnCreateViewHolder);
        return viewHolderOnCreateViewHolder;
    }

    public final void setOnItemClickListener(@NotNull b onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.onItemClickListener = onItemClickListener;
    }
}
