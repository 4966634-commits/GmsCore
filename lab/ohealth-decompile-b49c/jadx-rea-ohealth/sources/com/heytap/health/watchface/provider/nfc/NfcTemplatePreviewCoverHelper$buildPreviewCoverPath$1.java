package com.heytap.health.watchface.provider.nfc;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.provider.nfc.NfcTemplatePreviewCoverHelper", f = "NfcTemplatePreviewCoverHelper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {49}, m = "buildPreviewCoverPath", n = {"context", "template", "state", "scopedRoot", "packageName", "templateTempDirPath", "templateRootDirPath", "outputPath", "deviceInfo", "firstFrame", "screenWidth", "screenHeight"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class NfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NfcTemplatePreviewCoverHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1(NfcTemplatePreviewCoverHelper nfcTemplatePreviewCoverHelper, Continuation<? super NfcTemplatePreviewCoverHelper$buildPreviewCoverPath$1> continuation) {
        super(continuation);
        this.this$0 = nfcTemplatePreviewCoverHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, null, null, null, null, null, null, 0, 0, this);
    }
}
