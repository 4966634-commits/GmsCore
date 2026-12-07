package com.heytap.health.connect.rawapi.util;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.connect.rawapi.IResult;
import com.oplus.aiunit.vision.s4c;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/s4c$b;", "Lcom/heytap/health/connect/rawapi/IResult;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/s4c$b;)Lcom/heytap/health/connect/rawapi/IResult;", "lib_heytapconnect_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class IResultExtKt {
    @Nullable
    public static final IResult a(@Nullable final s4c.b bVar) {
        if (bVar == null) {
            return null;
        }
        return new IResult.Stub() { // from class: com.heytap.health.connect.rawapi.util.IResultExtKt$toIResult$1
            @Override // com.heytap.health.connect.rawapi.IResult
            public void onResult(boolean success, String reason, Bundle inExtra) {
                bVar.a(success, 0);
            }
        };
    }
}
