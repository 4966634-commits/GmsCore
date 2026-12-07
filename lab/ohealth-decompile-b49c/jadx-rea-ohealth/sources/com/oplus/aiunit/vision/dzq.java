package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzbgt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* loaded from: classes5.dex */
public final class dzq {
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public final void a(gsr gsrVar, List list, com.google.android.clockwork.common.crossstackloggerlib.loggerimpl.zza zzaVar) {
        this.a.put(zzaVar, new ArrayList(list));
        this.b.put(zzaVar, gsrVar);
    }

    public final void b(com.google.android.clockwork.common.crossstackloggerlib.loggerimpl.zza zzaVar, zzbgt zzbgtVar, String str, String str2, String str3) {
        List list = (List) this.a.get(zzaVar);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((gsr) it.next()).a(zzaVar, zzbgtVar, str, str2, str3);
            }
        }
    }

    public final void c(com.google.android.clockwork.common.crossstackloggerlib.loggerimpl.zza zzaVar, String str) {
        List list = (List) this.a.get(zzaVar);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((gsr) it.next()).b(str);
            }
        }
    }

    public final Optional d(com.google.android.clockwork.common.crossstackloggerlib.loggerimpl.zza zzaVar) {
        return Optional.ofNullable((gsr) this.b.get(zzaVar)).map(new Function() { // from class: com.oplus.aiunit.vision.lsq
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return ((gsr) obj).c();
            }
        });
    }
}
