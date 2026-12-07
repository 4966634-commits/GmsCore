package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\r\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/bwk;", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "type", "recordTypeKey", "", "recordType", "Lcom/oplus/aiunit/vision/oue;", "detail", "<init>", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Lcom/heytap/health/device_settings/health/SportHealthSetting;ILcom/oplus/aiunit/vision/oue;)V", "e", "()I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "d", "()Lcom/heytap/health/device_settings/health/SportHealthSetting;", "b", "c", "I", "f", "(I)V", "Lcom/oplus/aiunit/vision/oue;", "()Lcom/oplus/aiunit/vision/oue;", "DIALOG_CHECK_TYPE", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class bwk {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SportHealthSetting type;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SportHealthSetting recordTypeKey;

    /* renamed from: c, reason: from kotlin metadata */
    public int recordType;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final PrefStruct detail;

    /* renamed from: e, reason: from kotlin metadata */
    public final int DIALOG_CHECK_TYPE;

    public bwk(@NotNull SportHealthSetting type, @NotNull SportHealthSetting recordTypeKey, int i, @NotNull PrefStruct detail) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(recordTypeKey, "recordTypeKey");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.type = type;
        this.recordTypeKey = recordTypeKey;
        this.recordType = i;
        this.detail = detail;
        this.DIALOG_CHECK_TYPE = 1;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PrefStruct getDetail() {
        return this.detail;
    }

    /* renamed from: b, reason: from getter */
    public final int getRecordType() {
        return this.recordType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SportHealthSetting getRecordTypeKey() {
        return this.recordTypeKey;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SportHealthSetting getType() {
        return this.type;
    }

    public final int e() {
        return this.recordType == this.DIALOG_CHECK_TYPE ? com.heytap.health.settings.R$string.settings_health_auto_recognize_sport_record_type_one : com.heytap.health.settings.R$string.settings_health_auto_recognize_sport_record_type_two;
    }

    public final void f(int i) {
        this.recordType = i;
    }
}
