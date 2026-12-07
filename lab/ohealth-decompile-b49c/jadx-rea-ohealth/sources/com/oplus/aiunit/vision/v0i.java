package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.data_migration.connect.a;
import com.heytap.health.data_migration.protocol.Message;
import com.heytap.health.data_migration.protocol.bean.ExchangeMY;
import com.heytap.health.data_migration.protocol.bean.ExchangePublic;
import com.heytap.health.data_migration.protocol.bean.ReturnResult;
import com.heytap.health.data_migration.protocol.bean.StorageSize;
import com.heytap.health.data_migration.protocol.bean.User;
import com.heytap.health.data_migration.protocol.bean.Version;
import com.oplus.aiunit.vision.qv;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 C2\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\nJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010\u001fJ\u001b\u0010#\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\f¢\u0006\u0004\b&\u0010\u000fJ-\u0010-\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u000e\u0010*\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0)2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\nJ\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\b2\u0006\u0010%\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b:\u0010\nJ\u000f\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010\nJ\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\nJ\u0017\u0010?\u001a\u00020\b2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\nJ\u0017\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020\fH\u0002¢\u0006\u0004\bC\u0010\u000fJ\u000f\u0010D\u001a\u00020\bH\u0002¢\u0006\u0004\bD\u0010\nJ\u000f\u0010E\u001a\u00020\bH\u0002¢\u0006\u0004\bE\u0010\nJ\u0017\u0010F\u001a\u0002022\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010\nJ\u001f\u0010L\u001a\u0002022\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\fH\u0002¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010OR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010QR\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0016\u0010\\\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010^\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010VR\u0014\u0010`\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010VR\u0014\u0010a\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010VR\u0016\u0010c\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010b¨\u0006d"}, d2 = {"Lcom/oplus/aiunit/vision/v0i;", "Lcom/heytap/health/data_migration/connect/a$b;", "Lcom/oplus/aiunit/vision/w0i;", "view", "Landroid/app/Activity;", "activity", "<init>", "(Lcom/oplus/aiunit/vision/w0i;Landroid/app/Activity;)V", "", "o", "()V", TtmlNode.TAG_P, "", IpInfo.COLUMN_IP, "k", "(Ljava/lang/String;)V", "onDisconnected", "", "current", Element.ELEMENT_NAME_TOTAL, "c", "(JJ)V", "Ljava/io/File;", "file", "b", "(JJLjava/io/File;)V", "onConnected", "onConnectFailed", NotificationCompat.CATEGORY_MESSAGE, "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/File;)V", "d", "", "data", "x", "(Ljava/util/List;)V", "result", "w", "", "requestCode", "", "permissions", "", "grantResults", CmcdData.STREAMING_FORMAT_SS, "(I[Ljava/lang/String;[I)V", "v", "Lcom/heytap/health/data_migration/protocol/bean/Version;", "version", "", "j", "(Lcom/heytap/health/data_migration/protocol/bean/Version;)Z", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/data_migration/protocol/bean/Version;)V", "Lcom/heytap/health/data_migration/protocol/bean/ReturnResult;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/data_migration/protocol/bean/ReturnResult;)V", "q", "z", "C", "Lcom/heytap/health/data_migration/protocol/bean/ExchangeMY;", "exchangeK", "u", "(Lcom/heytap/health/data_migration/protocol/bean/ExchangeMY;)V", "B", "path", CmcdData.STREAM_TYPE_LIVE, "y", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;)Z", "D", "Landroid/content/Context;", "context", "permission", "n", "(Landroid/content/Context;Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/w0i;", "Landroid/app/Activity;", "Lcom/heytap/health/data_migration/connect/b;", "Lcom/heytap/health/data_migration/connect/b;", "mSocketClient", "Lcom/oplus/aiunit/vision/c5c;", "Lcom/oplus/aiunit/vision/c5c;", "mMsgConverter", "Ljava/lang/String;", "mAesKey", "f", "mPrivateKey", "g", "Z", "mShowDisconnected", CmcdData.STREAMING_FORMAT_HLS, "mSaveFolderPath", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "mCompressPath", "mEncryptPath", "J", "mSendFileStartTime", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class v0i implements a.b {

    @NotNull
    public static final String[] m = {"android.permission.CAMERA"};

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final w0i view;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Activity activity;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.data_migration.connect.b mSocketClient;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final c5c mMsgConverter;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public String mAesKey;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public String mPrivateKey;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean mShowDisconnected;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String mSaveFolderPath;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String mCompressPath;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String mEncryptPath;

    /* renamed from: k, reason: from kotlin metadata */
    public long mSendFileStartTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean backBean) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
            Intrinsics.checkNotNullParameter(backBean, "backBean");
            if (backBean.getErrorCode() != 0) {
                f2b.c("SenderPresenter", "sendData code is " + backBean.getErrorCode());
                v0i.this.q();
                return;
            }
            f2b.c("SenderPresenter", "path = " + backBean.getObj());
            Object obj = backBean.getObj();
            if (obj != null) {
                v0i v0iVar = v0i.this;
                try {
                    if (((List) obj).isEmpty()) {
                        return;
                    }
                    Object obj2 = ((List) obj).get(0);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    v0iVar.l((String) obj2);
                } catch (IOException unused) {
                    v0iVar.q();
                }
            }
        }
    }

    public v0i(@NotNull w0i view, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.view = view;
        this.activity = activity;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.mSocketClient = new com.heytap.health.data_migration.connect.b(applicationContext, this);
        this.mMsgConverter = new c5c();
        this.mShowDisconnected = true;
        String path = activity.getCacheDir().getPath();
        String str = File.separator;
        String str2 = path + str + "dataMigration";
        this.mSaveFolderPath = str2;
        this.mCompressPath = str2 + str + "data.zip";
        this.mEncryptPath = str2 + str + "dataEn.zip";
        this.mSendFileStartTime = -1L;
    }

    private final void C() {
        String VERSION_NAME = tg0.d;
        Intrinsics.checkNotNullExpressionValue(VERSION_NAME, "VERSION_NAME");
        String strB = this.mMsgConverter.b(new Version(VERSION_NAME, 3, "android"));
        f2b.c("SenderPresenter", "sendVersion() called " + strB);
        if (strB != null) {
            this.mSocketClient.l(strB);
        }
    }

    private final void F(Version version) throws NoSuchAlgorithmException {
        if (j(version)) {
            A();
            return;
        }
        String strB = this.mMsgConverter.b(new ReturnResult(1, 1));
        if (strB != null) {
            this.mSocketClient.l(strB);
        }
        this.mShowDisconnected = false;
        this.view.B();
        this.mSocketClient.q();
    }

    private final boolean j(Version version) {
        return version.getProtocolVersion() == 3;
    }

    private final void m(ReturnResult result) {
        f2b.c("SenderPresenter", "handleReturnResult() called with: result = " + result);
        int type = result.getType();
        if (type == 1) {
            if (result.getResult() == 1) {
                this.mShowDisconnected = false;
                this.view.B();
                this.mSocketClient.q();
                return;
            }
            return;
        }
        if (type == 2) {
            if (result.getResult() != 1) {
                this.view.r0();
                return;
            } else {
                this.mShowDisconnected = false;
                this.view.M0();
                return;
            }
        }
        if (type != 3) {
            return;
        }
        if (result.getResult() != 1) {
            y();
        } else {
            this.mShowDisconnected = false;
            this.view.b0();
        }
    }

    public static final void r(v0i v0iVar) {
        v0iVar.mSocketClient.q();
    }

    public static final void t(v0i v0iVar) {
        v0iVar.mSocketClient.q();
    }

    public final void A() throws NoSuchAlgorithmException {
        KeyPair keyPairG = o8h.g();
        String strJ = o8h.j(keyPairG.getPublic());
        this.mPrivateKey = o8h.j(keyPairG.getPrivate());
        Intrinsics.checkNotNull(strJ);
        String strB = this.mMsgConverter.b(new ExchangePublic(strJ));
        if (strB != null) {
            this.mSocketClient.l(strB);
        }
    }

    public final void B() {
        String strY = bm.a().y();
        f2b.c("SenderPresenter", "sendSsoid realSsoid = " + strY + ", ssoid = " + bm.a().getSsoid());
        String strB = TextUtils.isEmpty(strY) ? "" : tv.b(this.mAesKey, strY);
        Intrinsics.checkNotNull(strB);
        String strV = bm.a().v();
        Intrinsics.checkNotNullExpressionValue(strV, "getAccountName(...)");
        String strB2 = this.mMsgConverter.b(new User(strB, strV));
        if (strB2 != null) {
            this.mSocketClient.l(strB2);
        }
    }

    public final void D() {
        this.view.O3();
    }

    public final boolean E(String result) {
        List listSplit$default = StringsKt.split$default((CharSequence) result, new String[]{" "}, false, 0, 6, (Object) null);
        List list = listSplit$default;
        if (list == null || list.isEmpty()) {
            return false;
        }
        boolean zB = bao.a.b((String) listSplit$default.get(0));
        f2b.c("SenderPresenter", "verifyResult isIp = " + zB);
        return zB;
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void a(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        f2b.c("SenderPresenter", "onReceiveFile() called with: file = " + file);
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void b(long current, long total, @NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.view.Q(current / total);
        if (this.mSendFileStartTime < 0) {
            this.mSendFileStartTime = System.currentTimeMillis();
        }
        if (current == total) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mSendFileStartTime;
            f2b.c("SenderPresenter", "onSendFileProgress mCompleted = " + this.mShowDisconnected + ", delete = " + file.delete() + ", cost = " + jCurrentTimeMillis);
            this.mShowDisconnected = false;
            this.view.Q(1.0d);
            this.view.D8(total, jCurrentTimeMillis);
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.t0i
                @Override // java.lang.Runnable
                public final void run() {
                    v0i.t(this.i);
                }
            }, 300L);
            new File(this.mEncryptPath).delete();
        }
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void c(long current, long total) {
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void d(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void e(@NotNull String msg) throws JSONException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Message messageC = this.mMsgConverter.c(msg);
        f2b.c("SenderPresenter", "onReceiveText() called with: msg = " + msg);
        Integer numValueOf = messageC != null ? Integer.valueOf(messageC.getType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            Object value = messageC.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.heytap.health.data_migration.protocol.bean.ReturnResult");
            m((ReturnResult) value);
        } else if (numValueOf != null && numValueOf.intValue() == 4) {
            Object value2 = messageC.getValue();
            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.heytap.health.data_migration.protocol.bean.Version");
            F((Version) value2);
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            Object value3 = messageC.getValue();
            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.heytap.health.data_migration.protocol.bean.ExchangeMY");
            u((ExchangeMY) value3);
        }
    }

    public final void k(@Nullable String ip) {
        f2b.c("SenderPresenter", "connect() called with: ip = " + ip);
        if (ip != null) {
            this.view.t5();
            this.mSocketClient.r(ip);
        }
    }

    public final void l(String path) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        new y1q().b(path, this.mCompressPath);
        qv.Companion companion = qv.INSTANCE;
        File file = new File(this.mCompressPath);
        File file2 = new File(this.mEncryptPath);
        String str = this.mAesKey;
        Intrinsics.checkNotNull(str);
        companion.f(file, file2, str);
        long jB = companion.b(new File(this.mCompressPath));
        long jB2 = companion.b(new File(path));
        String strB = this.mMsgConverter.b(new StorageSize(jB, jB2));
        if (strB != null) {
            this.mSocketClient.l(strB);
        }
        f2b.c("SenderPresenter", "sendFile() called deleteCompress = " + companion.e(new File(this.mCompressPath)) + ", deletePath = " + companion.e(new File(path)) + ", zipSize = " + jB + ", folderSize = " + jB2);
    }

    public final boolean n(Context context, String permission) {
        return context.checkSelfPermission(permission) == 0;
    }

    public final void o() {
        long j = 1000;
        long j2 = 60;
        f2b.c("SenderPresenter", "onCreate() called " + ((SystemClock.elapsedRealtime() / j) / j2) + "分" + ((SystemClock.elapsedRealtime() / j) % j2) + "秒");
        v();
    }

    @Override // com.heytap.health.data_migration.connect.a.b
    public void onConnectFailed() {
        f2b.c("SenderPresenter", "onConnectFailed: mShowDisconnected = " + this.mShowDisconnected);
        this.mShowDisconnected = false;
        this.view.F7();
    }

    @Override // com.heytap.health.data_migration.connect.a.b
    public void onConnected() {
        f2b.c("SenderPresenter", "onConnected() called");
        C();
    }

    @Override // com.heytap.health.data_migration.connect.SocketHandler.b
    public void onDisconnected() {
        f2b.c("SenderPresenter", "onDisconnected() called mCompleted = " + this.mShowDisconnected);
        this.mSendFileStartTime = -1L;
        if (this.mShowDisconnected) {
            this.view.v1();
        }
    }

    public final void p() {
        f2b.c("SenderPresenter", "onDestroy() called");
        this.mSocketClient.q();
    }

    public final void q() {
        this.mShowDisconnected = false;
        this.view.I7(true);
        z();
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.u0i
            @Override // java.lang.Runnable
            public final void run() {
                v0i.r(this.i);
            }
        }, 100L);
    }

    public final void s(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode != 1000) {
            return;
        }
        int length = permissions.length;
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(permissions[i], m[0])) {
                if (grantResults[i] == 0) {
                    D();
                    return;
                } else {
                    this.mShowDisconnected = false;
                    this.view.U0();
                    return;
                }
            }
        }
    }

    public final void u(ExchangeMY exchangeK) {
        String strB = o8h.b(Base64.decode(exchangeK.getK(), 2), this.mPrivateKey);
        this.mAesKey = strB;
        f2b.c("SenderPresenter", "receiveAesKey() called with: mAesKey = " + strB);
        B();
    }

    public final void v() {
        Activity activity = this.activity;
        String[] strArr = m;
        if (n(activity, strArr[0])) {
            D();
        } else {
            this.activity.requestPermissions(strArr, 1000);
        }
    }

    public final void w(@NotNull String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (E(result)) {
            k((String) StringsKt.split$default((CharSequence) result, new String[]{" "}, false, 0, 6, (Object) null).get(0));
        } else {
            this.mShowDisconnected = false;
            this.view.P2();
        }
    }

    public final void x(@NotNull List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String ssoid = bm.a().getSsoid();
        f2b.c("SenderPresenter", "sendData() called with: data = " + data + ",ssoid = " + ssoid);
        this.view.A3();
        Intrinsics.checkNotNullExpressionValue(SportHealthDataAPI.getInstance().readDBDataToFile(ssoid, data).D0(mqh.d()).d(new b()), "subscribe(...)");
    }

    public final void y() {
        f2b.c("SenderPresenter", "sendFile() called");
        this.view.X8();
        this.mSocketClient.k(new File(this.mEncryptPath));
    }

    public final void z() {
        String strB = this.mMsgConverter.b(new ReturnResult(1, 3));
        f2b.c("SenderPresenter", "sendVersion() called " + strB);
        if (strB != null) {
            this.mSocketClient.l(strB);
        }
    }
}
