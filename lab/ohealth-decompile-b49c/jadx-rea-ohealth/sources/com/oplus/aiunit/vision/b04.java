package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.daily.ui.itemview.CardMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b&\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001f\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0005R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00100\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b'\u0010\u000e\"\u0004\b-\u0010/¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/b04;", "Lcom/oplus/aiunit/vision/hkc;", "Lcom/heytap/health/daily/ui/itemview/CardMode;", "mode", "<init>", "(Lcom/heytap/health/daily/ui/itemview/CardMode;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "", "e", "()Ljava/lang/String;", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "n", "d", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/View;", "rootView", "Landroid/widget/FrameLayout;", "subViewRoot", "", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/view/View;Landroid/widget/FrameLayout;)V", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "Landroid/content/Context;", "context", "b", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/content/Context;)V", "c", "()V", "Lcom/heytap/health/daily/ui/itemview/CardMode;", "g", "()Lcom/heytap/health/daily/ui/itemview/CardMode;", "setMode", "j", "Landroid/content/Context;", "f", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "k", "Z", "(Z)V", "isShowReported", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class b04 extends hkc {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public CardMode mode;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Context context;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isShowReported;

    public b04(@NotNull CardMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.mode = mode;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        this.context = contextA;
    }

    @Override // com.oplus.aiunit.vision.hkc
    public int a() {
        return com.heytap.health.daily.R$layout.health_daily_view_consumption_detail_base_item;
    }

    @Override // com.oplus.aiunit.vision.hkc
    public void b(@Nullable RecyclerView.ViewHolder holder, int position, @Nullable Context context) {
        if (context == null) {
            context = jf8.a();
            Intrinsics.checkNotNullExpressionValue(context, "getAppContext(...)");
        }
        this.context = context;
        if ((holder != null ? holder.itemView : null) != null) {
            TextView textView = (TextView) holder.itemView.findViewById(com.heytap.health.daily.R$id.card_title);
            TextView textView2 = (TextView) holder.itemView.findViewById(com.heytap.health.daily.R$id.card_msg);
            ImageView imageView = (ImageView) holder.itemView.findViewById(com.heytap.health.daily.R$id.right_arrow);
            ImageView imageView2 = (ImageView) holder.itemView.findViewById(com.heytap.health.daily.R$id.divider_line);
            ImageView imageView3 = (ImageView) holder.itemView.findViewById(com.heytap.health.daily.R$id.cancel_button);
            FrameLayout frameLayout = (FrameLayout) holder.itemView.findViewById(com.heytap.health.daily.R$id.sub_view);
            textView.setText(e());
            textView2.setText(d());
            imageView.setVisibility(l() ? 0 : 4);
            imageView2.setVisibility(n() ? 0 : 8);
            imageView3.setVisibility(m() ? 0 : 4);
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            Intrinsics.checkNotNull(frameLayout);
            h(itemView, frameLayout);
        }
    }

    public void c() {
    }

    @NotNull
    public String d() {
        return "";
    }

    @NotNull
    public abstract String e();

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final CardMode getMode() {
        return this.mode;
    }

    public void h(@NotNull View rootView, @NotNull FrameLayout subViewRoot) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(subViewRoot, "subViewRoot");
    }

    public final boolean i() {
        return this.mode == CardMode.DAY;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getIsShowReported() {
        return this.isShowReported;
    }

    public final void k(boolean z) {
        this.isShowReported = z;
    }

    public abstract boolean l();

    public boolean m() {
        return false;
    }

    public boolean n() {
        return true;
    }
}
