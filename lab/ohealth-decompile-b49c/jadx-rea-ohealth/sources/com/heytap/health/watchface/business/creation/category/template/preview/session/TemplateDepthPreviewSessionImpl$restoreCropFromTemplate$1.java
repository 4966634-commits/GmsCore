package com.heytap.health.watchface.business.creation.category.template.preview.session;

import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateDepthPreviewSessionImpl", f = "TemplateDepthPreviewSessionImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {ScreenMirrorSportProto.DataType.DETAIL_MAX_STROKES_PER_MINUTE_VALUE, ScreenMirrorSportProto.DataType.DETAIL_AVG_ROTATIONS_PER_MINUTE_VALUE}, m = "restoreCropFromTemplate", n = {"template", "windowRestoreKey", "windowAlreadyRestoredForKey", "hostWidth", "hostHeight", "template", "windowRestoreKey", "windowAlreadyRestoredForKey", "hostWidth", "hostHeight"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateDepthPreviewSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$1(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl, Continuation<? super TemplateDepthPreviewSessionImpl$restoreCropFromTemplate$1> continuation) {
        super(continuation);
        this.this$0 = templateDepthPreviewSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.t0(null, 0, 0, null, null, this);
    }
}
