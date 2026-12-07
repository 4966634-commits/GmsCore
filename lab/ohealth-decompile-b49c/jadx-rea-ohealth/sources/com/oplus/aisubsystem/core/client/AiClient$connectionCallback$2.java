package com.oplus.aisubsystem.core.client;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aisubsystem.sdk.common.utils.SDKLog;
import com.oplus.aiunit.vision.jx3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0007\n\u0002\b\u0004*\u0001\u0000\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"com/oplus/aisubsystem/core/client/AiClient$connectionCallback$2$a", "invoke", "()Lcom/oplus/aisubsystem/core/client/AiClient$connectionCallback$2$a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes11.dex */
final class AiClient$connectionCallback$2 extends Lambda implements Function0<a> {
    final /* synthetic */ AiClient this$0;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"com/oplus/aisubsystem/core/client/AiClient$connectionCallback$2$a", "Lcom/oplus/aiunit/vision/jx3;", "", "b", "()V", "", NotificationCompat.CATEGORY_ERROR, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "onServiceDisconnect", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a implements jx3 {
        public a(AiClient aiClient) {
        }

        @Override // com.oplus.aiunit.vision.jx3
        public void a(int err) {
            SDKLog.i("AiClient", "onServiceConnectFailed: err = " + err);
            AiClient.d(null).set(false);
            AiClient.e(null).set(false);
            synchronized (AiClient.c(null)) {
                AiClient.c(null).countDown();
                Unit unit = Unit.INSTANCE;
            }
            AiClient.a(null);
        }

        @Override // com.oplus.aiunit.vision.jx3
        public void b() {
            SDKLog.b("AiClient", "onServiceConnect");
            AiClient.d(null).set(true);
            synchronized (AiClient.c(null)) {
                AiClient.c(null).countDown();
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // com.oplus.aiunit.vision.jx3
        public void onServiceDisconnect() {
            SDKLog.b("AiClient", "onServiceDisconnect");
            AiClient.d(null).set(false);
            AiClient.e(null).set(false);
            synchronized (AiClient.c(null)) {
                AiClient.c(null).countDown();
                Unit unit = Unit.INSTANCE;
            }
            AiClient.a(null);
        }
    }

    public AiClient$connectionCallback$2(AiClient aiClient) {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final a invoke() {
        return new a(null);
    }
}
