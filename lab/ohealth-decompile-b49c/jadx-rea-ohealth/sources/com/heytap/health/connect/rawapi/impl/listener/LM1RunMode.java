package com.heytap.health.connect.rawapi.impl.listener;

import android.os.RemoteException;
import androidx.annotation.CallSuper;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.connect.rawapi.IHeytap;
import com.heytap.health.connect.rawapi.impl.listener.LM1RunMode;
import com.heytap.health.connect.rawapi.util.LockedHashSet;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.t8h;
import java.io.PrintWriter;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001\u0015\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM1RunMode;", "Lcom/heytap/health/connect/rawapi/impl/listener/LM0Heytap;", "<init>", "()V", "Ljava/io/PrintWriter;", "writer", "", "", "param", "", "dumpWithParam", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/t8h$a;", "listener", "w", "(Lcom/oplus/aiunit/vision/t8h$a;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/connect/rawapi/util/LockedHashSet;", "Lcom/heytap/health/connect/rawapi/util/LockedHashSet;", "mRunModeCallbackHolder", "com/heytap/health/connect/rawapi/impl/listener/LM1RunMode$mRunModeCallback$1", "n", "Lcom/heytap/health/connect/rawapi/impl/listener/LM1RunMode$mRunModeCallback$1;", "mRunModeCallback", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLM1RunMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LM1RunMode.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM1RunMode\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1869#2,2:95\n*S KotlinDebug\n*F\n+ 1 LM1RunMode.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM1RunMode\n*L\n18#1:95,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class LM1RunMode extends LM0Heytap {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final LockedHashSet<t8h.a> mRunModeCallbackHolder = new LockedHashSet<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final LM1RunMode$mRunModeCallback$1 mRunModeCallback = new LM1RunMode$mRunModeCallback$1(this);

    public static final Unit B(LM1RunMode lM1RunMode, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.removeHRunModeListener(lM1RunMode.mRunModeCallback);
        return Unit.INSTANCE;
    }

    public static final Unit x(LM1RunMode lM1RunMode, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.addHRunModeListener(lM1RunMode.mRunModeCallback);
        return Unit.INSTANCE;
    }

    public static final void y(final LM1RunMode lM1RunMode) {
        try {
            lM1RunMode.mRunModeCallbackHolder.readLock();
            if (lM1RunMode.mRunModeCallbackHolder.isEmpty()) {
                r6p.d("ListenerManager", "onConnect: mRunModeCallbackHolder is empty");
            } else {
                lM1RunMode.l("mRunModeCallback0", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.hna
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LM1RunMode.z(this.i, (IHeytap) obj);
                    }
                });
            }
        } finally {
            lM1RunMode.mRunModeCallbackHolder.readUnLock();
        }
    }

    public static final Unit z(LM1RunMode lM1RunMode, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.addHRunModeListener(lM1RunMode.mRunModeCallback);
        return Unit.INSTANCE;
    }

    public final void A(@NotNull t8h.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            this.mRunModeCallbackHolder.writeLock();
            this.mRunModeCallbackHolder.remove(listener);
            if (this.mRunModeCallbackHolder.isEmpty()) {
                k("removeRunModeListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.ena
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LM1RunMode.B(this.i, (IHeytap) obj);
                    }
                });
            }
        } finally {
            this.mRunModeCallbackHolder.writeUnLock();
        }
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM0Heytap, com.oplus.health.apiprovider.ClientManager.b
    public void dumpWithParam(@NotNull PrintWriter writer, @Nullable String[] param) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        super.dumpWithParam(writer, param);
        synchronized (this.mRunModeCallbackHolder) {
            try {
                writer.println("mRunModeCallbackHolder: " + this.mRunModeCallbackHolder.size());
                Iterator<t8h.a> it = this.mRunModeCallbackHolder.iterator();
                while (it.hasNext()) {
                    writer.append("    ").append((CharSequence) it.next().toString()).append('\n');
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM0Heytap
    @CallSuper
    public void m() {
        super.m();
        getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.gna
            @Override // java.lang.Runnable
            public final void run() {
                LM1RunMode.y(this.i);
            }
        });
    }

    public final void w(@NotNull t8h.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            this.mRunModeCallbackHolder.writeLock();
            this.mRunModeCallbackHolder.add(listener);
            this.mRunModeCallbackHolder.writeUnLock();
            k("addHRunModeListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.fna
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LM1RunMode.x(this.i, (IHeytap) obj);
                }
            });
        } catch (Throwable th) {
            this.mRunModeCallbackHolder.writeUnLock();
            throw th;
        }
    }
}
