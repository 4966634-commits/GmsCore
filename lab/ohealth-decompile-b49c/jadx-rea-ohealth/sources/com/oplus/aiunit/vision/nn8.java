package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/nn8;", "", "Landroid/view/View;", "itemView", "Landroid/view/View$OnClickListener;", "onClick", "<init>", "(Landroid/view/View;Landroid/view/View$OnClickListener;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "d", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "c", "subtitle", "", "J", "lastClickTime", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class nn8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View itemView;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextView title;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TextView subtitle;

    /* renamed from: d, reason: from kotlin metadata */
    public long lastClickTime;

    public nn8(@NotNull View itemView, @NotNull final View.OnClickListener onClick) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.itemView = itemView;
        View viewFindViewById = itemView.findViewById(com.heytap.health.settings.R$id.settings_units_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.title = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(com.heytap.health.settings.R$id.settings_units_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.subtitle = (TextView) viewFindViewById2;
        itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mn8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nn8.b(this.i, onClick, view);
            }
        });
    }

    public static final void b(nn8 nn8Var, View.OnClickListener onClickListener, View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - nn8Var.lastClickTime;
        if (j > 0 && j < 1000) {
            f2b.c("HeightWeightActivity", "DoubleClick");
        } else {
            nn8Var.lastClickTime = jCurrentTimeMillis;
            onClickListener.onClick(view);
        }
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TextView getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TextView getTitle() {
        return this.title;
    }
}
