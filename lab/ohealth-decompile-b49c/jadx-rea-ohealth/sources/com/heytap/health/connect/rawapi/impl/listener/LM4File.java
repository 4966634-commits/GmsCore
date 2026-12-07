package com.heytap.health.connect.rawapi.impl.listener;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.CallSuper;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.connect.rawapi.IHeytap;
import com.heytap.health.connect.rawapi.impl.listener.LM0Heytap;
import com.heytap.health.connect.rawapi.impl.listener.LM4File;
import com.heytap.health.connect.rawapi.util.LockedHashSet;
import com.oplus.aiunit.vision.ml7;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.y1;
import com.oplus.aiunit.vision.yn7;
import java.io.PrintWriter;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0001\u001c\b&\u0018\u00002\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0017¢\u0006\u0004\b\r\u0010\u0003J3\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM4File;", "Lcom/heytap/health/connect/rawapi/impl/listener/LM3Message;", "<init>", "()V", "Ljava/io/PrintWriter;", "writer", "", "", "param", "", "dumpWithParam", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, "n", "", "serviceId", "path", "type", "Lcom/oplus/aiunit/vision/ml7$a;", "listener", "T0", "(ILjava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ml7$a;)V", "X0", "Lcom/heytap/health/connect/rawapi/util/LockedHashSet;", "Lcom/heytap/health/connect/rawapi/impl/listener/LM4File$a;", "w", "Lcom/heytap/health/connect/rawapi/util/LockedHashSet;", "mFileCallbackHolder", "com/heytap/health/connect/rawapi/impl/listener/LM4File$mFileCallback$1", "x", "Lcom/heytap/health/connect/rawapi/impl/listener/LM4File$mFileCallback$1;", "mFileCallback", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLM4File.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LM4File.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM4File\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,191:1\n1869#2,2:192\n*S KotlinDebug\n*F\n+ 1 LM4File.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM4File\n*L\n23#1:192,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class LM4File extends LM3Message {

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final LockedHashSet<FileListenerW> mFileCallbackHolder = new LockedHashSet<>();

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final LM4File$mFileCallback$1 mFileCallback = new LM4File$mFileCallback$1(this);

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0015J%\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM4File$a;", "", "", "serviceId", "", "path", "type", "Lcom/oplus/aiunit/vision/ml7$a;", "listener", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ml7$a;)V", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "", "g", "(Lcom/oplus/aiunit/vision/yn7;)Z", "Landroid/content/Context;", "mContext", "nodeId", "", "n", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.STREAMING_FORMAT_HLS, "k", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getServiceId", "b", "Ljava/lang/String;", "getPath", "c", "getType", "d", "Lcom/oplus/aiunit/vision/ml7$a;", "getListener", "()Lcom/oplus/aiunit/vision/ml7$a;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.connect.rawapi.impl.listener.LM4File$a, reason: from toString */
    public static final /* data */ class FileListenerW {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int sid;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String path;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String type;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final ml7.a listener;

        public FileListenerW(int i, @Nullable String str, @Nullable String str2, @Nullable ml7.a aVar) {
            this.sid = i;
            this.path = str;
            this.type = str2;
            this.listener = aVar;
        }

        public static final Unit i(FileListenerW fileListenerW, String str, yn7 yn7Var) {
            fileListenerW.listener.a(str, yn7Var);
            return Unit.INSTANCE;
        }

        public static final Unit j(Context context, FileListenerW fileListenerW, String str, yn7 yn7Var) {
            y1.a.f(context, fileListenerW.path, str, yn7Var);
            return Unit.INSTANCE;
        }

        public static final Unit l(FileListenerW fileListenerW, String str, yn7 yn7Var) {
            fileListenerW.listener.b(str, yn7Var);
            return Unit.INSTANCE;
        }

        public static final Unit m(Context context, FileListenerW fileListenerW, String str, yn7 yn7Var) {
            y1.a.g(context, fileListenerW.path, str, yn7Var);
            return Unit.INSTANCE;
        }

        public static final Unit o(FileListenerW fileListenerW, String str, yn7 yn7Var) {
            fileListenerW.listener.c(str, yn7Var);
            return Unit.INSTANCE;
        }

        public static final Unit p(Context context, FileListenerW fileListenerW, String str, yn7 yn7Var) {
            y1.a.h(context, fileListenerW.path, str, yn7Var);
            return Unit.INSTANCE;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileListenerW)) {
                return false;
            }
            FileListenerW fileListenerW = (FileListenerW) other;
            return this.sid == fileListenerW.sid && Intrinsics.areEqual(this.path, fileListenerW.path) && Intrinsics.areEqual(this.type, fileListenerW.type) && Intrinsics.areEqual(this.listener, fileListenerW.listener);
        }

        public final boolean g(@NotNull yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            int i = this.sid;
            if (i == -1) {
                String str = this.type;
                if (str == null || Intrinsics.areEqual(str, fileTaskInfo.i())) {
                    return true;
                }
                Regex regex = new Regex(this.type);
                String strI = fileTaskInfo.i();
                Intrinsics.checkNotNullExpressionValue(strI, "getUri(...)");
                return regex.matches(strI);
            }
            if (i != fileTaskInfo.g()) {
                return false;
            }
            String str2 = this.type;
            if (str2 == null || Intrinsics.areEqual(str2, fileTaskInfo.i())) {
                return true;
            }
            Regex regex2 = new Regex(this.type);
            String strI2 = fileTaskInfo.i();
            Intrinsics.checkNotNullExpressionValue(strI2, "getUri(...)");
            return regex2.matches(strI2);
        }

        public final void h(@NotNull final Context mContext, @NotNull final String nodeId, @NotNull final yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(nodeId, "nodeId");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            ml7.a aVar = this.listener;
            if (aVar != null) {
                LM0Heytap.Companion companion = LM0Heytap.INSTANCE;
                LM0Heytap.q("onProgressChanged", aVar, new Function0() { // from class: com.oplus.aiunit.vision.xoa
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LM4File.FileListenerW.i(this.i, nodeId, fileTaskInfo);
                    }
                });
            }
            LM0Heytap.Companion companion2 = LM0Heytap.INSTANCE;
            LM0Heytap.q("onProgressChangedARoute", this.path, new Function0() { // from class: com.oplus.aiunit.vision.yoa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LM4File.FileListenerW.j(mContext, this, nodeId, fileTaskInfo);
                }
            });
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.sid) * 31;
            String str = this.path;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.type;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            ml7.a aVar = this.listener;
            return iHashCode3 + (aVar != null ? aVar.hashCode() : 0);
        }

        public final void k(@NotNull final Context mContext, @NotNull final String nodeId, @NotNull final yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(nodeId, "nodeId");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            ml7.a aVar = this.listener;
            if (aVar != null) {
                LM0Heytap.Companion companion = LM0Heytap.INSTANCE;
                LM0Heytap.q("onTransferCompleted", aVar, new Function0() { // from class: com.oplus.aiunit.vision.voa
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LM4File.FileListenerW.l(this.i, nodeId, fileTaskInfo);
                    }
                });
            }
            LM0Heytap.Companion companion2 = LM0Heytap.INSTANCE;
            LM0Heytap.q("onTransferCompletedARoute", this.path, new Function0() { // from class: com.oplus.aiunit.vision.woa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LM4File.FileListenerW.m(mContext, this, nodeId, fileTaskInfo);
                }
            });
        }

        public final void n(@NotNull final Context mContext, @NotNull final String nodeId, @NotNull final yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(nodeId, "nodeId");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            ml7.a aVar = this.listener;
            if (aVar != null) {
                LM0Heytap.Companion companion = LM0Heytap.INSTANCE;
                LM0Heytap.q("onTransferRequested", aVar, new Function0() { // from class: com.oplus.aiunit.vision.toa
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LM4File.FileListenerW.o(this.i, nodeId, fileTaskInfo);
                    }
                });
            }
            LM0Heytap.Companion companion2 = LM0Heytap.INSTANCE;
            LM0Heytap.q("onTransferRequestedARoute", this.path, new Function0() { // from class: com.oplus.aiunit.vision.uoa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LM4File.FileListenerW.p(mContext, this, nodeId, fileTaskInfo);
                }
            });
        }

        @NotNull
        public String toString() {
            return "FileListenerW(sid=" + this.sid + ", path=" + this.path + ", type=" + this.type + ", listener=" + this.listener + ")";
        }
    }

    public static final Unit U0(LM4File lM4File, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.addAllListener(lM4File.mFileCallback);
        return Unit.INSTANCE;
    }

    public static final void V0(final LM4File lM4File) {
        try {
            lM4File.mFileCallbackHolder.readLock();
            if (lM4File.mFileCallbackHolder.isEmpty()) {
                r6p.d("ListenerManager", "onConnect: mFileCallbackHolder is empty");
            } else {
                lM4File.l("addAllListener0", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.soa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LM4File.W0(this.i, (IHeytap) obj);
                    }
                });
            }
        } finally {
            lM4File.mFileCallbackHolder.readUnLock();
        }
    }

    public static final Unit W0(LM4File lM4File, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.addAllListener(lM4File.mFileCallback);
        return Unit.INSTANCE;
    }

    public static final Unit Y0(LM4File lM4File, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.removeAllListener(lM4File.mFileCallback);
        return Unit.INSTANCE;
    }

    public final void T0(int serviceId, @Nullable String path, @Nullable String type, @Nullable ml7.a listener) {
        try {
            this.mFileCallbackHolder.writeLock();
            this.mFileCallbackHolder.add(new FileListenerW(serviceId, path, type, listener));
            this.mFileCallbackHolder.writeUnLock();
            k("addAllListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.qoa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LM4File.U0(this.i, (IHeytap) obj);
                }
            });
        } catch (Throwable th) {
            this.mFileCallbackHolder.writeUnLock();
            throw th;
        }
    }

    public final void X0(int serviceId, @Nullable String path, @Nullable String type, @Nullable ml7.a listener) {
        try {
            this.mFileCallbackHolder.writeLock();
            this.mFileCallbackHolder.remove(new FileListenerW(serviceId, path, type, listener));
            if (this.mFileCallbackHolder.isEmpty()) {
                k("removeAllListener", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.poa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LM4File.Y0(this.i, (IHeytap) obj);
                    }
                });
            }
        } finally {
            this.mFileCallbackHolder.writeUnLock();
        }
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM3Message, com.heytap.health.connect.rawapi.impl.listener.LM2Node, com.heytap.health.connect.rawapi.impl.listener.LM1RunMode, com.heytap.health.connect.rawapi.impl.listener.LM0Heytap, com.oplus.health.apiprovider.ClientManager.b
    public void dumpWithParam(@NotNull PrintWriter writer, @Nullable String[] param) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        super.dumpWithParam(writer, param);
        try {
            this.mFileCallbackHolder.readLock();
            writer.println("mFileCallbackHolder: " + this.mFileCallbackHolder.size());
            Iterator<FileListenerW> it = this.mFileCallbackHolder.iterator();
            while (it.hasNext()) {
                writer.append("    ").println(it.next());
            }
        } finally {
            this.mFileCallbackHolder.readUnLock();
        }
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM3Message, com.heytap.health.connect.rawapi.impl.listener.LM2Node, com.heytap.health.connect.rawapi.impl.listener.LM1RunMode, com.heytap.health.connect.rawapi.impl.listener.LM0Heytap
    @CallSuper
    public void m() {
        super.m();
        getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.roa
            @Override // java.lang.Runnable
            public final void run() {
                LM4File.V0(this.i);
            }
        });
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM3Message, com.heytap.health.connect.rawapi.impl.listener.LM2Node, com.heytap.health.connect.rawapi.impl.listener.LM0Heytap
    @CallSuper
    public void n() {
        super.n();
    }
}
