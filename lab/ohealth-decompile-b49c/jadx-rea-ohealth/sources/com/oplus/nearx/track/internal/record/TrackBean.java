package com.oplus.nearx.track.internal.record;

import androidx.annotation.Keep;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.nearx.track.internal.common.EventNetType;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\bH\b\u0081\b\u0018\u0000 W2\u00020\u0001:\u0001XB£\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001aJ\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001aJ\u0010\u0010&\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0010\u0010'\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b'\u0010 J\u0010\u0010(\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b*\u0010 J\u0010\u0010+\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b+\u0010 J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001aJ\u0010\u0010-\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b-\u0010 J°\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b0\u0010\u001aJ\u0010\u00101\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b1\u0010 J\u001a\u00103\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b7\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00108\u001a\u0004\b9\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00105\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u0010<R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\b>\u0010 R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010?\u001a\u0004\b@\u0010\"\"\u0004\bA\u0010BR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\bC\u0010\u001aR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\bD\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\bE\u0010\u001aR\"\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00108\u001a\u0004\bF\u0010\u001d\"\u0004\bG\u0010HR\"\u0010\u0010\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010=\u001a\u0004\bI\u0010 \"\u0004\bJ\u0010KR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010L\u001a\u0004\b\u0012\u0010)\"\u0004\bM\u0010NR\"\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010=\u001a\u0004\bO\u0010 \"\u0004\bP\u0010KR\"\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010=\u001a\u0004\bQ\u0010 \"\u0004\bR\u0010KR\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00105\u001a\u0004\bS\u0010\u001a\"\u0004\bT\u0010<R\"\u0010\u0016\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010=\u001a\u0004\bU\u0010 \"\u0004\bV\u0010K¨\u0006Y"}, d2 = {"Lcom/oplus/nearx/track/internal/record/TrackBean;", "", "", "event_group", "event_id", "", "event_time", "event_info", "", "event_time_type", "Lcom/oplus/nearx/track/internal/common/EventNetType;", "event_net_type", "event_access", "session_id", "sequence_id", "head_switch", "track_type", "", "is_realtime", "upload_type", DBTableConstants.DBHealthOriginDataTable.DATA_TYPE, "event_sample_intervals", "event_cache_status", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILcom/oplus/nearx/track/internal/common/EventNetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZIILjava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "component4", "component5", "()I", "component6", "()Lcom/oplus/nearx/track/internal/common/EventNetType;", "component7", "component8", "component9", "component10", "component11", "component12", "()Z", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILcom/oplus/nearx/track/internal/common/EventNetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZIILjava/lang/String;I)Lcom/oplus/nearx/track/internal/record/TrackBean;", "toString", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEvent_group", "getEvent_id", "J", "getEvent_time", "getEvent_info", "setEvent_info", "(Ljava/lang/String;)V", "I", "getEvent_time_type", "Lcom/oplus/nearx/track/internal/common/EventNetType;", "getEvent_net_type", "setEvent_net_type", "(Lcom/oplus/nearx/track/internal/common/EventNetType;)V", "getEvent_access", "getSession_id", "getSequence_id", "getHead_switch", "setHead_switch", "(J)V", "getTrack_type", "setTrack_type", "(I)V", "Z", "set_realtime", "(Z)V", "getUpload_type", "setUpload_type", "getData_type", "setData_type", "getEvent_sample_intervals", "setEvent_sample_intervals", "getEvent_cache_status", "setEvent_cache_status", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final /* data */ class TrackBean {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int data_type;

    @NotNull
    private final String event_access;
    private int event_cache_status;

    @NotNull
    private final String event_group;

    @NotNull
    private final String event_id;

    @NotNull
    private String event_info;

    @NotNull
    private EventNetType event_net_type;

    @NotNull
    private String event_sample_intervals;
    private final long event_time;
    private final int event_time_type;
    private long head_switch;
    private boolean is_realtime;

    @NotNull
    private final String sequence_id;

    @NotNull
    private final String session_id;
    private int track_type;
    private int upload_type;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/nearx/track/internal/record/TrackBean$a;", "", "<init>", "()V", "Lcom/oplus/nearx/track/internal/record/TrackBean;", "data", "Lorg/json/JSONObject;", "e", "(Lcom/oplus/nearx/track/internal/record/TrackBean;)Lorg/json/JSONObject;", "", "jsonString", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/nearx/track/internal/record/TrackBean;", "d", "name", "b", "(Ljava/lang/String;)Ljava/lang/String;", TypedValues.Custom.S_STRING, "c", "(Ljava/lang/String;)Ljava/lang/Object;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.nearx.track.internal.record.TrackBean$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @Nullable
        public final TrackBean a(@NotNull String jsonString) {
            Object objM4889constructorimpl;
            Intrinsics.checkParameterIsNotNull(jsonString, "jsonString");
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONObject jSONObject = new JSONObject(jsonString);
                Companion companion2 = TrackBean.INSTANCE;
                String strOptString = jSONObject.optString(companion2.b("event_group"));
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObj.optString(getJso…kBean::event_group.name))");
                String strOptString2 = jSONObject.optString(companion2.b("event_id"));
                Intrinsics.checkExpressionValueIsNotNull(strOptString2, "jsonObj.optString(getJso…rackBean::event_id.name))");
                long jOptLong = jSONObject.optLong(companion2.b("event_time"));
                String string = jSONObject.optJSONObject(companion2.b("event_info")).toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "jsonObj.optJSONObject(ge…nt_info.name)).toString()");
                int iOptInt = jSONObject.optInt(companion2.b("event_time_type"));
                String strOptString3 = jSONObject.optString(companion2.b("session_id"));
                Intrinsics.checkExpressionValueIsNotNull(strOptString3, "jsonObj.optString(getJso…ckBean::session_id.name))");
                String strOptString4 = jSONObject.optString(companion2.b("sequence_id"));
                Intrinsics.checkExpressionValueIsNotNull(strOptString4, "jsonObj.optString(getJso…kBean::sequence_id.name))");
                objM4889constructorimpl = Result.m4889constructorimpl(new TrackBean(strOptString, strOptString2, jOptLong, string, iOptInt, null, null, strOptString3, strOptString4, jSONObject.optLong("head_switch"), jSONObject.optInt("track_type"), false, jSONObject.optInt("upload_type"), jSONObject.optInt(DBTableConstants.DBHealthOriginDataTable.DATA_TYPE), null, 0, 51296, null));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            return (TrackBean) objM4889constructorimpl;
        }

        @NotNull
        public final String b(@NotNull String name) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            return Typography.dollar + name;
        }

        public final Object c(String string) {
            Object objM4889constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(new JSONObject(string));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m4895isFailureimpl(objM4889constructorimpl) ? string : objM4889constructorimpl;
        }

        @NotNull
        public final JSONObject d(@NotNull TrackBean data) throws JSONException {
            Intrinsics.checkParameterIsNotNull(data, "data");
            JSONObject jSONObject = new JSONObject();
            Companion companion = TrackBean.INSTANCE;
            jSONObject.put(companion.b("event_group"), data.getEvent_group());
            jSONObject.put(companion.b("event_id"), data.getEvent_id());
            jSONObject.put(companion.b("event_time"), data.getEvent_time());
            jSONObject.put(companion.b("event_time_type"), data.getEvent_time_type());
            jSONObject.put(companion.b("session_id"), data.getSession_id());
            jSONObject.put(companion.b("sequence_id"), data.getSequence_id());
            jSONObject.put(companion.b("event_info"), companion.c(data.getEvent_info()));
            jSONObject.put("head_switch", data.getHead_switch());
            return jSONObject;
        }

        @NotNull
        public final JSONObject e(@NotNull TrackBean data) throws JSONException {
            Intrinsics.checkParameterIsNotNull(data, "data");
            JSONObject jSONObjectD = d(data);
            jSONObjectD.put("head_switch", data.getHead_switch());
            jSONObjectD.put("track_type", data.getTrack_type());
            jSONObjectD.put("upload_type", data.getUpload_type());
            jSONObjectD.put(DBTableConstants.DBHealthOriginDataTable.DATA_TYPE, data.getData_type());
            return jSONObjectD;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public TrackBean(@NotNull String event_group, @NotNull String event_id, long j, @NotNull String event_info, int i, @NotNull EventNetType event_net_type, @NotNull String event_access, @NotNull String session_id, @NotNull String sequence_id, long j2, int i2, boolean z, int i3, int i4, @NotNull String event_sample_intervals, int i5) {
        Intrinsics.checkParameterIsNotNull(event_group, "event_group");
        Intrinsics.checkParameterIsNotNull(event_id, "event_id");
        Intrinsics.checkParameterIsNotNull(event_info, "event_info");
        Intrinsics.checkParameterIsNotNull(event_net_type, "event_net_type");
        Intrinsics.checkParameterIsNotNull(event_access, "event_access");
        Intrinsics.checkParameterIsNotNull(session_id, "session_id");
        Intrinsics.checkParameterIsNotNull(sequence_id, "sequence_id");
        Intrinsics.checkParameterIsNotNull(event_sample_intervals, "event_sample_intervals");
        this.event_group = event_group;
        this.event_id = event_id;
        this.event_time = j;
        this.event_info = event_info;
        this.event_time_type = i;
        this.event_net_type = event_net_type;
        this.event_access = event_access;
        this.session_id = session_id;
        this.sequence_id = sequence_id;
        this.head_switch = j2;
        this.track_type = i2;
        this.is_realtime = z;
        this.upload_type = i3;
        this.data_type = i4;
        this.event_sample_intervals = event_sample_intervals;
        this.event_cache_status = i5;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEvent_group() {
        return this.event_group;
    }

    /* renamed from: component10, reason: from getter */
    public final long getHead_switch() {
        return this.head_switch;
    }

    /* renamed from: component11, reason: from getter */
    public final int getTrack_type() {
        return this.track_type;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getIs_realtime() {
        return this.is_realtime;
    }

    /* renamed from: component13, reason: from getter */
    public final int getUpload_type() {
        return this.upload_type;
    }

    /* renamed from: component14, reason: from getter */
    public final int getData_type() {
        return this.data_type;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getEvent_sample_intervals() {
        return this.event_sample_intervals;
    }

    /* renamed from: component16, reason: from getter */
    public final int getEvent_cache_status() {
        return this.event_cache_status;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEvent_id() {
        return this.event_id;
    }

    /* renamed from: component3, reason: from getter */
    public final long getEvent_time() {
        return this.event_time;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getEvent_info() {
        return this.event_info;
    }

    /* renamed from: component5, reason: from getter */
    public final int getEvent_time_type() {
        return this.event_time_type;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final EventNetType getEvent_net_type() {
        return this.event_net_type;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getEvent_access() {
        return this.event_access;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getSession_id() {
        return this.session_id;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getSequence_id() {
        return this.sequence_id;
    }

    @NotNull
    public final TrackBean copy(@NotNull String event_group, @NotNull String event_id, long event_time, @NotNull String event_info, int event_time_type, @NotNull EventNetType event_net_type, @NotNull String event_access, @NotNull String session_id, @NotNull String sequence_id, long head_switch, int track_type, boolean is_realtime, int upload_type, int data_type, @NotNull String event_sample_intervals, int event_cache_status) {
        Intrinsics.checkParameterIsNotNull(event_group, "event_group");
        Intrinsics.checkParameterIsNotNull(event_id, "event_id");
        Intrinsics.checkParameterIsNotNull(event_info, "event_info");
        Intrinsics.checkParameterIsNotNull(event_net_type, "event_net_type");
        Intrinsics.checkParameterIsNotNull(event_access, "event_access");
        Intrinsics.checkParameterIsNotNull(session_id, "session_id");
        Intrinsics.checkParameterIsNotNull(sequence_id, "sequence_id");
        Intrinsics.checkParameterIsNotNull(event_sample_intervals, "event_sample_intervals");
        return new TrackBean(event_group, event_id, event_time, event_info, event_time_type, event_net_type, event_access, session_id, sequence_id, head_switch, track_type, is_realtime, upload_type, data_type, event_sample_intervals, event_cache_status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackBean)) {
            return false;
        }
        TrackBean trackBean = (TrackBean) other;
        return Intrinsics.areEqual(this.event_group, trackBean.event_group) && Intrinsics.areEqual(this.event_id, trackBean.event_id) && this.event_time == trackBean.event_time && Intrinsics.areEqual(this.event_info, trackBean.event_info) && this.event_time_type == trackBean.event_time_type && Intrinsics.areEqual(this.event_net_type, trackBean.event_net_type) && Intrinsics.areEqual(this.event_access, trackBean.event_access) && Intrinsics.areEqual(this.session_id, trackBean.session_id) && Intrinsics.areEqual(this.sequence_id, trackBean.sequence_id) && this.head_switch == trackBean.head_switch && this.track_type == trackBean.track_type && this.is_realtime == trackBean.is_realtime && this.upload_type == trackBean.upload_type && this.data_type == trackBean.data_type && Intrinsics.areEqual(this.event_sample_intervals, trackBean.event_sample_intervals) && this.event_cache_status == trackBean.event_cache_status;
    }

    public final int getData_type() {
        return this.data_type;
    }

    @NotNull
    public final String getEvent_access() {
        return this.event_access;
    }

    public final int getEvent_cache_status() {
        return this.event_cache_status;
    }

    @NotNull
    public final String getEvent_group() {
        return this.event_group;
    }

    @NotNull
    public final String getEvent_id() {
        return this.event_id;
    }

    @NotNull
    public final String getEvent_info() {
        return this.event_info;
    }

    @NotNull
    public final EventNetType getEvent_net_type() {
        return this.event_net_type;
    }

    @NotNull
    public final String getEvent_sample_intervals() {
        return this.event_sample_intervals;
    }

    public final long getEvent_time() {
        return this.event_time;
    }

    public final int getEvent_time_type() {
        return this.event_time_type;
    }

    public final long getHead_switch() {
        return this.head_switch;
    }

    @NotNull
    public final String getSequence_id() {
        return this.sequence_id;
    }

    @NotNull
    public final String getSession_id() {
        return this.session_id;
    }

    public final int getTrack_type() {
        return this.track_type;
    }

    public final int getUpload_type() {
        return this.upload_type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.event_group;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.event_id;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.event_time)) * 31;
        String str3 = this.event_info;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.event_time_type)) * 31;
        EventNetType eventNetType = this.event_net_type;
        int iHashCode4 = (iHashCode3 + (eventNetType != null ? eventNetType.hashCode() : 0)) * 31;
        String str4 = this.event_access;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.session_id;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.sequence_id;
        int iHashCode7 = (((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + Long.hashCode(this.head_switch)) * 31) + Integer.hashCode(this.track_type)) * 31;
        boolean z = this.is_realtime;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode8 = (((((iHashCode7 + i) * 31) + Integer.hashCode(this.upload_type)) * 31) + Integer.hashCode(this.data_type)) * 31;
        String str7 = this.event_sample_intervals;
        return ((iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31) + Integer.hashCode(this.event_cache_status);
    }

    public final boolean is_realtime() {
        return this.is_realtime;
    }

    public final void setData_type(int i) {
        this.data_type = i;
    }

    public final void setEvent_cache_status(int i) {
        this.event_cache_status = i;
    }

    public final void setEvent_info(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.event_info = str;
    }

    public final void setEvent_net_type(@NotNull EventNetType eventNetType) {
        Intrinsics.checkParameterIsNotNull(eventNetType, "<set-?>");
        this.event_net_type = eventNetType;
    }

    public final void setEvent_sample_intervals(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.event_sample_intervals = str;
    }

    public final void setHead_switch(long j) {
        this.head_switch = j;
    }

    public final void setTrack_type(int i) {
        this.track_type = i;
    }

    public final void setUpload_type(int i) {
        this.upload_type = i;
    }

    public final void set_realtime(boolean z) {
        this.is_realtime = z;
    }

    @NotNull
    public String toString() {
        return "TrackBean(event_group=" + this.event_group + ", event_id=" + this.event_id + ", event_time=" + this.event_time + ", event_info=" + this.event_info + ", event_time_type=" + this.event_time_type + ", event_net_type=" + this.event_net_type + ", event_access=" + this.event_access + ", session_id=" + this.session_id + ", sequence_id=" + this.sequence_id + ", head_switch=" + this.head_switch + ", track_type=" + this.track_type + ", is_realtime=" + this.is_realtime + ", upload_type=" + this.upload_type + ", data_type=" + this.data_type + ", event_sample_intervals=" + this.event_sample_intervals + ", event_cache_status=" + this.event_cache_status + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ TrackBean(java.lang.String r24, java.lang.String r25, long r26, java.lang.String r28, int r29, com.oplus.nearx.track.internal.common.EventNetType r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, long r34, int r36, boolean r37, int r38, int r39, java.lang.String r40, int r41, int r42, kotlin.jvm.internal.DefaultConstructorMarker r43) {
        /*
            r23 = this;
            r0 = r42
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto La
            r7 = r2
            goto Lc
        La:
            r7 = r26
        Lc:
            r1 = r0 & 8
            if (r1 == 0) goto L14
            java.lang.String r1 = ""
            r9 = r1
            goto L16
        L14:
            r9 = r28
        L16:
            r1 = r0 & 16
            r4 = 0
            if (r1 == 0) goto L1d
            r10 = r4
            goto L1f
        L1d:
            r10 = r29
        L1f:
            r1 = r0 & 32
            if (r1 == 0) goto L27
            com.oplus.nearx.track.internal.common.EventNetType r1 = com.oplus.nearx.track.internal.common.EventNetType.NET_TYPE_ALL_NET
            r11 = r1
            goto L29
        L27:
            r11 = r30
        L29:
            r1 = r0 & 64
            if (r1 == 0) goto L3b
            com.oplus.nearx.track.internal.utils.NetworkUtil r1 = com.oplus.nearx.track.internal.utils.NetworkUtil.c
            com.oplus.aiunit.vision.pf8 r5 = com.oplus.aiunit.vision.pf8.m
            android.content.Context r5 = r5.c()
            java.lang.String r1 = r1.c(r5)
            r12 = r1
            goto L3d
        L3b:
            r12 = r31
        L3d:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L49
            com.oplus.aiunit.vision.y4i r1 = com.oplus.aiunit.vision.y4i.b
            java.lang.String r1 = r1.a()
            r13 = r1
            goto L4b
        L49:
            r13 = r32
        L4b:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L5e
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            java.lang.String r5 = "UUID.randomUUID().toString()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r5)
            r14 = r1
            goto L60
        L5e:
            r14 = r33
        L60:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L66
            r15 = r2
            goto L68
        L66:
            r15 = r34
        L68:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            r2 = 1
            if (r1 == 0) goto L70
            r17 = r2
            goto L72
        L70:
            r17 = r36
        L72:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L79
            r18 = r2
            goto L7b
        L79:
            r18 = r37
        L7b:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L88
            com.oplus.nearx.track.internal.common.UploadType r1 = com.oplus.nearx.track.internal.common.UploadType.REALTIME
            int r1 = r1.getUploadType()
            r19 = r1
            goto L8a
        L88:
            r19 = r38
        L8a:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L97
            com.oplus.nearx.track.internal.common.DataType r1 = com.oplus.nearx.track.internal.common.DataType.BIZ
            int r1 = r1.getDataType()
            r20 = r1
            goto L99
        L97:
            r20 = r39
        L99:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto La2
            java.lang.String r1 = "[0-100000]"
            r21 = r1
            goto La4
        La2:
            r21 = r40
        La4:
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            if (r0 == 0) goto Lb3
            r22 = r4
            r5 = r24
            r6 = r25
            r4 = r23
            goto Lbb
        Lb3:
            r22 = r41
            r4 = r23
            r5 = r24
            r6 = r25
        Lbb:
            r4.<init>(r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.nearx.track.internal.record.TrackBean.<init>(java.lang.String, java.lang.String, long, java.lang.String, int, com.oplus.nearx.track.internal.common.EventNetType, java.lang.String, java.lang.String, java.lang.String, long, int, boolean, int, int, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
