package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.cervical_vertebra.viewmodel.HandsetStateViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/gj2;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "handsetStateVM", "<init>", "(Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", TtmlNode.TAG_P, "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class gj2 extends ss8 {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final HandsetStateViewModel handsetStateVM;

    public gj2(@NotNull HandsetStateViewModel handsetStateVM) {
        Intrinsics.checkNotNullParameter(handsetStateVM, "handsetStateVM");
        this.handsetStateVM = handsetStateVM;
    }

    public static final void r(gj2 gj2Var, Context context, View view) {
        HandsetStateViewModel handsetStateViewModel = gj2Var.handsetStateVM;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        handsetStateViewModel.F((Activity) context, 4);
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.cervical_vertebra.R$layout.health_cs_layout_go_exercise_card;
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull final Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.bt_go_exercise).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gj2.r(this.i, context, view);
            }
        });
    }
}
