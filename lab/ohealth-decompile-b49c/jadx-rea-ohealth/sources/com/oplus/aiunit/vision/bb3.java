package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.session.MediaSessionService;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.common.content.ContextManager;
import com.oplus.nearx.track.internal.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.Interceptor;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/bb3;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "", "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "b", "()Ljava/lang/String;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class bb3 implements Interceptor {
    public final void a(@NotNull String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        Logger.b(upn.b(), "GatewayUpdate", "gateway exists update, result=[" + value + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        Iterator it = StringsKt.split$default((CharSequence) value, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt.split$default((CharSequence) it.next(), new String[]{":"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 2) {
                String str = (String) CollectionsKt.first(listSplit$default);
                Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(1));
                int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "compass_", false, 2, (Object) null)) {
                    try {
                        Long[] lArrD = ContextManager.b.d();
                        if (lArrD != null) {
                            for (Long l : lArrD) {
                                TrackApi.INSTANCE.h(l.longValue()).getRemoteConfigManager().u(str, iIntValue);
                            }
                        }
                    } catch (Throwable th) {
                        Logger.d(upn.b(), "CloudCtrlUpdateInterceptor", "Throwable error=[" + th + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                    }
                } else {
                    TrackApi trackApiI = TrackApi.INSTANCE.i();
                    if (trackApiI != null) {
                        nx9 nx9VarY = trackApiI.y();
                        if (nx9VarY == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.upload.TrackUploadManager");
                        }
                        yrn yrnVar = (yrn) nx9VarY;
                        long jNextLong = Random.INSTANCE.nextLong(0L, MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS);
                        if (Intrinsics.areEqual(str, "50351")) {
                            yrnVar.getWorker().c(50351, jNextLong, str, iIntValue);
                        } else {
                            yrnVar.getWorker().c(1281, jNextLong, str, iIntValue);
                        }
                    } else {
                        Logger.r(upn.b(), "CloudCtrlUpdateInterceptor", "trackApi for app is null", null, null, 12, null);
                    }
                }
            }
        }
    }

    public final String b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long[] lArrD = ContextManager.b.d();
        if (lArrD != null) {
            for (Long l : lArrD) {
                long jLongValue = l.longValue();
                Iterator<T> it = TrackApi.INSTANCE.h(jLongValue).getRemoteConfigManager().k().iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    Logger.b(upn.b(), "CloudCtrlUpdateInterceptor", "appId=[" + jLongValue + "] productVersion=" + pair, null, null, 12, null);
                    linkedHashMap.put(pair.getFirst(), String.valueOf(((Number) pair.getSecond()).intValue()));
                }
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(((String) entry.getKey()) + AbstractJsonLexerKt.COLON + ((String) entry.getValue()));
        }
        return CollectionsKt.joinToString$default(arrayList, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkParameterIsNotNull(chain, "chain");
        Response responseProceed = chain.proceed(chain.request().newBuilder().header("TAP-APP-CONF-VER", b()).build());
        String value = responseProceed.header("TAP-APP-CONF-VER");
        if (value != null) {
            Intrinsics.checkExpressionValueIsNotNull(value, "value");
            a(value);
        }
        Intrinsics.checkExpressionValueIsNotNull(responseProceed, "chain.proceed(request).a…          }\n            }");
        return responseProceed;
    }
}
