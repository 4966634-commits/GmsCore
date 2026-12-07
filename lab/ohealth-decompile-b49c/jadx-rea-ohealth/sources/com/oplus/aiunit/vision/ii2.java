package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/ii2;", "Lcom/oplus/aiunit/vision/ss8;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ii2 extends ss8 {
    public static final void s(View view) {
        u1.c().a("/cervicalVertebra/CervicalVertebraMobilityIntroActivity").navigation();
    }

    public static final void t(View view) {
        u1.c().a("/cervicalVertebra/CervicalVertebraMobilityHistoryActivity").navigation();
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.cervical_vertebra.R$layout.health_cs_layout_activity_card;
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.layout_card).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ii2.s(view);
            }
        });
        cardView.findViewById(com.heytap.health.cervical_vertebra.R$id.view_to_history).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ii2.t(view);
            }
        });
    }
}
