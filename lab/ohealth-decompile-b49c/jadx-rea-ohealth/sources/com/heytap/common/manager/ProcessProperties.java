package com.heytap.common.manager;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.y85;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u001d\u0010!R\u0013\u0010#\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\"\u0010\u000b¨\u0006$"}, d2 = {"Lcom/heytap/common/manager/ProcessProperties;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/n2b;", "logger", "", "appIdSuffix", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/n2b;Ljava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, "()Ljava/lang/String;", "k", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;)Ljava/lang/String;", "j", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "b", "PREF_NET_OKHTTP_BASE", "c", "Lkotlin/Lazy;", "f", "prefName", "d", CmcdData.STREAMING_FORMAT_HLS, "processName", "e", "Landroid/content/Context;", "()Landroid/content/Context;", "Lcom/oplus/aiunit/vision/n2b;", "()Lcom/oplus/aiunit/vision/n2b;", "g", "processFlag", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class ProcessProperties {

    /* renamed from: a, reason: from kotlin metadata */
    public final String TAG;

    /* renamed from: b, reason: from kotlin metadata */
    public final String PREF_NET_OKHTTP_BASE;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy prefName;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final Lazy processName;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final n2b logger;

    public ProcessProperties(@NotNull Context context, @Nullable n2b n2bVar, @NotNull final String appIdSuffix) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appIdSuffix, "appIdSuffix");
        this.context = context;
        this.logger = n2bVar;
        this.TAG = "properties";
        this.PREF_NET_OKHTTP_BASE = "pref_net_okhttp_v2";
        this.prefName = LazyKt.lazy(new Function0<String>() { // from class: com.heytap.common.manager.ProcessProperties$prefName$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                if (this.this$0.g() == null) {
                    return this.this$0.PREF_NET_OKHTTP_BASE + appIdSuffix;
                }
                return this.this$0.PREF_NET_OKHTTP_BASE + appIdSuffix + '_' + this.this$0.g();
            }
        });
        this.processName = LazyKt.lazy(new Function0<String>() { // from class: com.heytap.common.manager.ProcessProperties$processName$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final String invoke() {
                ProcessProperties processProperties = this.this$0;
                String strI = processProperties.i(processProperties.getContext());
                n2b logger = this.this$0.getLogger();
                if (logger != null) {
                    n2b.h(logger, this.this$0.TAG, "buildProperties process(" + strI + ')', null, null, 12, null);
                }
                return strI;
            }
        });
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final n2b getLogger() {
        return this.logger;
    }

    @NotNull
    public final String f() {
        return (String) this.prefName.getValue();
    }

    @Nullable
    public final String g() {
        String strH = h();
        int iA = y85.a(strH != null ? Integer.valueOf(StringsKt.indexOf$default((CharSequence) strH, ":", 0, false, 6, (Object) null)) : null);
        if (iA <= 0) {
            return null;
        }
        String strH2 = h();
        Intrinsics.checkNotNull(strH2);
        int i = iA + 1;
        if (strH2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = strH2.substring(i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
        String strReplace = new Regex(":").replace(strSubstring, "_");
        n2b n2bVar = this.logger;
        if (n2bVar != null) {
            n2b.h(n2bVar, this.TAG, "buildProperties processFlag (" + strReplace + ')', null, null, 12, null);
        }
        return strReplace;
    }

    @Nullable
    public final String h() {
        return (String) this.processName.getValue();
    }

    public final String i(Context context) {
        String strL = l();
        if (!TextUtils.isEmpty(strL)) {
            return strL;
        }
        String strK = k();
        if (!TextUtils.isEmpty(strK)) {
            return strK;
        }
        String strJ = j(context);
        return !TextUtils.isEmpty(strJ) ? strJ : m(context);
    }

    public final String j(Context context) {
        try {
            Object systemService = context.getSystemService("activity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                return null;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == Process.myPid()) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public final String k() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            Intrinsics.checkNotNullExpressionValue(declaredMethod, "Class.forName(\"android.a…rayOfNulls<Class<*>?>(0))");
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Nullable
    public final String l() {
        return Application.getProcessName();
    }

    public final String m(Context context) throws IOException {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/cmdline"));
            try {
                String processName = bufferedReader.readLine();
                if (!TextUtils.isEmpty(processName)) {
                    Intrinsics.checkNotNullExpressionValue(processName, "processName");
                    int length = processName.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = Intrinsics.compare((int) processName.charAt(!z ? i : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i++;
                        } else {
                            z = true;
                        }
                    }
                    processName = processName.subSequence(i, length + 1).toString();
                }
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return processName;
            } catch (Throwable unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            }
        } catch (Throwable unused4) {
            bufferedReader = null;
        }
    }
}
