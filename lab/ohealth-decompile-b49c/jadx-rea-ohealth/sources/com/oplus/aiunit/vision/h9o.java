package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/h9o;", "", "<init>", "()V", "", "tag", "message", "", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "stat", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/model/sunshine/SunshineStat;)Z", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class h9o {

    @NotNull
    public static final h9o a = new h9o();

    public final boolean a(@NotNull SunshineStat stat) {
        Intrinsics.checkNotNullParameter(stat, "stat");
        return StringsKt.contains$default((CharSequence) stat.getDataClient(), (CharSequence) ":", false, 2, (Object) null) || stat.getTotalDuration() > 0;
    }

    public final void b(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        f2b.c(tag, message);
    }
}
