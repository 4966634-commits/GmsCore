package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.co4;
import com.oplus.aiunit.vision.do4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.un4;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u000b\u000fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001dJ\u001f\u0010#\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010$J<\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010&\u001a\u00020%2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0097\u0001¢\u0006\u0004\b'\u0010(JF\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010&\u001a\u00020%2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\b)\u0010*J(\u0010,\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020+H\u0096\u0001¢\u0006\u0004\b,\u0010-J(\u0010.\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020+H\u0096\u0001¢\u0006\u0004\b.\u0010/J(\u00100\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020+H\u0096\u0001¢\u0006\u0004\b0\u0010-R\u0014\u00102\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u00101¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/co4;", "Lcom/oplus/aiunit/vision/un4;", "Lcom/oplus/aiunit/vision/do4;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "type", "", "serviceId", "filePath", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "fileUri", "b", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)Ljava/lang/String;", "taskId", "receivePath", "", "receiveFile", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "rejectFile", "(Ljava/lang/String;)V", "cancelFile", "Lcom/oplus/aiunit/vision/un4$a;", "listener", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/un4$a;)V", "serverId", "d", "(ILcom/oplus/aiunit/vision/un4$a;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "arouterPath", "c", "(ILjava/lang/String;)V", "Lcom/oplus/aiunit/vision/tq5;", "role", "e", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/do4$a;", "f", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/aiunit/vision/do4$a;)V", "g", "(Lcom/oplus/aiunit/vision/tq5;ILcom/oplus/aiunit/vision/do4$a;)V", "k", "Ljava/lang/String;", "TAG", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class co4 implements un4, do4 {
    public final /* synthetic */ do4 a = lo4.deviceMultiple.fileApi;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DMFileImpl";

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0011\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\r0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/co4$a;", "Lcom/oplus/aiunit/vision/do4$a;", "", "serverId", "", "arouterPath", "<init>", "(Lcom/oplus/aiunit/vision/co4;ILjava/lang/String;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "", "b", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "reason", "Lkotlin/Function1;", "Lcom/heytap/health/devicemanager/client/impl/arouter/DMIMessageHandler;", "block", "k", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "I", "Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a implements do4.a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int serverId;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String arouterPath;
        public final /* synthetic */ co4 c;

        public a(co4 co4Var, @NotNull int i, String arouterPath) {
            Intrinsics.checkNotNullParameter(arouterPath, "arouterPath");
            this.c = co4Var;
            this.serverId = i;
            this.arouterPath = arouterPath;
        }

        public static final Unit l(Function1 function1, DMIMessageHandler it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(it);
            return Unit.INSTANCE;
        }

        public static final Unit m(final String str, final yn7 yn7Var, final DMIMessageHandler handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            kn4.a("onProgressChanged", handler, new Function0() { // from class: com.oplus.aiunit.vision.bo4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return co4.a.n(handler, str, yn7Var);
                }
            });
            return Unit.INSTANCE;
        }

        public static final Unit n(DMIMessageHandler dMIMessageHandler, String str, yn7 yn7Var) {
            dMIMessageHandler.f4(str, yn7Var);
            return Unit.INSTANCE;
        }

        public static final Unit o(final String str, final yn7 yn7Var, final DMIMessageHandler handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            kn4.a("onTransferCompleted", handler, new Function0() { // from class: com.oplus.aiunit.vision.zn4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return co4.a.p(handler, str, yn7Var);
                }
            });
            return Unit.INSTANCE;
        }

        public static final Unit p(DMIMessageHandler dMIMessageHandler, String str, yn7 yn7Var) {
            dMIMessageHandler.g4(str, yn7Var);
            return Unit.INSTANCE;
        }

        public static final Unit q(final String str, final yn7 yn7Var, final DMIMessageHandler handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            kn4.a("onTransferRequested", handler, new Function0() { // from class: com.oplus.aiunit.vision.ao4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return co4.a.r(handler, str, yn7Var);
                }
            });
            return Unit.INSTANCE;
        }

        public static final Unit r(DMIMessageHandler dMIMessageHandler, String str, yn7 yn7Var) {
            dMIMessageHandler.h4(str, yn7Var);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.do4.a
        public void a(@NotNull tq5.c role, @NotNull final String macAddress, @NotNull final yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            k("onProgressChanged", macAddress, new Function1() { // from class: com.oplus.aiunit.vision.vn4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return co4.a.m(macAddress, fileTaskInfo, (DMIMessageHandler) obj);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.do4.a
        public void b(@NotNull tq5.c role, @NotNull final String macAddress, @NotNull final yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            k("onTransferRequested", macAddress, new Function1() { // from class: com.oplus.aiunit.vision.wn4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return co4.a.q(macAddress, fileTaskInfo, (DMIMessageHandler) obj);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.do4.a
        public void c(@NotNull tq5.c role, @NotNull final String macAddress, @NotNull final yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            k("onTransferCompleted", macAddress, new Function1() { // from class: com.oplus.aiunit.vision.xn4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return co4.a.o(macAddress, fileTaskInfo, (DMIMessageHandler) obj);
                }
            });
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(a.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.primart.DMFileImpl.ArouterFileListenerWrapper");
            a aVar = (a) other;
            return this.serverId == aVar.serverId && Intrinsics.areEqual(this.arouterPath, aVar.arouterPath);
        }

        public int hashCode() {
            return (this.serverId * 31) + this.arouterPath.hashCode();
        }

        public final void k(String reason, String macAddress, final Function1<? super DMIMessageHandler, Unit> block) {
            gp4.a(this.c.TAG, "FileArouterListener dispatch,reason:" + reason + ",mac:" + d7b.a(macAddress) + ",arouterPath:" + this.arouterPath);
            z1 z1Var = z1.a;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            z1Var.b(contextA, this.arouterPath, new Function1() { // from class: com.oplus.aiunit.vision.yn4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return co4.a.l(block, (DMIMessageHandler) obj);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/co4$b;", "Lcom/oplus/aiunit/vision/do4$a;", "", "key", "Lcom/oplus/aiunit/vision/un4$a;", "listener", "<init>", "(Ljava/lang/Object;Lcom/oplus/aiunit/vision/un4$a;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "", "macAddress", "Lcom/oplus/aiunit/vision/yn7;", "fileTaskInfo", "", "b", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/aiunit/vision/yn7;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "toString", "()Ljava/lang/String;", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/un4$a;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements do4.a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Object key;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final un4.a listener;

        public b(@NotNull Object key, @NotNull un4.a listener) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.key = key;
            this.listener = listener;
        }

        @Override // com.oplus.aiunit.vision.do4.a
        public void a(@NotNull tq5.c role, @NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            this.listener.a(macAddress, fileTaskInfo);
        }

        @Override // com.oplus.aiunit.vision.do4.a
        public void b(@NotNull tq5.c role, @NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            this.listener.c(macAddress, fileTaskInfo);
        }

        @Override // com.oplus.aiunit.vision.do4.a
        public void c(@NotNull tq5.c role, @NotNull String macAddress, @NotNull yn7 fileTaskInfo) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            Intrinsics.checkNotNullParameter(fileTaskInfo, "fileTaskInfo");
            this.listener.b(macAddress, fileTaskInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(b.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.primart.DMFileImpl.FileListenerWrapper");
            b bVar = (b) other;
            return Intrinsics.areEqual(this.key, bVar.key) && Intrinsics.areEqual(this.listener, bVar.listener);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.listener.hashCode();
        }

        @NotNull
        public String toString() {
            return "{key:" + this.key + Consistents.CONTACT_DOS + this.listener + "}";
        }
    }

    @Override // com.oplus.aiunit.vision.un4
    @Nullable
    public String a(@Nullable String mac, @NotNull String type, int serviceId, @NotNull String filePath) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return e(tq5.c.b.d, mac, type, serviceId, filePath);
    }

    @Override // com.oplus.aiunit.vision.un4
    @Nullable
    public String b(@Nullable String mac, @NotNull String type, int serviceId, @NotNull String filePath, @Nullable Uri fileUri) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return h(tq5.c.b.d, mac, type, serviceId, filePath, fileUri);
    }

    @Override // com.oplus.aiunit.vision.un4
    public void c(int serverId, @NotNull String arouterPath) {
        Intrinsics.checkNotNullParameter(arouterPath, "arouterPath");
        g(tq5.c.b.d, serverId, new a(this, serverId, arouterPath));
    }

    @Override // com.oplus.aiunit.vision.un4
    public void cancelFile(@NotNull String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        yc9.FileApi.cancelFile(taskId);
    }

    @Override // com.oplus.aiunit.vision.un4
    public void d(int serverId, @NotNull un4.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        g(tq5.c.b.d, serverId, new b(Integer.valueOf(serverId), listener));
    }

    @Override // com.oplus.aiunit.vision.do4
    @Deprecated(message = "高版本使用路径不能直接读取，需要使用uri，使用前要授权", replaceWith = @ReplaceWith(expression = "sendFileAndroidUri", imports = {}))
    @Nullable
    public String e(@NotNull tq5 role, @Nullable String mac, @NotNull String type, int serviceId, @NotNull String filePath) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return this.a.e(role, mac, type, serviceId, filePath);
    }

    @Override // com.oplus.aiunit.vision.do4
    public void f(@NotNull tq5 role, @NotNull String type, @NotNull do4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.f(role, type, listener);
    }

    @Override // com.oplus.aiunit.vision.do4
    public void g(@NotNull tq5 role, int serverId, @NotNull do4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.g(role, serverId, listener);
    }

    @Override // com.oplus.aiunit.vision.do4
    @Nullable
    public String h(@NotNull tq5 role, @Nullable String mac, @NotNull String type, int serviceId, @NotNull String filePath, @Nullable Uri fileUri) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return this.a.h(role, mac, type, serviceId, filePath, fileUri);
    }

    @Override // com.oplus.aiunit.vision.un4
    public void i(@NotNull String type, @NotNull un4.a listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        k(tq5.c.b.d, type, new b(type, listener));
    }

    @Override // com.oplus.aiunit.vision.do4
    public void k(@NotNull tq5 role, @NotNull String type, @NotNull do4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.k(role, type, listener);
    }

    @Override // com.oplus.aiunit.vision.un4
    public void l(@NotNull String type, @NotNull un4.a listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        f(tq5.c.b.d, type, new b(type, listener));
    }

    @Override // com.oplus.aiunit.vision.un4
    public boolean receiveFile(@NotNull String taskId, @NotNull String receivePath) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(receivePath, "receivePath");
        return yc9.FileApi.receiveFile(taskId, receivePath);
    }

    @Override // com.oplus.aiunit.vision.un4
    public void rejectFile(@NotNull String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        yc9.FileApi.rejectFile(taskId);
    }
}
