package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.Initializer;
import com.heytap.accessory.pair.utils.ContextUtils;
import com.oplus.aiunit.vision.ui0;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010\"\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\u001dRZ\u0010+\u001aH\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0$0#j#\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0$`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010,¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/z9d;", "Landroid/database/ContentObserver;", "Landroid/os/Handler;", "handler", "<init>", "(Landroid/os/Handler;)V", "", "selfChange", "Landroid/net/Uri;", "uri", "", "onChange", "(ZLandroid/net/Uri;)V", "Landroid/content/Context;", "context", "j", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "", "f", "(Landroid/content/Context;)I", "status", CmcdData.STREAMING_FORMAT_HLS, "(I)Z", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "b", "OAF_ENABLE_STATUS", "c", "OAF_ENABLE_STATUS_OVERSEAS_NEW", "Ljava/util/HashSet;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", DebugKt.DEBUG_PROPERTY_VALUE_ON, "Lkotlin/collections/HashSet;", "d", "Ljava/util/HashSet;", "listeners", "I", "oafhost_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOafEnableStatusManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OafEnableStatusManager.kt\ncom/heytap/health/oaf/util/OafEnableStatusManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n1869#2,2:187\n*S KotlinDebug\n*F\n+ 1 OafEnableStatusManager.kt\ncom/heytap/health/oaf/util/OafEnableStatusManager\n*L\n45#1:187,2\n*E\n"})
/* loaded from: classes10.dex */
public final class z9d extends ContentObserver {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static z9d g;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String OAF_ENABLE_STATUS;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String OAF_ENABLE_STATUS_OVERSEAS_NEW;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final HashSet<Function1<Boolean, Unit>> listeners;

    /* renamed from: e, reason: from kotlin metadata */
    public int status;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/z9d$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/z9d;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/z9d;", "", "modeState", "", "b", "(I)Z", "DEFAULT_VALUE", "I", "STATUS_ON", "oafEnableStatusManager", "Lcom/oplus/aiunit/vision/z9d;", "oafhost_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.z9d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final z9d a() {
            z9d z9dVar = z9d.g;
            if (z9dVar != null) {
                return z9dVar;
            }
            z9d z9dVar2 = new z9d(new Handler(jdc.a()));
            z9d.g = z9dVar2;
            return z9dVar2;
        }

        @JvmStatic
        public final boolean b(int modeState) {
            return modeState != -1234;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9d(@NotNull Handler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.TAG = "OafStatus";
        this.OAF_ENABLE_STATUS = "key_settings_strengthen_service_oaf";
        this.OAF_ENABLE_STATUS_OVERSEAS_NEW = "oaf_scan_disabled";
        this.listeners = new HashSet<>();
        Context context = ContextUtils.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iF = f(context);
        if (iF == -1234) {
            r6p.k("OafStatus", "init status, use default");
            iF = 1;
        }
        this.status = iF;
    }

    @JvmStatic
    @NotNull
    public static final z9d d() {
        return INSTANCE.a();
    }

    @JvmStatic
    public static final boolean g(int i) {
        return INSTANCE.b(i);
    }

    public static final void k(z9d z9dVar) {
        HashSet hashSet;
        synchronized (z9dVar.listeners) {
            hashSet = new HashSet(z9dVar.listeners);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Boolean.valueOf(z9dVar.h(z9dVar.status)));
        }
    }

    public final String e(Context context) throws PackageManager.NameNotFoundException {
        String str;
        String str2;
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo("com.oplus.camera", 0);
            str = "cameraCode=" + packageInfo.versionCode + " cameraCode=" + packageInfo.versionName;
        } catch (Exception e) {
            str = "camera:" + e.getMessage();
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.heytap.accessory", 0);
            str2 = "code=" + packageInfo2.versionCode + " name=" + packageInfo2.versionName;
        } catch (Exception e2) {
            str2 = "err=" + e2;
        }
        return str2 + " " + str;
    }

    public final int f(@NotNull Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = -1234;
        if (!ml0.w()) {
            r6p.d(this.TAG, "setup: useSystemOaf false, system not support");
            return -1234;
        }
        try {
            str = "sys not support";
            if (Initializer.useSystemOAF4Watch(context)) {
                int iB = ui0.d.b(context.getContentResolver(), this.OAF_ENABLE_STATUS, -1234);
                r6p.d(this.TAG, "getSwitchModeOn: ch=" + iB);
                if (iB != -1234) {
                    str = "getSettings ch";
                    i = iB;
                } else {
                    int i2 = Settings.Secure.getInt(context.getContentResolver(), this.OAF_ENABLE_STATUS_OVERSEAS_NEW, -1234);
                    r6p.d(this.TAG, "getSwitchModeOn: ov=" + i2);
                    if (i2 != -1234) {
                        str = "getSettings ov";
                        i = 1 - i2;
                    }
                }
            }
        } catch (Exception e) {
            str = "failed " + e;
        }
        String str2 = "getSwitchModeOn: " + i + " from=" + str + " info=[" + e(context) + "]";
        i6l.a.b(str2);
        r6p.d(this.TAG, str2);
        return i;
    }

    public final boolean h(int status) {
        return status == 1 || status == -1234;
    }

    public final boolean i() {
        boolean zH = h(this.status);
        r6p.d(this.TAG, "isOafEnable, " + zH);
        if (zH) {
            return true;
        }
        Context context = ContextUtils.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iF = f(context);
        this.status = iF;
        return h(iF);
    }

    public final void j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (Initializer.useOAFApp(context)) {
                r6p.d(this.TAG, "monitorOafEnableStatus: use system oaf, observer oaf switch state");
                ContextUtils.getContext().getContentResolver().registerContentObserver(ui0.d.e(this.OAF_ENABLE_STATUS), true, this);
                ContextUtils.getContext().getContentResolver().registerContentObserver(Settings.Secure.getUriFor(this.OAF_ENABLE_STATUS_OVERSEAS_NEW), true, this);
            }
        } catch (Exception e) {
            r6p.d(this.TAG, "monitorOafEnableStatus: failed " + e);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean selfChange, @Nullable Uri uri) {
        int i = this.status;
        Context context = ContextUtils.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iF = f(context);
        this.status = iF;
        r6p.d(this.TAG, "onChange preStatus=" + i + " status=" + iF);
        if (i != this.status) {
            mad.f(new Runnable() { // from class: com.oplus.aiunit.vision.y9d
                @Override // java.lang.Runnable
                public final void run() {
                    z9d.k(this.i);
                }
            });
        }
    }
}
