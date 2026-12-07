package com.oplus.nearx.track.internal.upload;

import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.TrackResponse;
import com.oplus.aiunit.vision.mpn;
import com.oplus.aiunit.vision.mx9;
import com.oplus.aiunit.vision.nia;
import com.oplus.aiunit.vision.nv9;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.ppn;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.y;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.balance.BalanceEvent;
import com.oplus.nearx.track.internal.balance.TrackBalanceManager;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.ntp.NtpHelper;
import com.oplus.nearx.track.internal.remoteconfig.RemoteGlobalConfigManager;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.TrackParseUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p60.c;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001.B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0013\u0010\u0011J%\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0002H\u0001¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\u00020(2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b)\u0010*J%\u0010+\u001a\u00020\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u00020(2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b-\u0010*R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00104R\u0016\u00107\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00106R\u001c\u0010:\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u0016088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00106R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00106R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010@R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010A¨\u0006B"}, d2 = {"Lcom/oplus/nearx/track/internal/upload/TrackUploadTask;", "", "", "appId", "", "uploadType", "dataType", "Lcom/oplus/nearx/track/internal/common/EventNetType;", "eventNetType", "Lcom/oplus/aiunit/vision/mpn;", "trackEventDao", "Lcom/oplus/aiunit/vision/nv9;", "remoteConfigManager", "<init>", "(JIILcom/oplus/nearx/track/internal/common/EventNetType;Lcom/oplus/aiunit/vision/mpn;Lcom/oplus/aiunit/vision/nv9;)V", "", "j", "()V", "b", CmcdData.OBJECT_TYPE_MANIFEST, "postTime", "", "Lcom/oplus/aiunit/vision/mx9;", "listData", "Lorg/json/JSONArray;", "g", "(JLjava/util/List;)Lorg/json/JSONArray;", "item", "", "d", "(Lcom/oplus/aiunit/vision/mx9;)Ljava/lang/String;", "trackData", "Lorg/json/JSONObject;", "c", "(Ljava/lang/String;J)Lorg/json/JSONObject;", "e", "()Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "dataList", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;)Z", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;I)V", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "dataIndex", "Ljava/lang/String;", "uploadHost", "Lcom/oplus/nearx/track/internal/balance/TrackBalanceManager;", "Lcom/oplus/nearx/track/internal/balance/TrackBalanceManager;", "balanceManager", "I", "uploadTryCount", "Ljava/lang/Class;", "Ljava/lang/Class;", "classType", "Lp60/c;", "f", "Lkotlin/Lazy;", "()Lp60/c;", "trackUploadRequest", "Lcom/oplus/aiunit/vision/mpn;", "Lcom/oplus/aiunit/vision/nv9;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackUploadTask {
    public static final /* synthetic */ KProperty[] l = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackUploadTask.class), "trackUploadRequest", "getTrackUploadRequest()Lcom/oplus/nearx/track/internal/upload/request/TrackUploadRequest;"))};

    /* renamed from: a, reason: from kotlin metadata */
    public long dataIndex;

    /* renamed from: b, reason: from kotlin metadata */
    public String uploadHost;

    /* renamed from: c, reason: from kotlin metadata */
    public final TrackBalanceManager balanceManager;

    /* renamed from: d, reason: from kotlin metadata */
    public int uploadTryCount;

    /* renamed from: e, reason: from kotlin metadata */
    public final Class<? extends mx9> classType;

    /* renamed from: f, reason: from kotlin metadata */
    public final Lazy trackUploadRequest;

    /* renamed from: g, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: h, reason: from kotlin metadata */
    public final int uploadType;

    /* renamed from: i, reason: from kotlin metadata */
    public final int dataType;

    /* renamed from: j, reason: from kotlin metadata */
    public final mpn trackEventDao;

    /* renamed from: k, reason: from kotlin metadata */
    public final nv9 remoteConfigManager;

    public TrackUploadTask(long j, int i, int i2, @NotNull EventNetType eventNetType, @NotNull mpn trackEventDao, @NotNull nv9 remoteConfigManager) {
        Intrinsics.checkParameterIsNotNull(eventNetType, "eventNetType");
        Intrinsics.checkParameterIsNotNull(trackEventDao, "trackEventDao");
        Intrinsics.checkParameterIsNotNull(remoteConfigManager, "remoteConfigManager");
        this.appId = j;
        this.uploadType = i;
        this.dataType = i2;
        this.trackEventDao = trackEventDao;
        this.remoteConfigManager = remoteConfigManager;
        this.uploadHost = "";
        this.balanceManager = TrackApi.INSTANCE.h(j).v();
        this.classType = ppn.a.b(eventNetType.getLevel(), i);
        this.trackUploadRequest = LazyKt.lazy(new Function0<c>() { // from class: com.oplus.nearx.track.internal.upload.TrackUploadTask$trackUploadRequest$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final c invoke() {
                return new c(this.this$0.appId);
            }
        });
    }

    @VisibleForTesting(otherwise = 2)
    public final void b() {
        pf8 pf8Var = pf8.m;
        if (pf8Var.a().b() == null) {
            pf8Var.a().c();
        }
    }

    @VisibleForTesting(otherwise = 2)
    @Nullable
    public final JSONObject c(@NotNull String trackData, long postTime) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(trackData, "trackData");
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(trackData);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TtmlNode.TAG_HEAD);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TtmlNode.TAG_BODY);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject2.optString("$event_access");
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "it.optString(Constants.HeadFields.EVENT_ACCESS)");
                if (strOptString.length() > 0) {
                    jSONObjectOptJSONObject2.remove("$event_access");
                }
                if (!jSONObjectOptJSONObject.has("$event_access") && strOptString.length() > 0) {
                    jSONObjectOptJSONObject.put("$event_access", strOptString);
                }
                if (jSONObjectOptJSONObject2.has("head_switch")) {
                    TrackParseUtil.b.d(this.appId, jSONObjectOptJSONObject, postTime, jSONObjectOptJSONObject2.optLong("head_switch"));
                    jSONObjectOptJSONObject2.remove("head_switch");
                }
            }
            Logger.b(upn.b(), "TrackUpload", "appId=[" + this.appId + "] dataType[" + this.dataType + "], classType=[" + this.classType.getSimpleName() + "] dataJson=" + ppn.a.d(jSONObject), null, null, 12, null);
            objM4889constructorimpl = Result.m4889constructorimpl(jSONObject);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.d(upn.b(), "UploadTask", upn.c(thM4892exceptionOrNullimpl), null, null, 12, null);
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (JSONObject) objM4889constructorimpl;
    }

    @VisibleForTesting(otherwise = 2)
    @Nullable
    public final String d(@NotNull mx9 item) {
        Intrinsics.checkParameterIsNotNull(item, "item");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strA = y.c.a(item.getData(), TrackApi.INSTANCE.h(this.appId).k(), item.getEncryptType());
        Logger.b(upn.b(), "TrackUpload", "appId=[" + this.appId + "] dataType[" + this.dataType + "], classType=[" + this.classType.getSimpleName() + "] event data do AES Decode spends time=" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null, null, 12, null);
        if (strA != null && strA.length() != 0) {
            return strA;
        }
        Logger.b(upn.b(), "TrackUpload", "appId=[" + this.appId + "] dataType[" + this.dataType + "], classType=[" + this.classType.getSimpleName() + "] decryptData is null}", null, null, 12, null);
        return strA;
    }

    public final String e() {
        return this.dataType == DataType.BIZ.getDataType() ? RemoteGlobalConfigManager.g.d() : RemoteGlobalConfigManager.g.g();
    }

    public final c f() {
        Lazy lazy = this.trackUploadRequest;
        KProperty kProperty = l[0];
        return (c) lazy.getValue();
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final JSONArray g(long postTime, @NotNull List<? extends mx9> listData) {
        Intrinsics.checkParameterIsNotNull(listData, "listData");
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = listData.iterator();
        while (it.hasNext()) {
            String strD = d((mx9) it.next());
            if (strD != null && strD.length() != 0) {
                try {
                    JSONObject jSONObjectC = c(strD, postTime);
                    if (jSONObjectC != null) {
                        jSONArray.put(jSONObjectC);
                    }
                } catch (Exception e) {
                    Logger.d(upn.b(), "UploadTask", upn.c(e), null, null, 12, null);
                }
            }
        }
        return jSONArray;
    }

    public final List<mx9> h() {
        return this.trackEventDao.d(this.dataIndex, 100, this.dataType, 1, this.classType);
    }

    public final boolean i(List<? extends mx9> dataList) {
        boolean z = this.trackEventDao.b(dataList) > 0;
        Logger.b(upn.b(), "TrackUpload", "appId[" + this.appId + "] removeTrackEventList removeSuccess=" + z, null, null, 12, null);
        return z;
    }

    public final void j() {
        this.uploadHost = this.dataType == DataType.BIZ.getDataType() ? this.remoteConfigManager.j() : this.remoteConfigManager.d();
        if (!this.remoteConfigManager.r()) {
            Logger.b(upn.b(), "UploadTask", "appId[" + this.appId + "] dataType[" + this.dataType + "] enableUploadTrack is false", null, null, 12, null);
            return;
        }
        if (!StringsKt.isBlank(this.uploadHost) || !StringsKt.isBlank(e())) {
            b();
            m();
            return;
        }
        Logger.d(upn.b(), "TrackUpload", "appId[" + this.appId + "] dataType[" + this.dataType + "] backupHost is null or blank", null, null, 12, null);
        RemoteGlobalConfigManager.g.c();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(3:4|(1:6)(1:7)|8)(8:10|(4:12|(1:14)(1:15)|16|(1:18))|19|30|20|(3:22|23|(1:25))|28|29)|9|19|30|20|(0)|28|29) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x018b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x018c, code lost:
    
        com.oplus.nearx.track.internal.utils.Logger.d(com.oplus.aiunit.vision.upn.b(), "UploadTask", com.oplus.aiunit.vision.upn.c(r0), null, null, 12, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0179 A[Catch: Exception -> 0x018b, TRY_LEAVE, TryCatch #0 {Exception -> 0x018b, blocks: (B:20:0x0173, B:22:0x0179), top: B:30:0x0173 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(List<? extends mx9> listData) {
        TrackResponse trackResponseH;
        TrackResponse trackResponseH2;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        NtpHelper.e.h(new Function2<Long, Integer, Unit>() { // from class: com.oplus.nearx.track.internal.upload.TrackUploadTask$sendUploadRequest$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Long l2, Integer num) {
                invoke(l2.longValue(), num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j, int i) {
                longRef.element = j;
            }
        });
        JSONArray jSONArrayG = g(longRef.element, listData);
        String strE = this.uploadHost;
        if (!StringsKt.isBlank(strE)) {
            c cVarF = f();
            String string = jSONArrayG.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "packData.toString()");
            trackResponseH = cVarF.h(strE, string);
            if (!trackResponseH.f()) {
                if (this.dataType == DataType.BIZ.getDataType()) {
                    Logger.b(upn.b(), "TrackUpload", "appId=[" + this.appId + "] bizGlobalDomain uploadHost=" + this.uploadHost + " request error " + trackResponseH.getMessage() + ", use bizBackupDomain uploadHost=" + e(), null, null, 12, null);
                } else {
                    Logger.b(upn.b(), "TrackUpload", "appId=[" + this.appId + "] techGlobalDomain uploadHost=" + this.uploadHost + " request error =" + trackResponseH.getMessage() + ", use techBackupDomain uploadHost=" + e(), null, null, 12, null);
                }
                if (!StringsKt.isBlank(e())) {
                    strE = e();
                    c cVarF2 = f();
                    String string2 = jSONArrayG.toString();
                    Intrinsics.checkExpressionValueIsNotNull(string2, "packData.toString()");
                    trackResponseH2 = cVarF2.h(strE, string2);
                }
            }
            String str = new String(trackResponseH.getBody(), Charsets.UTF_8);
            boolean z = false;
            if (trackResponseH.f()) {
                if (nia.INSTANCE.a(str).a("code") == 200) {
                    z = true;
                }
            }
            Logger.l(upn.b(), "TrackUpload", "appId=[" + this.appId + "] dataType[" + this.dataType + "], classType=[" + this.classType.getSimpleName() + "], size=[" + listData.size() + "], result=[code:" + trackResponseH.getCode() + ", msg:\"" + trackResponseH.getMessage() + "\"] uploadHost=[" + strE + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            return z;
        }
        if (this.dataType == DataType.BIZ.getDataType()) {
            Logger.b(upn.b(), "TrackUpload", "appId=[" + this.appId + "] bizGlobalDomain is not configured, use bizBackupDomain uploadHost=" + e(), null, null, 12, null);
        } else {
            Logger.b(upn.b(), "TrackUpload", "appId=[" + this.appId + "] techGlobalDomain is not configured, use techBackupDomain uploadHost=" + e(), null, null, 12, null);
        }
        strE = e();
        c cVarF3 = f();
        String string3 = jSONArrayG.toString();
        Intrinsics.checkExpressionValueIsNotNull(string3, "packData.toString()");
        trackResponseH2 = cVarF3.h(strE, string3);
        trackResponseH = trackResponseH2;
        String str2 = new String(trackResponseH.getBody(), Charsets.UTF_8);
        boolean z2 = false;
        if (trackResponseH.f()) {
        }
        Logger.l(upn.b(), "TrackUpload", "appId=[" + this.appId + "] dataType[" + this.dataType + "], classType=[" + this.classType.getSimpleName() + "], size=[" + listData.size() + "], result=[code:" + trackResponseH.getCode() + ", msg:\"" + trackResponseH.getMessage() + "\"] uploadHost=[" + strE + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        return z2;
    }

    public final void l(List<? extends mx9> dataList, int uploadType) {
        if (this.remoteConfigManager.b()) {
            BalanceEvent balanceEventD = BalanceEvent.INSTANCE.d();
            balanceEventD.h(uploadType);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = dataList.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((mx9) it.next()).getEventTime()));
            }
            balanceEventD.g(arrayList);
            this.balanceManager.i(balanceEventD);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void m() {
        this.uploadTryCount = 0;
        while (this.uploadTryCount < 3) {
            List<mx9> listH = h();
            List<mx9> list = listH;
            if (list == null || list.isEmpty()) {
                Logger.b(upn.b(), "UploadTask", "埋点数据库为空", null, null, 12, null);
                return;
            }
            if (k(listH)) {
                this.uploadTryCount = 0;
                this.dataIndex = ((mx9) CollectionsKt.last((List) listH)).get_id() + 1;
                if (i(listH) && this.dataType != DataType.TECH.getDataType()) {
                    l(listH, this.uploadType);
                }
                TrackApi.INSTANCE.h(this.appId).t().a().b(this.appId, this.dataType, this.uploadType);
                if (listH.size() < 100) {
                    Logger.b(upn.b(), "TrackUpload", "appId[" + this.appId + "] upload success, but size less than 100, upload end!", null, null, 12, null);
                    return;
                }
            } else {
                this.uploadTryCount++;
                Logger.b(upn.b(), "TrackUpload", "appId[" + this.appId + "] dataIndex[" + this.dataIndex + "] uploadTryCount[" + this.uploadTryCount + "] upload fail, and go on to upload", null, null, 12, null);
            }
        }
    }
}
