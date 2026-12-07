package com.heytap.health.data_migration.oneplus;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.data_migration.OnePlusCallback;
import com.heytap.health.data_migration.OnePlusInterface;
import com.heytap.health.data_migration.R$color;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.R$string;
import com.heytap.health.data_migration.oneplus.MigrateActivity;
import com.heytap.health.data_migration.oneplus.fragment.AccountInconsistentFragment;
import com.heytap.health.data_migration.oneplus.fragment.CompletedFragment;
import com.heytap.health.data_migration.oneplus.fragment.DeviceNotSupportFragment;
import com.heytap.health.data_migration.oneplus.fragment.ErrorFragment;
import com.heytap.health.data_migration.oneplus.fragment.LoginFragment;
import com.heytap.health.data_migration.oneplus.fragment.MigrateFragment;
import com.heytap.health.data_migration.oneplus.fragment.MigratingFragment;
import com.heytap.health.data_migration.oneplus.fragment.NoSpaceFragment;
import com.heytap.health.data_migration.oneplus.fragment.SwitchOppoAccountFragment;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fb3;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.lz5;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.n56;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.qv;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.uy6;
import com.oplus.aiunit.vision.w;
import com.oplus.aiunit.vision.xs9;
import com.oplus.aiunit.vision.y1q;
import com.oplus.aiunit.vision.yb1;
import com.support.dialog.R$style;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/data/MigrateActivity")
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002klB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ:\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u0010H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J!\u0010+\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u000e2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-H\u0003¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b2\u0010\rJ\r\u00103\u001a\u00020\u0006¢\u0006\u0004\b3\u0010\u0005J\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0005J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0005J\u0019\u00109\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b9\u0010\u001bJ\u000f\u0010:\u001a\u00020\u0006H\u0014¢\u0006\u0004\b:\u0010\u0005J#\u0010?\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010;2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\nH\u0014¢\u0006\u0004\bD\u0010\rJ\r\u0010E\u001a\u00020\u0006¢\u0006\u0004\bE\u0010\u0005J\r\u0010F\u001a\u00020\u0006¢\u0006\u0004\bF\u0010\u0005R\u0018\u0010I\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010QR\u0016\u0010T\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010e\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010OR\u0014\u0010g\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010OR\u0016\u0010i\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010O¨\u0006m"}, d2 = {"Lcom/heytap/health/data_migration/oneplus/MigrateActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/xs9;", "Landroid/content/ServiceConnection;", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_HLS, "initToolbar", "init", "Landroid/os/Bundle;", "bundle", "Ha", "(Landroid/os/Bundle;)V", "", "ssoid", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "same", "caller", "Ea", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Xa", "accountId", "Wa", "(Ljava/lang/String;)V", "Ua", "Sa", "Va", "Qa", "Ra", "Ta", "b0", "Ga", "()Z", "", "Oa", "()J", DataCollection.CONTENT, "Landroid/content/Context;", "context", "Fa", "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "Landroidx/fragment/app/Fragment;", "fragment", "Na", "(Landroidx/fragment/app/Fragment;)V", "savedInstanceState", "onCreate", CmcdData.STREAM_TYPE_LIVE, "Pa", "Q6", "onLogout", "M5", NotificationCompat.CATEGORY_MESSAGE, "G1", "onDestroy", "Landroid/content/ComponentName;", "componentName", "Landroid/os/IBinder;", "iBinder", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "outState", "onSaveInstanceState", "Da", "La", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/fragment/app/Fragment;", "mCurrentFragment", "Lcom/heytap/health/data_migration/OnePlusInterface;", "j", "Lcom/heytap/health/data_migration/OnePlusInterface;", "mService", "k", "Ljava/lang/String;", "mPassword", "J", "mZipSize", CmcdData.OBJECT_TYPE_MANIFEST, "mFolderSize", "Lcom/heytap/health/data_migration/oneplus/fragment/MigrateFragment;", "n", "Lcom/heytap/health/data_migration/oneplus/fragment/MigrateFragment;", "mMigrateFragment", "Lcom/heytap/health/data_migration/oneplus/fragment/MigratingFragment;", "o", "Lcom/heytap/health/data_migration/oneplus/fragment/MigratingFragment;", "mMigratingFragment", TtmlNode.TAG_P, "Z", "onFileReceived", "Landroid/app/Dialog;", "q", "Landroid/app/Dialog;", "mLoadingDialog", "r", "mSaveFolderPath", CmcdData.STREAMING_FORMAT_SS, "mEncryptPath", "t", "mDbPW", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "InnerCallback", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MigrateActivity extends BaseActivity implements xs9, ServiceConnection {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public volatile Fragment mCurrentFragment;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public OnePlusInterface mService;

    /* renamed from: l, reason: from kotlin metadata */
    public long mZipSize;

    /* renamed from: m, reason: from kotlin metadata */
    public long mFolderSize;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean onFileReceived;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Dialog mLoadingDialog;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final String mSaveFolderPath;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final String mEncryptPath;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public String mDbPW;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String mPassword = "";

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MigrateFragment mMigrateFragment = new MigrateFragment();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MigratingFragment mMigratingFragment = new MigratingFragment();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\"\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0003¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/data_migration/oneplus/MigrateActivity$InnerCallback;", "Lcom/heytap/health/data_migration/OnePlusCallback$Stub;", "<init>", "(Lcom/heytap/health/data_migration/oneplus/MigrateActivity;)V", HintConstants.AUTOFILL_HINT_PASSWORD, "", "", "packagingCompleted", "onNoSpace", "onFileGenerated", "size", "", TtmlNode.ATTR_TTS_ORIGIN, "intent", "Landroid/content/Intent;", "saveFile", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class InnerCallback extends OnePlusCallback.Stub {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a<T> implements a04 {
            public final /* synthetic */ MigrateActivity i;

            public a(MigrateActivity migrateActivity) {
                this.i = migrateActivity;
            }

            public static final void c(MigrateActivity migrateActivity) {
                migrateActivity.Ra();
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void accept(CommonBackBean result) {
                Intrinsics.checkNotNullParameter(result, "result");
                f2b.c("MigrateActivity", "saveDBToDataFromFile " + result);
                final MigrateActivity migrateActivity = this.i;
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.c9c
                    @Override // java.lang.Runnable
                    public final void run() {
                        MigrateActivity.InnerCallback.a.c(migrateActivity);
                    }
                }, 500L);
            }
        }

        public InnerCallback() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onFileGenerated$lambda$0(MigrateActivity migrateActivity) {
            migrateActivity.mMigratingFragment.o0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onFileGenerated$lambda$1(InnerCallback innerCallback, Intent intent, MigrateActivity migrateActivity) {
            try {
                innerCallback.saveFile(intent);
            } catch (Exception e) {
                f2b.h("MigrateActivity", "onFileGenerated: " + e.getMessage(), e);
                migrateActivity.Ta();
            }
        }

        @SuppressLint({"CheckResult"})
        private final void saveFile(Intent intent) throws IOException {
            Uri data = intent != null ? intent.getData() : null;
            f2b.c("MigrateActivity", "saveFile " + data);
            new File(MigrateActivity.this.mSaveFolderPath).mkdirs();
            File file = new File(MigrateActivity.this.mEncryptPath);
            file.deleteOnExit();
            file.createNewFile();
            if (data != null) {
                final MigrateActivity migrateActivity = MigrateActivity.this;
                BufferedInputStream bufferedInputStream = new BufferedInputStream(migrateActivity.getContentResolver().openInputStream(data));
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(migrateActivity.mEncryptPath)));
                byte[] bArr = new byte[65536];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, i);
                    bufferedOutputStream.flush();
                }
                bufferedInputStream.close();
                bufferedOutputStream.close();
                migrateActivity.onFileReceived = true;
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z8c
                    @Override // java.lang.Runnable
                    public final void run() {
                        MigrateActivity.InnerCallback.saveFile$lambda$4$lambda$2(migrateActivity);
                    }
                });
                f2b.c("MigrateActivity", "saveFile over, length is " + new File(migrateActivity.mEncryptPath).length());
                File file2 = new File(migrateActivity.mSaveFolderPath + "/oneplusDe.zip");
                qv.INSTANCE.d(new File(migrateActivity.mEncryptPath), file2, migrateActivity.mPassword);
                String str = migrateActivity.mSaveFolderPath + "/oneplus";
                y1q y1qVar = new y1q();
                String path = file2.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                y1qVar.c(path, str);
                SportHealthDataAPI.getInstance().saveDBToDataFromFile(bm.a().getSsoid(), str).D0(mqh.d()).d(new a(migrateActivity));
                boolean zDelete = file.delete();
                boolean zDelete2 = file2.delete();
                File file3 = new File(str);
                File[] fileArrListFiles = file3.listFiles();
                if (fileArrListFiles != null) {
                    Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                    while (it.hasNext()) {
                        f2b.c("MigrateActivity", "saveFile " + ((File) it.next()).getPath());
                    }
                }
                f2b.c("MigrateActivity", "saveFile file = " + file3.length() + ", fileD = " + zDelete + ", outD = " + zDelete2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void saveFile$lambda$4$lambda$2(MigrateActivity migrateActivity) {
            migrateActivity.mMigratingFragment.r0();
        }

        @Override // com.heytap.health.data_migration.OnePlusCallback
        public void onFileGenerated(long size, long origin, @Nullable final Intent intent) {
            f2b.c("MigrateActivity", "onFileGenerated() called with: size = " + size + ",origin = " + origin + ", intent = " + intent);
            MigrateActivity.this.mZipSize = size;
            MigrateActivity.this.mFolderSize = origin;
            final MigrateActivity migrateActivity = MigrateActivity.this;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.a9c
                @Override // java.lang.Runnable
                public final void run() {
                    MigrateActivity.InnerCallback.onFileGenerated$lambda$0(migrateActivity);
                }
            });
            final MigrateActivity migrateActivity2 = MigrateActivity.this;
            ThreadUtils.doInBackground("Migrate", new Runnable() { // from class: com.oplus.aiunit.vision.b9c
                @Override // java.lang.Runnable
                public final void run() {
                    MigrateActivity.InnerCallback.onFileGenerated$lambda$1(this.i, intent, migrateActivity2);
                }
            });
        }

        @Override // com.heytap.health.data_migration.OnePlusCallback
        public void onNoSpace() {
            f2b.c("MigrateActivity", "onNoSpace() called");
            MigrateActivity.this.b0();
        }

        @Override // com.heytap.health.data_migration.OnePlusCallback
        public void packagingCompleted() {
        }

        @Override // com.heytap.health.data_migration.OnePlusCallback
        public void password(@NotNull String password) {
            Intrinsics.checkNotNullParameter(password, "password");
            f2b.c("MigrateActivity", "password() called with: password = " + password);
            MigrateActivity.this.mPassword = password;
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/health/data_migration/oneplus/MigrateActivity$b", "Lcom/oplus/aiunit/vision/yb1;", "", "result", "", "e", "(Z)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yb1<Boolean> {
        public final /* synthetic */ Function1<Boolean, Unit> i;
        public final /* synthetic */ MigrateActivity j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Boolean, Unit> function1, MigrateActivity migrateActivity) {
            this.i = function1;
            this.j = migrateActivity;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable e, String errMsg) {
            f2b.c("MigrateActivity", "onFailure() called with: e = " + e + ", errMsg = " + errMsg);
            this.j.Ta();
        }

        @Override // com.oplus.aiunit.vision.yb1
        public /* bridge */ /* synthetic */ void d(Boolean bool) {
            e(bool.booleanValue());
        }

        public void e(boolean result) {
            f2b.c("MigrateActivity", "onSuccess() called with: result = " + result);
            this.i.invoke(Boolean.valueOf(result));
        }
    }

    public MigrateActivity() {
        String path = jf8.a().getCacheDir().getPath();
        String str = File.separator;
        String str2 = path + str + "dataMigration";
        this.mSaveFolderPath = str2;
        this.mEncryptPath = str2 + str + "oneplusEn.zip";
        this.mDbPW = "";
    }

    public static final void Ia(MigrateActivity migrateActivity) {
        if (Intrinsics.areEqual(lz5.c(), n56.f.c)) {
            migrateActivity.Qa();
        } else {
            migrateActivity.Xa();
        }
    }

    public static final Unit Ja(MigrateActivity migrateActivity, String str, boolean z) {
        if (z) {
            migrateActivity.Va();
        } else {
            migrateActivity.Wa(str);
        }
        return Unit.INSTANCE;
    }

    public static final void Ka(MigrateActivity migrateActivity, String str) {
        if (lz5.c() == n56.f.c) {
            migrateActivity.Sa();
        } else {
            migrateActivity.Ua(str);
        }
    }

    public static final void Ma(MigrateActivity migrateActivity) {
        migrateActivity.Ta();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ta() {
        if (Ga()) {
            Na(new ErrorFragment());
        } else {
            b0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0() {
        Na(new NoSpaceFragment((long) Math.ceil(Oa() / 1048576.0d)));
    }

    private final void h() {
        Dialog dialog;
        f2b.c("MigrateActivity", "dismissLoading() called");
        if (!isFinishing() && !isDestroyed() && (dialog = this.mLoadingDialog) != null) {
            dialog.dismiss();
        }
        this.mLoadingDialog = null;
    }

    private final void init() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strA = uy6.a(getApplicationContext(), tg0.i);
        Intrinsics.checkNotNullExpressionValue(strA, "decrypt(...)");
        this.mDbPW = strA;
        f2b.c("MigrateActivity", "init() called mDbPW is " + strA);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            finish();
        } else {
            Ha(extras);
        }
    }

    public final void Da() {
        f2b.c("MigrateActivity", "bindOnePlusService");
        Intent intent = new Intent("health.action.service.migrate");
        intent.setPackage("com.oneplus.health.international");
        bindService(intent, this, 1);
    }

    @SuppressLint({"AutoDispose"})
    public final void Ea(String ssoid, Function1<? super Boolean, Unit> caller) {
        f2b.c("MigrateActivity", "checkSsoidFromCloud() called with: ssoid = " + ssoid + ", caller = " + caller);
        ((fb3) k3h.b(fb3.class)).a(MapsKt.mutableMapOf(TuplesKt.to("oppoSsoid", ssoid))).D0(mqh.d()).h0(oc0.b()).subscribe(new b(caller, this));
    }

    public final String Fa(String content, Context context) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String string;
        if (TextUtils.isEmpty(content)) {
            f2b.g("MigrateActivity", "decrypt content isNullOrEmpty");
            return "";
        }
        String strReplace = (content == null || (string = StringsKt.trim((CharSequence) content).toString()) == null) ? null : new Regex("[^0-9A-Fa-f]").replace(string, "");
        if (!Intrinsics.areEqual(content, strReplace)) {
            f2b.g("MigrateActivity", "decrypt content " + content);
        }
        if (TextUtils.isEmpty(this.mDbPW)) {
            String strA = uy6.a(jf8.a(), tg0.i);
            Intrinsics.checkNotNullExpressionValue(strA, "decrypt(...)");
            this.mDbPW = strA;
            f2b.g("MigrateActivity", "decrypt mDbPW is null");
        }
        if (TextUtils.isEmpty(this.mDbPW)) {
            f2b.g("MigrateActivity", "decrypt mDbPW is null");
            return "";
        }
        if (TextUtils.isEmpty(strReplace)) {
            f2b.g("MigrateActivity", "decrypt dContent is null");
            return "";
        }
        String str = this.mDbPW;
        String strSubstring = str.substring(0, 16);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strB = w.b(strReplace, str, strSubstring, 2);
        Intrinsics.checkNotNullExpressionValue(strB, "encryptOrDecrypt(...)");
        return strB;
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(@Nullable String msg) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        f2b.c("MigrateActivity", "onLoginFailed() called with: msg = " + msg);
        h();
        init();
    }

    public final boolean Ga() {
        long freeSpace = getCacheDir().getFreeSpace();
        boolean z = freeSpace > Oa();
        f2b.c("ReceiverPresenter", "checkStorageSize zip = " + this.mZipSize + ", folder = " + this.mFolderSize + ", freeSpace = " + freeSpace + ", enough = " + z);
        return z;
    }

    public final void Ha(Bundle bundle) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        boolean zEquals;
        String string = bundle.getString("user");
        String string2 = bundle.getString("ssoid");
        String string3 = bundle.getString("oppoSsoid");
        String string4 = bundle.getString(AcOpenGetTokenExecutor.COUNTRY_KEY);
        String string5 = bundle.getString("accountId");
        String string6 = bundle.getString("version");
        f2b.o("MigrateActivity", "migrate() called with: bundleUser = [" + string + "],bundleSsoid = [" + string2 + "],bundleOppoSsoid = [" + string3 + "],bundleCountry = [" + string4 + "],bundleAccountId = [" + string5 + "],bundleVersion = [" + string6 + "]");
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strFa = Fa(string, applicationContext);
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        String strFa2 = Fa(string2, applicationContext2);
        Context applicationContext3 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
        String strFa3 = Fa(string3, applicationContext3);
        Context applicationContext4 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
        String strFa4 = Fa(string4, applicationContext4);
        Context applicationContext5 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
        final String strFa5 = Fa(string5, applicationContext5);
        if (!Intrinsics.areEqual("1", string6)) {
            finish();
            return;
        }
        boolean zIsLogin = bm.a().isLogin();
        n56 n56VarC = lz5.c();
        if (zIsLogin) {
            zEquals = TextUtils.equals(bm.a().getSsoid(), strFa2);
            if (zEquals) {
                Va();
            } else if (bm.a().x() == IAccount.HealthBrand.OPPO) {
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.w8c
                    @Override // java.lang.Runnable
                    public final void run() {
                        MigrateActivity.Ia(this.i);
                    }
                }, Intrinsics.areEqual(n56VarC, n56.d.c) ? 1000L : 0L);
            } else if (TextUtils.isEmpty(strFa2)) {
                Ea(strFa3, new Function1() { // from class: com.oplus.aiunit.vision.x8c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MigrateActivity.Ja(this.i, strFa5, ((Boolean) obj).booleanValue());
                    }
                });
            } else {
                Wa(strFa5);
            }
        } else {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.y8c
                @Override // java.lang.Runnable
                public final void run() {
                    MigrateActivity.Ka(this.i, strFa5);
                }
            }, Intrinsics.areEqual(n56VarC, n56.d.c) ? 1000L : 0L);
            zEquals = false;
        }
        f2b.c("MigrateActivity", "migrate() called with:, user = [" + strFa + "], ssoid = [" + strFa2 + "], country = [" + strFa4 + "], accountId = [" + strFa5 + "], version = [" + string6 + "], isLogin = [" + zIsLogin + "], deviceType = [" + n56VarC + "], sameUser = [" + zEquals + "], oppoSsoid = [" + strFa3 + "]");
    }

    public final void La() {
        Na(this.mMigratingFragment);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        f2b.c("MigrateActivity", "onLoginCancel() called");
        h();
        init();
    }

    @SuppressLint({"CommitTransaction"})
    public final void Na(Fragment fragment) {
        this.mCurrentFragment = fragment;
        getSupportFragmentManager().beginTransaction().replace(R$id.fragmentContainer, fragment).setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE).commitAllowingStateLoss();
    }

    public final long Oa() {
        return (long) ((this.mZipSize + (this.mFolderSize * 2)) * 1.5d);
    }

    public final void Pa() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        init();
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Q6() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        f2b.c("MigrateActivity", "onLoginSuccess() called");
        h();
        init();
    }

    public final void Qa() {
        f2b.c("MigrateActivity", "showAccountNoSupport() called");
        Na(new DeviceNotSupportFragment());
    }

    public final void Ra() {
        f2b.c("MigrateActivity", "showCompleted() called");
        Na(new CompletedFragment());
    }

    public final void Sa() {
        f2b.c("MigrateActivity", "showDeviceNoSupport() called");
        Na(new DeviceNotSupportFragment());
    }

    public final void Ua(String accountId) {
        f2b.c("MigrateActivity", "showLoginAccount() called with: accountId = [" + accountId + "]");
        Na(new LoginFragment(accountId));
    }

    public final void Va() {
        f2b.c("MigrateActivity", "showMigrate() called");
        Na(this.mMigrateFragment);
    }

    public final void Wa(String accountId) {
        f2b.c("MigrateActivity", "showSwitchAccount() called with: accountId = [" + accountId + "]");
        Na(new AccountInconsistentFragment(accountId));
    }

    public final void Xa() {
        f2b.c("MigrateActivity", "showSwitchOppoAccount() called");
        Na(new SwitchOppoAccountFragment());
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setIsTitleCenterStyle(false);
        this.mToolbar.setTitle("");
        initToolbar(this.mToolbar, true);
    }

    public final void l() {
        f2b.c("MigrateActivity", "showLoading() called");
        if (this.mLoadingDialog == null) {
            AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(this, R$style.COUIAlertDialog_Rotating);
            builder.setTitle(R$string.data_wait);
            builder.setCancelable(false);
            AlertDialog alertDialogCreate = builder.create();
            this.mLoadingDialog = alertDialogCreate;
            ed0.INSTANCE.c(alertDialogCreate);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        changeFullScreenState(true);
        super.onCreate(savedInstanceState);
        changeStatusBarStyle(this, getColor(R$color.data_page_bg_F3F4F6));
        setContentView(R$layout.activity_receiver);
        initToolbar();
        init();
        bm.a().w(this);
        Da();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        bm.a().t(this);
        try {
            unbindService(this);
        } catch (Exception e) {
            f2b.h("MigrateActivity", "onDestroy " + e.getMessage(), e);
        }
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void onLogout() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        f2b.c("MigrateActivity", "onLogout() called");
        h();
        init();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(new Bundle());
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(@Nullable ComponentName componentName, @Nullable IBinder iBinder) throws RemoteException {
        OnePlusInterface onePlusInterfaceAsInterface = OnePlusInterface.Stub.asInterface(iBinder);
        this.mService = onePlusInterfaceAsInterface;
        f2b.c("MigrateActivity", "onServiceConnected() called with: componentName = " + componentName + ", iBinder = " + iBinder + ", mService = " + onePlusInterfaceAsInterface);
        OnePlusInterface onePlusInterface = this.mService;
        if (onePlusInterface != null) {
            onePlusInterface.setCallback(new InnerCallback());
        }
        this.mMigrateFragment.r0(this.mService);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(@Nullable ComponentName componentName) {
        f2b.c("MigrateActivity", "onServiceDisconnected() called with: componentName = " + componentName);
        if (this.onFileReceived) {
            return;
        }
        this.mService = null;
        this.mMigrateFragment.r0(null);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.v8c
            @Override // java.lang.Runnable
            public final void run() {
                MigrateActivity.Ma(this.i);
            }
        }, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }
}
