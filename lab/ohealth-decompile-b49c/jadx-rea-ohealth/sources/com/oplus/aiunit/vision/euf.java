package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.bean.SportCellInfo;
import com.heytap.sports.recommend.bean.SportWorkingInfo;
import com.heytap.sports.recommend.ui.UploadSelectedData;
import com.heytap.sports.recommend.ui.UserAnswer;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u0012J\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0003J\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u0012J\u001f\u0010 \u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0010H\u0000¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0010H\u0000¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0010¢\u0006\u0004\b%\u0010\u0012J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010)\u001a\u00020&¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0010¢\u0006\u0004\b,\u0010\u0012J\u001f\u0010/\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00042\b\b\u0002\u0010.\u001a\u00020\u0010¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0004¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u0004\u0018\u0001032\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00102\u0006\u00104\u001a\u0002032\u0006\u00109\u001a\u00020\tH\u0000¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0004\b<\u0010\u000fJ\u0015\u0010>\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\t¢\u0006\u0004\b>\u0010\u000fJ\u000f\u0010?\u001a\u0004\u0018\u000103¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\u0016¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0010¢\u0006\u0004\bD\u0010\u0012J\u0015\u0010E\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\bE\u0010\u0015J\r\u0010F\u001a\u00020\u0010¢\u0006\u0004\bF\u0010\u0012J\u0015\u0010H\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u0010¢\u0006\u0004\bH\u0010\u0015J\r\u0010I\u001a\u00020\u0006¢\u0006\u0004\bI\u0010\u0003J\u000f\u0010J\u001a\u00020\tH\u0000¢\u0006\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020L8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lcom/oplus/aiunit/vision/euf;", "", "<init>", "()V", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "healthData", "", "q", "(Lcom/heytap/sports/recommend/bean/HealthStatus;)V", "", "key", "y", "(Ljava/lang/String;)Ljava/lang/String;", "scope", "e", "(Ljava/lang/String;)V", "", "r", "()Z", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, ExifInterface.LONGITUDE_EAST, "(Z)V", "", "k", "()I", "state", "D", "(I)V", CmcdData.STREAMING_FORMAT_SS, "w", "b", "defaultValue", "o", "(Ljava/lang/String;Z)Z", "value", "x", "(Ljava/lang/String;Z)V", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sports/recommend/ui/UploadSelectedData;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/sports/recommend/ui/UploadSelectedData;", "uploadSelectedData", UserInfo.SEX_FEMALE, "(ZLcom/heytap/sports/recommend/ui/UploadSelectedData;)V", "u", "healthStatusData", "updateUI", "G", "(Lcom/heytap/sports/recommend/bean/HealthStatus;Z)V", "n", "()Lcom/heytap/sports/recommend/bean/HealthStatus;", "Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "analyzeResult", "B", "(Lcom/heytap/sports/recommend/bean/AnalyzeResult;)V", "j", "(Ljava/lang/String;)Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "expectedScope", "C", "(Lcom/heytap/sports/recommend/bean/AnalyzeResult;Ljava/lang/String;)Z", "c", Constants.EXTRA_INTENT_ACTION, "z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "dateUpdateTime", "g", "(I)Z", CmcdData.STREAMING_FORMAT_HLS, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "t", "sent", "I", "d", "f", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/hnh;", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/hnh;", "sp", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommendUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendUtil.kt\ncom/heytap/sports/recommend/util/RecommendUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,344:1\n1869#2,2:345\n*S KotlinDebug\n*F\n+ 1 RecommendUtil.kt\ncom/heytap/sports/recommend/util/RecommendUtil\n*L\n341#1:345,2\n*E\n"})
/* loaded from: classes7.dex */
public final class euf {

    @NotNull
    public static final euf a = new euf();

    public static /* synthetic */ void H(euf eufVar, HealthStatus healthStatus, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        eufVar.G(healthStatus, z);
    }

    public static final boolean v(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.e9();
    }

    public final void A(boolean state) {
        f2b.o("RecommendUtil", "setAnalyzeAutoState: " + state);
        x("analyze_auto_state", state);
    }

    public final void B(@NotNull AnalyzeResult analyzeResult) {
        Intrinsics.checkNotNullParameter(analyzeResult, "analyzeResult");
        p().B(y("analyze_result"), GsonUtil.e(analyzeResult));
    }

    public final boolean C(@NotNull AnalyzeResult analyzeResult, @NotNull String expectedScope) {
        Intrinsics.checkNotNullParameter(analyzeResult, "analyzeResult");
        Intrinsics.checkNotNullParameter(expectedScope, "expectedScope");
        if (!Intrinsics.areEqual(f(), expectedScope)) {
            return false;
        }
        String strE = GsonUtil.e(analyzeResult);
        if (!Intrinsics.areEqual(f(), expectedScope)) {
            return false;
        }
        p().B("analyze_result_" + expectedScope, strE);
        if (Intrinsics.areEqual(f(), expectedScope)) {
            return true;
        }
        c(expectedScope);
        return false;
    }

