package com.heytap.health.device.sportrecord.parse;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.sportrecord.bean.SportRecordV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/device/sportrecord/parse/SportRecordParseNative;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "device_data_sync_native_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SportRecordParseNative {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086 ¨\u0006\b"}, d2 = {"Lcom/heytap/health/device/sportrecord/parse/SportRecordParseNative$Companion;", "", "<init>", "()V", "parseSportRecord", "Lcom/heytap/health/device/sportrecord/bean/SportRecordV2;", "filePath", "", "device_data_sync_native_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final native SportRecordV2 parseSportRecord(@NotNull String filePath);

        public Companion() {
        }
    }

    static {
        System.loadLibrary("sport-record-parse");
    }
}
