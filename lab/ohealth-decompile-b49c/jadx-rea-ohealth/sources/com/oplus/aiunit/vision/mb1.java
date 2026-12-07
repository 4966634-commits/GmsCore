package com.oplus.aiunit.vision;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u001d\b\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/mb1;", "", "Lkotlin/Function1;", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "", "block", "<init>", "(Lkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Lcom/oplus/aiunit/vision/e68;", "Lcom/oplus/aiunit/vision/nsa;", "Lcom/oplus/aiunit/vision/njo;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class mb1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<ConstraintLayout.LayoutParams, Unit> block;

    public /* synthetic */ mb1(Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1);
    }

    @NotNull
    public final Function1<ConstraintLayout.LayoutParams, Unit> a() {
        return this.block;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mb1(Function1<? super ConstraintLayout.LayoutParams, Unit> function1) {
        this.block = function1;
    }
}