    public final void D(int state) {
        p().z(y("consent_state"), state);
        if (state != 1) {
            d();
        }
    }

    public final void E(boolean open) {
        x("function_state", open);
        if (open) {
            return;
        }
        d();
    }

    public final void F(boolean state, @NotNull UploadSelectedData uploadSelectedData) {
        Intrinsics.checkNotNullParameter(uploadSelectedData, "uploadSelectedData");
        x("guide_state", state);
        p().B(y("guide_content"), GsonUtil.e(uploadSelectedData));
        z("com.heytap.sports.recommend.action.GUIDE_BROADCAST_ACTION");
    }

    public final void G(@NotNull HealthStatus healthStatusData, boolean updateUI) {
        Intrinsics.checkNotNullParameter(healthStatusData, "healthStatusData");
        q(healthStatusData);
        p().B(y("health_data"), GsonUtil.e(healthStatusData));
        if (updateUI) {
            z("com.heytap.sports.recommend.action.HEALTH_DATA_BROADCAST_ACTION");
        }
    }

    public final void I(boolean sent) {
        x("send_question_success", sent);
    }

    public final boolean b() {
        return s() && r() && k() == 1 && !xye.f();
    }

    public final void c(@NotNull String scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        p().H("analyze_result_" + scope);
    }

    public final void d() {
        String strF = f();
        String strT = p().t("last_scope");
        Intrinsics.checkNotNull(strT);
        if (strT.length() > 0) {
            e(strT);
        }
        e(strF);
        p().B("last_scope", strF);
    }

