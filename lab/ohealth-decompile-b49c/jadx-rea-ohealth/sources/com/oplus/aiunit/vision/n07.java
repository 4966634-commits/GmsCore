package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.common.EventNetType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.PhoneMsgUtil;
import com.oplus.nearx.track.internal.utils.TrackTypeHelper;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/n07;", "", "<init>", "()V", "", "appId", "", "eventGroup", "eventId", "", "b", "(JLjava/lang/String;Ljava/lang/String;)Z", "Lcom/oplus/nearx/track/internal/record/TrackBean;", "trackBean", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLcom/oplus/nearx/track/internal/record/TrackBean;)I", "c", "(Lcom/oplus/nearx/track/internal/record/TrackBean;J)Lcom/oplus/nearx/track/internal/record/TrackBean;", "", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventRuleEntity;", "filterMap", "d", "(JLcom/oplus/nearx/track/internal/record/TrackBean;Ljava/util/Map;)Lcom/oplus/nearx/track/internal/record/TrackBean;", "simpleNum", "sampleIntervals", "e", "(ILjava/lang/String;)Z", "eventRule", "", "f", "(Lcom/oplus/nearx/track/internal/record/TrackBean;Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventRuleEntity;)V", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class n07 {
    public static final n07 a = new n07();

    public final int a(long appId, @Nullable TrackBean trackBean) {
        if (trackBean == null) {
            return 0;
        }
        if (trackBean.getEvent_group().length() == 0 || trackBean.getEvent_id().length() == 0) {
            return -1;
        }
        if (TrackApi.INSTANCE.h(appId).getRemoteConfigManager().a().isEmpty()) {
            return 0;
        }
        return c(trackBean, appId) != null ? 1 : -1;
    }

    public final boolean b(long appId, @NotNull String eventGroup, @NotNull String eventId) {
        Map<String, EventRuleEntity> mapA;
        Intrinsics.checkParameterIsNotNull(eventGroup, "eventGroup");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        if (appId > 0 && !StringsKt.isBlank(eventGroup) && !StringsKt.isBlank(eventId) && (mapA = TrackApi.INSTANCE.h(appId).getRemoteConfigManager().a()) != null && !mapA.isEmpty()) {
            EventRuleEntity eventRuleEntity = mapA.get(eventGroup + '_' + eventId);
            if (eventRuleEntity != null && eventRuleEntity.getUploadType() == UploadType.REALTIME.getUploadType()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final TrackBean c(@NotNull TrackBean trackBean, long appId) {
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        Map<String, EventRuleEntity> mapA = TrackApi.INSTANCE.h(appId).getRemoteConfigManager().a();
        n07 n07Var = a;
        TrackBean trackBeanD = n07Var.d(appId, trackBean, mapA);
        if (trackBeanD == null || StringsKt.isBlank(trackBeanD.getEvent_sample_intervals()) || Intrinsics.areEqual(trackBeanD.getEvent_sample_intervals(), EventRuleEntity.DEFAULT_SAMPLING_INTERVAL) || n07Var.e(o13.a.a(String.valueOf(PhoneMsgUtil.t.h())), trackBeanD.getEvent_sample_intervals())) {
            return trackBeanD;
        }
        Logger.l(upn.b(), "TrackRecord", "appId=[" + appId + "], result=[success:false, msg:\"event is not on the sample intervals\"], data=[" + trackBean + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        return null;
    }

    @Nullable
    public final TrackBean d(long appId, @NotNull TrackBean trackBean, @NotNull Map<String, EventRuleEntity> filterMap) {
        Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
        Intrinsics.checkParameterIsNotNull(filterMap, "filterMap");
        if (filterMap.isEmpty()) {
            return trackBean;
        }
        EventRuleEntity eventRuleEntity = filterMap.get(trackBean.getEvent_group() + '_' + trackBean.getEvent_id());
        if (eventRuleEntity == null) {
            Logger.l(upn.b(), "TrackRecord", "appId=[" + appId + "], result=[success:false, msg:\"event is not on the whitelist\"], data=[" + trackBean + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            return null;
        }
        if (eventRuleEntity.getTrackType() != 4 && eventRuleEntity.getTrackType() != 2) {
            f(trackBean, eventRuleEntity);
            return trackBean;
        }
        TrackTypeHelper.Companion companion = TrackTypeHelper.INSTANCE;
        companion.c();
        List<Integer> listM = companion.m(companion.d());
        if (listM.isEmpty()) {
            Logger.b(upn.b(), "DataFilterList", "appId=[" + appId + "] EventFilter: filterEventInternal() trackTypeList is empty,can not upload", null, null, 12, null);
            return null;
        }
        if (listM.contains(Integer.valueOf(eventRuleEntity.getTrackType()))) {
            f(trackBean, eventRuleEntity);
            return trackBean;
        }
        Logger.l(upn.b(), "TrackRecord", "appId=[" + appId + "], result=[success:false, msg:\"event is disabled by setTrackTypeEnable\"], data=[" + trackBean + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        return null;
    }

    public final boolean e(int simpleNum, String sampleIntervals) throws NumberFormatException {
        try {
            List<String> listSplit$default = StringsKt.split$default((CharSequence) sampleIntervals, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
            if (listSplit$default.size() <= 10) {
                for (String str : listSplit$default) {
                    String strSubstring = str.substring(1, str.length() - 1);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    List listSplit$default2 = StringsKt.split$default((CharSequence) strSubstring, new String[]{"-"}, false, 0, 6, (Object) null);
                    int i = Integer.parseInt((String) listSplit$default2.get(0));
                    int i2 = Integer.parseInt((String) listSplit$default2.get(1));
                    if (i <= i2) {
                        i = i2;
                        i2 = i;
                    }
                    if (i2 <= simpleNum && i >= simpleNum) {
                        return true;
                    }
                }
            } else {
                Logger.d(upn.b(), "TrackExt", "sample interval more than 10", null, null, 12, null);
            }
        } catch (Exception e) {
            Logger.d(upn.b(), "TrackExt", "sampleIntervals exception:" + e, null, null, 12, null);
        }
        return false;
    }

    public final void f(TrackBean trackBean, EventRuleEntity eventRule) {
        trackBean.setHead_switch(eventRule.getHeadSwitch());
        trackBean.setTrack_type(eventRule.getTrackType());
        trackBean.setUpload_type(eventRule.getUploadType());
        trackBean.setData_type(eventRule.getDataType());
        trackBean.setEvent_cache_status(1);
        trackBean.setEvent_sample_intervals(eventRule.getSamplingIntervals());
        if (eventRule.getUploadType() != UploadType.REALTIME.getUploadType()) {
            String acceptNetType = eventRule.getAcceptNetType();
            trackBean.setEvent_net_type((acceptNetType.hashCode() == 2664213 && acceptNetType.equals("WIFI")) ? EventNetType.NET_TYPE_WIFI : EventNetType.NET_TYPE_ALL_NET);
        }
    }
}
