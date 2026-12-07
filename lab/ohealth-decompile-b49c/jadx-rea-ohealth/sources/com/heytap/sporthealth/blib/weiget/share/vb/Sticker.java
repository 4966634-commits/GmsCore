package com.heytap.sporthealth.blib.weiget.share.vb;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.weiget.share.vb.Sticker;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.qxn;
import com.oplus.aiunit.vision.xt7;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R\"\u0010\"\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010%\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u0017R\u001a\u0010(\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u0017¨\u0006)"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/share/vb/Sticker;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "getName", "name", "j", "Z", "getSelected", "()Z", "setSelected", "(Z)V", "selected", "k", "getDarkIcon", "darkIcon", CmcdData.STREAM_TYPE_LIVE, "getLightIcon", "lightIcon", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Sticker extends JViewBean {

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @SerializedName("name")
    @NotNull
    private final String name;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public boolean selected;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @SerializedName("darkIcon")
    @NotNull
    private final String icon;

    /* renamed from: l, reason: from kotlin metadata */
    @SerializedName("lightIcon")
    @NotNull
    private final String lightIcon;

    public static final void b(OnViewClickListener onViewClickListener, Sticker sticker, View view) {
        if (onViewClickListener != null) {
            onViewClickListener.onItemClicked(view, sticker);
        }
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return R$layout.lib_ui_share_options_item_sticker;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(Sticker.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.sporthealth.blib.weiget.share.vb.Sticker");
        Sticker sticker = (Sticker) other;
        return Intrinsics.areEqual(this.name, sticker.name) && this.selected == sticker.selected;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + Boolean.hashCode(this.selected);
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@Nullable JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable final OnViewClickListener<Object> viewClickListener) {
        if (holder != null) {
            qxn.i(holder, R$id.share_option_sticker_icon, ml0.o(xt7.i()) ? this.icon : this.lightIcon);
            holder.setText(R$id.share_option_sticker_text, this.name);
            holder.itemView.setSelected(this.selected);
            holder.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lel
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Sticker.b(viewClickListener, this, view);
                }
            });
        }
    }

    @NotNull
    public String toString() {
        return "Sticker(name='" + this.name + "', selected=" + this.selected + ", icon='" + this.icon + "')";
    }
}
