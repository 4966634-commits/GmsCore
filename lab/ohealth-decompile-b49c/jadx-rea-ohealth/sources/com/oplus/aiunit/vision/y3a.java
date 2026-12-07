package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0012\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/y3a;", "Lcom/oplus/aiunit/vision/t2n;", "", Constants.KEY_WEB_URL, "", "selected", "<init>", "(Ljava/lang/String;Z)V", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", "Landroid/widget/ImageView;", "imageView", "c", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "j", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class y3a extends t2n {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String url;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/y3a$a", "Lcom/oplus/aiunit/vision/vji;", "Landroid/graphics/drawable/Drawable;", "resource", "Lcom/oplus/aiunit/vision/utn;", "transition", "", "j", "(Landroid/graphics/drawable/Drawable;Lcom/oplus/aiunit/vision/utn;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends vji<Drawable> {
        public final /* synthetic */ ImageView l;

        public a(ImageView imageView) {
            this.l = imageView;
        }

        @Override // com.oplus.aiunit.vision.ikm
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void f(Drawable resource, utn<? super Drawable> transition) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            resource.setTint(ViewCompat.MEASURED_STATE_MASK);
            this.l.setImageDrawable(resource);
        }
    }

    public /* synthetic */ y3a(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.sports.R$layout.lib_ui_share_item_template_img;
    }

    public final void c(ImageView imageView, String url) {
        hxg<Drawable> hxgVarM0 = com.bumptech.glide.a.u(imageView).j().M0(Uri.parse(url));
        Intrinsics.checkNotNullExpressionValue(hxgVarM0, "load(...)");
        int i = com.heytap.health.ui.R$drawable.fit_default_img_holder;
        hxgVarM0.d0(i).f(ta6.a).j(i).F0(new a(imageView));
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@Nullable JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        if (holder != null) {
            ImageView imageView = (ImageView) holder.getView(com.heytap.sports.R$id.share_template_image);
            Intrinsics.checkNotNull(imageView);
            c(imageView, this.url);
            holder.itemView.setSelected(getSelected());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3a(@NotNull String url, boolean z) {
        super(z);
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
    }
}
