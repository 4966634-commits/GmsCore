package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.oplus.nearx.track.internal.utils.Logger;
import java.net.URL;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/tb1;", "Lcom/oplus/aiunit/vision/sx9;", "", "appId", "Lcom/oplus/aiunit/vision/drn;", "trackRequest", "<init>", "(JLcom/oplus/aiunit/vision/drn;)V", "Ljava/net/URL;", "b", "()Ljava/net/URL;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "getAppId", "()J", "Lcom/oplus/aiunit/vision/drn;", "c", "()Lcom/oplus/aiunit/vision/drn;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public abstract class tb1 implements sx9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TrackRequest trackRequest;

    public tb1(long j, @NotNull TrackRequest trackRequest) {
        Intrinsics.checkParameterIsNotNull(trackRequest, "trackRequest");
        this.appId = j;
        this.trackRequest = trackRequest;
    }

    @NotNull
    public final URL b() {
        String url = this.trackRequest.getUrl();
        String str = StringsKt.contains$default((CharSequence) url, (CharSequence) "?", false, 2, (Object) null) ? SmartXAxisRenderer.STR : "?";
        for (Map.Entry<String, String> entry : this.trackRequest.d().entrySet()) {
            url = url + str + entry.getKey() + '=' + entry.getValue();
            str = SmartXAxisRenderer.STR;
        }
        URL url2 = new URL(url);
        Logger.b(upn.b(), "TrackUpload", "sendRequest url=[" + url2 + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        return url2;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TrackRequest getTrackRequest() {
        return this.trackRequest;
    }
}
