package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.DevSingleSigns;
import com.heytap.health.health.insight.SingleDimenType;
import com.heytap.health.insight.CommonSpContent;
import com.heytap.sporthealth.blib.Consistents;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b#\u0010$J3\u0010(\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0%H\u0002¢\u0006\u0004\b(\u0010)J9\u0010,\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100%2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0*H\u0002¢\u0006\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/aaa;", "", "<init>", "()V", "Lcom/heytap/health/health/insight/SingleDimenType;", "dimenType", "", TtmlNode.TAG_P, "(Lcom/heytap/health/health/insight/SingleDimenType;)Z", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "o", "(Lcom/heytap/health/health/insight/DevSignsData;)Z", "", "C", "(Lcom/heytap/health/health/insight/DevSignsData;)V", "", "anaType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Z", "z", "(Lcom/heytap/health/health/insight/SingleDimenType;)V", "u", "(Ljava/lang/String;)V", "", "time", CmcdData.STREAM_TYPE_LIVE, "(J)Z", "t", "(J)V", "code", "n", "(JLjava/lang/String;)Z", CmcdData.STREAMING_FORMAT_SS, "()J", "y", "(JLjava/lang/String;)V", "Lkotlin/Function0;", "fetchSpContent", "clearSpContent", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Z", "Lkotlin/Function1;", "putSpContent", "x", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class aaa {
    public static final String A() {
        String strI = sba.I();
        Intrinsics.checkNotNullExpressionValue(strI, "getSingleDimenNotifyFreq(...)");
        return strI;
    }

    public static final Unit B(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("InsightFreqControl", "saveSingleDimenNotifyMsg:" + it);
        sba.A0(it);
        return Unit.INSTANCE;
    }

    public static final String j() {
        String strM = sba.m();
        Intrinsics.checkNotNullExpressionValue(strM, "getCrossAnaNotifyFreq(...)");
        return strM;
    }

    public static final Unit k() {
        sba.l0("");
        return Unit.INSTANCE;
    }

    public static final String q() {
        String strI = sba.I();
        Intrinsics.checkNotNullExpressionValue(strI, "getSingleDimenNotifyFreq(...)");
        return strI;
    }

    public static final Unit r() {
        sba.A0("");
        return Unit.INSTANCE;
    }

    public static final Unit v(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("InsightFreqControl", "saveCrossAnaNotifyMsg:" + it);
        sba.l0(it);
        return Unit.INSTANCE;
    }

    public static final String w() {
        String strM = sba.m();
        Intrinsics.checkNotNullExpressionValue(strM, "getCrossAnaNotifyFreq(...)");
        return strM;
    }

    public final void C(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        f2b.o("InsightFreqControl", "saveUnBaseData " + z45.u(devSignsData.getUpdateTime()));
        try {
            sba.x0(GsonUtil.e(devSignsData));
        } catch (Exception e) {
            f2b.g("InsightFreqControl", "saveUnBaseData error:" + e.getMessage());
        }
    }

    public final boolean i(@NotNull String anaType) {
        Intrinsics.checkNotNullParameter(anaType, "anaType");
        boolean zM = m(anaType, new Function0() { // from class: com.oplus.aiunit.vision.y9a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return aaa.j();
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.z9a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return aaa.k();
            }
        });
        f2b.o("InsightFreqControl", "canCrossAnaSendNotify " + anaType + " :" + zM);
        return zM;
    }

    public final boolean l(long time) {
        long j = sba.j();
        boolean z = time > j;
        f2b.o("InsightFreqControl", "canSendCrossAnaData " + z + Consistents.SPLIT_DOS + time + Consistents.SPLIT_DOS + j);
        return z;
    }

    public final boolean m(String dimenType, Function0<String> fetchSpContent, Function0<Unit> clearSpContent) {
        String strInvoke = fetchSpContent.invoke();
        String strU = hnh.l().u("user_ssoid", iln.a);
        if (strInvoke.length() == 0) {
            f2b.o("InsightFreqControl", "canSendNotify " + dimenType + ", sp content is null, return true");
            return true;
        }
        try {
            String str = dimenType + strU;
            CommonSpContent commonSpContent = (CommonSpContent) GsonUtil.d(strInvoke, String.class, CommonSpContent.class).get(str);
            if (commonSpContent == null) {
                f2b.o("InsightFreqControl", "oriContent:" + strInvoke + ", key:" + str);
                return true;
            }
            f2b.o("InsightFreqControl", "canSendNotify " + dimenType + " lastTime:" + commonSpContent.getLastTime() + ",curTime:" + System.currentTimeMillis() + ",days:" + z45.c(commonSpContent.getLastTime(), System.currentTimeMillis()));
            return z45.c(commonSpContent.getLastTime(), System.currentTimeMillis()) > 7;
        } catch (Exception e) {
            f2b.g("InsightFreqControl", "saveSendNotify " + strInvoke + Consistents.SPLIT_DOS + e.getMessage() + Consistents.CONTACT_DOS);
            clearSpContent.invoke();
            return true;
        }
    }

    public final boolean n(long time, @NotNull String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        long jH = sba.H(code, 0L);
        boolean z = time > jH;
        f2b.o("InsightFreqControl", "canSendSignsData:  " + z + ", code:" + code + Consistents.SPLIT_DOS + time + Consistents.SPLIT_DOS + jH);
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v4 */
    public final boolean o(@NotNull DevSignsData devSignsData) {
        ?? r18;
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        String strE = sba.E();
        if (strE == null || strE.length() == 0) {
            f2b.o("InsightFreqControl", "canSendUnBaseData unbaseData sp is null,return true");
            return true;
        }
        try {
            DevSignsData devSignsData2 = (DevSignsData) GsonUtil.a(strE, DevSignsData.class);
            if (!Intrinsics.areEqual(devSignsData2.getSsoid(), devSignsData.getSsoid())) {
                f2b.o("InsightFreqControl", "different user, return true");
                return true;
            }
            if (!Intrinsics.areEqual(z45.t(devSignsData2.getUpdateTime()), z45.t(devSignsData.getUpdateTime()))) {
                f2b.o("InsightFreqControl", "canSendUnBaseData not same day, sendlastTime:" + z45.u(devSignsData2.getUpdateTime()) + ", netTime:" + z45.u(devSignsData.getUpdateTime()));
                return true;
            }
            try {
                if (devSignsData2.getSignsType() != devSignsData.getSignsType()) {
                    f2b.o("InsightFreqControl", "canSendUnBaseData different unbase data:" + devSignsData2.getSignsType() + SmartXAxisRenderer.STR + devSignsData.getSignsType());
                    return true;
                }
                List<DevSingleSigns> details = devSignsData2.getSignsDataContent().getDetails();
                int totalBaseLineDays = details.get(0).getTotalBaseLineDays();
                int curBaseLineDays = details.get(0).getCurBaseLineDays();
                int totalBaseLineDays2 = details.get(1).getTotalBaseLineDays();
                int curBaseLineDays2 = details.get(1).getCurBaseLineDays();
                int totalBaseLineDays3 = details.get(0).getTotalBaseLineDays();
                int curBaseLineDays3 = details.get(0).getCurBaseLineDays();
                int totalBaseLineDays4 = details.get(1).getTotalBaseLineDays();
                int curBaseLineDays4 = details.get(1).getCurBaseLineDays();
                f2b.o("InsightFreqControl", "unbaseSp:(" + totalBaseLineDays + "-" + curBaseLineDays + Consistents.SPLIT_DOS + totalBaseLineDays2 + "-" + curBaseLineDays2 + "),devData:(" + totalBaseLineDays3 + "-" + curBaseLineDays3 + Consistents.SPLIT_DOS + totalBaseLineDays4 + "-" + curBaseLineDays4 + "),lastTime:" + z45.u(devSignsData2.getUpdateTime()) + ", netTime:" + z45.u(devSignsData.getUpdateTime()));
                boolean z = (totalBaseLineDays == totalBaseLineDays3 && curBaseLineDays == curBaseLineDays3 && totalBaseLineDays2 == totalBaseLineDays4 && curBaseLineDays2 == curBaseLineDays4) ? false : true;
                f2b.o("InsightFreqControl", "canSendUnBaseData:" + z);
                return z;
            } catch (Exception e) {
                e = e;
                this = this;
                f2b.g("InsightFreqControl", "canSendUnBaseData error:" + e.getMessage());
                return r18;
            }
        } catch (Exception e2) {
            e = e2;
            r18 = 1;
        }
    }

    public final boolean p(@NotNull SingleDimenType dimenType) {
        Intrinsics.checkNotNullParameter(dimenType, "dimenType");
        boolean zM = m(dimenType.toString(), new Function0() { // from class: com.oplus.aiunit.vision.u9a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return aaa.q();
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.v9a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return aaa.r();
            }
        });
        f2b.o("InsightFreqControl", "canSingleDimenSendNotify " + dimenType + " :" + zM);
        return zM;
    }

    public final long s() {
        return sba.j();
    }

    public final void t(long time) {
        long jS = s();
        f2b.o("InsightFreqControl", "saveCrossAnaDataMsg:" + time + ", lastModified:" + jS);
        if (time > jS) {
            sba.j0(time);
        }
    }

    public final void u(@NotNull String anaType) {
        Intrinsics.checkNotNullParameter(anaType, "anaType");
        x(anaType, new Function0() { // from class: com.oplus.aiunit.vision.w9a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return aaa.w();
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.x9a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aaa.v((String) obj);
            }
        });
    }

    public final void x(String dimenType, Function0<String> fetchSpContent, Function1<? super String, Unit> putSpContent) {
        f2b.o("InsightFreqControl", "saveSendNotify " + dimenType);
        String strU = hnh.l().u("user_ssoid", iln.a);
        Intrinsics.checkNotNull(strU);
        CommonSpContent commonSpContent = new CommonSpContent(dimenType, strU, System.currentTimeMillis());
        String strInvoke = fetchSpContent.invoke();
        if (strInvoke.length() == 0) {
            HashMap map = new HashMap();
            map.put(dimenType + strU, commonSpContent);
            String strE = GsonUtil.e(map);
            Intrinsics.checkNotNullExpressionValue(strE, "toJson(...)");
            putSpContent.invoke(strE);
            return;
        }
        try {
            HashMap mapD = GsonUtil.d(strInvoke, String.class, CommonSpContent.class);
            Intrinsics.checkNotNull(mapD);
            mapD.put(dimenType + strU, commonSpContent);
            String strE2 = GsonUtil.e(mapD);
            Intrinsics.checkNotNullExpressionValue(strE2, "toJson(...)");
            putSpContent.invoke(strE2);
        } catch (Exception e) {
            f2b.g("InsightFreqControl", "saveSendNotify " + e.getMessage());
        }
    }

    public final void y(long time, @NotNull String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        f2b.o("InsightFreqControl", "saveSignsDataMsg:" + time + ", code: " + code);
        sba.z0(time, code);
    }

    public final void z(@NotNull SingleDimenType dimenType) {
        Intrinsics.checkNotNullParameter(dimenType, "dimenType");
        x(dimenType.toString(), new Function0() { // from class: com.oplus.aiunit.vision.s9a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return aaa.A();
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.t9a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aaa.B((String) obj);
            }
        });
    }
}
