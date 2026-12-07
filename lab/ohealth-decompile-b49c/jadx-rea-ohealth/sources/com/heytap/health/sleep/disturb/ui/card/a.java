package com.heytap.health.sleep.disturb.ui.card;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/card/a;", "Lcom/heytap/health/base/view/recyclercard/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "n", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisturbBaseCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisturbBaseCard.kt\ncom/heytap/health/sleep/disturb/ui/card/DisturbBaseCard\n+ 2 CommonUtil.kt\ncom/heytap/health/healthbase/util/CommonUtilKt\n*L\n1#1,30:1\n15#2,4:31\n*S KotlinDebug\n*F\n+ 1 DisturbBaseCard.kt\ncom/heytap/health/sleep/disturb/ui/card/DisturbBaseCard\n*L\n24#1:31,4\n*E\n"})
/* loaded from: classes11.dex */
public abstract class a extends com.heytap.health.base.view.recyclercard.a {
    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        if (ArraysKt.filterNotNull(new Object[]{context, cardView}).size() == 2) {
            Intrinsics.checkNotNull(context);
            Intrinsics.checkNotNull(cardView);
            n(context, cardView);
        }
    }

    public abstract void n(@NotNull Context context, @NotNull View cardView);
}
