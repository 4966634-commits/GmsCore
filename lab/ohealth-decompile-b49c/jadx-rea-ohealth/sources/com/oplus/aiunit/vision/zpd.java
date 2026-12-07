package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.formula.SnoreHrvBeanV2;
import com.heytap.health.sleep.formula.SnoreOsaBean;
import com.heytap.health.sleep.formula.SnoreParameterBean;
import com.heytap.health.sleep.formula.SnoreSleepBean;
import com.heytap.health.sleep.formula.SnoreSpo2BeanV2;
import com.heytap.health.sleep.formula.formula.DeviceMsgBean;
import com.heytap.health.sleep.formula.formula.OsaHistBean;
import com.heytap.health.sleep.formula.formula.OsaStatisticsBean;
import com.heytap.health.sleep.formula.formula.OsaUserBean;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\n\u0010#\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00105\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010<\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010C\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010J\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010P\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010L\u001a\u0004\b(\u0010M\"\u0004\bN\u0010OR$\u0010V\u001a\u0004\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010R\u001a\u0004\b!\u0010S\"\u0004\bT\u0010UR\"\u0010X\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0007\u001a\u0004\b\u0012\u0010\b\"\u0004\bW\u0010\u0005¨\u0006Y"}, d2 = {"Lcom/oplus/aiunit/vision/zpd;", "", "", "date", "<init>", "(I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "b", "Lcom/heytap/health/sleep/bean/SleepDayBean;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/sleep/bean/SleepDayBean;", "t", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "sleepDayBean", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "c", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "d", "()Lcom/heytap/databaseengine/model/snore/OsaResultBean;", TtmlNode.TAG_P, "(Lcom/heytap/databaseengine/model/snore/OsaResultBean;)V", "lastOsaResultBean", "Lcom/heytap/health/sleep/formula/formula/OsaUserBean;", "Lcom/heytap/health/sleep/formula/formula/OsaUserBean;", "g", "()Lcom/heytap/health/sleep/formula/formula/OsaUserBean;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/sleep/formula/formula/OsaUserBean;)V", "osaUserBean", "Lcom/heytap/health/sleep/formula/formula/DeviceMsgBean;", "e", "Lcom/heytap/health/sleep/formula/formula/DeviceMsgBean;", "()Lcom/heytap/health/sleep/formula/formula/DeviceMsgBean;", "n", "(Lcom/heytap/health/sleep/formula/formula/DeviceMsgBean;)V", "deviceMsgBean", "Lcom/heytap/health/sleep/formula/SnoreSpo2BeanV2;", "f", "Lcom/heytap/health/sleep/formula/SnoreSpo2BeanV2;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/sleep/formula/SnoreSpo2BeanV2;", "y", "(Lcom/heytap/health/sleep/formula/SnoreSpo2BeanV2;)V", "spo2Bean", "Lcom/heytap/health/sleep/formula/SnoreSleepBean;", "Lcom/heytap/health/sleep/formula/SnoreSleepBean;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/sleep/formula/SnoreSleepBean;", "x", "(Lcom/heytap/health/sleep/formula/SnoreSleepBean;)V", "snoreSleepBean", "Lcom/heytap/health/sleep/formula/SnoreHrvBeanV2;", "Lcom/heytap/health/sleep/formula/SnoreHrvBeanV2;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/sleep/formula/SnoreHrvBeanV2;", "u", "(Lcom/heytap/health/sleep/formula/SnoreHrvBeanV2;)V", "snoreHrvBeanV2", "Lcom/heytap/health/sleep/formula/SnoreOsaBean;", "Lcom/heytap/health/sleep/formula/SnoreOsaBean;", "j", "()Lcom/heytap/health/sleep/formula/SnoreOsaBean;", "v", "(Lcom/heytap/health/sleep/formula/SnoreOsaBean;)V", "snoreOsaBean", "Lcom/heytap/health/sleep/formula/SnoreParameterBean;", "Lcom/heytap/health/sleep/formula/SnoreParameterBean;", "k", "()Lcom/heytap/health/sleep/formula/SnoreParameterBean;", "w", "(Lcom/heytap/health/sleep/formula/SnoreParameterBean;)V", "snoreParameterBean", "Lcom/heytap/health/sleep/formula/formula/OsaStatisticsBean;", "Lcom/heytap/health/sleep/formula/formula/OsaStatisticsBean;", "()Lcom/heytap/health/sleep/formula/formula/OsaStatisticsBean;", "r", "(Lcom/heytap/health/sleep/formula/formula/OsaStatisticsBean;)V", "osaStatisticsBean", "Lcom/heytap/health/sleep/formula/formula/OsaHistBean;", "Lcom/heytap/health/sleep/formula/formula/OsaHistBean;", "()Lcom/heytap/health/sleep/formula/formula/OsaHistBean;", "q", "(Lcom/heytap/health/sleep/formula/formula/OsaHistBean;)V", "osaHistBean", "o", "fromType", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class zpd {

    /* renamed from: a, reason: from kotlin metadata */
    public final int date;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public SleepDayBean sleepDayBean;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public OsaResultBean lastOsaResultBean;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public OsaUserBean osaUserBean;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public DeviceMsgBean deviceMsgBean;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public SnoreSpo2BeanV2 spo2Bean;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public SnoreSleepBean snoreSleepBean;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public SnoreHrvBeanV2 snoreHrvBeanV2;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public SnoreOsaBean snoreOsaBean;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public SnoreParameterBean snoreParameterBean;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public OsaStatisticsBean osaStatisticsBean;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public OsaHistBean osaHistBean;

    /* renamed from: m, reason: from kotlin metadata */
    public int fromType;

    public zpd(int i) {
        this.date = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final DeviceMsgBean getDeviceMsgBean() {
        return this.deviceMsgBean;
    }

    /* renamed from: c, reason: from getter */
    public final int getFromType() {
        return this.fromType;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final OsaResultBean getLastOsaResultBean() {
        return this.lastOsaResultBean;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final OsaHistBean getOsaHistBean() {
        return this.osaHistBean;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final OsaStatisticsBean getOsaStatisticsBean() {
        return this.osaStatisticsBean;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final OsaUserBean getOsaUserBean() {
        return this.osaUserBean;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final SleepDayBean getSleepDayBean() {
        return this.sleepDayBean;
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final SnoreHrvBeanV2 getSnoreHrvBeanV2() {
        return this.snoreHrvBeanV2;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final SnoreOsaBean getSnoreOsaBean() {
        return this.snoreOsaBean;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final SnoreParameterBean getSnoreParameterBean() {
        return this.snoreParameterBean;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final SnoreSleepBean getSnoreSleepBean() {
        return this.snoreSleepBean;
    }

    @Nullable
    /* renamed from: m, reason: from getter */
    public final SnoreSpo2BeanV2 getSpo2Bean() {
        return this.spo2Bean;
    }

    public final void n(@Nullable DeviceMsgBean deviceMsgBean) {
        this.deviceMsgBean = deviceMsgBean;
    }

    public final void o(int i) {
        this.fromType = i;
    }

    public final void p(@Nullable OsaResultBean osaResultBean) {
        this.lastOsaResultBean = osaResultBean;
    }

    public final void q(@Nullable OsaHistBean osaHistBean) {
        this.osaHistBean = osaHistBean;
    }

    public final void r(@Nullable OsaStatisticsBean osaStatisticsBean) {
        this.osaStatisticsBean = osaStatisticsBean;
    }

    public final void s(@Nullable OsaUserBean osaUserBean) {
        this.osaUserBean = osaUserBean;
    }

    public final void t(@Nullable SleepDayBean sleepDayBean) {
        this.sleepDayBean = sleepDayBean;
    }

    public final void u(@Nullable SnoreHrvBeanV2 snoreHrvBeanV2) {
        this.snoreHrvBeanV2 = snoreHrvBeanV2;
    }

    public final void v(@Nullable SnoreOsaBean snoreOsaBean) {
        this.snoreOsaBean = snoreOsaBean;
    }

    public final void w(@Nullable SnoreParameterBean snoreParameterBean) {
        this.snoreParameterBean = snoreParameterBean;
    }

    public final void x(@Nullable SnoreSleepBean snoreSleepBean) {
        this.snoreSleepBean = snoreSleepBean;
    }

    public final void y(@Nullable SnoreSpo2BeanV2 snoreSpo2BeanV2) {
        this.spo2Bean = snoreSpo2BeanV2;
    }
}