    public final void e(String scope) {
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"guide_state", "guide_content", "health_data", "analyze_result", "analyze_auto_state", "send_question_success", "data_icon_expanded"})) {
            a.p().H(str + "_" + scope);
        }
    }

    @NotNull
    public final String f() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            IAccount iAccountA = bm.a();
            objM4889constructorimpl = Result.m4889constructorimpl(iAccountA.isLogin() ? iAccountA.getSsoid() : "signed_out");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        String str = au9.b().c() ? "signed_in" : "signed_out";
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = str;
        }
        String str2 = (String) objM4889constructorimpl;
        utf utfVar = utf.a;
        Intrinsics.checkNotNull(str2);
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        if (currActiveMac == null) {
            currActiveMac = "";
        }
        return utfVar.b(str2, currActiveMac);
    }

    public final boolean g(int dateUpdateTime) {
        return btf.a.b(dateUpdateTime, z45.x(z45.t(System.currentTimeMillis())));
    }

    public final boolean h() {
        return o("analyze_auto_state", false);
    }

    @Nullable
    public final AnalyzeResult i() {
        String strT = p().t(y("analyze_result"));
        if (TextUtils.isEmpty(strT)) {
            return null;
        }
        return (AnalyzeResult) GsonUtil.a(strT, AnalyzeResult.class);
    }

    @Nullable
    public final AnalyzeResult j(@NotNull String scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (!Intrinsics.areEqual(f(), scope)) {
            return null;
        }
        String strT = p().t("analyze_result_" + scope);
        Intrinsics.checkNotNull(strT);
        if (strT.length() != 0 && Intrinsics.areEqual(f(), scope)) {
            return (AnalyzeResult) GsonUtil.a(strT, AnalyzeResult.class);
        }
        return null;
    }

    public final int k() {
        return p().p(y("consent_state"), 0);
    }

    @NotNull
    public final UploadSelectedData l() {
        String strT = p().t(y("guide_content"));
        Intrinsics.checkNotNull(strT);
        if (strT.length() == 0) {
            UploadSelectedData uploadSelectedData = new UploadSelectedData(0, null, 3, null);
            uploadSelectedData.getUserAnsList().add(new UserAnswer(1, CollectionsKt.mutableListOf(1)));
            return uploadSelectedData;
        }
        Object objA = GsonUtil.a(strT, UploadSelectedData.class);
        Intrinsics.checkNotNullExpressionValue(objA, "fromJson(...)");
        return (UploadSelectedData) objA;
    }

    public final boolean m() {
        return o("guide_state", false);
    }

    @NotNull
    public final HealthStatus n() {
        String strT = p().t(y("health_data"));
        if (TextUtils.isEmpty(strT)) {
            return new HealthStatus(0, null, null, 0, null, null, null, null, null, 0, 0, 0, null, null, 16383, null);
        }
        HealthStatus healthStatus = (HealthStatus) GsonUtil.a(strT, HealthStatus.class);
        if (healthStatus == null) {
            healthStatus = new HealthStatus(0, null, null, 0, null, null, null, null, null, 0, 0, 0, null, null, 16383, null);
        }
        return g(healthStatus.getUpdateTimestamp()) ? new HealthStatus(0, null, null, 0, null, null, null, null, null, 0, 0, 0, null, null, 16383, null) : healthStatus;
    }

    public final boolean o(@NotNull String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return p().h(y(key), defaultValue);
    }

    public final hnh p() {
        hnh hnhVarM = hnh.m("Recommend");
        Intrinsics.checkNotNullExpressionValue(hnhVarM, "getInstance(...)");
        return hnhVarM;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(HealthStatus healthData) {
        boolean z;
        Integer numValueOf;
        SportWorkingInfo info;
        AnalyzeResult analyzeResultI;
        List<SportCellInfo> data;
        Iterator<T> it;
        List<SportCellInfo> data2;
        HealthStatus healthStatusN = n();
        boolean z2 = true;
        if (healthData != null) {
            if (healthStatusN.getHealth() != healthData.getHealth()) {
                f2b.o("RecommendUtil", "healthDataChanged: health category changed");
                z = true;
            } else {
                z = false;
            }
            SportWorkingInfo info2 = healthStatusN.getInfo();
            Integer numValueOf2 = null;
            if (info2 == null || (data2 = info2.getData()) == null) {
                numValueOf = null;
                info = healthData.getInfo();
                if (info != null && (data = info.getData()) != null) {
                    it = data.iterator();
                    if (it.hasNext()) {
                        numValueOf2 = Integer.valueOf(((SportCellInfo) it.next()).getStartTime());
                        while (it.hasNext()) {
                            Integer numValueOf3 = Integer.valueOf(((SportCellInfo) it.next()).getStartTime());
                            if (numValueOf2.compareTo(numValueOf3) < 0) {
                                numValueOf2 = numValueOf3;
                            }
                        }
                    }
                }
                if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    z = true;
                }
                if (healthData.getBackIsInvalid() == 1) {
                    z = true;
                }
                analyzeResultI = i();
                if (analyzeResultI != null || !a.g(analyzeResultI.getDeviceUpdateTime())) {
                    z2 = z;
                }
            } else {
                Iterator<T> it2 = data2.iterator();
                if (it2.hasNext()) {
                    numValueOf = Integer.valueOf(((SportCellInfo) it2.next()).getStartTime());
                    while (it2.hasNext()) {
                        Integer numValueOf4 = Integer.valueOf(((SportCellInfo) it2.next()).getStartTime());
                        if (numValueOf.compareTo(numValueOf4) < 0) {
                            numValueOf = numValueOf4;
                        }
                    }
                }
                info = healthData.getInfo();
                if (info != null) {
                    it = data.iterator();
                    if (it.hasNext()) {
                    }
                }
                if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                }
                if (healthData.getBackIsInvalid() == 1) {
                }
                analyzeResultI = i();
                if (analyzeResultI != null) {
                    z2 = z;
                }
            }
        }
        if (z2) {
            B(new AnalyzeResult(0, null, null, 0, 8, null));
        }
        f2b.o("RecommendUtil", "analyzeResultExpired: " + z2);
    }

    public final boolean r() {
        return o("function_state", true);
    }

    public final boolean s() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(bm.a().isLogin()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolValueOf = Boolean.valueOf(au9.b().c());
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = boolValueOf;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    public final boolean t() {
        return o("send_question_success", false);
    }

    public final boolean u() {
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo userDeviceInfoH = ip4Var.h();
        boolean zC = btf.a.c(cuf.a(userDeviceInfoH).e3(), ip4Var.m().c(), ((Boolean) ur5.b(userDeviceInfoH).a(new Function1() { // from class: com.oplus.aiunit.vision.duf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(euf.v((uv5) obj));
            }
        })).booleanValue(), rq5.a(userDeviceInfoH != null ? userDeviceInfoH.getMac() : null).r3(11));
        f2b.o("RecommendUtil", "isSupportSportRecommend: " + zC);
        return zC;
    }

    public final void w() {
        u1.c().a("/app/ConfirmLoginActivity").navigation();
    }

    public final void x(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        p().D(y(key), value);
    }

    public final String y(String key) {
        String strF = f();
        String strT = p().t("last_scope");
        Intrinsics.checkNotNull(strT);
        if (strT.length() > 0 && !Intrinsics.areEqual(strT, strF)) {
            e(strT);
        }
        if (!Intrinsics.areEqual(strT, strF)) {
            p().B("last_scope", strF);
        }
        return key + "_" + strF;
    }

    public final void z(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intent intent = new Intent(action);
        Context contextA = jf8.a();
        intent.setPackage(contextA.getPackageName());
        contextA.sendBroadcast(intent);
        f2b.o("RecommendUtil", "sendBroadcast: " + action);
    }
}
