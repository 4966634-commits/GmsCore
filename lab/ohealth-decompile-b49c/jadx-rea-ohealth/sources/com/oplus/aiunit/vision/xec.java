package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.xea;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/xec;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/f1b;", "Lcom/oplus/aiunit/vision/g1b;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class xec implements xea<LogGetParam, LogGetResult> {
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    public Object a(@NotNull xea.a<LogGetParam, LogGetResult> aVar, @NotNull Continuation<? super LogGetResult> continuation) throws Throwable {
        LogGetParam logGetParam = (LogGetParam) aVar.request();
        if (logGetParam.f().isEmpty()) {
            return new LogGetResult(logGetParam.getFbOption().getFid());
        }
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        Integer numBoxInt = currentConnectId != null ? Boxing.boxInt(currentConnectId.hashCode()) : null;
        File file = new File(jf8.a().getCacheDir(), "device_health_log@" + numBoxInt + "@" + bm.a().getSsoid().hashCode() + ".zip");
        file.deleteOnExit();
        hp7.z(logGetParam.f(), file.getAbsolutePath());
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        ll7.b(file, contextA, "Download/deviceLogs", null, 4, null);
        file.deleteOnExit();
        return new LogGetResult("Download/deviceLogs/" + file.getName());
    }
}
