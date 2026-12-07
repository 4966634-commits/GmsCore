package com.oplus.aisubsystem.core.client;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/oplus/aisubsystem/core/client/AiClient$clientCallback$2$1", "invoke", "()Lcom/oplus/aisubsystem/core/client/AiClient$clientCallback$2$1;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
final class AiClient$clientCallback$2 extends Lambda implements Function0<AnonymousClass1> {
    final /* synthetic */ AiClient this$0;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"com/oplus/aisubsystem/core/client/AiClient$clientCallback$2$1", "Lcom/oplus/aisubsystem/core/client/AiClientCallback;", "onDestroy", "", "onFailure", NotificationCompat.CATEGORY_ERROR, "", NotificationCompat.CATEGORY_MESSAGE, "", "onStart", "onStop", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiClient.kt\ncom/oplus/aisubsystem/core/client/AiClient$clientCallback$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,898:1\n1855#2,2:899\n1855#2,2:901\n1855#2,2:903\n1855#2,2:907\n215#3,2:905\n*S KotlinDebug\n*F\n+ 1 AiClient.kt\ncom/oplus/aisubsystem/core/client/AiClient$clientCallback$2$1\n*L\n119#1:899,2\n129#1:901,2\n139#1:903,2\n162#1:907,2\n154#1:905,2\n*E\n"})
    /* renamed from: com.oplus.aisubsystem.core.client.AiClient$clientCallback$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends AiClientCallback {
        final /* synthetic */ AiClient this$0;

        public AnonymousClass1(AiClient aiClient, String str) {
            super(str);
        }

        @Override // com.oplus.aisubsystem.core.client.AiClientCallback
        public void onDestroy() {
            AiClient.e(null).set(false);
            throw null;
        }

        @Override // com.oplus.aisubsystem.core.client.AiClientCallback
        public void onFailure(int err, @Nullable String msg) {
            AiClient.e(null).set(false);
            throw null;
        }

        @Override // com.oplus.aisubsystem.core.client.AiClientCallback
        public void onStart() {
            AiClient.e(null).set(true);
            throw null;
        }

        @Override // com.oplus.aisubsystem.core.client.AiClientCallback
        public void onStop() {
            AiClient.e(null).set(false);
            throw null;
        }
    }

    public AiClient$clientCallback$2(AiClient aiClient) {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final AnonymousClass1 invoke() {
        throw null;
    }
}
