package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.data_migration.connect.a;
import com.heytap.health.data_migration.protocol.Message;
import com.heytap.health.data_migration.protocol.bean.ExchangeMY;
import com.heytap.health.data_migration.protocol.bean.ExchangePublic;
import com.heytap.health.data_migration.protocol.bean.ReturnResult;
import com.heytap.health.data_migration.protocol.bean.StorageSize;
import com.heytap.health.data_migration.protocol.bean.User;
import com.heytap.health.data_migration.protocol.bean.Version;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.prf;
import java.io.File;
import java.io.IOException;
import java.net.SocketException;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 $2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\nJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\nJ\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\nJ\u0017\u0010$\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\nJ\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\b2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u00020\"H\u0002¢\u0006\u0004\b9\u00107J\u0017\u0010:\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b:\u00107J\u0017\u0010;\u001a\u00020-2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\nJ\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010CR\u0016\u0010F\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010ER\u0016\u0010H\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010GR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010GR\u0016\u0010S\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010RR\u0016\u0010V\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010UR\u0016\u0010Y\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u0010XR\u0016\u0010Z\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010G¨\u0006["}, d2 = {"Lcom/oplus/aiunit/vision/prf;", "Lcom/heytap/health/data_migration/connect/a$b;", "Lcom/oplus/aiunit/vision/rrf;", "view", "Landroid/app/Activity;", "activity", "<init>", "(Lcom/oplus/aiunit/vision/rrf;Landroid/app/Activity;)V", "", "o", "()V", "u", TtmlNode.TAG_P, "onDisconnected", "", "current", Element.ELEMENT_NAME_TOTAL, "c", "(JJ)V", "Ljava/io/File;", "file", "b", "(JJLjava/io/File;)V", "onConnected", "onConnectFailed", "", NotificationCompat.CATEGORY_MESSAGE, "e", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;)V", "d", "r", "w", "Lcom/heytap/health/data_migration/protocol/bean/User;", "user", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/data_migration/protocol/bean/User;)Lcom/heytap/health/data_migration/protocol/bean/User;", "Lcom/heytap/health/data_migration/protocol/bean/StorageSize;", "storageSizeChecker", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/data_migration/protocol/bean/StorageSize;)V", "v", "Lcom/heytap/health/data_migration/protocol/bean/Version;", "version", "", "k", "(Lcom/heytap/health/data_migration/protocol/bean/Version;)Z", "x", "(Lcom/heytap/health/data_migration/protocol/bean/Version;)V", "Lcom/heytap/health/data_migration/protocol/bean/ReturnResult;", "result", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/data_migration/protocol/bean/ReturnResult;)V", "j", "(Lcom/heytap/health/data_migration/protocol/bean/User;)V", "ssoChecker", "q", "n", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/data_migration/protocol/bean/User;)Z", "t", "Lcom/heytap/health/data_migration/protocol/bean/ExchangePublic;", "public", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/data_migration/protocol/bean/ExchangePublic;)V", "Lcom/oplus/aiunit/vision/rrf;", "Landroid/app/Activity;", "Landroid/net/wifi/WifiManager;", "Landroid/net/wifi/WifiManager;", "mWifiManager", "Z", "mCreateWifiState", "Lcom/heytap/health/data_migration/connect/c;", "Lcom/heytap/health/data_migration/connect/c;", "mSocketServer", "Lcom/oplus/aiunit/vision/c5c;", "f", "Lcom/oplus/aiunit/vision/c5c;", "mMsgConverter", "g", "mShowDisconnected", "J", "mReceiveFileStartTime", "Landroid/net/ConnectivityManager;", "Landroid/net/ConnectivityManager;", "mConnectivityManager", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/ConnectivityManager$NetworkCallback;", "mNetworkCallback", "mUnregisteredNetwork", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReceiverPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReceiverPresenter.kt\ncom/heytap/health/data_migration/presenter/ReceiverPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n1#2:394\n*E\n"})
/* loaded from: classes10.dex */
public final class prf implements a.b {

