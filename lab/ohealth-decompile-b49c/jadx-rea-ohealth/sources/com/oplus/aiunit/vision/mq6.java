package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.ECGRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/databaseengine/model/ECGRecord;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/model/ECGRecord;)Z", "operation_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class mq6 {
    public static final boolean a(@NotNull ECGRecord eCGRecord) {
        Intrinsics.checkNotNullParameter(eCGRecord, "<this>");
        return (TextUtils.isEmpty(eCGRecord.getEcgAppVersion()) || TextUtils.isEmpty(eCGRecord.getUserInfo())) ? false : true;
    }
}
