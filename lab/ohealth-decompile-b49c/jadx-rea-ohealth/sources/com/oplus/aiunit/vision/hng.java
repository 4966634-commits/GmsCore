package com.oplus.aiunit.vision;

import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/hng;", "Lcom/oplus/aiunit/vision/g51;", "Lcom/oplus/aiunit/vision/ing;", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "itemModel", "", "c", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Lcom/oplus/aiunit/vision/ing;)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class hng extends g51<ing> {
    @Override // com.oplus.aiunit.vision.g51
    public int a() {
        return com.heytap.health.cardiovascular.R$layout.health_cardiovascular_item_records_header;
    }

    @Override // com.oplus.aiunit.vision.g51
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(@NotNull RecyclerView.ViewHolder viewHolder, @NotNull ing itemModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        ImageView imageView = (ImageView) viewHolder.itemView.findViewById(com.heytap.health.cardiovascular.R$id.icon);
        int i = itemModel.getIsLargeImg() ? com.heytap.health.cardiovascular.R$drawable.health_cardiovascular_guide_wider : com.heytap.health.cardiovascular.R$drawable.health_cardiovascular_guide;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }
}
