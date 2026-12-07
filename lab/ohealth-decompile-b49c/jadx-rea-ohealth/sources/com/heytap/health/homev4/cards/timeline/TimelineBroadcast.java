package com.heytap.health.homev4.cards.timeline;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.orf;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0002\u0007\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003R\u0018\u0010\f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineBroadcast;", "", "<init>", "()V", "Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;", "vm", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;)V", "b", "Lcom/heytap/health/homev4/cards/timeline/TimelineBroadcast$TLBroadcastReceiver;", "Lcom/heytap/health/homev4/cards/timeline/TimelineBroadcast$TLBroadcastReceiver;", "receiver", "TLBroadcastReceiver", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TimelineBroadcast {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public TLBroadcastReceiver receiver;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineBroadcast$TLBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;", "vm", "<init>", "(Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TLBroadcastReceiver extends BroadcastReceiver {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final TimelineCardVM vm;

        public TLBroadcastReceiver(@NotNull TimelineCardVM vm) {
            Intrinsics.checkNotNullParameter(vm, "vm");
            this.vm = vm;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            String action = intent != null ? intent.getAction() : null;
            if (action != null && action.hashCode() == 1617585202 && action.equals("com.heytap.health.sleep.ACTION_SLEEP_STAT_REFRESH")) {
                boolean booleanExtra = intent.getBooleanExtra("hasCurDaySleepData", false);
                f2b.o("TimelineBroadcast", "receive new or changed sleep data. hasCurDaySleepData=" + booleanExtra);
                if (booleanExtra) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new TimelineBroadcast$TLBroadcastReceiver$onReceive$1(this, null), 3, null);
                }
            }
        }
    }

    public final void a(@NotNull TimelineCardVM vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        f2b.o("TimelineBroadcast", "registerBroadcast");
        this.receiver = new TLBroadcastReceiver(vm);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.health.sleep.ACTION_SLEEP_STAT_REFRESH");
        orf.a(jf8.a(), this.receiver, intentFilter, 4);
    }

    public final void b() {
        f2b.o("TimelineBroadcast", "unregisterBroadcast");
        TLBroadcastReceiver tLBroadcastReceiver = this.receiver;
        if (tLBroadcastReceiver != null) {
            jf8.a().unregisterReceiver(tLBroadcastReceiver);
        }
    }
}
