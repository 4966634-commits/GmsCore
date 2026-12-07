package com.heytap.health.devicemanagerimpl.host;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.annotation.CallSuper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.client.params.DMParams;
import com.heytap.health.devicemanager.deviceinfo.IDeviceStateListener;
import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.heytap.health.devicemanager.lock.LockList;
import com.heytap.health.devicemanager.lock.MacKeyLockDMHashMap;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.host.HDM2Connect;
import com.heytap.health.devicemanagerimpl.manager.ConScope;
import com.oplus.aiunit.vision.InterceptBean;
import com.oplus.aiunit.vision.cl1;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.evg;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.ifi;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.nvc;
import com.oplus.aiunit.vision.t8h;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.u26;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.yc9;
import com.oplus.aiunit.vision.yx1;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ%\u0010\u0011\u001a\u00020\u0010*\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\nJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010 \u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00062\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b&\u0010%J\u001d\u0010+\u001a\u00020*2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016¢\u0006\u0004\b+\u0010,J'\u00100\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020(H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b4\u00103J\u001f\u00105\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b5\u00103J\u001f\u00106\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b6\u00103J\u001f\u00107\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b7\u00103J'\u0010;\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000208H\u0016¢\u0006\u0004\b;\u0010<J'\u0010>\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010=\u001a\u0002082\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b@\u0010\u001cJ\u000f\u0010A\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010BJ\u0011\u0010C\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bC\u0010BJ\u0017\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\b2\u0006\u0010E\u001a\u00020HH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\b2\u0006\u0010E\u001a\u00020HH\u0016¢\u0006\u0004\bK\u0010JJ\u0017\u0010L\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\nJ\u001b\u0010O\u001a\u00020\b*\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\bM\u0010NJ\u001b\u0010T\u001a\u00020\b*\u00020\r2\u0006\u0010Q\u001a\u00020PH\u0000¢\u0006\u0004\bR\u0010SJ\u001f\u0010V\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\bX\u0010\nJ)\u0010Z\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010Y\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\\\u0010]J+\u0010b\u001a\u00020\b2\b\u0010_\u001a\u0004\u0018\u00010^2\u0010\u0010a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010`H\u0015¢\u0006\u0004\bb\u0010cR\u0014\u0010d\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010eR\u0016\u0010g\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010i\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR$\u0010k\u001a\u0004\u0018\u00010\"8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010%R\"\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020q0p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010s¨\u0006t"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/HDM2Connect;", "Lcom/heytap/health/devicemanagerimpl/host/HDM1DeviceManager;", "Lcom/oplus/aiunit/vision/t8h$a;", "Lcom/oplus/aiunit/vision/wp4$b;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "notifyActiveMacChange", "(Ljava/lang/String;)V", "reason", "disconnectAll", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "connectDeviceByNode", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;)Z", "deviceModel", "brMac", "connectDeviceBleOnly", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "disConnectingNode", "isBonded", "(Lcom/oplus/wearable/linkservice/sdk/Node;)Z", "removeIntercepCache", "addInterceptCache", "(Ljava/lang/String;Ljava/lang/String;)V", "tag", "Lkotlin/Function1;", "block", "invokeNode", "(Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "context", "init0", "(Landroid/content/Context;)V", "release", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "Lcom/oplus/aiunit/vision/tq5;", "getInterestingStatus", "(Landroid/util/ArraySet;)Lcom/oplus/aiunit/vision/tq5;", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "nodeStatus", "onNodeStatusChanged", "(Lcom/oplus/aiunit/vision/tq5$c;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "onDeviceBondConnected", "(Lcom/oplus/aiunit/vision/tq5$c;Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onDeviceConnected", "onDeviceDisconnected", "onDevicePreConnected", "onDevicePreDisconnected", "", "preMode", "currentMode", "onRunModeChanged", "(Lcom/oplus/wearable/linkservice/sdk/Node;II)V", ServiceNodeBundleKeys.CONNECT_STATE, "updateDeviceConnectState", "(Ljava/lang/String;ILjava/lang/String;)V", "setCurrActiveMac", "getCurrActiveMac", "()Ljava/lang/String;", "getCurrConnectIngMac", "Lcom/heytap/health/devicemanager/client/params/ConnectParams;", "dmParams", "connectDeviceByMac", "(Lcom/heytap/health/devicemanager/client/params/ConnectParams;)V", "Lcom/heytap/health/devicemanager/client/params/DMPairParams;", "connectDeviceByPair", "(Lcom/heytap/health/devicemanager/client/params/DMPairParams;)V", "disconnectDeviceByMac", "clearAndDisconnectAll", "disconnect$device_manager_impl_release", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Ljava/lang/String;)V", "disconnect", "Lcom/heytap/health/devicemanager/client/params/DMParams;", Constants.EXTRA_PARAMS, "connect$device_manager_impl_release", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Lcom/heytap/health/devicemanager/client/params/DMParams;)V", "connect", XmlReader.VALUE_DISABLE, "disableTryConnect", "(ZLjava/lang/String;)Z", "retryConnect", "intercept", "setInterceptDevice", "(Ljava/lang/String;ZLjava/lang/String;)V", "interceptCacheExist", "(Ljava/lang/String;)Z", "Ljava/io/PrintWriter;", "writer", "", "param", "doDump", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "mCurrActiveMac", "mDisableRetryConnect", "Z", "mConnectingNode", "Lcom/oplus/wearable/linkservice/sdk/Node;", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "Lcom/oplus/aiunit/vision/tea;", "mInterceptListCache", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHDM2Connect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HDM2Connect.kt\ncom/heytap/health/devicemanagerimpl/host/HDM2Connect\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,605:1\n18#2,8:606\n29#2,8:614\n29#2,8:622\n17#2,9:630\n17#2,9:639\n28#2,9:648\n*S KotlinDebug\n*F\n+ 1 HDM2Connect.kt\ncom/heytap/health/devicemanagerimpl/host/HDM2Connect\n*L\n291#1:606,8\n298#1:614,8\n506#1:622,8\n529#1:630,9\n548#1:639,9\n573#1:648,9\n*E\n"})
/* loaded from: classes10.dex */
public abstract class HDM2Connect extends HDM1DeviceManager implements t8h.a, wp4.b {

