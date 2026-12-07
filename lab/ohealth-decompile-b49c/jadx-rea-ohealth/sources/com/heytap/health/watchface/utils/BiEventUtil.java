package com.heytap.health.watchface.utils;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumTimeBean;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import com.heytap.health.watchface.utils.BiEventUtil;
import com.oplus.aiunit.vision.ApplyBiSnapshot;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.qh1;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.vkp;
import com.oplus.aiunit.vision.xq5;
import com.oplus.aiunit.vision.zkp;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/watchface/utils/BiEventUtil;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "FlexibleWfConfig", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class BiEventUtil {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010 \u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0007¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\rH\u0007¢\u0006\u0004\b#\u0010\u0003J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0007¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\rH\u0007¢\u0006\u0004\b-\u0010\u0003J#\u0010.\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b.\u0010/J5\u00102\u001a\u00020\r2\u0006\u00100\u001a\u00020(2\b\u00101\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\rH\u0007¢\u0006\u0004\b4\u0010\u0003J\u0019\u00105\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b7\u00106J\u0019\u00108\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b8\u00106R\u0014\u00109\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010:R\u0014\u0010<\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010=\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010:R\u0014\u0010>\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010:R\u0014\u0010?\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010:¨\u0006@"}, d2 = {"Lcom/heytap/health/watchface/utils/BiEventUtil$a;", "", "<init>", "()V", "", "templateId", "wfName", "", "k", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "", "moduleId", "code", "", "t", "(ILjava/lang/String;)V", Constants.EXTRA_INTENT_ACTION, "Lkotlin/Function0;", "block", "K", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcom/oplus/aiunit/vision/qh1;", "item", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/qh1;)V", "Lcom/oplus/aiunit/vision/xq5;", "deviceBiInfo", "photoCount", "livePhotoCount", "", "startTimestamp", "endTimestamp", "q", "(Lcom/oplus/aiunit/vision/xq5;IIJJ)V", ExifInterface.LONGITUDE_EAST, "G", "Lcom/oplus/aiunit/vision/xl0;", "snapshot", "C", "(Lcom/oplus/aiunit/vision/xl0;)V", "", "isOn", "I", "(Z)V", "o", CmcdData.OBJECT_TYPE_MANIFEST, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;Ljava/lang/String;)V", "isSuccess", "failReason", "r", "(ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "w", "y", "(Ljava/lang/String;)V", "v", "z", "SHARE_ICON_WECHAT", "Ljava/lang/String;", "SHARE_ICON_QQ", "SHARE_ICON_XHS", "SHARE_ICON_LOCAL", "SHARE_ICON_COMMUNITY", "SHARE_ICON_MORE", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBiEventUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BiEventUtil.kt\ncom/heytap/health/watchface/utils/BiEventUtil$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,727:1\n1#2:728\n*E\n"})
    /* renamed from: com.heytap.health.watchface.utils.BiEventUtil$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit B(String str, String str2) {
            u1o.m(-1, BiEventUtil.INSTANCE.k(str, str2));
            return Unit.INSTANCE;
        }

        public static final Unit D(ApplyBiSnapshot applyBiSnapshot) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("moduleid", "2");
            linkedHashMap.put("dial_type", String.valueOf(applyBiSnapshot.getDialType()));
            linkedHashMap.put("group_name", String.valueOf(applyBiSnapshot.getGroupName()));
            linkedHashMap.put("is_edit", String.valueOf(applyBiSnapshot.getIsEdit()));
            String templateId = applyBiSnapshot.getTemplateId();
            if (templateId != null) {
                if (StringsKt.isBlank(templateId)) {
                    templateId = null;
                }
                if (templateId != null) {
                    linkedHashMap.put("template_id", templateId);
                }
            }
            List<Integer> listI = applyBiSnapshot.i();
            if (listI != null) {
                linkedHashMap.put("feature_editor", GsonUtil.e(listI));
            }
            String timeBean = applyBiSnapshot.getTimeBean();
            if (timeBean != null) {
                if (StringsKt.isBlank(timeBean)) {
                    timeBean = null;
                }
                if (timeBean != null) {
                    linkedHashMap.put("time_bean", timeBean);
                }
            }
            String timeColor = applyBiSnapshot.getTimeColor();
            if (timeColor != null) {
                if (StringsKt.isBlank(timeColor)) {
                    timeColor = null;
                }
                if (timeColor != null) {
                    linkedHashMap.put("time_color", timeColor);
                }
            }
            List<Integer> listK = applyBiSnapshot.k();
            if (listK != null) {
                linkedHashMap.put("image_editor", GsonUtil.e(listK));
            }
            Integer imageEditorSwitch = applyBiSnapshot.getImageEditorSwitch();
            if (imageEditorSwitch != null) {
                linkedHashMap.put("image_editor_switch", String.valueOf(imageEditorSwitch.intValue()));
            }
            String photoBean = applyBiSnapshot.getPhotoBean();
            if (photoBean != null) {
                if (StringsKt.isBlank(photoBean)) {
                    photoBean = null;
                }
                if (photoBean != null) {
                    linkedHashMap.put("photo_bean", photoBean);
                }
            }
            String backgroundColor = applyBiSnapshot.getBackgroundColor();
            if (backgroundColor != null) {
                if (StringsKt.isBlank(backgroundColor)) {
                    backgroundColor = null;
                }
                if (backgroundColor != null) {
                    linkedHashMap.put("background_color", backgroundColor);
                }
            }
            Integer imgCount = applyBiSnapshot.getImgCount();
            if (imgCount != null) {
                linkedHashMap.put("img_count", String.valueOf(imgCount.intValue()));
            }
            String dataMatching = applyBiSnapshot.getDataMatching();
            if (dataMatching != null) {
                if (StringsKt.isBlank(dataMatching)) {
                    dataMatching = null;
                }
                if (dataMatching != null) {
                    linkedHashMap.put("data_matching", dataMatching);
                }
            }
            Integer imgType = applyBiSnapshot.getImgType();
            if (imgType != null) {
                linkedHashMap.put("img_type", String.valueOf(imgType.intValue()));
            }
            String componentsPosition = applyBiSnapshot.getComponentsPosition();
            if (componentsPosition != null) {
                String str = StringsKt.isBlank(componentsPosition) ? null : componentsPosition;
                if (str != null) {
                    linkedHashMap.put("components_posotion", str);
                }
            }
            List<Integer> listE = applyBiSnapshot.e();
            if (listE != null) {
                linkedHashMap.put("components", GsonUtil.e(listE));
            }
            u1o.g(linkedHashMap);
            return Unit.INSTANCE;
        }

        public static final Unit F() {
            u1o.m(-1, new LinkedHashMap());
            return Unit.INSTANCE;
        }

        public static final Unit H() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("moduleid", "1");
            u1o.g(linkedHashMap);
            return Unit.INSTANCE;
        }

        public static final Unit J(boolean z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("moduleid", "4");
            linkedHashMap.put("switch", z ? "0" : "1");
            u1o.g(linkedHashMap);
            return Unit.INSTANCE;
        }

        public static final Unit n() {
            u1o.b(6, 1);
            return Unit.INSTANCE;
        }

        public static final Unit p() {
            u1o.m(5, new LinkedHashMap());
            return Unit.INSTANCE;
        }

        public static final Unit s(boolean z, Integer num, String str, String str2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_success", z ? "1" : "0");
            if (!z && num != null) {
                linkedHashMap.put("fail_reason", String.valueOf(num));
            }
            if (str != null) {
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str != null) {
                    linkedHashMap.put("template_id", str);
                }
            }
            if (str2 != null) {
                if (StringsKt.isBlank(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    linkedHashMap.put("wf_name", str2);
                }
            }
            u1o.m(-1, linkedHashMap);
            return Unit.INSTANCE;
        }

        public static final Unit u(int i, String str) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("moduleid", String.valueOf(i));
            if (str != null) {
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str != null) {
                    linkedHashMap.put("code", str);
                }
            }
            u1o.g(linkedHashMap);
            return Unit.INSTANCE;
        }

        public static final Unit x() {
            u1o.m(-1, new LinkedHashMap());
            return Unit.INSTANCE;
        }

        @JvmStatic
        public final void A(@Nullable final String templateId, @Nullable final String wfName) {
            K("reportSharePosterPageShow", new Function0() { // from class: com.oplus.aiunit.vision.fk1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BiEventUtil.Companion.B(templateId, wfName);
                }
            });
        }

        @JvmStatic
        public final void C(@NotNull final ApplyBiSnapshot snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            K("reportTemplateEditApplyClick", new Function0() { // from class: com.oplus.aiunit.vision.hk1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BiEventUtil.Companion.D(snapshot);
                }
            });
        }

        @JvmStatic
        public final void E() {
            K("reportTemplateEditPageShow", new Function0() { // from class: com.oplus.aiunit.vision.gk1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BiEventUtil.Companion.F();
                }
            });
        }

        @JvmStatic
        public final void G() {
            K("reportTemplateEditShareClick", new Function0() { // from class: com.oplus.aiunit.vision.ck1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BiEventUtil.Companion.H();
                }
            });
        }

        @JvmStatic
        public final void I(final boolean isOn) {
            K("reportWristSwitchClick", new Function0() { // from class: com.oplus.aiunit.vision.jk1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BiEventUtil.Companion.J(isOn);
                }
            });
        }

        public final void K(String action, Function0<Unit> block) {
            try {
                block.invoke();
            } catch (Throwable th) {
                hnp.b("BiEventUtil", "bi report skipped action=" + action + " err=" + th.getMessage());
            }
        }

        public final Map<String, String> k(String templateId, String wfName) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (templateId != null) {
                if (StringsKt.isBlank(templateId)) {
                    templateId = null;
                }
                if (templateId != null) {
                    linkedHashMap.put("template_id", templateId);
                }
            }
            if (wfName != null) {
                if (StringsKt.isBlank(wfName)) {
                    wfName = null;
                }
                if (wfName != null) {
                    linkedHashMap.put("wf_name", wfName);
                }
            }
            return linkedHashMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        public final void l(@NotNull qh1 item) {
            int i;
            int iD;
            Intrinsics.checkNotNullParameter(item, "item");
            if (item instanceof zkp) {
                boolean zF = ((zkp) item).f();
                iD = 6;
                i = zF;
            } else if (item instanceof vkp) {
                iD = ((vkp) item).d();
                i = 0;
            } else {
                i = 0;
                iD = 0;
            }
            u1o.b(iD, i);
        }

        @JvmStatic
        public final void m() {
            K("reportMindStateLimitDeleteClick", new Function0() { // from class: com.oplus.aiunit.vision.kk1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BiEventUtil.Companion.n();
                }
            });
        }

        @JvmStatic
        public final void o() {
            K("reportMindStateLimitDialogShow", new Function0() { // from class: com.oplus.aiunit.vision.lk1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BiEventUtil.Companion.p();
                }
            });
        }

        @JvmStatic
        public final void q(@NotNull xq5 deviceBiInfo, int photoCount, int livePhotoCount, long startTimestamp, long endTimestamp) {
            Intrinsics.checkNotNullParameter(deviceBiInfo, "deviceBiInfo");
        }

        @JvmStatic
        public final void r(final boolean isSuccess, @Nullable final Integer failReason, @Nullable final String templateId, @Nullable final String wfName) {
            K("reportRedeemPageShow", new Function0() { // from class: com.oplus.aiunit.vision.dk1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BiEventUtil.Companion.s(isSuccess, failReason, templateId, wfName);
                }
            });
        }

        public final void t(final int moduleId, final String code) {
            K("reportShareCodeActionClick", new Function0() { // from class: com.oplus.aiunit.vision.ik1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BiEventUtil.Companion.u(moduleId, code);
                }
            });
        }

        @JvmStatic
        public final void v(@Nullable String code) {
            t(2, code);
        }

        @JvmStatic
        public final void w() {
            K("reportShareCodePageShow", new Function0() { // from class: com.oplus.aiunit.vision.ek1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BiEventUtil.Companion.x();
                }
            });
        }

        @JvmStatic
        public final void y(@Nullable String code) {
            t(1, code);
        }

        @JvmStatic
        public final void z(@Nullable String code) {
            t(3, code);
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final void a(@NotNull qh1 qh1Var) {
        INSTANCE.l(qh1Var);
    }

    @StabilityInferred(parameters = 0)
    @Keep
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/heytap/health/watchface/utils/BiEventUtil$FlexibleWfConfig;", "", "sourceType", "", "imgCount", "livephotoCount", "timeBean", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;", "complicationList", "", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "<init>", "(IIILcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;Ljava/util/List;)V", "getSourceType", "()I", "getImgCount", "getLivephotoCount", "getTimeBean", "()Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;", "getComplicationList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FlexibleWfConfig {
        public static final int $stable = 8;

        @NotNull
        private final List<ComplicationSummaryBean> complicationList;
        private final int imgCount;
        private final int livephotoCount;
        private final int sourceType;

        @NotNull
        private final AlbumTimeBean timeBean;

        public FlexibleWfConfig(int i, int i2, int i3, @NotNull AlbumTimeBean timeBean, @NotNull List<ComplicationSummaryBean> complicationList) {
            Intrinsics.checkNotNullParameter(timeBean, "timeBean");
            Intrinsics.checkNotNullParameter(complicationList, "complicationList");
            this.sourceType = i;
            this.imgCount = i2;
            this.livephotoCount = i3;
            this.timeBean = timeBean;
            this.complicationList = complicationList;
        }

        public static /* synthetic */ FlexibleWfConfig copy$default(FlexibleWfConfig flexibleWfConfig, int i, int i2, int i3, AlbumTimeBean albumTimeBean, List list, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = flexibleWfConfig.sourceType;
            }
            if ((i4 & 2) != 0) {
                i2 = flexibleWfConfig.imgCount;
            }
            if ((i4 & 4) != 0) {
                i3 = flexibleWfConfig.livephotoCount;
            }
            if ((i4 & 8) != 0) {
                albumTimeBean = flexibleWfConfig.timeBean;
            }
            if ((i4 & 16) != 0) {
                list = flexibleWfConfig.complicationList;
            }
            List list2 = list;
            int i5 = i3;
            return flexibleWfConfig.copy(i, i2, i5, albumTimeBean, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getSourceType() {
            return this.sourceType;
        }

        /* renamed from: component2, reason: from getter */
        public final int getImgCount() {
            return this.imgCount;
        }

        /* renamed from: component3, reason: from getter */
        public final int getLivephotoCount() {
            return this.livephotoCount;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final AlbumTimeBean getTimeBean() {
            return this.timeBean;
        }

        @NotNull
        public final List<ComplicationSummaryBean> component5() {
            return this.complicationList;
        }

        @NotNull
        public final FlexibleWfConfig copy(int sourceType, int imgCount, int livephotoCount, @NotNull AlbumTimeBean timeBean, @NotNull List<ComplicationSummaryBean> complicationList) {
            Intrinsics.checkNotNullParameter(timeBean, "timeBean");
            Intrinsics.checkNotNullParameter(complicationList, "complicationList");
            return new FlexibleWfConfig(sourceType, imgCount, livephotoCount, timeBean, complicationList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlexibleWfConfig)) {
                return false;
            }
            FlexibleWfConfig flexibleWfConfig = (FlexibleWfConfig) other;
            return this.sourceType == flexibleWfConfig.sourceType && this.imgCount == flexibleWfConfig.imgCount && this.livephotoCount == flexibleWfConfig.livephotoCount && Intrinsics.areEqual(this.timeBean, flexibleWfConfig.timeBean) && Intrinsics.areEqual(this.complicationList, flexibleWfConfig.complicationList);
        }

        @NotNull
        public final List<ComplicationSummaryBean> getComplicationList() {
            return this.complicationList;
        }

        public final int getImgCount() {
            return this.imgCount;
        }

        public final int getLivephotoCount() {
            return this.livephotoCount;
        }

        public final int getSourceType() {
            return this.sourceType;
        }

        @NotNull
        public final AlbumTimeBean getTimeBean() {
            return this.timeBean;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.sourceType) * 31) + Integer.hashCode(this.imgCount)) * 31) + Integer.hashCode(this.livephotoCount)) * 31) + this.timeBean.hashCode()) * 31) + this.complicationList.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexibleWfConfig(sourceType=" + this.sourceType + ", imgCount=" + this.imgCount + ", livephotoCount=" + this.livephotoCount + ", timeBean=" + this.timeBean + ", complicationList=" + this.complicationList + ")";
        }

        public /* synthetic */ FlexibleWfConfig(int i, int i2, int i3, AlbumTimeBean albumTimeBean, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, albumTimeBean, list);
        }
    }
}
