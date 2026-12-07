package com.oplus.nearx.track.internal.upload;

import androidx.annotation.VisibleForTesting;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.TrackResponse;
import com.oplus.aiunit.vision.nia;
import com.oplus.aiunit.vision.nv9;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.ppn;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.balance.BalanceEvent;
import com.oplus.nearx.track.internal.balance.TrackBalanceManager;
import com.oplus.nearx.track.internal.common.ntp.NtpHelper;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.TrackParseUtil;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p60.c;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001\u0010B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/oplus/nearx/track/internal/upload/TrackUploadWithTrackBeanTask;", "", "", "appId", "", "uploadHost", "backupHost", "Lcom/oplus/nearx/track/internal/record/TrackBean;", "trackBean", "Lcom/oplus/aiunit/vision/nv9;", "remoteConfigManager", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/oplus/nearx/track/internal/record/TrackBean;Lcom/oplus/aiunit/vision/nv9;)V", "", "d", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "g", "postTime", "Lorg/json/JSONArray;", "c", "(JLcom/oplus/nearx/track/internal/record/TrackBean;)Lorg/json/JSONArray;", "trackData", "Lorg/json/JSONObject;", "b", "(Ljava/lang/String;J)Lorg/json/JSONObject;", "dataBean", "f", "(Lcom/oplus/nearx/track/internal/record/TrackBean;)V", "", "e", "(Lcom/oplus/nearx/track/internal/record/TrackBean;)Z", "Lcom/oplus/nearx/track/internal/balance/TrackBalanceManager;", "Lcom/oplus/nearx/track/internal/balance/TrackBalanceManager;", "balanceManager", "", "I", "uploadTryCount", "Lp60/c;", "Lp60/c;", "trackUploadRequest", "J", "Ljava/lang/String;", "Lcom/oplus/nearx/track/internal/record/TrackBean;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/nv9;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackUploadWithTrackBeanTask {

    /* renamed from: a, reason: from kotlin metadata */
    public final TrackBalanceManager balanceManager;

    /* renamed from: b, reason: from kotlin metadata */
    public int uploadTryCount;

    /* renamed from: c, reason: from kotlin metadata */
    public final c trackUploadRequest;

    /* renamed from: d, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: e, reason: from kotlin metadata */
    public final String uploadHost;

    /* renamed from: f, reason: from kotlin metadata */
    public final String backupHost;

    /* renamed from: g, reason: from kotlin metadata */
    public final TrackBean trackBean;

    /* renamed from: h, reason: from kotlin metadata */
    public final nv9 remoteConfigManager;

    public TrackUploadWithTrackBeanTask(long j, @NotNull String uploadHost, @NotNull String backupHost, @NotNull TrackBean trackBean, @NotNull nv9 remoteConfigManager) {
        Intrinsics.checkParameterIsNotNull(uploadHost, "uploadHost");
        Intrinsics.checkParameterIsNotNull(backupHost, "backupHost");
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        Intrinsics.checkParameterIsNotNull(remoteConfigManager, "remoteConfigManager");
        this.appId = j;
        this.uploadHost = uploadHost;
        this.backupHost = backupHost;
        this.trackBean = trackBean;
        this.remoteConfigManager = remoteConfigManager;
        this.balanceManager = TrackApi.INSTANCE.h(j).v();
        this.trackUploadRequest = new c(j);
    }

    @VisibleForTesting(otherwise = 2)
    public final void a() {
        pf8 pf8Var = pf8.m;
        if (pf8Var.a().b() == null) {
            pf8Var.a().c();
        }
    }

    @VisibleForTesting(otherwise = 2)
    @Nullable
    public final JSONObject b(@NotNull String trackData, long postTime) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(trackData, "trackData");
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(trackData);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TtmlNode.TAG_HEAD);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TtmlNode.TAG_BODY);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                TrackParseUtil.b.d(this.appId, jSONObjectOptJSONObject, postTime, jSONObjectOptJSONObject2.optLong("head_switch"));
            }
            Logger.b(upn.b(), "TrackUpload", "appId=[" + this.appId + "], dataType=[" + this.trackBean.getData_type() + "] dataJson=" + ppn.a.d(jSONObject), null, null, 12, null);
            objM4889constructorimpl = Result.m4889constructorimpl(jSONObject);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.d(upn.b(), "TrackUploadWithTrackBeanTask", upn.c(thM4892exceptionOrNullimpl), null, null, 12, null);
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (JSONObject) objM4889constructorimpl;
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final JSONArray c(long postTime, @NotNull TrackBean trackBean) {
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        JSONArray jSONArray = new JSONArray();
        String string = TrackParseUtil.b.c(trackBean, this.appId).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "TrackParseUtil.buildTrac…ckBean, appId).toString()");
        try {
            JSONObject jSONObjectB = b(string, postTime);
            if (jSONObjectB != null) {
                jSONArray.put(jSONObjectB);
                return jSONArray;
            }
        } catch (Exception e) {
            Logger.d(upn.b(), "TrackUploadWithTrackBeanTask", upn.c(e), null, null, 12, null);
        }
        return jSONArray;
    }

    public final void d() {
        if (!this.remoteConfigManager.r()) {
            Logger.b(upn.b(), "TrackUploadWithTrackBeanTask", "appId[" + this.appId + "] dataType[" + this.trackBean.getData_type() + "] enableUploadTrack is false", null, null, 12, null);
            return;
        }
        if (!StringsKt.isBlank(this.uploadHost) || !StringsKt.isBlank(this.backupHost)) {
            a();
            g();
            return;
        }
        Logger.d(upn.b(), "TrackUpload", "appId[" + this.appId + "] dataType[" + this.trackBean.getData_type() + "] uploadHost&&backupHost is null or blank", null, null, 12, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(1:4)(8:6|(1:10)|11|22|12|(3:14|15|(1:17))|20|21)|5|11|22|12|(0)|20|21) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0084, code lost:
    
        com.oplus.nearx.track.internal.utils.Logger.d(com.oplus.aiunit.vision.upn.b(), "TrackUploadWithTrackBeanTask", com.oplus.aiunit.vision.upn.c(r0), null, null, 12, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0071 A[Catch: Exception -> 0x0083, TRY_LEAVE, TryCatch #0 {Exception -> 0x0083, blocks: (B:12:0x006b, B:14:0x0071), top: B:22:0x006b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(TrackBean trackBean) {
        TrackResponse trackResponseH;
        TrackResponse trackResponseH2;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        NtpHelper.e.h(new Function2<Long, Integer, Unit>() { // from class: com.oplus.nearx.track.internal.upload.TrackUploadWithTrackBeanTask$sendUploadRequest$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
                invoke(l.longValue(), num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j, int i) {
                longRef.element = j;
            }
        });
        JSONArray jSONArrayC = c(longRef.element, trackBean);
        String str = this.uploadHost;
        if (!StringsKt.isBlank(str)) {
            c cVar = this.trackUploadRequest;
            String string = jSONArrayC.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "packData.toString()");
            trackResponseH = cVar.h(str, string);
            if (!trackResponseH.f() && !StringsKt.isBlank(this.backupHost)) {
                str = this.backupHost;
                c cVar2 = this.trackUploadRequest;
                String string2 = jSONArrayC.toString();
                Intrinsics.checkExpressionValueIsNotNull(string2, "packData.toString()");
                trackResponseH2 = cVar2.h(str, string2);
            }
            String str2 = new String(trackResponseH.getBody(), Charsets.UTF_8);
            boolean z = false;
            if (trackResponseH.f()) {
                if (nia.INSTANCE.a(str2).a("code") == 200) {
                    z = true;
                }
            }
            Logger.l(upn.b(), "TrackUpload", "appId=[" + this.appId + "], trackBean=[" + trackBean + "], result=[code:" + trackResponseH.getCode() + ", msg:\"" + trackResponseH.getMessage() + "\"] uploadHost=[" + str + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            return z;
        }
        str = this.backupHost;
        c cVar3 = this.trackUploadRequest;
        String string3 = jSONArrayC.toString();
        Intrinsics.checkExpressionValueIsNotNull(string3, "packData.toString()");
        trackResponseH2 = cVar3.h(str, string3);
        trackResponseH = trackResponseH2;
        String str22 = new String(trackResponseH.getBody(), Charsets.UTF_8);
        boolean z2 = false;
        if (trackResponseH.f()) {
        }
        Logger.l(upn.b(), "TrackUpload", "appId=[" + this.appId + "], trackBean=[" + trackBean + "], result=[code:" + trackResponseH.getCode() + ", msg:\"" + trackResponseH.getMessage() + "\"] uploadHost=[" + str + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        return z2;
    }

    public final void f(TrackBean dataBean) {
        if (this.remoteConfigManager.b()) {
            BalanceEvent balanceEventD = BalanceEvent.INSTANCE.d();
            balanceEventD.h(this.trackBean.getUpload_type());
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(dataBean.getEvent_time()));
            balanceEventD.g(arrayList);
            this.balanceManager.i(balanceEventD);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void g() {
        this.uploadTryCount = 0;
        while (this.uploadTryCount < 3) {
            if (e(this.trackBean)) {
                f(this.trackBean);
                this.uploadTryCount = 0;
                return;
            }
            this.uploadTryCount++;
            Logger.b(upn.b(), "TrackUpload", "appId[" + this.appId + "] uploadTryCount[" + this.uploadTryCount + "] upload fail, and go on to upload", null, null, 12, null);
        }
    }
}
