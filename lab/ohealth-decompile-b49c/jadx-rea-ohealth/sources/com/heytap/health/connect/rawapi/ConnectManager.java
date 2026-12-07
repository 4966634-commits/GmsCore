package com.heytap.health.connect.rawapi;

import android.content.Context;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.connect.rawapi.ConnectManager;
import com.heytap.health.connect.rawapi.call.CallException;
import com.heytap.health.connect.rawapi.util.LockedHashMap;
import com.heytap.health.devicemanager.storage.StorageManager;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.heytap.health.protocol.iwatch.IWatch$IWatchDeviceInfoResponse;
import com.oplus.aiunit.vision.a5c;
import com.oplus.aiunit.vision.cvc;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.eo2;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hz6;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.k13;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.yc9;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u00020\r2\u0014\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\r0\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u00140\u0014*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001e\u0010\u000fJ\u001b\u0010!\u001a\u00020\r2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'¢\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'¢\u0006\u0004\b*\u0010)J\u0019\u0010+\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b/\u0010.J\u0015\u00100\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b6\u00103J%\u0010;\u001a\u00020\r2\u0006\u00108\u001a\u0002072\u000e\u0010:\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b09¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b=\u0010.J\u0015\u0010>\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b>\u0010.R\u0018\u0010A\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010D\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\bB\u0010@\u001a\u0004\bC\u0010\u001dR\u001f\u0010J\u001a\n \u0019*\u0004\u0018\u00010E0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR#\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR#\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020Q0K8\u0006¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010O¨\u0006U"}, d2 = {"Lcom/heytap/health/connect/rawapi/ConnectManager;", "", "<init>", "()V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "bonded", "Lcom/oplus/aiunit/vision/ovc;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/wearable/linkservice/sdk/Node;Z)Lcom/oplus/aiunit/vision/ovc;", "", IDeviceEvent.FLAG_MAC, "", "H", "(Ljava/lang/String;)V", "nodeWrapper", "I", "(Lcom/oplus/aiunit/vision/ovc;)V", "Lkotlin/Function1;", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "callback", TtmlNode.TAG_P, "(Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/health/protocol/iwatch/IWatch$IWatchDeviceInfoResponse;", "kotlin.jvm.PlatformType", "K", "(Lcom/heytap/health/protocol/iwatch/IWatch$IWatchDeviceInfoResponse;)Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "J", "", "bondNodes", "z", "(Ljava/util/List;)V", "Landroid/content/Context;", "context", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/content/Context;)V", "", "n", "()Ljava/util/List;", "o", "q", "(Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/Node;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "x", UserInfo.SEX_FEMALE, "(Lcom/oplus/wearable/linkservice/sdk/Node;)Z", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;)Z", "D", "()Z", "C", "Ljava/io/PrintWriter;", "writer", "", "args", CmcdData.STREAM_TYPE_LIVE, "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "k", "G", "b", "Ljava/lang/String;", "mActiveDevice", "c", "r", "TAG", "Ljava/util/concurrent/ExecutorService;", "d", "Ljava/util/concurrent/ExecutorService;", "getMConnectExecutor", "()Ljava/util/concurrent/ExecutorService;", "mConnectExecutor", "Lcom/heytap/health/connect/rawapi/util/LockedHashMap;", "e", "Lcom/heytap/health/connect/rawapi/util/LockedHashMap;", "getMBondNodeMap", "()Lcom/heytap/health/connect/rawapi/util/LockedHashMap;", "mBondNodeMap", "Lcom/oplus/wearable/linkservice/sdk/common/Module;", "f", "getMAllModel", "mAllModel", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectManager.kt\ncom/heytap/health/connect/rawapi/ConnectManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,437:1\n1869#2,2:438\n774#2:451\n865#2,2:452\n1563#2:454\n1634#2,3:455\n536#3:440\n521#3,6:441\n126#4:447\n153#4,3:448\n216#4,2:458\n216#4,2:460\n*S KotlinDebug\n*F\n+ 1 ConnectManager.kt\ncom/heytap/health/connect/rawapi/ConnectManager\n*L\n62#1:438,2\n94#1:451\n94#1:452,2\n96#1:454\n96#1:455,3\n82#1:440\n82#1:441,6\n83#1:447\n83#1:448,3\n365#1:458,2\n375#1:460,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ConnectManager {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static String mActiveDevice;

    @NotNull
    public static final ConnectManager a = new ConnectManager();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "ConnectManager";

    /* renamed from: d, reason: from kotlin metadata */
    public static final ExecutorService mConnectExecutor = iw8.e("conn-hand");

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final LockedHashMap<String, ovc> mBondNodeMap = new LockedHashMap<>();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final LockedHashMap<String, Module> mAllModel = new LockedHashMap<>();

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/connect/rawapi/ConnectManager$a", "Lcom/oplus/aiunit/vision/a5c;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/connect/rawapi/call/CallException;", "throwable", "b", "(Lcom/heytap/health/connect/rawapi/call/CallException;)V", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements a5c {
        public final /* synthetic */ Function1<DMProto$ConnectDeviceInfo, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super DMProto$ConnectDeviceInfo, Unit> function1) {
            this.a = function1;
        }

        @Override // com.oplus.aiunit.vision.a5c
        public void a(String mac, MessageEvent response) throws InvalidProtocolBufferException {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            IWatch$IWatchDeviceInfoResponse from = IWatch$IWatchDeviceInfoResponse.parseFrom(response.getData());
            ConnectManager connectManager = ConnectManager.a;
            gp4.a(connectManager.r(), "info:" + o1e.c(from));
            Function1<DMProto$ConnectDeviceInfo, Unit> function1 = this.a;
            Intrinsics.checkNotNull(from);
            function1.invoke(connectManager.K(from));
        }

        @Override // com.oplus.aiunit.vision.a5c
        public void b(CallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            gp4.d(ConnectManager.a.r(), "getIWatchDeviceInfo error:" + throwable.getMessage());
            if (Intrinsics.areEqual(throwable.getErrorCode(), hz6.a.b)) {
                return;
            }
            this.a.invoke(null);
        }
    }

    public static final void B(Context context) {
        yc9.InitApi.b(context, true);
    }

    public static /* synthetic */ ovc j(ConnectManager connectManager, Node node, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return connectManager.i(node, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object t(Node node, String str, ovc ovcVar, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, Continuation<? super Unit> continuation) {
        ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1 connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1;
        if (continuation instanceof ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1) {
            connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1 = (ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1) continuation;
            int i = connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.label = i - Integer.MIN_VALUE;
            } else {
                connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1 = new ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1(continuation);
            }
        }
        Object objWithTimeout = connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithTimeout);
                ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$success$1 connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$success$1 = new ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$success$1(str, dMProto$ConnectDeviceInfo, null);
                connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.L$0 = node;
                connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.L$1 = str;
                connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.L$2 = ovcVar;
                connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.L$3 = dMProto$ConnectDeviceInfo;
                connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.label = 1;
                objWithTimeout = TimeoutKt.withTimeout(5000L, connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$success$1, connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dMProto$ConnectDeviceInfo = (DMProto$ConnectDeviceInfo) connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.L$3;
                ovcVar = (ovc) connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.L$2;
                str = (String) connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.L$1;
                node = (Node) connectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$1.L$0;
                ResultKt.throwOnFailure(objWithTimeout);
            }
            if (!((Boolean) objWithTimeout).booleanValue()) {
                v(str, node, "update device info failed");
                return Unit.INSTANCE;
            }
            String str2 = TAG;
            r6p.k(str2, "get remote device info success " + dMProto$ConnectDeviceInfo.getDeviceModel());
            r6p.a(str2, "region === " + dMProto$ConnectDeviceInfo.getRegion());
            ovcVar.d(true);
            node.getExtra().putByteArray(Node.DEVICE_INFO, dMProto$ConnectDeviceInfo.toByteArray());
            k13.i.r(node);
            return Unit.INSTANCE;
        } catch (Exception e) {
            v(str, node, "update device info error " + e);
            return Unit.INSTANCE;
        }
    }

    public static final void u(String str, Node node) throws InterruptedException {
        BuildersKt__BuildersKt.runBlocking$default(null, new ConnectManager$handleLowLevelConnected$1$1(str, node, null), 1, null);
    }

    public static final void v(String str, Node node, String str2) {
        try {
            LockedHashMap<String, ovc> lockedHashMap = mBondNodeMap;
            lockedHashMap.writeLock();
            lockedHashMap.remove(str);
            lockedHashMap.writeUnLock();
            yc9.NodeApi.disconnectNode(node, str2);
            r6p.k(TAG, str2);
        } catch (Throwable th) {
            mBondNodeMap.writeUnLock();
            throw th;
        }
    }

    public static final void w(String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        try {
            LockedHashMap<String, ovc> lockedHashMap = mBondNodeMap;
            lockedHashMap.writeLock();
            ovc ovcVar = lockedHashMap.get(str);
            if (ovcVar != null) {
                ovcVar.e(dMProto$ConnectDeviceInfo);
            }
            lockedHashMap.writeUnLock();
        } catch (Throwable th) {
            mBondNodeMap.writeUnLock();
            throw th;
        }
    }

    public static final void y(Node node) {
        ConnectManager connectManager = a;
        j(connectManager, node, false, 2, null);
        k13.i.s(node);
        try {
            LockedHashMap<String, ovc> lockedHashMap = mBondNodeMap;
            lockedHashMap.writeLock();
            ovc ovcVar = lockedHashMap.get(node.getNodeId());
            if (ovcVar != null && !ovcVar.getBonded()) {
                lockedHashMap.remove(node.getNodeId());
                connectManager.I(ovcVar);
                b.INSTANCE.a().d().removeBond(node, "lowLevel dis, not bond", null);
            }
            lockedHashMap.writeUnLock();
        } catch (Throwable th) {
            mBondNodeMap.writeUnLock();
            throw th;
        }
    }

    public final void A(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        mConnectExecutor.submit(new Runnable() { // from class: com.oplus.aiunit.vision.zw3
            @Override // java.lang.Runnable
            public final void run() {
                ConnectManager.B(context);
            }
        });
    }

    public final boolean C(@Nullable String mac) {
        if (mac == null) {
            return false;
        }
        try {
            LockedHashMap<String, ovc> lockedHashMap = mBondNodeMap;
            lockedHashMap.readLock();
            ovc ovcVar = lockedHashMap.get(mac);
            if (ovcVar == null) {
                lockedHashMap.readUnLock();
                return false;
            }
            boolean zIsConnected = ovcVar.getNode().isConnected();
            lockedHashMap.readUnLock();
            return zIsConnected;
        } catch (Throwable th) {
            mBondNodeMap.readUnLock();
            throw th;
        }
    }

    public final boolean D() {
        return C(mActiveDevice);
    }

    public final boolean E(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        try {
            LockedHashMap<String, Module> lockedHashMap = mAllModel;
            lockedHashMap.readLock();
            Module module = lockedHashMap.get(mac);
            if (module != null) {
                boolean zIsOlink = module.isOlink();
                lockedHashMap.readUnLock();
                return zIsOlink;
            }
            r6p.k(TAG, "isOlinkByMac: not find module " + d7b.a(mac));
            lockedHashMap.readUnLock();
            return false;
        } catch (Throwable th) {
            mAllModel.readUnLock();
            throw th;
        }
    }

    public final boolean F(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Module mainModule = node.getMainModule();
        if (mainModule != null) {
            return mainModule.isOlink();
        }
        r6p.k(TAG, "isOlinkByNode: mainModule is null");
        return false;
    }

    public final void G(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            LockedHashMap<String, ovc> lockedHashMap = mBondNodeMap;
            lockedHashMap.writeLock();
            ovc ovcVar = lockedHashMap.get(node.getNodeId());
            if (ovcVar == null) {
                lockedHashMap.writeUnLock();
            } else {
                ovcVar.d(false);
                lockedHashMap.writeUnLock();
            }
        } catch (Throwable th) {
            mBondNodeMap.writeUnLock();
            throw th;
        }
    }

    public final void H(String mac) {
        k13.i.k(mac);
    }

    public final void I(ovc nodeWrapper) {
        r6p.d(TAG, "onNodeRealRemoved: ");
        StorageManager storageManager = StorageManager.a;
        String nodeId = nodeWrapper.getNode().getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
        storageManager.c(nodeId);
    }

    public final void J(@Nullable String mac) {
        r6p.d(TAG, "mActiveDevice=" + d7b.a(mac));
        H(mac);
        mActiveDevice = mac;
    }

    public final DMProto$ConnectDeviceInfo K(IWatch$IWatchDeviceInfoResponse iWatch$IWatchDeviceInfoResponse) {
        return DMProto$ConnectDeviceInfo.newBuilder().setDeviceModel(iWatch$IWatchDeviceInfoResponse.getDeviceModel()).setDeviceType(iWatch$IWatchDeviceInfoResponse.getDeviceType()).setDeviceOtaVersion(iWatch$IWatchDeviceInfoResponse.getDeviceSoftVersion()).setDeviceVersion(iWatch$IWatchDeviceInfoResponse.getDeviceSoftVersion()).setDeviceBtMac(iWatch$IWatchDeviceInfoResponse.getDeviceUniqueId()).setDeviceHardVersion(iWatch$IWatchDeviceInfoResponse.getDeviceSoftVersion()).build();
    }

    public final ovc i(Node node, boolean bonded) {
        Module module;
        String nodeId = node.getNodeId();
        try {
            LockedHashMap<String, ovc> lockedHashMap = mBondNodeMap;
            lockedHashMap.writeLock();
            ovc ovcVar = lockedHashMap.get(nodeId);
            if (ovcVar == null) {
                ovcVar = new ovc(node, bonded);
                lockedHashMap.put(nodeId, ovcVar);
                r6p.d(TAG, "cacheNode: " + d7b.a(nodeId) + " bonded=" + bonded);
            }
            String model = ovcVar.getNode().getModel();
            if (!TextUtils.isEmpty(model)) {
                node.setModel(model);
            }
            ovcVar.f(node);
            lockedHashMap.writeUnLock();
            Module mainModule = node.getMainModule();
            Module stubModule = node.getStubModule();
            try {
                LockedHashMap<String, Module> lockedHashMap2 = mAllModel;
                lockedHashMap2.writeLock();
                if (mainModule != null) {
                    lockedHashMap2.put(mainModule.getMacAddress(), mainModule);
                }
                if (stubModule != null && ((module = lockedHashMap2.get(stubModule.getMacAddress())) == null || Intrinsics.areEqual(module.getMacAddress(), stubModule.getMacAddress()))) {
                    lockedHashMap2.put(stubModule.getMacAddress(), stubModule);
                }
                lockedHashMap2.writeUnLock();
                return ovcVar;
            } catch (Throwable th) {
                mAllModel.writeUnLock();
                throw th;
            }
        } catch (Throwable th2) {
            mBondNodeMap.writeUnLock();
            throw th2;
        }
    }

    public final void k(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        j(this, node, false, 2, null).d(false);
    }

    public final void l(@NotNull PrintWriter writer, @NotNull String[] args) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            LockedHashMap<String, ovc> lockedHashMap = mBondNodeMap;
            lockedHashMap.readLock();
            writer.println("mBondNodeMap: " + lockedHashMap.size());
            for (Map.Entry<String, ovc> entry : lockedHashMap.entrySet()) {
                String key = entry.getKey();
                ovc value = entry.getValue();
                writer.println("    " + key + " --> " + value.getNode() + "  " + value.getConnectDeviceInfo());
            }
            try {
                LockedHashMap<String, Module> lockedHashMap2 = mAllModel;
                lockedHashMap2.readLock();
                writer.println("mBondNodeMap: " + lockedHashMap2.size());
                for (Map.Entry<String, Module> entry2 : lockedHashMap2.entrySet()) {
                    String key2 = entry2.getKey();
                    Module value2 = entry2.getValue();
                    writer.println("    " + key2 + " isOlink=" + value2.isOlink() + " isConnected=" + value2.isConnected() + "  " + value2.getExtra() + " model: " + value2);
                }
            } finally {
                mAllModel.readUnLock();
            }
        } finally {
            mBondNodeMap.readUnLock();
        }
    }

    @Nullable
    public final String m() {
        return mActiveDevice;
    }

    @NotNull
    public final List<Node> n() {
        try {
            LockedHashMap<String, ovc> lockedHashMap = mBondNodeMap;
            lockedHashMap.readLock();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ovc> entry : lockedHashMap.entrySet()) {
                if (entry.getValue().getBonded()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((ovc) ((Map.Entry) it.next()).getValue()).getNode());
            }
            return CollectionsKt.toMutableList((Collection) arrayList);
        } finally {
            mBondNodeMap.readUnLock();
        }
    }

    @NotNull
    public final List<Node> o() {
        try {
            LockedHashMap<String, ovc> lockedHashMap = mBondNodeMap;
            lockedHashMap.readLock();
            Collection<ovc> collectionValues = lockedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (cvc.a(((ovc) obj).getNode())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ovc) it.next()).getNode());
            }
            return CollectionsKt.toMutableList((Collection) arrayList2);
        } finally {
            mBondNodeMap.readUnLock();
        }
    }

    public final void p(Function1<? super DMProto$ConnectDeviceInfo, Unit> callback) {
        eo2 eo2Var = yc9.CallApi;
        MessageEvent messageEventD = d5c.D();
        Intrinsics.checkNotNullExpressionValue(messageEventD, "getIWatchDeviceInfo(...)");
        eo2.a(eo2Var, messageEventD, new a(callback), null, 15000L, 3, 4, null);
    }

    @Nullable
    public final Node q(@Nullable String mac) {
        try {
            LockedHashMap<String, ovc> lockedHashMap = mBondNodeMap;
            lockedHashMap.readLock();
            ovc ovcVar = lockedHashMap.get(mac);
            Node node = ovcVar != null ? ovcVar.getNode() : null;
            lockedHashMap.readUnLock();
            return node;
        } catch (Throwable th) {
            mBondNodeMap.readUnLock();
            throw th;
        }
    }

    @NotNull
    public final String r() {
        return TAG;
    }

    public final void s(@NotNull final Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        final String nodeId = node.getNodeId();
        mConnectExecutor.submit(new Runnable() { // from class: com.oplus.aiunit.vision.ax3
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                ConnectManager.u(nodeId, node);
            }
        });
    }

    public final void x(@NotNull final Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        mConnectExecutor.submit(new Runnable() { // from class: com.oplus.aiunit.vision.bx3
            @Override // java.lang.Runnable
            public final void run() {
                ConnectManager.y(node);
            }
        });
    }

    public final void z(@NotNull List<? extends Node> bondNodes) {
        Intrinsics.checkNotNullParameter(bondNodes, "bondNodes");
        try {
            mBondNodeMap.writeLock();
            for (Node node : bondNodes) {
                a.i(node, true);
                r6p.d(TAG, "initBondedDevice: " + d7b.a(node.getNodeId()));
            }
        } finally {
            mBondNodeMap.writeUnLock();
        }
    }
}
