package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00042\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\f\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/z8b;", "Lcom/oplus/aiunit/vision/t2n;", "Landroid/graphics/Bitmap;", "traceData", "", "resId", "", "selected", "<init>", "(Landroid/graphics/Bitmap;IZ)V", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", "j", "Landroid/graphics/Bitmap;", "getTraceData", "()Landroid/graphics/Bitmap;", "k", "I", "getResId", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class z8b extends t2n {

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final Bitmap traceData;

    /* renamed from: k, reason: from kotlin metadata */
    public final int resId;

    public /* synthetic */ z8b(Bitmap bitmap, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap, i, (i2 & 4) != 0 ? false : z);
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.sports.R$layout.lib_ui_share_item_template_map;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@Nullable JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        if (holder != null) {
            holder.itemView.setSelected(getSelected());
            holder.setImageResource(com.heytap.sports.R$id.share_template_image, this.resId);
        }
    }

    public z8b(@Nullable Bitmap bitmap, int i, boolean z) {
        super(z);
        this.traceData = bitmap;
        this.resId = i;
    }
}
