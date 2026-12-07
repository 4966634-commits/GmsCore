package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/zoh;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class zoh {

    @Nullable
    public static volatile Boolean b;

    @Nullable
    public static volatile Companion.FeatureManagerHolder e;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Object c = new Object();

    @NotNull
    public static final Object d = new Object();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/zoh$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)Z", "Lcom/oplus/aiunit/vision/zoh$a$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/zoh$a$a;", "", "TAG", "Ljava/lang/String;", "FEATURE_SALEMODE_Q", "FEATURE_SALEMODE_R", "salesModeCache", "Ljava/lang/Boolean;", "lock", "Ljava/lang/Object;", "initLock", "featureManagerHolder", "Lcom/oplus/aiunit/vision/zoh$a$a;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSalesModeUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SalesModeUtil.kt\ncom/heytap/health/base/account/SalesModeUtil$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.zoh$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/zoh$a$a;", "", "manager", "Ljava/lang/reflect/Method;", "hasFeatureMethod", "<init>", "(Ljava/lang/Object;Ljava/lang/reflect/Method;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Ljava/lang/reflect/Method;", "()Ljava/lang/reflect/Method;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.zoh$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class FeatureManagerHolder {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final Object manager;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @Nullable
            public final Method hasFeatureMethod;

            public FeatureManagerHolder(@Nullable Object obj, @Nullable Method method) {
                this.manager = obj;
                this.hasFeatureMethod = method;
            }

            @Nullable
            /* renamed from: a, reason: from getter */
            public final Method getHasFeatureMethod() {
                return this.hasFeatureMethod;
            }

            @Nullable
            /* renamed from: b, reason: from getter */
            public final Object getManager() {
                return this.manager;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FeatureManagerHolder)) {
                    return false;
                }
                FeatureManagerHolder featureManagerHolder = (FeatureManagerHolder) other;
                return Intrinsics.areEqual(this.manager, featureManagerHolder.manager) && Intrinsics.areEqual(this.hasFeatureMethod, featureManagerHolder.hasFeatureMethod);
            }

            public int hashCode() {
                Object obj = this.manager;
                int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
                Method method = this.hasFeatureMethod;
                return iHashCode + (method != null ? method.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "FeatureManagerHolder(manager=" + this.manager + ", hasFeatureMethod=" + this.hasFeatureMethod + ")";
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FeatureManagerHolder a() {
            FeatureManagerHolder featureManagerHolder;
            FeatureManagerHolder featureManagerHolder2 = zoh.e;
            if (featureManagerHolder2 != null) {
                return featureManagerHolder2;
            }
            synchronized (zoh.d) {
                featureManagerHolder = zoh.e;
                if (featureManagerHolder == null) {
                    try {
                        Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
                        Method method = cls.getMethod("getInstance", null);
                        featureManagerHolder = new FeatureManagerHolder(method.invoke(null, null), cls.getMethod("hasFeature", String.class));
                    } catch (Throwable th) {
                        f2b.h("SalesModeUtil", "init OplusFeatureConfigManager failed", th);
                        featureManagerHolder = new FeatureManagerHolder(null, null);
                    }
                    zoh.e = featureManagerHolder;
                }
            }
            return featureManagerHolder;
        }

        public final boolean b(@NotNull Context context) {
            boolean zHasSystemFeature;
            boolean zBooleanValue;
            Boolean bool;
            Intrinsics.checkNotNullParameter(context, "context");
            Boolean bool2 = zoh.b;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Context applicationContext = context.getApplicationContext();
            FeatureManagerHolder featureManagerHolderA = a();
            try {
                Method hasFeatureMethod = featureManagerHolderA.getHasFeatureMethod();
                Object objInvoke = hasFeatureMethod != null ? hasFeatureMethod.invoke(featureManagerHolderA.getManager(), "oplus.software.pms_sellmode") : null;
                bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            } catch (Throwable th) {
                f2b.h("SalesModeUtil", "invoke hasFeature failed", th);
            }
            boolean zBooleanValue2 = bool != null ? bool.booleanValue() : false;
            try {
                zHasSystemFeature = applicationContext.getPackageManager().hasSystemFeature("oppo.specialversion.exp.sellmode");
            } catch (Throwable th2) {
                f2b.h("SalesModeUtil", "hasSystemFeature failed", th2);
                zHasSystemFeature = false;
            }
            synchronized (zoh.c) {
                try {
                    Boolean bool3 = zoh.b;
                    if (bool3 != null) {
                        zBooleanValue = bool3.booleanValue();
                    } else {
                        boolean z = zBooleanValue2 || zHasSystemFeature;
                        zoh.b = Boolean.valueOf(z);
                        zBooleanValue = z;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return zBooleanValue;
        }

        public Companion() {
        }
    }
}
