package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.imageview.COUIRoundImageView;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2\f\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ$\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b!\u0010\nJ\u001a\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/p78;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "Lcom/oplus/aiunit/vision/itm;", "item", "", "isSelected", "<init>", "(Lcom/oplus/aiunit/vision/itm;Z)V", "", "bindLayout", "()I", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;", "oldData", "newData", "areContentsTheSame", "(Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;)Z", "areItemsTheSame", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/itm;Z)Lcom/oplus/aiunit/vision/p78;", "", "toString", "()Ljava/lang/String;", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/itm;", "c", "()Lcom/oplus/aiunit/vision/itm;", "j", "Z", "d", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/FrameSlotListItem\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,187:1\n200#2:188\n200#2:189\n*S KotlinDebug\n*F\n+ 1 FrameTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/FrameSlotListItem\n*L\n182#1:188\n185#1:189\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.p78, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FrameSlotListItem extends JViewBean {

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateFrameItem item;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean isSelected;

    public FrameSlotListItem(@NotNull TemplateFrameItem item, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        this.isSelected = z;
    }

    public static /* synthetic */ FrameSlotListItem b(FrameSlotListItem frameSlotListItem, TemplateFrameItem templateFrameItem, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            templateFrameItem = frameSlotListItem.item;
        }
        if ((i & 2) != 0) {
            z = frameSlotListItem.isSelected;
        }
        return frameSlotListItem.a(templateFrameItem, z);
    }

    @NotNull
    public final FrameSlotListItem a(@NotNull TemplateFrameItem item, boolean isSelected) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new FrameSlotListItem(item, isSelected);
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areContentsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (!(oldData instanceof FrameSlotListItem)) {
            oldData = null;
        }
        FrameSlotListItem frameSlotListItem = (FrameSlotListItem) oldData;
        if (!(newData instanceof FrameSlotListItem)) {
            newData = null;
        }
        return Intrinsics.areEqual(frameSlotListItem, (FrameSlotListItem) newData);
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areItemsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        TemplateFrameItem templateFrameItem;
        TemplateFrameItem templateFrameItem2;
        String id = null;
        if (!(oldData instanceof FrameSlotListItem)) {
            oldData = null;
        }
        FrameSlotListItem frameSlotListItem = (FrameSlotListItem) oldData;
        String id2 = (frameSlotListItem == null || (templateFrameItem2 = frameSlotListItem.item) == null) ? null : templateFrameItem2.getId();
        if (!(newData instanceof FrameSlotListItem)) {
            newData = null;
        }
        FrameSlotListItem frameSlotListItem2 = (FrameSlotListItem) newData;
        if (frameSlotListItem2 != null && (templateFrameItem = frameSlotListItem2.item) != null) {
            id = templateFrameItem.getId();
        }
        return Intrinsics.areEqual(id2, id);
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.health.watch.watchface.R$layout.watch_face_template_item_fram_style;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TemplateFrameItem getItem() {
        return this.item;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameSlotListItem)) {
            return false;
        }
        FrameSlotListItem frameSlotListItem = (FrameSlotListItem) other;
        return Intrinsics.areEqual(this.item, frameSlotListItem.item) && this.isSelected == frameSlotListItem.isSelected;
    }

    public int hashCode() {
        return (this.item.hashCode() * 31) + Boolean.hashCode(this.isSelected);
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<? extends Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) holder.getView(com.heytap.health.watch.watchface.R$id.iv_style);
        ImageView imageView = (ImageView) holder.getView(com.heytap.health.watch.watchface.R$id.iv_selector);
        String preview = this.item.getPreview();
        if (preview == null || StringsKt.isBlank(preview)) {
            cOUIRoundImageView.setImageResource(com.heytap.health.watch.watchface.R$drawable.watch_face_flexible_add_photo);
        } else {
            hxg<Drawable> hxgVarX = com.bumptech.glide.a.t(cOUIRoundImageView.getContext()).x(preview);
            int i = com.heytap.health.watch.watchface.R$drawable.watch_face_flexible_add_photo;
            Intrinsics.checkNotNull(hxgVarX.d0(i).j(i).I0(cOUIRoundImageView));
        }
        if (imageView != null) {
            imageView.setVisibility(this.isSelected ? 0 : 4);
        }
    }

    @NotNull
    public String toString() {
        return "FrameSlotListItem(item=" + this.item + ", isSelected=" + this.isSelected + ")";
    }
}
