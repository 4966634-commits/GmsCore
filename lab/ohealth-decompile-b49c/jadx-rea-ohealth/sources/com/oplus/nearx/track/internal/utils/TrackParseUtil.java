package com.oplus.nearx.track.internal.utils;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.mx9;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.vpn;
import com.oplus.aiunit.vision.y;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.common.content.ContextManager;
import com.oplus.nearx.track.internal.common.ntp.NtpHelper;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import java.lang.reflect.Field;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010!\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001c*\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010$\u001a\u00020#*\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u0004\u0018\u00010&2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)R4\u0010.\u001a\"\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010\u00010*j\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010\u0001`+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/TrackParseUtil;", "", "<init>", "()V", TypedValues.AttributesType.S_TARGET, "Lorg/json/JSONObject;", TtmlNode.RUBY_CONTAINER, "", "e", "(Ljava/lang/Object;Lorg/json/JSONObject;)V", "", "appId", "headSwitch", CmcdData.STREAMING_FORMAT_HLS, "(JJ)Lorg/json/JSONObject;", "Lcom/oplus/nearx/track/internal/record/TrackBean;", "eventData", "c", "(Lcom/oplus/nearx/track/internal/record/TrackBean;J)Lorg/json/JSONObject;", "headJson", "postTime", "headerSwitch", "d", "(JLorg/json/JSONObject;JJ)Lorg/json/JSONObject;", "Lcom/oplus/aiunit/vision/mx9;", "item", "b", "(JLcom/oplus/aiunit/vision/mx9;)Lcom/oplus/nearx/track/internal/record/TrackBean;", ExifInterface.GPS_DIRECTION_TRUE, "", "len", "curr", "default", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "g", "(JI)Z", "", "appSecret", "f", "(Lcom/oplus/aiunit/vision/mx9;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/HashMap;", "comHeadMap", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackParseUtil {

    /* renamed from: a, reason: from kotlin metadata */
    public static final HashMap<String, Object> comHeadMap;
    public static final TrackParseUtil b = new TrackParseUtil();

    static {
        HashMap<String, Object> map = new HashMap<>();
        pf8 pf8Var = pf8.m;
        Context contextC = pf8Var.c();
        PhoneMsgUtil phoneMsgUtil = PhoneMsgUtil.t;
        map.put("$client_id", phoneMsgUtil.f());
        map.put("$client_type", Integer.valueOf(phoneMsgUtil.b()));
        map.put("$ouid", phoneMsgUtil.l());
        map.put("$duid", phoneMsgUtil.h());
        map.put("$brand", phoneMsgUtil.q());
        map.put("$model", phoneMsgUtil.i());
        map.put("$platform", Integer.valueOf(phoneMsgUtil.r()));
        map.put("$os_version", phoneMsgUtil.p());
        map.put("$rom_version", phoneMsgUtil.u());
        map.put("$android_version", phoneMsgUtil.c());
        map.put("$sdk_package_name", pf8Var.j());
        map.put("$sdk_version", 30421);
        map.put("$carrier", Integer.valueOf(phoneMsgUtil.n(contextC)));
        map.put("$region", pf8Var.i());
        map.put("$region_mark", phoneMsgUtil.t());
        map.put("$multi_user_id", phoneMsgUtil.j());
        map.put("$app_uuid", phoneMsgUtil.e());
        map.put("$app_package", contextC.getPackageName());
        map.put("$app_version", phoneMsgUtil.y());
        map.put("$region_code", phoneMsgUtil.s());
        map.put("$app_version_code", String.valueOf(phoneMsgUtil.x()));
        comHeadMap = map;
    }

    @Nullable
    public final TrackBean b(long appId, @NotNull mx9 item) {
        Object objM4889constructorimpl;
        int iOptInt;
        String str;
        String str2;
        Intrinsics.checkParameterIsNotNull(item, "item");
        String strF = f(item, TrackApi.INSTANCE.h(appId).k());
        if (strF == null || strF.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(strF);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TtmlNode.TAG_HEAD);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TtmlNode.TAG_BODY);
            if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null) {
                iOptInt = 1;
                str = "";
                str2 = str;
            } else {
                String strOptString = jSONObjectOptJSONObject2.optString("$event_access");
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "it.optString(Constants.HeadFields.EVENT_ACCESS)");
                if (strOptString.length() > 0) {
                    jSONObjectOptJSONObject2.remove("$event_access");
                }
                if (!jSONObjectOptJSONObject.has("$event_access") && strOptString.length() > 0) {
                    jSONObjectOptJSONObject.put("$event_access", strOptString);
                }
                TrackBean.Companion companion2 = TrackBean.INSTANCE;
                String strOptString2 = jSONObjectOptJSONObject2.optString(companion2.b("event_group"));
                Intrinsics.checkExpressionValueIsNotNull(strOptString2, "bodyJson.optString(Track…kBean::event_group.name))");
                String strOptString3 = jSONObjectOptJSONObject2.optString(companion2.b("event_id"));
                Intrinsics.checkExpressionValueIsNotNull(strOptString3, "bodyJson.optString(Track…rackBean::event_id.name))");
                iOptInt = jSONObjectOptJSONObject2.optInt(companion2.b("track_type"));
                str2 = strOptString3;
                str = strOptString2;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(new TrackBean(str, str2, 0L, null, 0, null, null, null, null, 0L, iOptInt, false, 0, 0, null, 0, 64508, null));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.d(upn.b(), "TrackParseUtil", upn.c(thM4892exceptionOrNullimpl), null, null, 12, null);
        }
        return (TrackBean) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final JSONObject c(@NotNull TrackBean eventData, long appId) {
        JSONObject jSONObject;
        Intrinsics.checkParameterIsNotNull(eventData, "eventData");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        ContextManager contextManager = ContextManager.b;
        contextManager.c(appId, new Function1<AppConfig, Unit>() { // from class: com.oplus.nearx.track.internal.utils.TrackParseUtil$buildTrackEventJson$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AppConfig appConfig) {
                invoke2(appConfig);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable AppConfig appConfig) {
                objectRef.element = appConfig;
            }
        });
        JSONObject jSONObject2 = new JSONObject();
        long head_switch = eventData.getHead_switch();
        try {
            JSONObject jSONObject3 = new JSONObject(comHeadMap);
            if (eventData.getTrack_type() != 1 || b.g(head_switch, 0)) {
                jSONObject3.put("$client_id", "");
            }
            TrackParseUtil trackParseUtil = b;
            if (trackParseUtil.g(head_switch, 1)) {
                jSONObject3.put("$client_type", "");
            }
            if (trackParseUtil.g(head_switch, 2)) {
                jSONObject3.put("$custom_client_id", "");
            } else {
                jSONObject3.put("$custom_client_id", TrackApi.INSTANCE.h(appId).o());
            }
            if (trackParseUtil.g(head_switch, 3)) {
                jSONObject3.put("$ouid", "");
            }
            if (trackParseUtil.g(head_switch, 4)) {
                jSONObject3.put("$duid", "");
            }
            if (trackParseUtil.g(head_switch, 5)) {
                jSONObject3.put("$brand", "");
            }
            if (trackParseUtil.g(head_switch, 6)) {
                jSONObject3.put("$model", "");
            }
            if (trackParseUtil.g(head_switch, 7)) {
                jSONObject3.put("$platform", "");
            }
            if (trackParseUtil.g(head_switch, 8)) {
                jSONObject3.put("$os_version", "");
            }
            if (trackParseUtil.g(head_switch, 9)) {
                jSONObject3.put("$rom_version", "");
            }
            if (trackParseUtil.g(head_switch, 10)) {
                jSONObject3.put("$android_version", "");
            }
            if (trackParseUtil.g(head_switch, 11)) {
                jSONObject3.put("$sdk_package_name", "");
            }
            if (trackParseUtil.g(head_switch, 12)) {
                jSONObject3.put("$sdk_version", "");
            }
            if (trackParseUtil.g(head_switch, 13)) {
                jSONObject3.put("$channel", "");
            } else {
                AppConfig appConfig = (AppConfig) objectRef.element;
                jSONObject3.put("$channel", appConfig != null ? appConfig.getChannel() : null);
            }
            if (trackParseUtil.g(head_switch, 14)) {
                jSONObject3.put("$carrier", "");
            }
            if (trackParseUtil.g(head_switch, 16)) {
                jSONObject3.put("$region", "");
            }
            if (trackParseUtil.g(head_switch, 17)) {
                jSONObject3.put("$region_mark", "");
            }
            if (trackParseUtil.g(head_switch, 18)) {
                jSONObject3.put("$multi_user_id", "");
            }
            if (trackParseUtil.g(head_switch, 19)) {
                jSONObject3.put("$app_id", "");
            } else {
                jSONObject3.put("$app_id", String.valueOf(appId));
            }
            if (trackParseUtil.g(head_switch, 21)) {
                jSONObject3.put("$app_uuid", "");
            }
            if (trackParseUtil.g(head_switch, 23)) {
                jSONObject3.put("$app_package", "");
            }
            if (trackParseUtil.g(head_switch, 24)) {
                jSONObject3.put("$app_version", "");
            }
            if (trackParseUtil.g(head_switch, 25)) {
                jSONObject3.put("$user_id", "");
            } else {
                jSONObject3.put("$user_id", TrackApi.INSTANCE.h(appId).z());
            }
            if (trackParseUtil.g(head_switch, 26)) {
                jSONObject3.put("$cloud_config_product_version", "");
            } else {
                jSONObject3.put("$cloud_config_product_version", contextManager.b(appId).getRemoteConfigManager().t());
            }
            if (trackParseUtil.g(head_switch, 27)) {
                jSONObject3.put("$custom_head", new JSONObject());
            } else {
                try {
                    AppConfig appConfig2 = (AppConfig) objectRef.element;
                    jSONObject = appConfig2 != null ? new JSONObject(appConfig2.getCustomHead()) : new JSONObject();
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                }
                jSONObject3.put("$custom_head", jSONObject);
            }
            TrackParseUtil trackParseUtil2 = b;
            if (trackParseUtil2.g(head_switch, 28)) {
                jSONObject3.put("$region_code", "");
            }
            if (trackParseUtil2.g(head_switch, 29)) {
                jSONObject3.put("$app_version_code", "");
            }
            if (trackParseUtil2.g(head_switch, 30)) {
                jSONObject3.put("$track_type", 1);
            } else {
                jSONObject3.put("$track_type", eventData.getTrack_type());
            }
            if (trackParseUtil2.g(head_switch, 31)) {
                jSONObject3.put("$event_access", "");
            } else {
                jSONObject3.put("$event_access", eventData.getEvent_access());
            }
            JSONObject jSONObjectD = TrackBean.INSTANCE.d(eventData);
            jSONObject2.put(TtmlNode.TAG_HEAD, jSONObject3);
            jSONObject2.put(TtmlNode.TAG_BODY, jSONObjectD);
        } catch (Exception e) {
            Logger.d(upn.b(), "TrackParseUtil", upn.c(e), null, null, 12, null);
        }
        return jSONObject2;
    }

    @Nullable
    public final JSONObject d(long appId, @Nullable JSONObject headJson, long postTime, long headerSwitch) throws JSONException {
        String strL;
        TrackParseUtil trackParseUtil;
        long j;
        PhoneMsgUtil phoneMsgUtil = PhoneMsgUtil.t;
        String strH = phoneMsgUtil.h();
        if ((strH == null || StringsKt.isBlank(strH)) && ((strL = phoneMsgUtil.l()) == null || StringsKt.isBlank(strL))) {
            if (headJson != null) {
                trackParseUtil = this;
                j = headerSwitch;
                headJson.put("$client_id", i(headerSwitch, 0, TrackApi.INSTANCE.h(appId).l(), ""));
            } else {
                trackParseUtil = this;
                j = headerSwitch;
            }
            if (headJson != null) {
                headJson.put("$client_type", trackParseUtil.i(j, 1, 2, ""));
            }
        } else {
            trackParseUtil = this;
            j = headerSwitch;
        }
        if (headJson != null) {
            headJson.put("$custom_client_id", trackParseUtil.i(j, 2, TrackApi.INSTANCE.h(appId).o(), ""));
        }
        if (headJson != null) {
            headJson.put("$ouid", trackParseUtil.i(j, 3, phoneMsgUtil.l(), ""));
        }
        if (headJson != null) {
            headJson.put("$duid", trackParseUtil.i(j, 4, phoneMsgUtil.h(), ""));
        }
        if (headJson != null) {
            headJson.put("$access", trackParseUtil.i(j, 15, NetworkUtil.c.c(pf8.m.c()), ""));
        }
        if (headJson != null) {
            headJson.put("$region", trackParseUtil.i(j, 16, pf8.m.i(), ""));
        }
        if (headJson != null) {
            headJson.put("$post_time", ((Number) trackParseUtil.i(j, 20, Long.valueOf(postTime), 0L)).longValue());
        }
        if (headJson != null) {
            headJson.put("$user_id", trackParseUtil.i(j, 25, TrackApi.INSTANCE.h(appId).z(), ""));
        }
        return headJson;
    }

    public final void e(@Nullable Object target, @NotNull JSONObject container) throws JSONException, SecurityException {
        String strValue;
        Intrinsics.checkParameterIsNotNull(container, "container");
        if (target != null) {
            Class<?> superclass = target.getClass();
            do {
                Field[] declaredFields = superclass.getDeclaredFields();
                Intrinsics.checkExpressionValueIsNotNull(declaredFields, "currentClazz.declaredFields");
                for (Field field : declaredFields) {
                    vpn vpnVar = (vpn) field.getAnnotation(vpn.class);
                    if (vpnVar != null) {
                        if (vpnVar.value().length() == 0) {
                            Intrinsics.checkExpressionValueIsNotNull(field, "field");
                            strValue = field.getName();
                        } else {
                            strValue = vpnVar.value();
                        }
                        Intrinsics.checkExpressionValueIsNotNull(field, "field");
                        field.setAccessible(true);
                        container.put(strValue, field.get(target));
                    }
                }
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<*>");
                }
            } while (!Intrinsics.areEqual(superclass, Object.class));
        }
    }

    public final String f(mx9 item, String appSecret) {
        return y.c.a(item.getData(), appSecret, item.getEncryptType());
    }

    public final boolean g(long j, int i) {
        return ((j >> i) & 1) != 0;
    }

    @NotNull
    public final JSONObject h(final long appId, final long headSwitch) {
        final JSONObject jSONObject = new JSONObject(comHeadMap);
        ContextManager.b.c(appId, new Function1<AppConfig, Unit>() { // from class: com.oplus.nearx.track.internal.utils.TrackParseUtil$packBalanceHead$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AppConfig appConfig) throws JSONException {
                invoke2(appConfig);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable AppConfig appConfig) throws JSONException {
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = 0L;
                NtpHelper.e.h(new Function2<Long, Integer, Unit>() { // from class: com.oplus.nearx.track.internal.utils.TrackParseUtil$packBalanceHead$1.1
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
                JSONObject jSONObject2 = jSONObject;
                Context contextC = pf8.m.c();
                TrackParseUtil trackParseUtil = TrackParseUtil.b;
                if (trackParseUtil.g(headSwitch, 0)) {
                    jSONObject2.put("$client_id", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 1)) {
                    jSONObject2.put("$client_type", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 2)) {
                    jSONObject2.put("$custom_client_id", (Object) null);
                } else {
                    jSONObject2.put("$custom_client_id", TrackApi.INSTANCE.h(appId).o());
                }
                if (trackParseUtil.g(headSwitch, 3)) {
                    jSONObject2.put("$duid", (Object) null);
                } else {
                    jSONObject2.put("$duid", PhoneMsgUtil.t.h());
                }
                if (trackParseUtil.g(headSwitch, 4)) {
                    jSONObject2.put("$brand", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 5)) {
                    jSONObject2.put("$model", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 6)) {
                    jSONObject2.put("$platform", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 7)) {
                    jSONObject2.put("$os_version", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 8)) {
                    jSONObject2.put("$rom_version", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 9)) {
                    jSONObject2.put("$android_version", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 10)) {
                    jSONObject2.put("$sdk_version", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 11)) {
                    jSONObject2.put("$app_id", (Object) null);
                } else {
                    jSONObject2.put("$app_id", String.valueOf(appId));
                }
                if (trackParseUtil.g(headSwitch, 12)) {
                    jSONObject2.put("$post_time", (Object) null);
                } else {
                    jSONObject2.put("$post_time", longRef.element);
                }
                if (trackParseUtil.g(headSwitch, 13)) {
                    jSONObject2.put("$app_package", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 14)) {
                    jSONObject2.put("$app_version", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 15)) {
                    jSONObject2.put("$region_code", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 16)) {
                    jSONObject2.put("$ouid", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 17)) {
                    jSONObject2.put("$sdk_package_name", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 18)) {
                    jSONObject2.put("$channel", (Object) null);
                } else {
                    jSONObject2.put("$channel", appConfig != null ? appConfig.getChannel() : null);
                }
                if (trackParseUtil.g(headSwitch, 19)) {
                    jSONObject2.put("$carrier", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 20)) {
                    jSONObject2.put("$access", (Object) null);
                } else {
                    jSONObject2.put("$access", NetworkUtil.c.c(contextC));
                }
                if (trackParseUtil.g(headSwitch, 21)) {
                    jSONObject2.put("$region", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 22)) {
                    jSONObject2.put("$region_mark", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 23)) {
                    jSONObject2.put("$multi_user_id", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 24)) {
                    jSONObject2.put("$app_uuid", (Object) null);
                }
                if (trackParseUtil.g(headSwitch, 25)) {
                    jSONObject2.put("$app_name", (Object) null);
                } else {
                    jSONObject2.put("$app_name", PhoneMsgUtil.t.d());
                }
                if (trackParseUtil.g(headSwitch, 26)) {
                    jSONObject2.put("$user_id", (Object) null);
                } else {
                    jSONObject2.put("$user_id", TrackApi.INSTANCE.h(appId).z());
                }
                if (trackParseUtil.g(headSwitch, 27)) {
                    jSONObject2.put("$cloud_config_product_version", (Object) null);
                } else {
                    jSONObject2.put("$cloud_config_product_version", ContextManager.b.b(appId).getRemoteConfigManager().t());
                }
                if (trackParseUtil.g(headSwitch, 28)) {
                    jSONObject2.put("$app_version_code", (Object) null);
                }
            }
        });
        return jSONObject;
    }

    public final <T> T i(long j, int i, T t, T t2) {
        return ((j >> i) & 1) == 0 ? t : t2;
    }
}
