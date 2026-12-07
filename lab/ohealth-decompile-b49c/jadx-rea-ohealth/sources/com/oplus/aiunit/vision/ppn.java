package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventRealTime;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi;
import com.oplus.nearx.track.internal.utils.Logger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\r¢\u0006\u0004\b\u0012\u0010\u0011J%\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\r2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ppn;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/mx9;", NotificationCompat.CATEGORY_EVENT, "Lorg/json/JSONObject;", "f", "(Lcom/oplus/aiunit/vision/mx9;)Lorg/json/JSONObject;", "", "jsonString", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/mx9;", "Ljava/lang/Class;", "clazz", "", "c", "(Ljava/lang/Class;)I", "e", "eventNetType", "uploadType", "b", "(II)Ljava/lang/Class;", "dataJson", "d", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class ppn {
    public static final ppn a = new ppn();

    @Nullable
    public final mx9 a(@NotNull String jsonString) {
        Object objM4889constructorimpl;
        Object trackEventHashWifi;
        Intrinsics.checkParameterIsNotNull(jsonString, "jsonString");
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(jsonString);
            long jOptLong = jSONObject.optLong("_id");
            String data = jSONObject.optString("data");
            long jOptLong2 = jSONObject.optLong("eventTime");
            EventNetType eventNetType = EventNetType.NET_TYPE_ALL_NET;
            int iOptInt = jSONObject.optInt("netType", eventNetType.getLevel());
            UploadType uploadType = UploadType.TIMING;
            int iOptInt2 = jSONObject.optInt("uploadType", uploadType.getUploadType());
            int iOptInt3 = jSONObject.optInt("encryptType");
            int iOptInt4 = jSONObject.optInt("dataType", DataType.BIZ.getDataType());
            int iOptInt5 = jSONObject.optInt("eventCacheStatus", 0);
            boolean z = iOptInt == eventNetType.getLevel();
            if (iOptInt2 == UploadType.REALTIME.getUploadType()) {
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                trackEventHashWifi = new TrackEventRealTime(jOptLong, data, jOptLong2, 0, false, 0, iOptInt3, iOptInt4, iOptInt5, 56, null);
            } else {
                boolean z2 = z;
                if (iOptInt2 == uploadType.getUploadType()) {
                    if (z2) {
                        Intrinsics.checkExpressionValueIsNotNull(data, "data");
                        trackEventHashWifi = new TrackEventAllNet(jOptLong, data, jOptLong2, 0, false, 0, iOptInt3, iOptInt4, iOptInt5, 56, null);
                    } else {
                        Intrinsics.checkExpressionValueIsNotNull(data, "data");
                        trackEventHashWifi = new TrackEventWifi(jOptLong, data, jOptLong2, 0, false, 0, iOptInt3, iOptInt4, iOptInt5, 56, null);
                    }
                } else if (iOptInt2 != UploadType.HASH.getUploadType()) {
                    Logger.r(upn.b(), "TrackExt", "return null uploadType=[" + iOptInt2 + "] is wrong", null, null, 12, null);
                    trackEventHashWifi = null;
                } else if (z2) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    trackEventHashWifi = new TrackEventHashAllNet(jOptLong, data, jOptLong2, 0, false, 0, iOptInt3, iOptInt4, iOptInt5, 56, null);
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    trackEventHashWifi = new TrackEventHashWifi(jOptLong, data, jOptLong2, 0, false, 0, iOptInt3, iOptInt4, iOptInt5, 56, null);
                }
            }
            objM4889constructorimpl = Result.m4889constructorimpl(trackEventHashWifi);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (mx9) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    @NotNull
    public final Class<? extends mx9> b(int eventNetType, int uploadType) {
        boolean z = eventNetType == EventNetType.NET_TYPE_ALL_NET.getLevel();
        if (uploadType == UploadType.REALTIME.getUploadType()) {
            return TrackEventRealTime.class;
        }
        if (uploadType == UploadType.TIMING.getUploadType()) {
            return z ? TrackEventAllNet.class : TrackEventWifi.class;
        }
        if (uploadType == UploadType.HASH.getUploadType()) {
            return z ? TrackEventHashAllNet.class : TrackEventHashWifi.class;
        }
        Logger.r(upn.b(), "TrackExt", "return TrackEventAllNet or TrackEventWifi when uploadType=[" + uploadType + "] is wrong", null, null, 12, null);
        return z ? TrackEventAllNet.class : TrackEventWifi.class;
    }

    public final int c(@NotNull Class<? extends mx9> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        if (Intrinsics.areEqual(clazz, TrackEventRealTime.class)) {
            return EventNetType.NET_TYPE_ALL_NET.getLevel();
        }
        if (Intrinsics.areEqual(clazz, TrackEventHashWifi.class)) {
            return EventNetType.NET_TYPE_WIFI.getLevel();
        }
        if (Intrinsics.areEqual(clazz, TrackEventHashAllNet.class)) {
            return EventNetType.NET_TYPE_ALL_NET.getLevel();
        }
        if (Intrinsics.areEqual(clazz, TrackEventWifi.class)) {
            return EventNetType.NET_TYPE_WIFI.getLevel();
        }
        if (Intrinsics.areEqual(clazz, TrackEventAllNet.class)) {
            return EventNetType.NET_TYPE_ALL_NET.getLevel();
        }
        Logger.r(upn.b(), "TrackExt", "return all_net when clazz=[" + clazz + "] is wrong", null, null, 12, null);
        return EventNetType.NET_TYPE_ALL_NET.getLevel();
    }

    @NotNull
    public final JSONObject d(@NotNull JSONObject dataJson) {
        Intrinsics.checkParameterIsNotNull(dataJson, "dataJson");
        JSONObject jSONObject = new JSONObject(dataJson.toString());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TtmlNode.TAG_HEAD);
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.remove("$client_id");
        }
        return jSONObject;
    }

    public final int e(@NotNull Class<? extends mx9> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        if (Intrinsics.areEqual(clazz, TrackEventRealTime.class)) {
            return UploadType.REALTIME.getUploadType();
        }
        if (!Intrinsics.areEqual(clazz, TrackEventHashAllNet.class) && !Intrinsics.areEqual(clazz, TrackEventHashWifi.class)) {
            if (!Intrinsics.areEqual(clazz, TrackEventAllNet.class) && !Intrinsics.areEqual(clazz, TrackEventWifi.class)) {
                Logger.r(upn.b(), "TrackExt", "return TIMING when clazz=[" + clazz + "] is wrong", null, null, 12, null);
                return UploadType.TIMING.getUploadType();
            }
            return UploadType.TIMING.getUploadType();
        }
        return UploadType.HASH.getUploadType();
    }

    @NotNull
    public final JSONObject f(@NotNull mx9 event) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_id", event.get_id());
        jSONObject.put("data", event.getData());
        jSONObject.put("eventTime", event.getEventTime());
        jSONObject.put("netType", event.getNetType());
        jSONObject.put("isRealTime", event.getIsRealTime());
        jSONObject.put("uploadType", event.getUploadType());
        jSONObject.put("encryptType", event.getEncryptType());
        jSONObject.put("dataType", event.getDataType());
        jSONObject.put("eventCacheStatus", event.getEventCacheStatus());
        return jSONObject;
    }
}
