package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0006\u0010\u0014R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/s6i;", "", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "b", "()Landroid/view/View;", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "e", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "c", "subtitle", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "arrow", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "()Lcom/coui/appcompat/couiswitch/COUISwitch;", "switch", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class s6i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View itemView;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextView title;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final TextView subtitle;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final ImageView arrow;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final COUISwitch switch;

    public s6i(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.itemView = itemView;
        View viewFindViewById = itemView.findViewById(com.heytap.health.settings.R$id.settings_group_child_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.title = (TextView) viewFindViewById;
        this.subtitle = (TextView) itemView.findViewById(com.heytap.health.settings.R$id.settings_group_child_subtitle);
        this.arrow = (ImageView) itemView.findViewById(com.heytap.health.settings.R$id.settings_group_child_image);
        this.switch = (COUISwitch) itemView.findViewById(com.heytap.health.settings.R$id.settings_group_child_switch);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final ImageView getArrow() {
        return this.arrow;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final View getItemView() {
        return this.itemView;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final TextView getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final COUISwitch getSwitch() {
        return this.switch;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TextView getTitle() {
        return this.title;
    }
}
