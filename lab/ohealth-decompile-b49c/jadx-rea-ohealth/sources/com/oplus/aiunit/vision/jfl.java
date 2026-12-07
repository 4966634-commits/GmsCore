package com.oplus.aiunit.vision;

import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff;
import com.heytap.sporthealth.blib.adapter.face.LayoutManagers.FullSpan;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f2\f\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/jfl;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "Lcom/heytap/sporthealth/blib/adapter/face/LayoutManagers/FullSpan;", "", "tipText", "", "needPermission", "<init>", "(Ljava/lang/String;Z)V", "", "bindLayout", "()I", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;", "oldData", "newData", "areContentsTheSame", "(Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;)Z", "areItemsTheSame", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "getTipText", "()Ljava/lang/String;", "j", "Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStickerTipItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerTipItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTipItem\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,47:1\n200#2:48\n200#2:49\n200#2:50\n200#2:51\n*S KotlinDebug\n*F\n+ 1 StickerTipItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTipItem\n*L\n36#1:48\n37#1:49\n42#1:50\n43#1:51\n*E\n"})
/* loaded from: classes2.dex */
public final class jfl extends JViewBean implements FullSpan {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String tipText;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean needPermission;

    public jfl(@NotNull String tipText, boolean z) {
        Intrinsics.checkNotNullParameter(tipText, "tipText");
        this.tipText = tipText;
        this.needPermission = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getNeedPermission() {
        return this.needPermission;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areContentsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (!(oldData instanceof jfl)) {
            oldData = null;
        }
        jfl jflVar = (jfl) oldData;
        if (jflVar == null) {
            return false;
        }
        if (!(newData instanceof jfl)) {
            newData = null;
        }
        jfl jflVar2 = (jfl) newData;
        return jflVar2 != null && Intrinsics.areEqual(jflVar.tipText, jflVar2.tipText) && jflVar.needPermission == jflVar2.needPermission;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areItemsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (!(oldData instanceof jfl)) {
            oldData = null;
        }
        jfl jflVar = (jfl) oldData;
        if (jflVar == null) {
            return false;
        }
        if (!(newData instanceof jfl)) {
            newData = null;
        }
        jfl jflVar2 = (jfl) newData;
        return jflVar2 != null && jflVar.needPermission == jflVar2.needPermission;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.health.watch.watchface.R$layout.watch_face_tab_sticker_tip_item;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<? extends Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((TextView) holder.getView(com.heytap.health.watch.watchface.R$id.tv_sticker_tip)).setText(this.tipText);
        holder.itemView.setClickable(this.needPermission);
        holder.itemView.setEnabled(this.needPermission);
    }
}
