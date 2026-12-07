package com.heytap.sporthealth.blib.weiget.share.vb;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import com.heytap.health.ui.R$drawable;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.qxn;
import com.oplus.aiunit.vision.seh;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJA\u0010\u0017\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001aR\"\u0010-\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010,R$\u00104\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010<\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0011\u0010>\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b=\u0010\u001e¨\u0006?"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/share/vb/PicType;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "", "imageUrl", "darkImageUrl", "materielCode", "groupName", "", "groupPos", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "", "b", "()Z", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "getImageUrl", "()Ljava/lang/String;", "j", "getDarkImageUrl", "k", "getMaterielCode", CmcdData.STREAM_TYPE_LIVE, "getGroupName", CmcdData.OBJECT_TYPE_MANIFEST, "I", "getGroupPos", "n", "Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "setSelected", "(Z)V", "selected", "o", "Ljava/lang/Integer;", "getRes", "()Ljava/lang/Integer;", "setRes", "(Ljava/lang/Integer;)V", "res", "Landroid/graphics/Bitmap;", TtmlNode.TAG_P, "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "bitmap", "getPath", "path", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PicType extends JViewBean {

    /* renamed from: i, reason: from kotlin metadata */
    @SerializedName("imageUrl")
    @Nullable
    private final String imageUrl;

    /* renamed from: j, reason: from kotlin metadata */
    @SerializedName("darkImageUrl")
    @Nullable
    private final String darkImageUrl;

    /* renamed from: k, reason: from kotlin metadata */
    @SerializedName("materielCode")
    @NotNull
    private final String materielCode;

    /* renamed from: l, reason: from kotlin metadata */
    @SerializedName("groupName")
    @Nullable
    private final String groupName;

    /* renamed from: m, reason: from kotlin metadata */
    @SerializedName("groupPos")
    private final int groupPos;

    /* renamed from: n, reason: from kotlin metadata */
    public transient boolean selected;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public transient Integer res;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public transient Bitmap bitmap;

    public PicType() {
        this(null, null, null, null, 0, 31, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.imageUrl) && this.res == null;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return R$layout.lib_ui_share_options_item_pic;
    }

    @NotNull
    public final String getPath() {
        String string = Objects.toString(this.imageUrl, "");
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@Nullable final JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable final OnViewClickListener<Object> viewClickListener) {
        if (holder != null) {
            ImageView imageView = (ImageView) holder.getView(R$id.share_option_item_pic);
            if (b()) {
                holder.getView(R$id.share_option_item_take_pic).setVisibility(0);
                Bitmap bitmap = this.bitmap;
                if (bitmap == null) {
                    qxn.g(imageView, Integer.valueOf(R$drawable.lib_ui__picker_full_bg));
                } else if (imageView != null) {
                    imageView.setImageBitmap(bitmap);
                    Unit unit = Unit.INSTANCE;
                }
            } else if (this.res != null) {
                View view = holder.getView(R$id.share_option_item_take_pic);
                if (view != null) {
                    view.setVisibility(4);
                }
                qxn.g(imageView, this.res);
            } else {
                View view2 = holder.getView(R$id.share_option_item_take_pic);
                if (view2 != null) {
                    view2.setVisibility(4);
                }
                qxn.g(imageView, getPath());
            }
            holder.itemView.setSelected(this.selected);
            seh.b(holder.itemView).d(new a04() { // from class: com.heytap.sporthealth.blib.weiget.share.vb.PicType$onBindViewHolder$1$1
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object it) {
                    OnViewClickListener<Object> onViewClickListener;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((!this.i.getSelected() || this.i.b()) && (onViewClickListener = viewClickListener) != null) {
                        onViewClickListener.onItemClicked(holder.itemView, this.i);
                    }
                }
            });
        }
    }

    public /* synthetic */ PicType(String str, String str2, String str3, String str4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? 0 : i);
    }

    public PicType(@Nullable String str, @Nullable String str2, @NotNull String materielCode, @Nullable String str3, int i) {
        Intrinsics.checkNotNullParameter(materielCode, "materielCode");
        this.imageUrl = str;
        this.darkImageUrl = str2;
        this.materielCode = materielCode;
        this.groupName = str3;
        this.groupPos = i;
    }
}
