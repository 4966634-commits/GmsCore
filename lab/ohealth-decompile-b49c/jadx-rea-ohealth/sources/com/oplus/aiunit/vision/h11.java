package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\f\u001a\u00020\u000b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00122\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/h11;", "", "<init>", "()V", "", "Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceCompleteness;", "list", "Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceRealtimeCompleteness;", "realtimeList", "Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceHashCompleteness;", "hashList", "Lorg/json/JSONObject;", "d", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lorg/json/JSONObject;", "Lcom/oplus/aiunit/vision/ap9;", "data", "f", "(Lcom/oplus/aiunit/vision/ap9;)Lorg/json/JSONObject;", "", "jsonString", "b", "(Ljava/lang/String;)Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceCompleteness;", "c", "(Ljava/lang/String;)Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceRealtimeCompleteness;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/nearx/track/internal/storage/db/app/balance/entity/BalanceHashCompleteness;", "e", "(Ljava/util/List;)Ljava/lang/String;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class h11 {
    public static final h11 a = new h11();

    @Nullable
    public final BalanceHashCompleteness a(@NotNull String jsonString) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(jsonString, "jsonString");
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(jsonString);
            long jOptLong = jSONObject.optLong("_id");
            long jOptLong2 = jSONObject.optLong("eventTime");
            long jOptLong3 = jSONObject.optLong("createNum");
            long jOptLong4 = jSONObject.optLong("uploadNum");
            String strOptString = jSONObject.optString("sequenceId");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObj.optString(Balanc…eteness::sequenceId.name)");
            objM4889constructorimpl = Result.m4889constructorimpl(new BalanceHashCompleteness(jOptLong, jOptLong2, jOptLong3, jOptLong4, strOptString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (BalanceHashCompleteness) objM4889constructorimpl;
    }

    @Nullable
    public final BalanceCompleteness b(@NotNull String jsonString) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(jsonString, "jsonString");
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(jsonString);
            long jOptLong = jSONObject.optLong("_id");
            long jOptLong2 = jSONObject.optLong("eventTime");
            long jOptLong3 = jSONObject.optLong("createNum");
            long jOptLong4 = jSONObject.optLong("uploadNum");
            String strOptString = jSONObject.optString("sequenceId");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObj.optString(Balanc…eteness::sequenceId.name)");
            objM4889constructorimpl = Result.m4889constructorimpl(new BalanceCompleteness(jOptLong, jOptLong2, jOptLong3, jOptLong4, strOptString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (BalanceCompleteness) objM4889constructorimpl;
    }

    @Nullable
    public final BalanceRealtimeCompleteness c(@NotNull String jsonString) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(jsonString, "jsonString");
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(jsonString);
            long jOptLong = jSONObject.optLong("_id");
            long jOptLong2 = jSONObject.optLong("eventTime");
            long jOptLong3 = jSONObject.optLong("createNum");
            long jOptLong4 = jSONObject.optLong("uploadNum");
            String strOptString = jSONObject.optString("sequenceId");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObj.optString(Balanc…eteness::sequenceId.name)");
            objM4889constructorimpl = Result.m4889constructorimpl(new BalanceRealtimeCompleteness(jOptLong, jOptLong2, jOptLong3, jOptLong4, strOptString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (BalanceRealtimeCompleteness) objM4889constructorimpl;
    }

    @NotNull
    public final JSONObject d(@Nullable List<BalanceCompleteness> list, @Nullable List<BalanceRealtimeCompleteness> realtimeList, @Nullable List<BalanceHashCompleteness> hashList) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        h11 h11Var = a;
        jSONObject.put("event_completeness", h11Var.e(list));
        jSONObject.put("r_event_completeness", h11Var.e(realtimeList));
        jSONObject.put("hash_event_completeness", h11Var.e(hashList));
        return jSONObject;
    }

    public final String e(List<? extends ap9> list) {
        List<? extends ap9> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        Iterator<? extends ap9> it = list.iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next().toString());
            stringBuffer.append(Consistents.CONTACT_DOS);
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        stringBuffer.append("}");
        String string = stringBuffer.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "buffer.toString()");
        return string;
    }

    @NotNull
    public final JSONObject f(@NotNull ap9 data) throws JSONException {
        Intrinsics.checkParameterIsNotNull(data, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_id", data.get_id());
        jSONObject.put("eventTime", data.getEventTime());
        jSONObject.put("createNum", data.getCreateNum());
        jSONObject.put("uploadNum", data.getUploadNum());
        jSONObject.put("sequenceId", data.getSequenceId());
        return jSONObject;
    }
}
