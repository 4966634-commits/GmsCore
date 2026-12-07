package com.heytap.health.watchface.business.creation.category.template.editor.video.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.util.SdkStrokeMaskVideoCropper", f = "SdkStrokeMaskVideoCropper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {58}, m = "cropToSourceSize", n = {"context", "maskUri", "outputFile", "uri", "sourceWidth", "sourceHeight", "fps", "sdkWidth", "sdkHeight", "widthDiff", "heightDiff"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
/* loaded from: classes2.dex */
public final class SdkStrokeMaskVideoCropper$cropToSourceSize$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SdkStrokeMaskVideoCropper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SdkStrokeMaskVideoCropper$cropToSourceSize$1(SdkStrokeMaskVideoCropper sdkStrokeMaskVideoCropper, Continuation<? super SdkStrokeMaskVideoCropper$cropToSourceSize$1> continuation) {
        super(continuation);
        this.this$0 = sdkStrokeMaskVideoCropper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(null, null, null, 0, 0, 0, this);
    }
}
