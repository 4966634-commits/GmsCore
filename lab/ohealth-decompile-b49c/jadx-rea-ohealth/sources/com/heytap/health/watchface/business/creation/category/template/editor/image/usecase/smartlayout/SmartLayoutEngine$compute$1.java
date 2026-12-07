package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.SmartLayoutEngine", f = "SmartLayoutEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {65}, m = "compute", n = {"bitmap", DBTableConstants.BreathRateTable.CONFIG, "bgMaskOpaqueBounds", "timeRect", "validTimeRect", "blankResult", "contourBounds", "containerWidth", "containerHeight", "imageWidth", "imageHeight", "hasBgMask", "runBlank"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "F$0", "F$1", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes2.dex */
public final class SmartLayoutEngine$compute$1 extends ContinuationImpl {
    float F$0;
    float F$1;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SmartLayoutEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartLayoutEngine$compute$1(SmartLayoutEngine smartLayoutEngine, Continuation<? super SmartLayoutEngine$compute$1> continuation) {
        super(continuation);
        this.this$0 = smartLayoutEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, 0.0f, 0.0f, null, null, null, this);
    }
}
