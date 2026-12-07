package com.heytap.health.settings.me.settings2;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.settings.R$color;
import com.heytap.health.settings.R$id;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.s6i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/settings/me/settings2/SettingAdapterGroupHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/s6i;", "childHolder", "", "H", "(Lcom/oplus/aiunit/vision/s6i;)V", "Landroid/content/Context;", "context", "G", "(Landroid/content/Context;)V", "Landroid/widget/LinearLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/LinearLayout;", "J", "()Landroid/widget/LinearLayout;", TtmlNode.RUBY_CONTAINER, "", "j", "Ljava/util/List;", "I", "()Ljava/util/List;", "childHolders", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SettingAdapterGroupHolder extends RecyclerView.ViewHolder {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final LinearLayout container;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<s6i> childHolders;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingAdapterGroupHolder(@NotNull View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R$id.ll_settings_item_group);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.container = (LinearLayout) viewFindViewById;
        this.childHolders = new ArrayList();
    }

    public final void G(@Nullable Context context) {
        View view = new View(context);
        view.setBackgroundColor(context != null ? context.getColor(R$color.settings_item_divider_color) : 520093696);
        view.setForceDarkAllowed(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, oth.a(context, 0.33f));
        layoutParams.setMarginStart(oth.a(context, 16.0f));
        layoutParams.setMarginEnd(oth.a(context, 16.0f));
        this.container.addView(view, layoutParams);
    }

    public final void H(@NotNull s6i childHolder) {
        Intrinsics.checkNotNullParameter(childHolder, "childHolder");
        this.childHolders.add(childHolder);
        this.container.addView(childHolder.getItemView());
    }

    @NotNull
    public final List<s6i> I() {
        return this.childHolders;
    }

    @NotNull
    /* renamed from: J, reason: from getter */
    public final LinearLayout getContainer() {
        return this.container;
    }
}
