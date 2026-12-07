package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.PhoneMsgUtil;
import com.oplus.nearx.track.internal.utils.TrackParseUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/l5l;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class l5l {
    public static final l5l a = new l5l();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/l5l$a", "Lcom/oplus/aiunit/vision/z07;", "Lcom/oplus/aiunit/vision/i17;", "entity", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/i17;)Z", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class a extends z07 {
        @Override // com.oplus.aiunit.vision.z07
        public boolean a(@NotNull i17 entity) throws JSONException, SecurityException {
            Intrinsics.checkParameterIsNotNull(entity, "entity");
            TrackApi trackApiH = TrackApi.INSTANCE.h(entity.moduleId);
            JSONObject jSONObject = new JSONObject();
            TrackParseUtil.b.e(entity, jSONObject);
            trackApiH.K("$preset_event", "$app_crash", jSONObject);
            Logger.b(upn.b(), "TrackCrash", "recordException----->" + entity.exception, null, null, 12, null);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/oplus/aiunit/vision/l5l$b", "Lcom/oplus/aiunit/vision/qr9;", "Ljava/lang/Thread;", "t", "", "e", "", "c", "(Ljava/lang/Thread;Ljava/lang/Throwable;)Z", "", "b", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/lrn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/lrn;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements qr9 {
        @Override // com.oplus.aiunit.vision.qr9
        @Nullable
        public lrn a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.qr9
        @NotNull
        public String b() {
            return String.valueOf(PhoneMsgUtil.t.x());
        }

        @Override // com.oplus.aiunit.vision.qr9
        public boolean c(@Nullable Thread t, @Nullable Throwable e) {
            return true;
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/oplus/aiunit/vision/l5l$c", "Lcom/oplus/aiunit/vision/qr9;", "Ljava/lang/Thread;", "t", "", "e", "", "c", "(Ljava/lang/Thread;Ljava/lang/Throwable;)Z", "", "b", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/lrn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/lrn;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class c implements qr9 {
        @Override // com.oplus.aiunit.vision.qr9
        @Nullable
        public lrn a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.qr9
        @NotNull
        public String b() {
            return "3.4.21";
        }

        @Override // com.oplus.aiunit.vision.qr9
        public boolean c(@NotNull Thread t, @NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            Intrinsics.checkParameterIsNotNull(e, "e");
            return StringsKt.contains$default((CharSequence) upn.c(e), (CharSequence) "com.oplus.nearx.track", false, 2, (Object) null);
        }
    }

    public final void a() {
        z07.b(new a());
        TrackApi trackApiI = TrackApi.INSTANCE.i();
        if ((trackApiI != null ? trackApiI.p() : null) == null && trackApiI != null) {
            trackApiI.D(new b());
        }
        qpn.a(pf8.m.c(), 30388L).c(new c());
    }
}
