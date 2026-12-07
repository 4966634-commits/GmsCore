package p60;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.TrackRequest;
import com.oplus.aiunit.vision.TrackResponse;
import com.oplus.aiunit.vision.b52;
import com.oplus.aiunit.vision.jpl;
import com.oplus.aiunit.vision.nf1;
import com.oplus.aiunit.vision.orc;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.PhoneMsgUtil;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lp60/c;", "Lcom/oplus/aiunit/vision/nf1;", "", "appId", "<init>", "(J)V", "", "uploadHost", DataCollection.CONTENT, "Lcom/oplus/aiunit/vision/ern;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/ern;", "", "paramMap", "", TtmlNode.TAG_BODY, "appSecret", "f", "(Ljava/util/Map;[BLjava/lang/String;)Ljava/lang/String;", "iv", "g", "(JLjava/lang/String;)Ljava/util/Map;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class c extends nf1 {
    public c(long j) {
        super(j);
    }

    @Nullable
    public String f(@NotNull Map<String, String> paramMap, @Nullable byte[] body, @NotNull String appSecret) {
        byte[] bArrA;
        Intrinsics.checkParameterIsNotNull(paramMap, "paramMap");
        Intrinsics.checkParameterIsNotNull(appSecret, "appSecret");
        String strE = e(paramMap);
        if (strE == null) {
            Intrinsics.throwNpe();
        }
        Charset charset = Charsets.UTF_8;
        if (strE == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = strE.getBytes(charset);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        if (body == null) {
            body = new byte[0];
        }
        byte[] bArrA2 = b52.a(bytes, body);
        if (bArrA2 != null) {
            byte[] bytes2 = appSecret.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
            bArrA = b52.a(bArrA2, bytes2);
        } else {
            bArrA = null;
        }
        if (bArrA == null) {
            Intrinsics.throwNpe();
        }
        return jpl.g(bArrA);
    }

    @NotNull
    public Map<String, String> g(long appId, @NotNull String iv) {
        Intrinsics.checkParameterIsNotNull(iv, "iv");
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(new byte[20]);
        String strC = c();
        String strValueOf = String.valueOf(secureRandom.nextInt(10000) + 1000);
        String strValueOf2 = String.valueOf(System.currentTimeMillis() / 1000);
        HashMap map = new HashMap();
        if (strC.length() > 0) {
            map.put("app_key", strC);
        }
        String strW = PhoneMsgUtil.t.w();
        if (strW.length() > 0) {
            map.put("brand", strW);
        }
        if (iv.length() > 0) {
            map.put("iv", iv);
        }
        if (strValueOf.length() > 0) {
            map.put("nonce", strValueOf);
        }
        map.put("timestamp", strValueOf2);
        map.put("sdk_version", String.valueOf(30421));
        return map;
    }

    @NotNull
    public TrackResponse h(@NotNull String uploadHost, @NotNull String content) {
        Intrinsics.checkParameterIsNotNull(uploadHost, "uploadHost");
        Intrinsics.checkParameterIsNotNull(content, "content");
        Pair<byte[], String> pairA = a(jpl.b(content), d());
        Map<String, String> mapG = g(getAppId(), pairA.getSecond());
        String strF = f(mapG, pairA.getFirst(), d());
        if (strF == null) {
            strF = "";
        }
        HashMap map = new HashMap();
        map.putAll(mapG);
        map.put("sign", strF);
        Logger.b(upn.b(), "TrackUpload", "TrackUploadRequest sendRequest appId[" + getAppId() + "] sign[" + strF + "] newParams=[" + map + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        return orc.b.a(getAppId(), TrackRequest.a.h(new TrackRequest.a().b("Content-Encoding", "gzip").b(FileSyncModel.ContentTypeHeader, "text/json; charset=UTF-8").c(map).d(pairA.getFirst()).i(strF), 0, 0, 0, 7, null).e(uploadHost + "/v3_1/" + pf8.m.j() + '/' + getAppId())).a();
    }
}
