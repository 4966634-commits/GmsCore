package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/qf8;", "Lcom/oplus/aiunit/vision/jg6;", "<init>", "()V", "", "host", "", "ips", "", "b", "(Ljava/lang/String;Ljava/util/List;)V", "hosts", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "", "Ljava/lang/ref/WeakReference;", "Ljava/util/List;", "dnsEventListeners", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class qf8 implements jg6 {
    public static final qf8 b = new qf8();

    /* renamed from: a, reason: from kotlin metadata */
    public static final List<WeakReference<jg6>> dnsEventListeners = new CopyOnWriteArrayList();

    @Override // com.oplus.aiunit.vision.jg6
    public void a(@NotNull List<String> hosts) {
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        Iterator<T> it = dnsEventListeners.iterator();
        while (it.hasNext()) {
            jg6 jg6Var = (jg6) ((WeakReference) it.next()).get();
            if (jg6Var != null) {
                jg6Var.a(hosts);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jg6
    public void b(@NotNull String host, @NotNull List<String> ips) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(ips, "ips");
        Iterator<T> it = dnsEventListeners.iterator();
        while (it.hasNext()) {
            jg6 jg6Var = (jg6) ((WeakReference) it.next()).get();
            if (jg6Var != null) {
                jg6Var.b(host, ips);
            }
        }
    }
}
