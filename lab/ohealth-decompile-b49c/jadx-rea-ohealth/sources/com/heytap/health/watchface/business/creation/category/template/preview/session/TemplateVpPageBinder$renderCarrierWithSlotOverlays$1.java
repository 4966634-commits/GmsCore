package com.heytap.health.watchface.business.creation.category.template.preview.session;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder", f = "TemplateVpPageBinder.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {2466, 2523, 2525}, m = "renderCarrierWithSlotOverlays", n = {TypedValues.AttributesType.S_FRAME, "singleItem", "shadeOrBackplate", "overlayOk", "liveTintGenAtChrome", "generation", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "coverHold", TypedValues.AttributesType.S_FRAME, "singleItem", "shadeOrBackplate", "overlayOk", "liveTintGenAtChrome", "generation", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "coverHold", TypedValues.AttributesType.S_FRAME, "singleItem", "shadeOrBackplate", "overlayOk", "liveTintGenAtChrome", "coverCommitOk", "generation", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "coverHold"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$renderCarrierWithSlotOverlays$1 extends ContinuationImpl {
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
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$renderCarrierWithSlotOverlays$1(TemplateVpPageBinder templateVpPageBinder, Continuation<? super TemplateVpPageBinder$renderCarrierWithSlotOverlays$1> continuation) {
        super(continuation);
        this.this$0 = templateVpPageBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h1(null, 0, this);
    }
}
