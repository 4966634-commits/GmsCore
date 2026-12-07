package com.oplus.aiunit.vision;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.net.ICloudHttpClient;
import com.oplus.aiunit.vision.TrackRequest;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/cb3;", "Lcom/heytap/nearx/net/ICloudHttpClient;", "", "appId", "<init>", "(J)V", "Lcom/oplus/aiunit/vision/qv9;", "request", "Lcom/oplus/aiunit/vision/sv9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qv9;)Lcom/oplus/aiunit/vision/sv9;", "b", "J", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class cb3 implements ICloudHttpClient {

    /* renamed from: b, reason: from kotlin metadata */
    public final long appId;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/cb3$a", "Lkotlin/Function0;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements Function0<byte[]> {
        public final /* synthetic */ TrackResponse i;

        public a(TrackResponse trackResponse) {
            this.i = trackResponse;
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public byte[] invoke() {
            return this.i.getBody();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/cb3$b", "Lkotlin/Function0;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/Long;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements Function0<Long> {
        public final /* synthetic */ TrackResponse i;

        public b(TrackResponse trackResponse) {
            this.i = trackResponse;
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long invoke() {
            return Long.valueOf(this.i.getContentLength());
        }
    }

    public cb3(long j) {
        this.appId = j;
    }

    @Override // com.heytap.nearx.net.ICloudHttpClient
    @NotNull
    public sv9 a(@NotNull qv9 request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        orc orcVar = orc.b;
        long j = this.appId;
        TrackRequest.a aVarF = new TrackRequest.a().f(ShareTarget.METHOD_GET);
        for (Map.Entry<String, Object> entry : request.b().entrySet()) {
            aVarF.a(entry.getKey(), entry.getValue().toString());
        }
        for (Map.Entry<String, String> entry2 : request.c().entrySet()) {
            aVarF.b(entry2.getKey(), entry2.getValue());
        }
        aVarF.c(request.d());
        TrackResponse trackResponseA = orcVar.a(j, aVarF.e(request.getUrl())).a();
        Logger.b(upn.b(), "CloudHttpClient", "body=[" + trackResponseA.getBody() + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        return new sv9(trackResponseA.getCode(), trackResponseA.getMessage(), trackResponseA.d(), new a(trackResponseA), new b(trackResponseA), new LinkedHashMap());
    }
}
