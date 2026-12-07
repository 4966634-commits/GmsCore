package com.oplus.nearx.track.internal.remoteconfig.control;

import android.content.Context;
import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.connectivity.constant.ConnectConstant;
import com.heytap.common.LogLevel;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.Env;
import com.oplus.aiunit.vision.ApkBuildInfo;
import com.oplus.aiunit.vision.cb3;
import com.oplus.aiunit.vision.if4;
import com.oplus.aiunit.vision.it9;
import com.oplus.aiunit.vision.jr3;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.s51;
import com.oplus.aiunit.vision.tm6;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.za3;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.PhoneMsgUtil;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b \u0018\u0000 .2\u00020\u0001:\u0001*B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJM\u0010%\u001a\u00020$2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000e2\u001a\u0010#\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00120\"\"\u0006\u0012\u0002\b\u00030\u0012H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00100\u001a\u00020$8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010-\u001a\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00102¨\u00063"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/control/BaseControl;", "", "", "appId", "", "productId", "", "enableRandomTimeRequest", "<init>", "(JLjava/lang/String;Z)V", "Lkotlin/Pair;", "", "g", "()Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/jr3;", "d", "()Lcom/oplus/aiunit/vision/jr3;", "", "Ljava/lang/Class;", "e", "()Ljava/util/List;", "version", "", "j", "(Ljava/lang/String;I)V", "b", "()Z", "k", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/cb3;", "httpClient", "configParser", "", "clazz", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/aiunit/vision/cb3;Lcom/oplus/aiunit/vision/jr3;[Ljava/lang/Class;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "Lcom/heytap/nearx/cloudconfig/Env;", "c", "()Lcom/heytap/nearx/cloudconfig/Env;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "lastCheckTime", "Lkotlin/Lazy;", "f", "()Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", ConnectConstant.CHANNEL_NAME_CONTROL, "Ljava/lang/String;", "Z", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public abstract class BaseControl {
    public static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BaseControl.class), ConnectConstant.CHANNEL_NAME_CONTROL, "getControl()Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;"))};

    /* renamed from: a, reason: from kotlin metadata */
    public long lastCheckTime;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy control;

    /* renamed from: c, reason: from kotlin metadata */
    public final String productId;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean enableRandomTimeRequest;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/nearx/track/internal/remoteconfig/control/BaseControl$b", "Lcom/oplus/aiunit/vision/it9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements it9 {
        @Override // com.oplus.aiunit.vision.it9
        public boolean a() {
            return pf8.m.k();
        }
    }

    public BaseControl(final long j, @NotNull String productId, boolean z) {
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        this.productId = productId;
        this.enableRandomTimeRequest = z;
        this.control = LazyKt.lazy(new Function0<CloudConfigCtrl>() { // from class: com.oplus.nearx.track.internal.remoteconfig.control.BaseControl$control$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CloudConfigCtrl invoke() {
                BaseControl baseControl = this.this$0;
                String str = baseControl.productId;
                cb3 cb3Var = new cb3(j);
                jr3 jr3VarD = this.this$0.d();
                Object[] array = this.this$0.e().toArray(new Class[0]);
                if (array == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                Class[] clsArr = (Class[]) array;
                return BaseControl.i(baseControl, null, str, cb3Var, jr3VarD, (Class[]) Arrays.copyOf(clsArr, clsArr.length), 1, null);
            }
        });
    }

    public static /* synthetic */ CloudConfigCtrl i(BaseControl baseControl, Context context, String str, cb3 cb3Var, jr3 jr3Var, Class[] clsArr, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newCloudConfigCtrl");
        }
        if ((i & 1) != 0) {
            context = pf8.m.c();
        }
        return baseControl.h(context, str, cb3Var, jr3Var, clsArr);
    }

    public final boolean b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = Math.abs(jElapsedRealtime - this.lastCheckTime) > 120000;
        Logger.b(upn.b(), "BaseControl", AbstractJsonLexerKt.BEGIN_LIST + this.productId + "] [" + getClass().getSimpleName() + "] checkUpdate lastCheckTime=" + this.lastCheckTime + ", interval =" + Math.abs(jElapsedRealtime - this.lastCheckTime) + ", isTimeToUpdate=" + z, null, null, 12, null);
        if (z) {
            this.lastCheckTime = jElapsedRealtime;
            if (f().s()) {
                Logger.b(upn.b(), "BaseControl", AbstractJsonLexerKt.BEGIN_LIST + this.productId + "] [" + getClass().getSimpleName() + "] checkUpdate productId of [" + this.productId + "], checkUpdate success!", null, null, 12, null);
                return true;
            }
            Logger.b(upn.b(), "BaseControl", AbstractJsonLexerKt.BEGIN_LIST + this.productId + "] [" + getClass().getSimpleName() + "] checkUpdate productId of [" + this.productId + "], checkUpdate fail!", null, null, 12, null);
        }
        return false;
    }

    public final Env c() {
        return s51.$EnumSwitchMapping$0[pf8.m.f().ordinal()] != 1 ? Env.RELEASE : Env.TEST;
    }

    @NotNull
    public abstract jr3 d();

    @NotNull
    public abstract List<Class<?>> e();

    @NotNull
    public final CloudConfigCtrl f() {
        Lazy lazy = this.control;
        KProperty kProperty = e[0];
        return (CloudConfigCtrl) lazy.getValue();
    }

    @NotNull
    public final Pair<String, Integer> g() {
        return f().f0();
    }

    public final CloudConfigCtrl h(Context context, String productId, cb3 httpClient, jr3 configParser, Class<?>... clazz) {
        CloudConfigCtrl.a aVarF = new CloudConfigCtrl.a().a(c()).i(LogLevel.LEVEL_VERBOSE).h(new za3()).l(productId).b(new tm6()).f(configParser, (Class[]) Arrays.copyOf(clazz, clazz.length));
        pf8 pf8Var = pf8.m;
        String strI = pf8Var.i();
        String strP = PhoneMsgUtil.t.p();
        if (strP == null) {
            strP = "";
        }
        CloudConfigCtrl.a aVarQ = aVarF.m(new ApkBuildInfo(null, null, strI, 0, MapsKt.mapOf(TuplesKt.to("C_OS_VERSION", strP)), 11, null)).p(new if4(3, 30L)).k(new b()).g(this.enableRandomTimeRequest).q(30419);
        if (pf8Var.e()) {
            aVarQ.n();
        }
        return aVarQ.o(httpClient).c(context);
    }

    public final void j(@NotNull String productId, int version) {
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        if (Intrinsics.areEqual(this.productId, productId)) {
            f().Z(version);
        }
    }

    public void k() {
        f().z();
    }

    public /* synthetic */ BaseControl(long j, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? false : z);
    }
}
