package com.oplus.aisubsystem.core.client;

import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IInferenceCallback;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/oplus/aisubsystem/core/client/AiClient$inferenceCallback$2$1", "invoke", "()Lcom/oplus/aisubsystem/core/client/AiClient$inferenceCallback$2$1;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
final class AiClient$inferenceCallback$2 extends Lambda implements Function0<AnonymousClass1> {
    final /* synthetic */ AiClient this$0;

    public AiClient$inferenceCallback$2(AiClient aiClient) {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.aisubsystem.core.client.AiClient$inferenceCallback$2$1] */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final AnonymousClass1 invoke() {
        return new IInferenceCallback.Stub(null) { // from class: com.oplus.aisubsystem.core.client.AiClient$inferenceCallback$2.1
            final /* synthetic */ AiClient this$0;

            @Override // com.oplus.aiunit.core.callback.IInferenceCallback
            public void onInferenceCallback(@Nullable FramePackage framePackage) {
                throw null;
            }
        };
    }
}
