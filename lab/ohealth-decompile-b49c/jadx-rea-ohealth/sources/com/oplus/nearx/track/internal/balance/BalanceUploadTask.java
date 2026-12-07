package com.oplus.nearx.track.internal.balance;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.TrackResponse;
import com.oplus.aiunit.vision.f11;
import com.oplus.aiunit.vision.h11;
import com.oplus.aiunit.vision.nia;
import com.oplus.aiunit.vision.nv9;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.ppn;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.common.ntp.NtpHelper;
import com.oplus.nearx.track.internal.remoteconfig.RemoteGlobalConfigManager;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.TrackParseUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p60.a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001\u0013B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/oplus/nearx/track/internal/balance/BalanceUploadTask;", "Ljava/lang/Runnable;", "", "appId", "Lcom/oplus/aiunit/vision/f11;", "balanceEventDao", "Lcom/oplus/aiunit/vision/nv9;", "remoteConfigManager", "Lp60/a;", "balanceUploadRequest", "<init>", "(JLcom/oplus/aiunit/vision/f11;Lcom/oplus/aiunit/vision/nv9;Lp60/a;)V", "", "run", "()V", "c", "Lorg/json/JSONObject;", "bodyJson", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLorg/json/JSONObject;)Z", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "uploadHost", "j", "backUploadHost", "k", "J", "b", "()J", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/f11;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/nv9;", "n", "Lp60/a;", "o", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class BalanceUploadTask implements Runnable {

    /* renamed from: i, reason: from kotlin metadata */
    public String uploadHost;

    /* renamed from: j, reason: from kotlin metadata */
    public String backUploadHost;

    /* renamed from: k, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: l, reason: from kotlin metadata */
    public final f11 balanceEventDao;

    /* renamed from: m, reason: from kotlin metadata */
    public final nv9 remoteConfigManager;

    /* renamed from: n, reason: from kotlin metadata */
    public final a balanceUploadRequest;

    public BalanceUploadTask(long j, @NotNull f11 balanceEventDao, @NotNull nv9 remoteConfigManager, @NotNull a balanceUploadRequest) {
        Intrinsics.checkParameterIsNotNull(balanceEventDao, "balanceEventDao");
        Intrinsics.checkParameterIsNotNull(remoteConfigManager, "remoteConfigManager");
        Intrinsics.checkParameterIsNotNull(balanceUploadRequest, "balanceUploadRequest");
        this.appId = j;
        this.balanceEventDao = balanceEventDao;
        this.remoteConfigManager = remoteConfigManager;
        this.balanceUploadRequest = balanceUploadRequest;
        this.uploadHost = "";
        this.backUploadHost = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(long appId, JSONObject bodyJson) throws JSONException {
        TrackResponse trackResponseH;
        JSONObject jSONObjectH = TrackParseUtil.b.h(appId, this.remoteConfigManager.g());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TtmlNode.TAG_HEAD, jSONObjectH);
        jSONObject.put(TtmlNode.TAG_BODY, bodyJson);
        String str = this.uploadHost;
        if (StringsKt.isBlank(str)) {
            Logger.b(upn.b(), "TrackBalance", "appId=[" + appId + "] globalDomain is not configured, use backUploadHost=" + this.backUploadHost, null, null, 12, null);
            str = this.backUploadHost;
            a aVar = this.balanceUploadRequest;
            String string = jSONObject.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "data.toString()");
            trackResponseH = aVar.h(str, string);
        } else {
            a aVar2 = this.balanceUploadRequest;
            String string2 = jSONObject.toString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "data.toString()");
            TrackResponse trackResponseH2 = aVar2.h(str, string2);
            if (!trackResponseH2.f()) {
                Logger.b(upn.b(), "TrackBalance", "appId[" + appId + "] balance uploadHost=" + this.uploadHost + " request error " + trackResponseH2.getMessage() + ", use backUploadHost=" + this.backUploadHost, null, null, 12, null);
                if (StringsKt.isBlank(this.backUploadHost)) {
                    trackResponseH = trackResponseH2;
                } else {
                    str = this.backUploadHost;
                    a aVar3 = this.balanceUploadRequest;
                    String string3 = jSONObject.toString();
                    Intrinsics.checkExpressionValueIsNotNull(string3, "data.toString()");
                    trackResponseH = aVar3.h(str, string3);
                }
            }
        }
        Logger.b(upn.b(), "TrackBalance", "appId[" + appId + "] balance upload success\t " + bodyJson, null, null, 12, null);
        Logger.b(upn.b(), "TrackBalance", "appId[" + appId + "] balance upload data:\n " + ppn.a.d(jSONObject), null, null, 12, null);
        String str2 = new String(trackResponseH.getBody(), Charsets.UTF_8);
        String str3 = "code=[" + trackResponseH.getCode() + "], msg=[" + trackResponseH.getMessage() + "], body=[" + str2 + "], uploadHost = [" + str + AbstractJsonLexerKt.END_LIST;
        boolean z = false;
        try {
            if (trackResponseH.f()) {
                if (nia.INSTANCE.a(str2).a("code") == 200) {
                    z = true;
                }
            }
        } catch (Exception e) {
            Logger.d(upn.b(), "TrackBalance", upn.c(e), null, null, 12, null);
        }
        Logger.b(upn.b(), "TrackBalance", "appId[" + appId + "] balance data upload success:" + z + "    responseContent:" + str3, null, null, 12, null);
        return z;
    }

    /* renamed from: b, reason: from getter */
    public final long getAppId() {
        return this.appId;
    }

    public final void c() throws JSONException {
        List<BalanceRealtimeCompleteness> list;
        List<BalanceHashCompleteness> list2;
        pf8 pf8Var = pf8.m;
        if (!pf8Var.k()) {
            Logger.b(upn.b(), "TrackBalance", "appId[" + this.appId + "] isCtaOpen(): false", null, null, 12, null);
            return;
        }
        if (!pf8Var.e()) {
            Logger.b(upn.b(), "TrackBalance", "upload: appId[" + this.appId + "] current process isn't upload process", null, null, 12, null);
            return;
        }
        List<BalanceCompleteness> listG = this.balanceEventDao.g();
        List<BalanceRealtimeCompleteness> listD = this.balanceEventDao.d();
        List<BalanceHashCompleteness> listF = this.balanceEventDao.f();
        List<BalanceCompleteness> list3 = listG;
        if ((list3 == null || list3.isEmpty()) && (((list = listD) == null || list.isEmpty()) && ((list2 = listF) == null || list2.isEmpty()))) {
            Logger.d(upn.b(), "TrackBalance", "appId[" + this.appId + "] balance data is null, don't upload", null, null, 12, null);
            return;
        }
        JSONObject jSONObjectD = h11.a.d(listG, listD, listF);
        if (a(this.appId, jSONObjectD)) {
            this.balanceEventDao.e(listG);
            this.balanceEventDao.e(listD);
            this.balanceEventDao.e(listF);
            Logger.b(upn.b(), "TrackBalance", "appId[" + this.appId + "] balance upload&&clear success\t " + jSONObjectD, null, null, 12, null);
            NtpHelper.e.h(new Function2<Long, Integer, Unit>() { // from class: com.oplus.nearx.track.internal.balance.BalanceUploadTask$upload$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
                    invoke(l.longValue(), num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(long j, int i) {
                    TrackApi.INSTANCE.h(this.this$0.getAppId()).v().l(j);
                }
            });
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.uploadHost = this.remoteConfigManager.j();
        this.backUploadHost = RemoteGlobalConfigManager.g.d();
        if (!StringsKt.isBlank(this.uploadHost) || !StringsKt.isBlank(this.backUploadHost)) {
            c();
            return;
        }
        Logger.d(upn.b(), "TrackBalance", "appId[" + this.appId + "] uploadHost and backUploadHost is blank", null, null, 12, null);
    }
}
