package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventBlackEntity;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.PhoneMsgUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0011\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/mn1;", "", "<init>", "()V", "Lcom/oplus/nearx/track/internal/record/TrackBean;", "trackBean", "", "appId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/nearx/track/internal/record/TrackBean;J)Lcom/oplus/nearx/track/internal/record/TrackBean;", "", "", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventBlackEntity;", "filterMap", "d", "(JLcom/oplus/nearx/track/internal/record/TrackBean;Ljava/util/Map;)Lcom/oplus/nearx/track/internal/record/TrackBean;", "entity", zzfjs.zzaD, "", "b", "(JLcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventBlackEntity;Ljava/lang/String;Lcom/oplus/nearx/track/internal/record/TrackBean;)Z", "blackKey", "", "c", "(Ljava/lang/String;Lcom/oplus/nearx/track/internal/record/TrackBean;)V", "Ljava/lang/String;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class mn1 {
    public static final mn1 b = new mn1();

    /* renamed from: a, reason: from kotlin metadata */
    public static String operation = "";

    @Nullable
    public final TrackBean a(@NotNull TrackBean trackBean, long appId) {
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        return b.d(appId, trackBean, TrackApi.INSTANCE.h(appId).getRemoteConfigManager().i());
    }

    public final boolean b(long appId, EventBlackEntity entity, String operation2, TrackBean trackBean) {
        try {
            String blackKey = entity.getBlackKey();
            if (blackKey == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string = StringsKt.trim((CharSequence) blackKey).toString();
            boolean z = (string == null || string.length() == 0 || TextUtils.equals(string, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) ? false : true;
            String operationBlackList = entity.getOperationBlackList();
            if (operationBlackList != null && operationBlackList.length() != 0) {
                String operationBlackList2 = entity.getOperationBlackList();
                if (operationBlackList2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                if (!TextUtils.equals(StringsKt.trim((CharSequence) operationBlackList2).toString(), HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
                    Logger.b(upn.b(), "DataFilterBlackList", "appId=[" + appId + "] EventFilter: is contains operation = [" + StringsKt.contains$default((CharSequence) entity.getOperationBlackList(), (CharSequence) operation2, false, 2, (Object) null) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                    if (operation2 != null && operation2.length() != 0 && StringsKt.contains$default((CharSequence) entity.getOperationBlackList(), (CharSequence) operation2, false, 2, (Object) null)) {
                        if (!z) {
                            return true;
                        }
                        c(string, trackBean);
                        return false;
                    }
                    return false;
                }
            }
            if (!z) {
                return true;
            }
            c(string, trackBean);
            return false;
        } catch (JSONException e) {
            Logger.d(upn.b(), "DataFilterBlackList", "appId=[" + appId + "] EventFilter: generate cacheEventRuleMap error=[" + upn.c(e) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            return false;
        }
    }

    public final void c(String blackKey, TrackBean trackBean) {
        if (TextUtils.equals("[", String.valueOf(blackKey.charAt(0))) && TextUtils.equals("]", String.valueOf(blackKey.charAt(blackKey.length() - 1)))) {
            String string = StringsKt.trim((CharSequence) blackKey).toString();
            int length = blackKey.length() - 1;
            if (string == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            blackKey = string.substring(1, length);
            Intrinsics.checkExpressionValueIsNotNull(blackKey, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        String str = blackKey;
        if (str == null || str.length() == 0) {
            return;
        }
        for (String str2 : StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null)) {
            try {
                JSONObject jSONObject = new JSONObject(trackBean.getEvent_info());
                if (jSONObject.has(str2)) {
                    jSONObject.remove(str2);
                    String string2 = jSONObject.toString();
                    Intrinsics.checkExpressionValueIsNotNull(string2, "jsonObj.toString()");
                    trackBean.setEvent_info(string2);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Nullable
    public final TrackBean d(long appId, @NotNull TrackBean trackBean, @NotNull Map<String, EventBlackEntity> filterMap) {
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        Intrinsics.checkParameterIsNotNull(filterMap, "filterMap");
        String str = operation;
        if (str == null || str.length() == 0) {
            operation = PhoneMsgUtil.t.m();
        }
        EventBlackEntity eventBlackEntity = filterMap.get(trackBean.getEvent_group() + '_' + trackBean.getEvent_id());
        if (eventBlackEntity == null || !b(appId, eventBlackEntity, operation, trackBean)) {
            return trackBean;
        }
        Logger.b(upn.b(), "DataFilterBlackList", "appId=[" + appId + "] EventFilter: blackList is open , [eventType=" + trackBean.getEvent_group() + "]_[eventId=" + trackBean.getEvent_id() + "] is in the whiteList range,can't upload", null, null, 12, null);
        return null;
    }
}