    @Nullable
    private volatile Node mConnectingNode;

    @Nullable
    private Context mContext;
    private volatile boolean mDisableRetryConnect;

    @NotNull
    private final String TAG = "HDM2Connect";

    @NotNull
    private volatile String mCurrActiveMac = "";

    @NotNull
    private LockDMHashMap<String, InterceptBean> mInterceptListCache = new MacKeyLockDMHashMap();

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/heytap/health/devicemanagerimpl/host/HDM2Connect$a", "Lcom/oplus/aiunit/vision/cl1$a;", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements cl1.a {
        public a() {
        }
    }

    private final void addInterceptCache(String mac, String reason) {
        if (this.mInterceptListCache.containsKey(mac)) {
            return;
        }
        LockDMHashMap<String, InterceptBean> lockDMHashMap = this.mInterceptListCache;
        try {
            lockDMHashMap.writeLock();
            gp4.d(this.TAG, "addInterceptToCache:" + d7b.a(mac) + ",reason:" + reason);
            lockDMHashMap.put(mac, new InterceptBean(true, reason));
            ifi.g(this.mContext, "intercept_mac_list", GsonUtil.e(lockDMHashMap));
            Unit unit = Unit.INSTANCE;
        } finally {
            lockDMHashMap.writeUnLock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean connectDeviceBleOnly(String deviceModel, String brMac, String reason) {
        Node nodeA = nvc.a(deviceModel, brMac, null);
        if (nodeA == null) {
            gp4.e(this.TAG, "connectDeviceBleOnly node is null,reason:" + reason);
            return false;
        }
        String nodeId = nodeA.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
        disConnectingNode(nodeId);
        gp4.a(this.TAG, "connectDeviceBleOnly, mac:" + brMac);
        this.mConnectingNode = nodeA;
        yc9.NodeApi.connectNode(nodeA, true, reason);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean connectDeviceByNode(UserDeviceInfo userDeviceInfo, Node node, String str) {
        String strA;
        boolean zIsConnected = false;
        if (node == null) {
            gp4.e(this.TAG, "connectDeviceByNode node is null,reason:" + str);
            return false;
        }
        node.putR1(userDeviceInfo.getIwatchRandom());
        node.putKey(userDeviceInfo.getIwatchKey());
        String nodeId = node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
        disConnectingNode(nodeId);
        this.mConnectingNode = node;
        if (isBonded(node)) {
            UserDeviceInfo boundDeviceInfoByMac = getBoundDeviceInfoByMac(node.getNodeId());
            if (boundDeviceInfoByMac != null) {
                zIsConnected = yc9.NodeApi.isConnected(boundDeviceInfoByMac.getMac());
            } else {
                gp4.b(this.TAG, "connectDeviceByNode DM not find " + d7b.a(node.getNodeId()));
            }
            gp4.d(this.TAG, "connectDeviceByNode, bonded true,mConnectingNode:" + this.mConnectingNode + ",filter connect:" + zIsConnected);
            if (zIsConnected) {
                this.mConnectingNode = null;
                if (boundDeviceInfoByMac != null) {
                    updateConnectStateAndRunMode(boundDeviceInfoByMac, 102, "device already con,reason:" + str);
                } else {
                    String nodeId2 = node.getNodeId();
                    Intrinsics.checkNotNullExpressionValue(nodeId2, "getNodeId(...)");
                    updateDeviceConnectState(nodeId2, 102, "connectDeviceByNode DM not find");
                }
            } else {
                yc9.NodeApi.connectNode(node, true, str);
            }
        } else {
            gp4.a(this.TAG, "connectDeviceByNode, bonded false");
            String bleSecretMetadata = userDeviceInfo.getBleSecretMetadata();
            if (bleSecretMetadata == null || bleSecretMetadata.length() == 0) {
                gp4.b(this.TAG, "connectDeviceByNode secret is null or empty,get new secret!!!");
                strA = u26.a();
            } else {
                strA = userDeviceInfo.getBleSecretMetadata();
                Intrinsics.checkNotNull(strA);
            }
            huc hucVar = yc9.NodeApi;
            Intrinsics.checkNotNull(strA);
            byte[] bytes = strA.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            hucVar.createBond(node, bytes, str + ",isNoBonded");
        }
        return true;
    }

    private final void disConnectingNode(String mac) {
        if (this.mConnectingNode != null) {
            Node node = this.mConnectingNode;
            if (isIdenticalNode(mac, node != null ? node.getNodeId() : null)) {
                return;
            }
            gp4.a(this.TAG, "disConnectingNode mConnectingNode:" + this.mConnectingNode);
            huc hucVar = yc9.NodeApi;
            Node node2 = this.mConnectingNode;
            Intrinsics.checkNotNull(node2);
            hucVar.disconnectNode(node2, "dis connecting");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disconnectAll(String reason) {
        LockList<UserDeviceInfo> mDeviceInfos = getMDeviceInfos();
        try {
            mDeviceInfos.readLock();
            Iterator<UserDeviceInfo> it = mDeviceInfos.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                UserDeviceInfo next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                UserDeviceInfo userDeviceInfo = next;
                disconnect$device_manager_impl_release(userDeviceInfo, reason);
                lo4.managerApi.w(userDeviceInfo.getMac(), userDeviceInfo.getModel(), "disconnectAll," + reason);
            }
            Unit unit = Unit.INSTANCE;
            mDeviceInfos.readUnLock();
        } catch (Throwable th) {
            mDeviceInfos.readUnLock();
            throw th;
        }
    }

    private final void invokeNode(Node node, String tag, Function1<? super Node, Unit> block) {
        if (node.getMainModule() != null) {
            block.invoke(node);
            return;
        }
        gp4.b(this.TAG, tag + " node.mainModule is null");
    }

    private final boolean isBonded(Node node) {
        String macAddress = node.getMainModule().getMacAddress();
        if (TextUtils.isEmpty(macAddress)) {
            gp4.a(this.TAG, " isBonded,mac is null");
            return false;
        }
        List<Node> bondNodes = yc9.NodeApi.getBondNodes();
        List<Node> list = bondNodes;
        if (list != null && !list.isEmpty()) {
            Iterator<Node> it = bondNodes.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(macAddress, it.next().getMainModule().getMacAddress())) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void notifyActiveMacChange(final String mac) {
        getMDispatchThread().execute(new Runnable() { // from class: com.oplus.aiunit.vision.yl8
            @Override // java.lang.Runnable
            public final void run() {
                HDM2Connect.notifyActiveMacChange$lambda$9(this.i, mac);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyActiveMacChange$lambda$9(HDM2Connect hDM2Connect, final String str) {
        evg.b(hDM2Connect.getMDeviceStateListener(), "notifyActiveMacChange", new Function1() { // from class: com.oplus.aiunit.vision.xl8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM2Connect.notifyActiveMacChange$lambda$9$lambda$8(str, (IDeviceStateListener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit notifyActiveMacChange$lambda$9$lambda$8(String str, IDeviceStateListener broadcastItem) throws RemoteException {
        Intrinsics.checkNotNullParameter(broadcastItem, "broadcastItem");
        broadcastItem.notifyActiveMacChange(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDevicePreConnected$lambda$2(Node node, HDM2Connect hDM2Connect, Node it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Module mainModule = node.getMainModule();
        Module stubModule = node.getStubModule();
        gp4.a(hDM2Connect.TAG, "onDeviceConnected brM: " + mainModule + " bleM: " + stubModule);
        gp4.d(hDM2Connect.TAG, "onDeviceConnected " + d7b.a(node.getNodeId()));
        UserDeviceInfo boundDeviceInfoByMac = hDM2Connect.getBoundDeviceInfoByMac(mainModule.getMacAddress());
        if (boundDeviceInfoByMac != null) {
            hDM2Connect.mConnectingNode = null;
            hDM2Connect.updateConnectStateAndRunMode(boundDeviceInfoByMac, 102, "onDevicePreConnected");
            if (!TextUtils.equals(hDM2Connect.mCurrActiveMac, boundDeviceInfoByMac.getMac())) {
                String mac = boundDeviceInfoByMac.getMac();
                Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                hDM2Connect.setCurrActiveMac(mac, "onDevicePreConnected change connect device");
            }
            String mac2 = boundDeviceInfoByMac.getMac();
            Intrinsics.checkNotNullExpressionValue(mac2, "getMac(...)");
            hDM2Connect.removeIntercepCache(mac2);
        } else {
            gp4.b(hDM2Connect.TAG, "onPeerConnected not find " + d7b.a(mainModule.getMacAddress()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDevicePreDisconnected$lambda$3(Node node, HDM2Connect hDM2Connect, Node it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Module mainModule = node.getMainModule();
        Module stubModule = node.getStubModule();
        gp4.a(hDM2Connect.TAG, "onDeviceDisconnected brM: " + mainModule + " bleM: " + stubModule);
        gp4.d(hDM2Connect.TAG, "onDeviceDisconnected " + d7b.a(node.getNodeId()));
        String nodeId = node.getNodeId();
        Node node2 = hDM2Connect.mConnectingNode;
        if (hDM2Connect.isIdenticalNode(nodeId, node2 != null ? node2.getNodeId() : null)) {
            hDM2Connect.mConnectingNode = null;
        }
        String nodeId2 = node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId2, "getNodeId(...)");
        hDM2Connect.updateDeviceConnectState(nodeId2, 103, "onDeviceDisconnected");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRunModeChanged$lambda$5(HDM2Connect hDM2Connect, Node node, int i, Node it) {
        Intrinsics.checkNotNullParameter(it, "it");
        gp4.a(hDM2Connect.TAG, "onRunModeChanged node:" + node);
        if (((Boolean) ur5.d(node.getNodeId()).a(new Function1() { // from class: com.oplus.aiunit.vision.vl8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HDM2Connect.onRunModeChanged$lambda$5$lambda$4((uv5) obj));
            }
        })).booleanValue()) {
            return Unit.INSTANCE;
        }
        hDM2Connect.mConnectingNode = null;
        String macAddress = node.getMainModule().getMacAddress();
        Intrinsics.checkNotNull(macAddress);
        hDM2Connect.updateDeviceConnectState(macAddress, hDM2Connect.runModeToConnectState(i), "onRunModeChanged");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onRunModeChanged$lambda$5$lambda$4(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return !applyInfo.L8();
    }

    private final void removeIntercepCache(String mac) {
        if (this.mInterceptListCache.isEmpty() || !this.mInterceptListCache.containsKey(mac)) {
            return;
        }
        LockDMHashMap<String, InterceptBean> lockDMHashMap = this.mInterceptListCache;
        try {
            lockDMHashMap.writeLock();
            gp4.d(this.TAG, "removeIntercepCache:" + mac);
            lockDMHashMap.remove(mac);
            ifi.g(this.mContext, "intercept_mac_list", GsonUtil.e(lockDMHashMap));
            Unit unit = Unit.INSTANCE;
        } finally {
            lockDMHashMap.writeUnLock();
        }
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void clearAndDisconnectAll(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        gp4.d(this.TAG, "clearAndDisconnectAll ,reason:" + reason);
        disconnectAll(reason);
        LockList<UserDeviceInfo> mDeviceInfos = getMDeviceInfos();
        try {
            mDeviceInfos.writeLock();
            mDeviceInfos.clear();
            Unit unit = Unit.INSTANCE;
            mDeviceInfos.writeUnLock();
            notifyInfoUpdateListener(getMDeviceInfos());
        } catch (Throwable th) {
            mDeviceInfos.writeUnLock();
            throw th;
        }
    }

    public final void connect$device_manager_impl_release(@NotNull UserDeviceInfo userDeviceInfo, @NotNull DMParams params) {
        Intrinsics.checkNotNullParameter(userDeviceInfo, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        String iwatchKey = userDeviceInfo.getIwatchKey();
        if (iwatchKey == null) {
            iwatchKey = "";
        }
        params.setKey(iwatchKey);
        String iwatchRandom = userDeviceInfo.getIwatchRandom();
        params.setR1(iwatchRandom != null ? iwatchRandom : "");
        gp4.a(this.TAG, "connect params:" + params);
        String reason = params.getReason();
        if (yx1.a.o()) {
            String mac = userDeviceInfo.getMac();
            Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
            removeIntercepCache(mac);
            ConScope.i.a(reason, new HDM2Connect$connect$1(this, userDeviceInfo, reason, params, null));
            return;
        }
        gp4.b(this.TAG, "connect " + d7b.a(userDeviceInfo.getMac()) + " bt no open," + reason);
        this.mConnectingNode = null;
        String mac2 = userDeviceInfo.getMac();
        Intrinsics.checkNotNullExpressionValue(mac2, "getMac(...)");
        updateDeviceConnectState(mac2, 103, "bt no open," + reason);
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void connectDeviceByMac(@NotNull ConnectParams dmParams) {
        Intrinsics.checkNotNullParameter(dmParams, "dmParams");
        gp4.a(this.TAG, "connectDeviceByMac " + dmParams);
        String id = dmParams.getId();
        dmParams.getReason();
        UserDeviceInfo boundDeviceInfoByMac = getBoundDeviceInfoByMac(id);
        if (boundDeviceInfoByMac != null) {
            connect$device_manager_impl_release(boundDeviceInfoByMac, dmParams);
            return;
        }
        gp4.b(this.TAG, "connectDeviceByMac not fin " + d7b.a(id));
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void connectDeviceByPair(@NotNull DMPairParams dmParams) {
        Intrinsics.checkNotNullParameter(dmParams, "dmParams");
        String id = dmParams.getId();
        String model = dmParams.getModel();
        String reason = dmParams.getReason();
        int role = dmParams.getRole();
        gp4.d(this.TAG, "connectDeviceByPair mac:" + d7b.a(id) + ",model:" + model + ",reason:" + reason);
        UserDeviceInfo userDeviceInfo = new UserDeviceInfo(id);
        userDeviceInfo.setDeviceUniqueId(id);
        userDeviceInfo.setModel(model);
        userDeviceInfo.setSecondary(tq5.INSTANCE.a(role).d() ? 1 : 0);
        userDeviceInfo.setIwatchKey(dmParams.getKey());
        userDeviceInfo.setIwatchRandom(dmParams.getR1());
        userDeviceInfo.setBleSecretMetadata(dmParams.getDeviceSecret());
        connect$device_manager_impl_release(userDeviceInfo, dmParams);
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public boolean disableTryConnect(boolean disable, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        gp4.d(this.TAG, "disableTryConnect " + disable + ",reason:" + reason);
        this.mDisableRetryConnect = disable;
        return true;
    }

    public final void disconnect$device_manager_impl_release(@NotNull UserDeviceInfo userDeviceInfo, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(userDeviceInfo, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Node nodeA = nvc.a(userDeviceInfo.getModel(), userDeviceInfo.getDeviceUniqueId(), null);
        if (nodeA == null) {
            gp4.e(this.TAG, "disconnect node is null,reason:" + reason);
            return;
        }
        nodeA.putR1(userDeviceInfo.getIwatchRandom());
        nodeA.putKey(userDeviceInfo.getIwatchKey());
        String deviceUniqueId = userDeviceInfo.getDeviceUniqueId();
        Node node = this.mConnectingNode;
        if (isIdenticalNode(deviceUniqueId, node != null ? node.getNodeId() : null)) {
            this.mConnectingNode = null;
        }
        gp4.a(this.TAG, "UserDeviceInfo.disconnect " + userDeviceInfo.getMac() + ",reason:" + reason);
        String mac = userDeviceInfo.getMac();
        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
        updateDeviceConnectState(mac, 103, "disconnect update state," + reason);
        yc9.NodeApi.disconnectNode(nodeA, reason);
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void disconnectDeviceByMac(@NotNull DMPairParams dmParams) {
        Intrinsics.checkNotNullParameter(dmParams, "dmParams");
        String id = dmParams.getId();
        String model = dmParams.getModel();
        String reason = dmParams.getReason();
        gp4.d(this.TAG, "disconnectDeviceByMac mac:" + d7b.a(id) + ",model:" + model);
        UserDeviceInfo boundDeviceInfoByMac = getBoundDeviceInfoByMac(id);
        if (boundDeviceInfoByMac == null) {
            boundDeviceInfoByMac = new UserDeviceInfo(id);
            boundDeviceInfoByMac.setDeviceUniqueId(id);
            boundDeviceInfoByMac.setModel(model);
        }
        disconnect$device_manager_impl_release(boundDeviceInfoByMac, reason);
    }

    @Override // com.heytap.health.devicemanagerimpl.host.HDM1DeviceManager, com.heytap.health.devicemanagerimpl.host.HDM0Heytap
    @CallSuper
    public void doDump(@Nullable PrintWriter writer, @Nullable String[] param) {
        super.doDump(writer, param);
        gp4.a(this.TAG, "mInterceptListCache:" + this.mInterceptListCache);
        gp4.a(this.TAG, "mCurrConnectMac:" + this.mCurrActiveMac);
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    @NotNull
    public String getCurrActiveMac() {
        gp4.d(this.TAG, "getCurrActiveMac " + d7b.a(this.mCurrActiveMac) + " by service");
        return this.mCurrActiveMac;
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    @Nullable
    public String getCurrConnectIngMac() {
        Node node = this.mConnectingNode;
        if (node != null) {
            return node.getNodeId();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.wp4.b
    @NotNull
    public tq5 getInterestingStatus(@NotNull ArraySet<mvc> interests) {
        Intrinsics.checkNotNullParameter(interests, "interests");
        interests.add(mvc.g.e);
        interests.add(mvc.h.e);
        interests.add(mvc.e.e);
        interests.add(mvc.f.e);
        interests.add(mvc.a.e);
        return tq5.a.c;
    }

    @Nullable
    public final Context getMContext() {
        return this.mContext;
    }

    @CallSuper
    public void init0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
        lo4.deviceMultiple.nodeApi.f(this);
        yc9.RunModeApi.b(this);
        yc9.BinderApi.a(new a());
        String strC = ifi.c(context, "previous_connect_device_mac");
        if (strC == null) {
            strC = "";
        }
        this.mCurrActiveMac = strC;
        LockDMHashMap<String, InterceptBean> macKeyLockDMHashMap = (LockDMHashMap) new Gson().fromJson(ifi.c(context, "intercept_mac_list"), new TypeToken<MacKeyLockDMHashMap<InterceptBean>>() { // from class: com.heytap.health.devicemanagerimpl.host.HDM2Connect.init0.2
        }.getType());
        if (macKeyLockDMHashMap == null) {
            macKeyLockDMHashMap = new MacKeyLockDMHashMap<>();
        }
        this.mInterceptListCache = macKeyLockDMHashMap;
        gp4.d(this.TAG, "init premac:" + d7b.a(this.mCurrActiveMac) + ",interceptList:" + this.mInterceptListCache);
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public boolean interceptCacheExist(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        LockDMHashMap<String, InterceptBean> lockDMHashMap = this.mInterceptListCache;
        try {
            lockDMHashMap.readLock();
            boolean zContainsKey = lockDMHashMap.containsKey(mac);
            gp4.d(this.TAG, d7b.a(mac) + " interceptCacheExist " + lockDMHashMap.get(mac));
            return zContainsKey;
        } finally {
            lockDMHashMap.readUnLock();
        }
    }

    @CallSuper
    public void onDeviceBondConnected(@NotNull tq5.c role, @NotNull Node node) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @CallSuper
    public void onDeviceConnected(@NotNull tq5.c role, @NotNull Node node) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @CallSuper
    public void onDeviceDisconnected(@NotNull tq5.c role, @NotNull Node node) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @CallSuper
    public void onDevicePreConnected(@NotNull tq5.c role, @NotNull final Node node) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
        invokeNode(node, "onPeerConnected", new Function1() { // from class: com.oplus.aiunit.vision.zl8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM2Connect.onDevicePreConnected$lambda$2(node, this, (Node) obj);
            }
        });
    }

    @CallSuper
    public void onDevicePreDisconnected(@NotNull tq5.c role, @NotNull final Node node) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
        invokeNode(node, "onPeerDisconnected", new Function1() { // from class: com.oplus.aiunit.vision.am8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM2Connect.onDevicePreDisconnected$lambda$3(node, this, (Node) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wp4.b
    public void onNodeStatusChanged(@NotNull tq5.c role, @NotNull Node node, @NotNull mvc nodeStatus) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
        super.onNodeStatusChanged(role, node, nodeStatus);
        if (Intrinsics.areEqual(nodeStatus, mvc.g.e)) {
            onDevicePreConnected(role, node);
            return;
        }
        if (Intrinsics.areEqual(nodeStatus, mvc.h.e)) {
            onDevicePreDisconnected(role, node);
            return;
        }
        if (Intrinsics.areEqual(nodeStatus, mvc.e.e)) {
            onDeviceConnected(role, node);
        } else if (Intrinsics.areEqual(nodeStatus, mvc.f.e)) {
            onDeviceDisconnected(role, node);
        } else if (Intrinsics.areEqual(nodeStatus, mvc.a.e)) {
            onDeviceBondConnected(role, node);
        }
    }

    @Override // com.oplus.aiunit.vision.t8h.a
    public void onRunModeChanged(@NotNull final Node node, int preMode, final int currentMode) {
        Intrinsics.checkNotNullParameter(node, "node");
        invokeNode(node, "onRunModeChanged", new Function1() { // from class: com.oplus.aiunit.vision.wl8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HDM2Connect.onRunModeChanged$lambda$5(this.i, node, currentMode, (Node) obj);
            }
        });
    }

    @CallSuper
    public void release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        lo4.deviceMultiple.nodeApi.d(this);
        yc9.RunModeApi.a(this);
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void retryConnect(@NotNull String reason) {
        String mac;
        Intrinsics.checkNotNullParameter(reason, "reason");
        gp4.d(this.TAG, "retryConnect disableRetryConnect:" + this.mDisableRetryConnect + ",connect:" + d7b.a(this.mCurrActiveMac) + ",reason:" + reason);
        if (this.mDisableRetryConnect) {
            return;
        }
        if (!TextUtils.isEmpty(this.mCurrActiveMac) && this.mInterceptListCache.get(this.mCurrActiveMac) != null) {
            gp4.b(this.TAG, "retryConnect " + d7b.a(this.mCurrActiveMac) + " exist intercept cache," + this.mInterceptListCache.get(this.mCurrActiveMac));
            return;
        }
        if (!getBoundDeviceInfos().isEmpty() && (TextUtils.isEmpty(this.mCurrActiveMac) || getBoundDeviceInfoByMac(this.mCurrActiveMac) == null)) {
            LockList<UserDeviceInfo> mDeviceInfos = getMDeviceInfos();
            try {
                mDeviceInfos.readLock();
                if (mDeviceInfos.size() > 0) {
                    mac = mDeviceInfos.get(0).getMac();
                    Intrinsics.checkNotNull(mac);
                } else {
                    mac = "";
                }
                mDeviceInfos.readUnLock();
                setCurrActiveMac(mac, "first retryConnect");
            } catch (Throwable th) {
                mDeviceInfos.readUnLock();
                throw th;
            }
        }
        UserDeviceInfo boundDeviceInfoByMac = getBoundDeviceInfoByMac(this.mCurrActiveMac);
        if (boundDeviceInfoByMac != null) {
            String mac2 = boundDeviceInfoByMac.getMac();
            Intrinsics.checkNotNullExpressionValue(mac2, "getMac(...)");
            connect$device_manager_impl_release(boundDeviceInfoByMac, new DMParams(mac2, "retryConnect," + reason, boundDeviceInfoByMac.getDeviceRole().getValue(), null, null, 24, null));
            return;
        }
        gp4.b(this.TAG, "retryConnect deviceinfo not find " + d7b.a(this.mCurrActiveMac));
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void setCurrActiveMac(@NotNull String mac, @Nullable String reason) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        gp4.d(this.TAG, "setCurrActiveMac " + d7b.a(mac) + ",reason:" + reason);
        if (!TextUtils.equals(this.mCurrActiveMac, mac)) {
            ifi.g(this.mContext, "previous_connect_device_mac", mac);
            notifyActiveMacChange(mac);
        }
        this.mCurrActiveMac = mac;
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void setInterceptDevice(@Nullable String mac, boolean intercept, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (mac == null) {
            gp4.b(this.TAG, "setInterceptDevice mac is null");
        } else if (intercept) {
            addInterceptCache(mac, reason);
        } else {
            removeIntercepCache(mac);
        }
    }

    public final void setMContext(@Nullable Context context) {
        this.mContext = context;
    }

    @Override // com.heytap.health.devicemanager.manager.IDeviceManager
    public void updateDeviceConnectState(@NotNull String mac, int connectState, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(reason, "reason");
        UserDeviceInfo boundDeviceInfoByMac = getBoundDeviceInfoByMac(mac);
        if (boundDeviceInfoByMac == null) {
            gp4.b(this.TAG, "updateDeviceConnectState not find " + d7b.a(mac));
            return;
        }
        gp4.d(this.TAG, "updateDeviceConnectState " + d7b.a(mac) + ",currConnectState:" + boundDeviceInfoByMac.getConnectionState() + ",newConnectState:" + connectState + ",reason:" + reason);
        String mac2 = boundDeviceInfoByMac.getMac();
        Intrinsics.checkNotNullExpressionValue(mac2, "getMac(...)");
        int iFixDeviceConStateToConnecting = fixDeviceConStateToConnecting(mac2, connectState);
        if (connectState == iFixDeviceConStateToConnecting && boundDeviceInfoByMac.checkConnectEqual(iFixDeviceConStateToConnecting)) {
            return;
        }
        boundDeviceInfoByMac.setConnectionState(iFixDeviceConStateToConnecting);
        notifyConnectStateListener(boundDeviceInfoByMac);
    }
}
