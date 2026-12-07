package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001f2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010#R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010'¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/qa6;", "", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)V", "", "lastCheckUpdateTimeKey", "", "lastCheckUpdateTime", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;J)V", "intervalParamsKey", "partingProductMinutes", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "", "b", "()Z", "e", "c", "()J", "enableRandomTimeRequest", "d", "(ZLjava/lang/String;Ljava/lang/String;)V", CmcdData.STREAMING_FORMAT_HLS, "(J)V", "timeParams", "f", "(Ljava/lang/String;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/wfa;", "Lcom/oplus/aiunit/vision/wfa;", "intervalTimeParams", "J", "Lcom/oplus/aiunit/vision/n2b;", "Lcom/oplus/aiunit/vision/n2b;", "logger", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class qa6 {

    /* renamed from: a, reason: from kotlin metadata */
    public IntervalTimeParams intervalTimeParams;

    /* renamed from: b, reason: from kotlin metadata */
    public long lastCheckUpdateTime;

    /* renamed from: c, reason: from kotlin metadata */
    public final n2b logger;
    public static final List<Long> d = CollectionsKt.listOf((Object[]) new Long[]{0L, 0L, 0L, 0L, 0L, 0L});

    public qa6(@NotNull CloudConfigCtrl cloudConfigCtrl) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        this.intervalTimeParams = new IntervalTimeParams(0L, 0L, 0L, 0L, 0L, 31, null);
        this.logger = cloudConfigCtrl.getLogger();
    }

    public final List<Long> a(String timeParams) {
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) timeParams, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 6) {
                n2b.b(this.logger, "Delay", "服务端设置未配置离散参数或格式不正确", null, null, 12, null);
                return d;
            }
            long j = 60;
            long j2 = 1000;
            return CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(Long.parseLong((String) listSplit$default.get(0))), Long.valueOf(RangesKt.random(new LongRange(Long.parseLong((String) listSplit$default.get(1)) * j * j2, Long.parseLong((String) listSplit$default.get(2)) * j * j2), Random.INSTANCE)), Long.valueOf(Long.parseLong((String) listSplit$default.get(3)) * j * j2), Long.valueOf(Long.parseLong((String) listSplit$default.get(4)) * j * j2), Long.valueOf(Long.parseLong((String) listSplit$default.get(5)) * j * j2)});
        } catch (Exception unused) {
            n2b.b(this.logger, "Delay", "服务端设置未配置离散参数或格式不正确", null, null, 12, null);
            return d;
        }
    }

    public final boolean b() {
        return this.intervalTimeParams.getDecentralizedSwitch() == 1;
    }

    public final long c() {
        long discreteTime2;
        long j = this.lastCheckUpdateTime;
        IntervalTimeParams intervalTimeParams = this.intervalTimeParams;
        if (System.currentTimeMillis() - j >= intervalTimeParams.getMaxInterval()) {
            n2b.b(this.logger, "Delay", "离散时间1: " + (intervalTimeParams.getDiscreteTime1() / 1000) + "seconds", null, null, 12, null);
            discreteTime2 = intervalTimeParams.getDiscreteTime1();
        } else {
            n2b.b(this.logger, "Delay", "离散时间2: " + (intervalTimeParams.getDiscreteTime2() / 1000) + "seconds", null, null, 12, null);
            discreteTime2 = intervalTimeParams.getDiscreteTime2();
        }
        long jRandom = RangesKt.random(new LongRange(0L, discreteTime2), Random.INSTANCE);
        n2b.b(this.logger, "Delay", "请求延迟时间: " + (jRandom / 1000) + "seconds", null, null, 12, null);
        return jRandom;
    }

    public final void d(boolean enableRandomTimeRequest, @NotNull String intervalParamsKey, @NotNull String lastCheckUpdateTimeKey) {
        Intrinsics.checkParameterIsNotNull(intervalParamsKey, "intervalParamsKey");
        Intrinsics.checkParameterIsNotNull(lastCheckUpdateTimeKey, "lastCheckUpdateTimeKey");
        gnh gnhVar = gnh.f;
        String strD = gnh.d(gnhVar, intervalParamsKey, null, 2, null);
        h(gnh.b(gnhVar, lastCheckUpdateTimeKey, 0L, 2, null));
        if (TextUtils.isEmpty(strD)) {
            if (enableRandomTimeRequest) {
                f("1,1440,2880,10080,3,10");
            } else {
                f("0,0,0,0,0,0");
            }
        } else if (strD != null) {
            f(strD);
        }
        n2b.b(this.logger, "Delay", "intervalParameter is " + this.intervalTimeParams, null, null, 12, null);
    }

    public final boolean e() {
        long j = this.lastCheckUpdateTime;
        long intervalRandom = this.intervalTimeParams.getIntervalRandom();
        if (System.currentTimeMillis() - j >= intervalRandom) {
            return true;
        }
        n2b.b(this.logger, "Delay", "当前时间不满足请求必须间隔时间:" + ((intervalRandom / 1000) / 60) + "minutes", null, null, 12, null);
        return false;
    }

    public final void f(String timeParams) {
        IntervalTimeParams intervalTimeParams = new IntervalTimeParams(0L, 0L, 0L, 0L, 0L, 31, null);
        List<Long> listA = a(timeParams);
        intervalTimeParams.f(listA.get(0).longValue());
        intervalTimeParams.i(listA.get(1).longValue());
        intervalTimeParams.j(listA.get(2).longValue());
        intervalTimeParams.g(listA.get(3).longValue());
        intervalTimeParams.h(listA.get(4).longValue());
        this.intervalTimeParams = intervalTimeParams;
    }

    public final void g(@NotNull String intervalParamsKey, @NotNull String partingProductMinutes) {
        Intrinsics.checkParameterIsNotNull(intervalParamsKey, "intervalParamsKey");
        Intrinsics.checkParameterIsNotNull(partingProductMinutes, "partingProductMinutes");
        f(partingProductMinutes);
        gnh.f.g(intervalParamsKey, partingProductMinutes);
    }

    public final void h(long lastCheckUpdateTime) {
        this.lastCheckUpdateTime = lastCheckUpdateTime;
    }

    public final void i(@NotNull String lastCheckUpdateTimeKey, long lastCheckUpdateTime) {
        Intrinsics.checkParameterIsNotNull(lastCheckUpdateTimeKey, "lastCheckUpdateTimeKey");
        h(lastCheckUpdateTime);
        gnh.f.f(lastCheckUpdateTimeKey, lastCheckUpdateTime);
    }
}
