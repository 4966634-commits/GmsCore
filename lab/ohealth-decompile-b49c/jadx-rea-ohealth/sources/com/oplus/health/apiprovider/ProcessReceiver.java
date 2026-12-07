package com.oplus.health.apiprovider;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.annotation.ProcessName;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.j3f;
import com.oplus.aiunit.vision.orf;
import com.oplus.health.apiprovider.ProcessReceiver;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \r2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/health/apiprovider/ProcessReceiver;", "Landroid/content/BroadcastReceiver;", "Lcom/oplus/aiunit/vision/j3f;", "mHelper", "<init>", "(Lcom/oplus/aiunit/vision/j3f;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/j3f;", "getMHelper", "()Lcom/oplus/aiunit/vision/j3f;", "lib_apiprovider_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ProcessReceiver extends BroadcastReceiver {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final j3f mHelper;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/oplus/health/apiprovider/ProcessReceiver$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/annotation/ProcessName;", "processName", "", "b", "(Landroid/content/Context;Lcom/heytap/health/annotation/ProcessName;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)V", "", "TAG", "Ljava/lang/String;", "PROCESS_START_ACTION", "PROCESS_START_NAME", "lib_apiprovider_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.health.apiprovider.ProcessReceiver$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (i1f.c()) {
                f2b.o("ProcessReceiver", "notifyAgreeProtocolAction");
                LocalBroadcastManager.getInstance(context).sendBroadcast(new Intent("agree_protocol_action"));
            }
        }

        @JvmStatic
        public final void b(@NotNull Context context, @NotNull ProcessName processName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(processName, "processName");
            f2b.o("ProcessReceiver", "notifyProcessStarted: notify '" + processName.mPName + "'");
            Intent intent = new Intent("com.heytap.health.apiprovider.PROC_STARTED");
            intent.putExtra("PROC_NAME", processName.mPName);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent);
        }

        public Companion() {
        }
    }

    public ProcessReceiver(@NotNull j3f mHelper) {
        Intrinsics.checkNotNullParameter(mHelper, "mHelper");
        this.mHelper = mHelper;
    }

    @JvmStatic
    public static final void c(@NotNull Context context) {
        INSTANCE.a(context);
    }

    @JvmStatic
    public static final void d(@NotNull Context context, @NotNull ProcessName processName) {
        INSTANCE.b(context, processName);
    }

    public static final void e(ProcessReceiver processReceiver, ProcessName processName) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objE = processReceiver.mHelper.e(processName, false);
        if (objE == null) {
            objE = AbstractJsonLexerKt.NULL;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        f2b.o("ProcessReceiver", "notifyProcessStarted: receive '" + processName.mPName + "' delay=" + jCurrentTimeMillis2 + " api=" + objE);
    }

    public final void b(@Nullable Context context) {
        if (context == null) {
            return;
        }
        orf.a(context, this, new IntentFilter("com.heytap.health.apiprovider.PROC_STARTED"), 4);
        if (i1f.c()) {
            LocalBroadcastManager.getInstance(context).registerReceiver(this, new IntentFilter("agree_protocol_action"));
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (Intrinsics.areEqual(action, "com.heytap.health.apiprovider.PROC_STARTED")) {
            final ProcessName processNameByName = ProcessName.getProcessNameByName(intent.getStringExtra("PROC_NAME"));
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.zze
                @Override // java.lang.Runnable
                public final void run() {
                    ProcessReceiver.e(this.i, processNameByName);
                }
            });
        } else if (i1f.c() && Intrinsics.areEqual(action, "agree_protocol_action")) {
            Companion companion = INSTANCE;
            String strA = c0f.a();
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            ProcessName processNameByName2 = ProcessName.getProcessNameByName(StringsKt.replace$default(strA, packageName, "", false, 4, (Object) null));
            Intrinsics.checkNotNullExpressionValue(processNameByName2, "getProcessNameByName(...)");
            companion.b(context, processNameByName2);
        }
    }
}