    @NotNull
    public static final String m;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final rrf view;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Activity activity;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public WifiManager mWifiManager;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean mCreateWifiState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.data_migration.connect.c mSocketServer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final c5c mMsgConverter;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean mShowDisconnected;

    /* renamed from: h, reason: from kotlin metadata */
    public long mReceiveFileStartTime;

    /* renamed from: i, reason: from kotlin metadata */
    public ConnectivityManager mConnectivityManager;

    /* renamed from: j, reason: from kotlin metadata */
    public ConnectivityManager.NetworkCallback mNetworkCallback;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean mUnregisteredNetwork;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        public static final void c(prf prfVar) {
            prfVar.mShowDisconnected = false;
            prfVar.view.C9();
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("ReceiverPresenter", "saveDBToDataFromFile " + it);
            final prf prfVar = prf.this;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.qrf
                @Override // java.lang.Runnable
                public final void run() {
                    prf.b.c(prfVar);
                }
            }, 500L);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/prf$c", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "", "onAvailable", "(Landroid/net/Network;)V", "onLost", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends ConnectivityManager.NetworkCallback {
        public c() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) throws SocketException {
            Intrinsics.checkNotNullParameter(network, "network");
            f2b.o("ReceiverPresenter", "onAvailable " + network);
            prf.this.u();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) throws SocketException {
            Intrinsics.checkNotNullParameter(network, "network");
            f2b.o("ReceiverPresenter", "onLost " + network);
            prf.this.u();
        }
    }

    static {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        m = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
    }

    public prf(@NotNull rrf view, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.view = view;
        this.activity = activity;
        Object systemService = activity.getApplicationContext().getSystemService("wifi");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiManager wifiManager = (WifiManager) systemService;
        this.mWifiManager = wifiManager;
        this.mCreateWifiState = wifiManager.isWifiEnabled();
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.mSocketServer = new com.heytap.health.data_migration.connect.c(applicationContext, this);
        this.mMsgConverter = new c5c();
        this.mShowDisconnected = true;
        this.mReceiveFileStartTime = -1L;
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void a(@NotNull File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        this.mShowDisconnected = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mReceiveFileStartTime;
        f2b.c("ReceiverPresenter", "onReceiveFile() called with: file = " + file + ", cost = " + jCurrentTimeMillis);
        rrf rrfVar = this.view;
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        rrfVar.r6(path, jCurrentTimeMillis);
        String str = this.activity.getCacheDir().getPath() + File.separator + "dataMigration";
        File file2 = new File(str + "/dataDe.zip");
        qv.INSTANCE.d(file, file2, m);
        String str2 = str + "/data";
        y1q y1qVar = new y1q();
        String path2 = file2.getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        y1qVar.c(path2, str2);
        File file3 = new File(str2);
        boolean zDelete = file.delete();
        boolean zDelete2 = file2.delete();
        this.view.c3();
        Intrinsics.checkNotNullExpressionValue(SportHealthDataAPI.getInstance().saveDBToDataFromFile(bm.a().getSsoid(), str2).D0(mqh.d()).d(new b()), "subscribe(...)");
        File[] fileArrListFiles = file3.listFiles();
        if (fileArrListFiles != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                f2b.c("ReceiverPresenter", "onReceiveFile " + ((File) it.next()).getPath());
            }
        }
        f2b.c("ReceiverPresenter", "onReceiveFile file = " + file3.length() + ", fileD = " + zDelete + ", outD = " + zDelete2);
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void b(long current, long total, @NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void c(long current, long total) {
        if (this.mReceiveFileStartTime < 0) {
            this.mReceiveFileStartTime = System.currentTimeMillis();
        }
        this.view.Q(current / total);
        if (current == total) {
            this.mShowDisconnected = false;
        }
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void d(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        f2b.c("ReceiverPresenter", "onReceiveFileFailed file " + file.getPath());
        this.view.F0();
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void e(@NotNull String msg) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Message messageC = this.mMsgConverter.c(msg);
        f2b.c("ReceiverPresenter", "onReceiveText() called with: msg = " + msg + Consistents.SPLIT_DOS + messageC);
        Integer numValueOf = messageC != null ? Integer.valueOf(messageC.getType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            Object value = messageC.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.heytap.health.data_migration.protocol.bean.ReturnResult");
            m((ReturnResult) value);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 4) {
            Object value2 = messageC.getValue();
            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.heytap.health.data_migration.protocol.bean.Version");
            x((Version) value2);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            Object value3 = messageC.getValue();
            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.heytap.health.data_migration.protocol.bean.ExchangePublic");
            s((ExchangePublic) value3);
        } else if (numValueOf != null && numValueOf.intValue() == 5) {
            Object value4 = messageC.getValue();
            Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type com.heytap.health.data_migration.protocol.bean.User");
            j(l((User) value4));
        } else if (numValueOf != null && numValueOf.intValue() == 6) {
            Object value5 = messageC.getValue();
            Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type com.heytap.health.data_migration.protocol.bean.StorageSize");
            i((StorageSize) value5);
        }
    }

    public final boolean h(User user) {
        String ssoid = user.getSsoid();
        if (Intrinsics.areEqual(bm.a().n(), ssoid) || TextUtils.isEmpty(ssoid)) {
            f2b.o("ReceiverPresenter", "checkSsoid noAccountSsoid");
            return true;
        }
        if (!bm.a().isLogin()) {
            f2b.o("ReceiverPresenter", "checkSso no login");
            q(user);
            return false;
        }
        if (Intrinsics.areEqual(bm.a().y(), ssoid)) {
            return true;
        }
        n(user);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(StorageSize storageSizeChecker) {
        long freeSpace = this.activity.getCacheDir().getFreeSpace();
        boolean z = ((double) freeSpace) > ((double) (storageSizeChecker.getZipSize() + (storageSizeChecker.getFolderSize() * ((long) 2)))) * 1.5d ? 1 : 0;
        f2b.c("ReceiverPresenter", "checkStorageSize zip = " + storageSizeChecker.getZipSize() + ", folder = " + storageSizeChecker.getFolderSize() + ", freeSpace = " + freeSpace + ", enough = " + z);
        if (z == 0) {
            v();
        }
        String strB = this.mMsgConverter.b(new ReturnResult(!z, 3));
        if (strB != null) {
            this.mSocketServer.l(strB);
        }
    }

    public final void j(User user) {
        boolean zH = h(user);
        int i = !zH ? 1 : 0;
        if (zH) {
            this.view.r0();
        }
        String strB = this.mMsgConverter.b(new ReturnResult(i, 2));
        if (strB != null) {
            this.mSocketServer.l(strB);
        }
    }

    public final boolean k(Version version) {
        return version.getProtocolVersion() == 3;
    }

    public final User l(User user) {
        f2b.c("ReceiverPresenter", "convertUser " + user);
        String strA = TextUtils.isEmpty(user.getSsoid()) ? "" : tv.a(m, user.getSsoid());
        Intrinsics.checkNotNull(strA);
        return new User(strA, user.getAccountName());
    }

    public final void m(ReturnResult result) {
        int type = result.getType();
        if (type == 1) {
            if (result.getResult() == 1) {
                this.mShowDisconnected = false;
                this.view.B();
                return;
            }
            return;
        }
        if (type == 3 && result.getResult() == 1) {
            this.mShowDisconnected = false;
            this.view.V7();
        }
    }

    public final void n(User user) {
        f2b.c("ReceiverPresenter", "onAccountsInconsistent");
        this.mShowDisconnected = false;
        this.view.n7(user.getAccountName());
    }

    public final void o() throws SocketException {
        f2b.c("ReceiverPresenter", "onCreate called()");
        r();
        u();
        this.mSocketServer.r();
    }

    @Override // com.heytap.health.data_migration.connect.a.b
    public void onConnectFailed() {
        f2b.c("ReceiverPresenter", "onConnectFailed() called (never)");
        this.view.F0();
    }

    @Override // com.heytap.health.data_migration.connect.a.b
    public void onConnected() {
        f2b.c("ReceiverPresenter", "onConnected() called");
        w();
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void onDisconnected() {
        f2b.c("ReceiverPresenter", "onDisconnected() called mShowDisconnected = " + this.mShowDisconnected);
        if (this.mShowDisconnected) {
            this.view.F0();
        }
    }

    public final void p() throws IOException {
        f2b.c("ReceiverPresenter", "onDestroyed() called mCreateWifiState is " + this.mCreateWifiState);
        this.mSocketServer.p();
        new File(this.activity.getCacheDir().getPath() + File.separator + "dataMigration").delete();
        w();
    }

    public final void q(User ssoChecker) {
        f2b.c("ReceiverPresenter", "onNoLogin");
        this.mShowDisconnected = false;
        this.view.w4(ssoChecker.getAccountName());
    }

    public final void r() {
        Object systemService = this.activity.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.mConnectivityManager = (ConnectivityManager) systemService;
        this.mNetworkCallback = new c();
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().build();
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        ConnectivityManager.NetworkCallback networkCallback = null;
        if (connectivityManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConnectivityManager");
            connectivityManager = null;
        }
        ConnectivityManager.NetworkCallback networkCallback2 = this.mNetworkCallback;
        if (networkCallback2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNetworkCallback");
        } else {
            networkCallback = networkCallback2;
        }
        connectivityManager.registerNetworkCallback(networkRequestBuild, networkCallback);
    }

    public final void s(ExchangePublic exchangePublic) {
        String strF = o8h.f(m, exchangePublic.getPublic());
        if (strF != null) {
            this.mSocketServer.l(this.mMsgConverter.b(new ExchangeMY(strF)));
        }
    }

    public final void t() {
        String VERSION_NAME = tg0.d;
        Intrinsics.checkNotNullExpressionValue(VERSION_NAME, "VERSION_NAME");
        String strB = this.mMsgConverter.b(new Version(VERSION_NAME, 3, "android"));
        f2b.c("ReceiverPresenter", "sendVersion() called " + strB);
        if (strB != null) {
            this.mSocketServer.l(strB);
        }
    }

    public final void u() throws SocketException {
        if (this.mUnregisteredNetwork) {
            return;
        }
        String strA = bao.a.a();
        f2b.c("ReceiverPresenter", "showIp() called " + strA);
        Bitmap bitmapA = strA != null ? q1q.INSTANCE.a(strA) : null;
        if (bitmapA != null) {
            this.view.j7(bitmapA);
        }
        this.view.X5(strA);
    }

    public final void v() {
        this.mShowDisconnected = false;
        this.view.b0();
    }

    public final void w() {
        f2b.c("ReceiverPresenter", "unregisterNetwork() called mUnregisteredNetwork = " + this.mUnregisteredNetwork);
        if (this.mUnregisteredNetwork) {
            return;
        }
        this.mUnregisteredNetwork = true;
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        ConnectivityManager.NetworkCallback networkCallback = null;
        if (connectivityManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConnectivityManager");
            connectivityManager = null;
        }
        ConnectivityManager.NetworkCallback networkCallback2 = this.mNetworkCallback;
        if (networkCallback2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNetworkCallback");
        } else {
            networkCallback = networkCallback2;
        }
        connectivityManager.unregisterNetworkCallback(networkCallback);
    }

    public final void x(Version version) throws IOException {
        if (k(version)) {
            t();
            return;
        }
        String strB = this.mMsgConverter.b(new ReturnResult(1, 1));
        if (strB != null) {
            this.mSocketServer.l(strB);
        }
        this.mShowDisconnected = false;
        this.view.B();
        this.mSocketServer.p();
    }
}
