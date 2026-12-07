package com.oplus.nearx.track.internal.utils;

import android.provider.Settings;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.TrackTypeBean;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/TrackTypeHelper;", "", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackTypeHelper {

    @JvmField
    public static int c;

    @JvmField
    public static int d;

    /* renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static AtomicBoolean a = new AtomicBoolean(true);
    public static final TrackTypeBean[] b = {new TrackTypeBean(1, null, 2, null), new TrackTypeBean(2, "oplus_customize_cta_user_experience"), new TrackTypeBean(4, "oplus_customize_system_stable_plan_switch")};

    @JvmField
    @NotNull
    public static String e = "";

    @JvmField
    public static int f = -1;

    @JvmField
    public static int g = -1;

    @JvmField
    public static int h = -1;
    public static final Lazy i = LazyKt.lazy(new Function0<Boolean>() { // from class: com.oplus.nearx.track.internal.utils.TrackTypeHelper$Companion$isOsVersion11_3$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return PhoneMsgUtil.t.z();
        }
    });

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0014J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b0\u0010+R\u0016\u00101\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b1\u0010)R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b6\u0010+R\u0016\u00107\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b7\u0010+¨\u00068"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/TrackTypeHelper$a;", "", "<init>", "()V", "", "k", "c", "", "d", "()Ljava/lang/String;", TtmlNode.RUBY_BASE, "", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)Ljava/util/List;", "j", "property", "e", "(Ljava/lang/String;)I", "f", "()I", "status", "trackType", "addType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(III)I", "b", "(Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", "value", "n", "(Ljava/lang/String;)V", "", "isOsVersion11_3$delegate", "Lkotlin/Lazy;", CmcdData.STREAM_TYPE_LIVE, "()Z", "isOsVersion11_3", "TAG", "Ljava/lang/String;", "TRACK_TYPES_DECIMAL_DEFAULT", "I", "TRACK_TYPES_MAX_BINARY_FIGURES", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isFirstCheck", "Ljava/util/concurrent/atomic/AtomicBoolean;", "systemSpTrackTypeDecimal", "trackTypeBinary", "", "Lcom/oplus/aiunit/vision/wrn;", "trackTypesArray", "[Lcom/oplus/aiunit/vision/wrn;", "userInitDecimal", "userSpTrackTypeDecimal", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.nearx.track.internal.utils.TrackTypeHelper$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "isOsVersion11_3", "isOsVersion11_3()Z"))};

        public Companion() {
        }

        public final int a(int status, int trackType, int addType) {
            if (status == -3 || status == 1) {
                return trackType | addType;
            }
            if (status == 0) {
                return (~addType) & trackType;
            }
            return 0;
        }

        public final String b(String trackType) {
            if (trackType.length() >= TrackTypeHelper.d) {
                return trackType;
            }
            StringBuffer stringBuffer = new StringBuffer(trackType);
            while (stringBuffer.length() < TrackTypeHelper.d) {
                stringBuffer.insert(0, "0");
            }
            Logger.b(upn.b(), "TrackTypeHelper", "appendTrackTypeToMaxFigures : " + stringBuffer, null, null, 12, null);
            String string = stringBuffer.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            return string;
        }

        public final void c() {
            if (l()) {
                TrackTypeHelper.f = f();
            } else if (TrackTypeHelper.a.get()) {
                TrackTypeHelper.f = f();
                TrackTypeHelper.a.set(false);
            }
            Logger.b(upn.b(), "TrackTypeHelper", "checkTrackType systemTrackType[" + TrackTypeHelper.f + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            String base = Integer.toBinaryString(i() | ((~h()) & TrackTypeHelper.f));
            Intrinsics.checkExpressionValueIsNotNull(base, "base");
            n(b(base));
            Logger.b(upn.b(), "TrackTypeHelper", "checkTrackType trackTypeBinary[" + TrackTypeHelper.e + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        }

        @NotNull
        public final String d() {
            return g();
        }

        public final int e(String property) {
            Exception exc;
            int i = -3;
            if (TextUtils.isEmpty(property)) {
                return -3;
            }
            try {
                pf8 pf8Var = pf8.m;
                int i2 = Settings.Global.getInt(pf8Var.c().getContentResolver(), property, -3);
                if (i2 != -3) {
                    return i2;
                }
                try {
                    return Settings.System.getInt(pf8Var.c().getContentResolver(), property, -3);
                } catch (Exception e) {
                    exc = e;
                    i = i2;
                    Logger.d(upn.b(), "TrackTypeHelper", exc.toString(), null, null, 12, null);
                    return i;
                }
            } catch (Exception e2) {
                exc = e2;
            }
        }

        public final int f() {
            int iA = 0;
            for (TrackTypeBean trackTypeBean : TrackTypeHelper.b) {
                if (trackTypeBean.getSystemProperty().length() > 0) {
                    Companion companion = TrackTypeHelper.INSTANCE;
                    int iE = companion.e(trackTypeBean.getSystemProperty());
                    Logger.b(upn.b(), "TrackTypeHelper", "getSystemTrackTypeDecimalRealTime systemProperty=[" + trackTypeBean.getSystemProperty() + "] trackType=[" + trackTypeBean.getTrackType() + "] property=[" + iE + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                    iA = companion.a(iE, iA, trackTypeBean.getTrackType());
                }
                Logger.b(upn.b(), "TrackTypeHelper", "getSystemTrackTypeDecimalRealTime trackTypeDecimal=[" + iA + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            }
            Logger.b(upn.b(), "TrackTypeHelper", "getSystemTrackTypeDecimalRealTime trackTypeDecimal is " + iA, null, null, 12, null);
            return iA;
        }

        public final String g() {
            String base = Integer.toBinaryString((f() & (~h())) | i());
            Intrinsics.checkExpressionValueIsNotNull(base, "base");
            TrackTypeHelper.e = b(base);
            Logger.b(upn.b(), "TrackTypeHelper", "getTrackTypeBinary trackTypeBinary[" + TrackTypeHelper.e + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            return TrackTypeHelper.e;
        }

        public final int h() {
            if (TrackTypeHelper.h == -1) {
                int trackType = 0;
                for (TrackTypeBean trackTypeBean : TrackTypeHelper.b) {
                    if (trackTypeBean.getSystemProperty().length() == 0) {
                        trackType |= trackTypeBean.getTrackType();
                    }
                }
                TrackTypeHelper.h = SharePreferenceHelper.h().getInt("TRACK_TYPES_USER_HAS_INIT", trackType);
            }
            return TrackTypeHelper.h;
        }

        public final int i() {
            int trackType = 0;
            for (TrackTypeBean trackTypeBean : TrackTypeHelper.b) {
                if (trackTypeBean.getSystemProperty().length() == 0) {
                    trackType |= trackTypeBean.getTrackType();
                }
            }
            int i = SharePreferenceHelper.h().getInt("TRACK_TYPES_USER_DECIMAL", trackType);
            TrackTypeHelper.g = i;
            return i;
        }

        public final void j() {
            StringBuffer stringBuffer = new StringBuffer();
            int trackType = 0;
            for (TrackTypeBean trackTypeBean : TrackTypeHelper.b) {
                stringBuffer.append("1");
                trackType |= trackTypeBean.getTrackType();
            }
            TrackTypeHelper.c = trackType;
            TrackTypeHelper.d = TrackTypeHelper.b.length;
            Logger.b(upn.b(), "TrackTypeHelper", "initTrackTypeDefaultParams TRACK_TYPES_DECIMAL_DEFAULT[" + TrackTypeHelper.c + "], TRACK_TYPES_MAX_BINARY_FIGURES[" + TrackTypeHelper.d + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        }

        public final void k() {
            j();
        }

        public final boolean l() {
            Lazy lazy = TrackTypeHelper.i;
            KProperty kProperty = a[0];
            return ((Boolean) lazy.getValue()).booleanValue();
        }

        @NotNull
        public final List<Integer> m(@NotNull String base) {
            Intrinsics.checkParameterIsNotNull(base, "base");
            ArrayList arrayList = new ArrayList();
            if (base.length() != TrackTypeHelper.b.length) {
                Logger.b(upn.b(), "TrackTypeHelper", "parasTrackTypeList() sp binary length not match trackTypeArray size", null, null, 12, null);
                return arrayList;
            }
            for (int length = base.length() - 1; length >= 0; length--) {
                TrackTypeBean trackTypeBean = TrackTypeHelper.b[(base.length() - 1) - length];
                if (Intrinsics.areEqual(String.valueOf(base.charAt(length)), "1")) {
                    arrayList.add(Integer.valueOf(trackTypeBean.getTrackType()));
                }
            }
            Logger.b(upn.b(), "TrackTypeHelper", "parasTrackTypeList() trackTypes=" + arrayList, null, null, 12, null);
            return arrayList;
        }

        public final void n(String value) {
            TrackTypeHelper.e = value;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
