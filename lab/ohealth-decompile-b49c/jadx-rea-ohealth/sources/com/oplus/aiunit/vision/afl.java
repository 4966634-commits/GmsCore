package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2\f\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u00020\u00192\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\u00192\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/afl;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "Lcom/oplus/aiunit/vision/hfl;", "snapshot", "", "sectionKey", "<init>", "(Lcom/oplus/aiunit/vision/hfl;Ljava/lang/String;)V", "", "bindLayout", "()I", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;", "oldData", "newData", "", "areContentsTheSame", "(Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;)Z", "areItemsTheSame", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/hfl;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/hfl;", "j", "Ljava/lang/String;", "getSectionKey", "()Ljava/lang/String;", "k", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStickerListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerListItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerListItem\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,68:1\n200#2:69\n200#2:70\n200#2:71\n200#2:72\n*S KotlinDebug\n*F\n+ 1 StickerListItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerListItem\n*L\n51#1:69\n52#1:70\n58#1:71\n59#1:72\n*E\n"})
/* loaded from: classes2.dex */
public final class afl extends JViewBean {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final StickerSnapshot snapshot;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String sectionKey;

    public afl(@NotNull StickerSnapshot snapshot, @NotNull String sectionKey) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(sectionKey, "sectionKey");
        this.snapshot = snapshot;
        this.sectionKey = sectionKey;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final StickerSnapshot getSnapshot() {
        return this.snapshot;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areContentsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (!(oldData instanceof afl)) {
            oldData = null;
        }
        afl aflVar = (afl) oldData;
        if (aflVar == null) {
            return false;
        }
        if (!(newData instanceof afl)) {
            newData = null;
        }
        afl aflVar2 = (afl) newData;
        return aflVar2 != null && Intrinsics.areEqual(aflVar.sectionKey, aflVar2.sectionKey) && Intrinsics.areEqual(aflVar.snapshot.getId(), aflVar2.snapshot.getId());
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areItemsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (!(oldData instanceof afl)) {
            oldData = null;
        }
        afl aflVar = (afl) oldData;
        if (aflVar == null) {
            return false;
        }
        if (!(newData instanceof afl)) {
            newData = null;
        }
        afl aflVar2 = (afl) newData;
        return aflVar2 != null && Intrinsics.areEqual(aflVar.sectionKey, aflVar2.sectionKey) && Intrinsics.areEqual(aflVar.snapshot.getId(), aflVar2.snapshot.getId());
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.health.watch.watchface.R$layout.watch_face_tab_sticker_item;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<? extends Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -2;
            holder.itemView.setLayoutParams(layoutParams);
        }
        ImageView imageView = (ImageView) holder.getView(com.heytap.health.watch.watchface.R$id.iv_sticker);
        imageView.setImageBitmap(this.snapshot.getBitmap());
        if (StringsKt.startsWith(this.snapshot.getId(), "custom", true)) {
            imageView.getLayoutParams().width = w0h.b(44.0f);
            imageView.getLayoutParams().height = w0h.b(44.0f);
            imageView.requestLayout();
        }
    }
}
