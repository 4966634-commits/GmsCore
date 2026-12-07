package com.oplus.aiunit.vision;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/nsa;", "Lcom/oplus/aiunit/vision/mb1;", "", "layoutId", "Lkotlin/Function1;", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "", "block", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "b", "I", "()I", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class nsa extends mb1 {

    /* renamed from: b, reason: from kotlin metadata */
    public final int layoutId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nsa(int i, @NotNull Function1<? super ConstraintLayout.LayoutParams, Unit> block) {
        super(block, null);
        Intrinsics.checkNotNullParameter(block, "block");
        this.layoutId = i;
    }

    /* renamed from: b, reason: from getter */
    public final int getLayoutId() {
        return this.layoutId;
    }
}
