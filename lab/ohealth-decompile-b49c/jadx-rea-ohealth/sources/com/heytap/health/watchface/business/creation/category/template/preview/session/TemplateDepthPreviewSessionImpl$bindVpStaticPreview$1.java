package com.heytap.health.watchface.business.creation.category.template.preview.session;

import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateDepthPreviewSessionImpl", f = "TemplateDepthPreviewSessionImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {442}, m = "bindVpStaticPreview", n = {"template", "background", DownloadService.KEY_FOREGROUND, "windowRestoreKey", "cutoutColorHex", "windowAlreadyRestoredForKey", "backgroundPlate", TtmlNode.ATTR_TTS_ORIGIN, "layers", "dofOnly", "hostWidth", "hostHeight", "generation"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
public final class TemplateDepthPreviewSessionImpl$bindVpStaticPreview$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateDepthPreviewSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDepthPreviewSessionImpl$bindVpStaticPreview$1(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl, Continuation<? super TemplateDepthPreviewSessionImpl$bindVpStaticPreview$1> continuation) {
        super(continuation);
        this.this$0 = templateDepthPreviewSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.C0(null, null, null, null, false, null, 0, 0, null, null, this);
    }
}
