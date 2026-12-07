package com.heytap.health.watch.contactsync;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.CallLog;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.watch.contactsync.ContactSyncService;
import com.heytap.health.watch.contactsync.db.ContactSyncDatabase;
import com.heytap.wearable.dialer.proto.ContactSyncProto;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.a24;
import com.oplus.aiunit.vision.bn4;
import com.oplus.aiunit.vision.ewe;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kpl;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.lxl;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.q44;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.uo1;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.w14;
import com.oplus.aiunit.vision.w34;
import com.oplus.aiunit.vision.y14;
import com.oplus.aiunit.vision.zde;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public class a implements up4.b {
    public static volatile a w;
    public final Context j;
    public final w34 k;
    public String l;
    public String m;
    public ContactSyncService.c q;
    public io.reactivex.rxjava3.disposables.a s;
    public LiveData<Boolean> t;
    public Observer<Boolean> u;
    public Handler i = new Handler(Looper.getMainLooper());
    public final f n = new f();
    public final e o = new e();
    public final d p = new d();
    public final ServiceConnection r = new ServiceConnectionC0412a();
    public g v = new g();

    /* renamed from: com.heytap.health.watch.contactsync.a$a, reason: collision with other inner class name */
    public class ServiceConnectionC0412a implements ServiceConnection {
        public ServiceConnectionC0412a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            a.this.q = (ContactSyncService.c) iBinder;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            a.this.q = null;
        }
    }

    public class b implements Observer<Boolean> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            q44.d("ContactSyncManager", "registerContactsSyncDone-->syncDone:" + bool, new Object[0]);
            if (bool.booleanValue()) {
                a.t(a.this.j).M(1);
                a.this.t.removeObserver(this);
                a.this.t = null;
            }
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ContactSyncProto.ContactSyncCheckType.values().length];
            a = iArr;
            try {
                iArr[ContactSyncProto.ContactSyncCheckType.CHECK_TYPE_CONTACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ContactSyncProto.ContactSyncCheckType.CHECK_TYPE_CALL_LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ContactSyncProto.ContactSyncCheckType.CHECK_TYPE_BLOCK_NUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class d extends ContentObserver {
        public d() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            a.this.o(2);
        }
    }

    public class e extends ContentObserver {
        public e() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            a.this.k(2);
        }
    }

    public class f extends ContentObserver {
        public f() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            if (!zde.j(9, "android.permission.READ_CONTACTS")) {
                q44.c("ContactSyncManager", "contact change ignore due to permission denied ", new Object[0]);
            } else {
                a.this.l(2);
                a.this.L();
            }
        }
    }

    public class g implements Runnable {
        public int i;

        public g() {
        }

        public void a(int i) {
            this.i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.i;
            int i2 = i != 1 ? i == 2 ? 1 : 0 : 2;
            if (i2 != 0) {
                a.this.k.k(a.this.s(), i2);
            }
            q44.d("ContactSyncManager", "timeOut--->rollbackModel:" + i2 + "    mSwitchModel:" + this.i, new Object[0]);
            a.this.T(false);
        }
    }

    public a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.j = applicationContext;
        this.k = w34.d(applicationContext);
    }

    public static /* synthetic */ void d(MessageEvent messageEvent) {
        if (messageEvent != null) {
            lo4.devicePrimary.messageApi.b(messageEvent);
        }
        q44.d("ContactSyncManager", "sendSortMessage()-->onNext ", new Object[0]);
    }

    private void q() {
        io.reactivex.rxjava3.disposables.a aVar = this.s;
        if (aVar != null) {
            aVar.dispose();
            this.s = null;
        }
    }

    public static a t(Context context) {
        if (w == null) {
            synchronized (a.class) {
                try {
                    if (w == null) {
                        w = new a(context);
                    }
                } finally {
                }
            }
        }
        return w;
    }

    public static boolean w(int i) {
        boolean z = (i & 8) != 0;
        q44.d("ContactSyncManager", "isBlacked: " + z, new Object[0]);
        return z;
    }

    public static boolean x(int i) {
        boolean z = (i & 4) != 0;
        q44.d("ContactSyncManager", "isCall: " + z, new Object[0]);
        return z;
    }

    public static boolean y(int i) {
        boolean z = (i & 2) != 0;
        q44.d("ContactSyncManager", "isContact: " + z, new Object[0]);
        return z;
    }

    public final /* synthetic */ udd A(String str) throws Throwable {
        List<bn4> listQuery = ContactSyncDatabase.j(this.j).l().query(str);
        if (listQuery == null || listQuery.isEmpty()) {
            return ocd.K(new Throwable("sendSortMessage()-->query is null"));
        }
        ContactSyncProto.ContactSortOrderList.Builder builderNewBuilder = ContactSyncProto.ContactSortOrderList.newBuilder();
        Iterator<bn4> it = listQuery.iterator();
        int i = 0;
        while (it.hasNext()) {
            builderNewBuilder.addList(ContactSyncProto.ContactSortOrder.newBuilder().setContactId(it.next().a()).setSortKey(i).build());
            i++;
        }
        ContactSyncProto.ContactSortOrderList contactSortOrderListBuild = builderNewBuilder.build();
        q44.d("ContactSyncManager", "sendSortMessage()-->" + contactSortOrderListBuild.toString(), new Object[0]);
        return ocd.d0(new MessageEvent(15, 8, contactSortOrderListBuild.toByteArray()));
    }

    public void B(Node node) {
        q44.a("ContactSyncManager", "onConnect: " + this.l, new Object[0]);
        w14 w14VarR = r();
        if (w14VarR.U0() || w14VarR.x1() || w14VarR.R5()) {
            this.l = node.getNodeId();
            boolean zN = n();
            G();
            m(this.l, zN);
        }
        q44.a("ContactSyncManager", "onConnect isSupportContactSync=" + w14VarR.U0() + " isSupportCallsSync=" + w14VarR.x1() + " isSupportBlockNumSync=" + w14VarR.R5(), new Object[0]);
    }

    public void C(Node node) {
        q44.d("ContactSyncManager", "onDisconnect: ", new Object[0]);
        this.l = null;
        this.i.removeCallbacks(this.v);
        q();
        X(14);
    }

    public void D(String str, MessageEvent messageEvent) {
        q44.d("ContactSyncManager", "onMessageReceived(), messageEvent = " + messageEvent, new Object[0]);
        int commandId = messageEvent.getCommandId();
        if (commandId == 4) {
            try {
                int i = c.a[ContactSyncProto.ContactSyncCheck.parseFrom(messageEvent.getData()).getCheckType().ordinal()];
                if (i == 1) {
                    G();
                    l(4);
                    return;
                } else if (i == 2) {
                    G();
                    k(4);
                    return;
                } else {
                    if (i != 3) {
                        return;
                    }
                    G();
                    o(4);
                    return;
                }
            } catch (InvalidProtocolBufferException e2) {
                q44.c("ContactSyncManager", "onMessageReceived : " + e2.getMessage(), new Object[0]);
                return;
            }
        }
        if (commandId == 5) {
            Intent intentD = ContactSyncService.d(this.j, s(), "com.heytap.health.watch.contactsync.action.ACTION_CONTACTS_RESULT", messageEvent.getData());
            if (intentD != null) {
                U(intentD);
                return;
            }
            return;
        }
        if (commandId == 6) {
            Intent intentD2 = ContactSyncService.d(this.j, s(), "com.heytap.health.watch.contactsync.action.ACTION_CALLS_RESULT", messageEvent.getData());
            if (intentD2 != null) {
                U(intentD2);
                return;
            }
            return;
        }
        if (commandId == 7) {
            Intent intentD3 = ContactSyncService.d(this.j, s(), "com.heytap.health.watch.contactsync.action.ACTION_BLOCKED_RESULT", messageEvent.getData());
            if (intentD3 != null) {
                U(intentD3);
                return;
            }
            return;
        }
        if (commandId == 10) {
            try {
                this.i.removeCallbacks(this.v);
                ContactSyncProto.SwtichStatus from = ContactSyncProto.SwtichStatus.parseFrom(messageEvent.getData());
                boolean z = from.getCode() == 1;
                int status = from.getStatus();
                q44.d("ContactSyncManager", "switch model status, success:" + z + "    syncModel:" + status, new Object[0]);
                if (!z) {
                    this.k.k(s(), status);
                } else if (status == 1) {
                    G();
                    this.k.k(s(), 3);
                    l(11);
                } else if (status == 2) {
                    this.k.k(s(), status);
                    p(s(), false, 2);
                    X(2);
                }
                T(z);
                return;
            } catch (InvalidProtocolBufferException e3) {
                q44.c("ContactSyncManager", "onMessageReceived : " + e3.getMessage(), new Object[0]);
                return;
            }
        }
        if (commandId != 11) {
            return;
        }
        try {
            int status2 = ContactSyncProto.WatchStatus.parseFrom(messageEvent.getData()).getStatus();
            int iF = this.k.f(s());
            q44.d("ContactSyncManager", "get watch sync model:" + status2 + "    preMode:" + iF, new Object[0]);
            boolean z2 = iF == 4;
            boolean z3 = iF == 0;
            if (status2 == 1) {
                q44.d("ContactSyncManager", "change local model:3", new Object[0]);
                int i2 = z2 ? 9 : z3 ? 12 : -1;
                if (i2 != -1) {
                    this.k.k(s(), 3);
                    l(i2);
                } else {
                    this.k.k(s(), 1);
                }
            } else {
                this.k.k(s(), status2);
                p(s(), false, 2);
                X(14);
            }
            Q();
        } catch (InvalidProtocolBufferException e4) {
            q44.c("ContactSyncManager", "onMessageReceived : " + e4.getMessage(), new Object[0]);
        }
    }

    public final void E(Node node) {
        String nodeId = node.getNodeId();
        q44.d("ContactSyncManager", "onUnbind: nodeId=" + kpl.a(nodeId, 0, 2), new Object[0]);
        if (nodeId != null) {
            q44.d("ContactSyncManager", "onUnbind: clear contacts data", new Object[0]);
            ewe.c(jf8.a(), nodeId).p().clear();
        }
    }

    public final void F(final String str) {
        q44.d("ContactSyncManager", "registerContactsSyncDone    currMac:" + kpl.a(str, 0, 2) + "    preMac:" + kpl.a(this.m, 0, 2), new Object[0]);
        if (this.t == null || !Objects.equals(str, this.m)) {
            this.i.post(new Runnable() { // from class: com.oplus.aiunit.vision.t34
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.z(str);
                }
            });
        }
    }

    public void G() {
        q44.d("ContactSyncManager", "registerContentObserver()", new Object[0]);
        X(14);
        ContentResolver contentResolver = this.j.getContentResolver();
        w14 w14VarR = r();
        if (w14VarR.U0()) {
            contentResolver.registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, this.n);
        } else {
            q44.d("ContactSyncManager", "registerContactsContentObserver failed , unSupport contact sync or no permission", new Object[0]);
        }
        if (w14VarR.x1() && zde.j(9, "android.permission.READ_CALL_LOG")) {
            contentResolver.registerContentObserver(CallLog.Calls.CONTENT_URI, true, this.o);
        } else {
            q44.d("ContactSyncManager", "registerCallsContentObserver failed , unSupport calls sync or no permission", new Object[0]);
        }
        if (!w14VarR.R5() || !lxl.a()) {
            q44.d("ContactSyncManager", "registerBlockedContentObserver failed , unSupport blocked num sync or no ColorOs7", new Object[0]);
            return;
        }
        try {
            contentResolver.registerContentObserver(uo1.a, true, this.p);
        } catch (Exception e2) {
            q44.d("ContactSyncManager", "registerBlockedContentObserver failed: ", e2.getMessage());
        }
    }

    public void H(ContactSyncProto.ContactSyncBlockNumList contactSyncBlockNumList) {
        MessageEvent messageEvent = new MessageEvent(15, 3, contactSyncBlockNumList.toByteArray());
        if (Objects.equals(lo4.managerApi.getCurrentConnectId(), this.l)) {
            lo4.devicePrimary.messageApi.b(messageEvent);
        } else {
            q44.d("ContactSyncManager", "sendContactsData(), FAIL: node id not equal!", new Object[0]);
        }
    }

    public void I(ContactSyncProto.ContactSyncCallLogList contactSyncCallLogList) {
        MessageEvent messageEvent = new MessageEvent(15, 2, contactSyncCallLogList.toByteArray());
        if (Objects.equals(lo4.managerApi.getCurrentConnectId(), this.l)) {
            lo4.devicePrimary.messageApi.b(messageEvent);
        } else {
            q44.d("ContactSyncManager", "sendCallsData(), FAIL: node id not equal!", new Object[0]);
        }
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void J(@NonNull Node node, @NonNull mvc mvcVar) {
        if (mvcVar == mvc.a.e) {
            B(node);
        } else if (mvcVar == mvc.f.e) {
            C(node);
        } else if (mvcVar == mvc.j.e) {
            E(node);
        }
    }

    public final void K() {
        ContactSyncProto.DataClear dataClearBuild = ContactSyncProto.DataClear.newBuilder().setType(1).build();
        MessageEvent messageEvent = new MessageEvent(15, 9, dataClearBuild.toByteArray());
        if (!Objects.equals(lo4.managerApi.getCurrentConnectId(), this.l)) {
            q44.d("ContactSyncManager", "sendClearData(), FAIL: node id not equal!", new Object[0]);
            return;
        }
        q44.d("ContactSyncManager", "sendClearData()-->" + dataClearBuild, new Object[0]);
        lo4.devicePrimary.messageApi.b(messageEvent);
    }

    public void L() {
        LocalBroadcastManager.getInstance(this.j).sendBroadcast(new Intent("broadcast_contact_change"));
    }

    public void M(int i) {
        if (i != 0) {
            this.k.k(s(), i);
        }
        LocalBroadcastManager.getInstance(this.j).sendBroadcast(new Intent("broadcast_contact_done"));
    }

    public void N(ContactSyncProto.ContactSyncContactList contactSyncContactList) {
        MessageEvent messageEvent = new MessageEvent(15, 1, contactSyncContactList.toByteArray());
        if (Objects.equals(lo4.managerApi.getCurrentConnectId(), this.l)) {
            lo4.devicePrimary.messageApi.b(messageEvent);
        } else {
            q44.d("ContactSyncManager", "sendContactsData(), FAIL: node id not equal!", new Object[0]);
        }
    }

    public void O(ContactSyncProto.ContactSyncResult contactSyncResult) {
        MessageEvent messageEvent = new MessageEvent(15, 5, contactSyncResult.toByteArray());
        if (!Objects.equals(lo4.managerApi.getCurrentConnectId(), this.l)) {
            q44.d("ContactSyncManager", "sendContactsDataSyncDone(), FAIL: node id not equal!", new Object[0]);
            return;
        }
        lo4.devicePrimary.messageApi.b(messageEvent);
        F(this.l);
        if (contactSyncResult.getSyncReasonsList().contains(8) || contactSyncResult.getSyncReasonsList().contains(1)) {
            R();
        }
    }

    public final void P(int i, String str) {
        q44.d("ContactSyncManager", "sendPairResult: action = " + str + "  syncReason = " + i, new Object[0]);
        if (i == 1) {
            CMDMainIntentService.a(this.j, str, false);
        }
    }

    public void Q() {
        LocalBroadcastManager.getInstance(this.j).sendBroadcast(new Intent("broadcast_get_watchmode"));
    }

    public void R() {
        if (!Objects.equals(lo4.managerApi.getCurrentConnectId(), this.l)) {
            q44.d("ContactSyncManager", "sendSortMessage(), FAIL: node id not equal!", new Object[0]);
            return;
        }
        q();
        ocd ocdVarD0 = ocd.d0(this.l);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ocdVarD0 = ocdVarD0.D0(mqh.d());
        }
        this.s = ocdVarD0.N(new g98() { // from class: com.oplus.aiunit.vision.p34
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.A((String) obj);
            }
        }).B0(new a04() { // from class: com.oplus.aiunit.vision.q34
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                com.heytap.health.watch.contactsync.a.d((MessageEvent) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.r34
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                q44.c("ContactSyncManager", "sendSortMessage()-->onError " + ((Throwable) obj).getMessage(), new Object[0]);
            }
        }, new qr() { // from class: com.oplus.aiunit.vision.s34
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                q44.d("ContactSyncManager", "sendSortMessage()-->onComplete", new Object[0]);
            }
        });
    }

    public void S(int i) {
        q44.d("ContactSyncManager", "sendSwitchModel()-->model:" + i, new Object[0]);
        if (i == 0) {
            return;
        }
        if (!Objects.equals(lo4.managerApi.getCurrentConnectId(), this.l)) {
            q44.d("ContactSyncManager", "sendSwitchModel(), FAIL: node id not equal!", new Object[0]);
            return;
        }
        this.k.k(s(), 4);
        ContactSyncProto.SwtichStatus swtichStatusBuild = ContactSyncProto.SwtichStatus.newBuilder().setStatus(i).build();
        MessageEvent messageEvent = new MessageEvent(15, 10, swtichStatusBuild.toByteArray());
        q44.d("ContactSyncManager", "sendSwitchModel()-->" + swtichStatusBuild, new Object[0]);
        lo4.devicePrimary.messageApi.b(messageEvent);
        this.i.removeCallbacks(this.v);
        this.v.a(i);
        this.i.postDelayed(this.v, 30000L);
    }

    public void T(boolean z) {
        Intent intent = new Intent("broadcast_switch_sync_model");
        intent.putExtra("bundle_switch_success", z);
        LocalBroadcastManager.getInstance(this.j).sendBroadcast(intent);
    }

    public final void U(Intent intent) {
        if (intent == null) {
            return;
        }
        ContactSyncService.c cVar = this.q;
        if (cVar == null) {
            this.j.bindService(intent, this.r, 1);
        } else {
            cVar.a().e(intent);
        }
    }

    public final Intent V(Context context, String str, int i, int i2, boolean z) {
        if (Y(str)) {
            if (y(i2)) {
                i2 ^= 2;
            }
            X(2);
        }
        if (z && i != 1) {
            X(14);
            q44.d("ContactSyncManager", "startSyncAction: filter sync, firstPair:true, syncReason:" + i, new Object[0]);
            i2 = 0;
        }
        if (i2 == 0) {
            return null;
        }
        if (i != 1 && x(i2)) {
            i2 ^= 4;
        }
        Intent intentC = ContactSyncService.c(context, str, "com.heytap.health.watch.contactsync.action.ACTION_FULL_CHECK", i, i2);
        if (intentC != null) {
            if (y(i2)) {
                this.k.k(str, 3);
            }
            U(intentC);
            this.k.m(str);
        }
        return intentC;
    }

    public final void W(Context context, String str, int i, int i2) {
        V(context, str, i, i2, false);
    }

    public void X(int i) {
        q44.d("ContactSyncManager", "unRegisterContentObserver()", new Object[0]);
        ContentResolver contentResolver = this.j.getContentResolver();
        if (y(i)) {
            contentResolver.unregisterContentObserver(this.n);
        }
        if (w(i)) {
            contentResolver.unregisterContentObserver(this.p);
        }
    }

    public boolean Y(String str) {
        int iF = this.k.f(str);
        boolean z = iF == 2;
        boolean z2 = iF == 4;
        q44.d("ContactSyncManager", "verifySyncModel: watchModel:" + z + "    switchIng:" + z2, new Object[0]);
        return z || z2;
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void getInterestingStatus(@NonNull ArraySet<mvc> arraySet) {
        arraySet.add(mvc.a.e);
        arraySet.add(mvc.f.e);
        arraySet.add(mvc.d.e);
        arraySet.add(mvc.e.e);
        arraySet.add(mvc.j.e);
    }

    public void k(int i) {
        w14 w14VarR = r();
        if (w14VarR.x1() || (w14VarR.M2() && i == 1)) {
            W(this.j, s(), i, 4);
        } else {
            q44.d("ContactSyncManager", "checkAndSyncCallsChange return ,not support calls sync or not in pair", new Object[0]);
            P(i, "com.op.smartwear.native.call.log.RECEIVER");
        }
    }

    public void l(int i) {
        if (!r().U0()) {
            q44.d("ContactSyncManager", "checkAndSyncContactsChange return ,not support contact sync", new Object[0]);
            P(i, "com.op.smartwear.native.contact.RECEIVER");
            return;
        }
        String strS = s();
        q44.d("ContactSyncManager", "checkAndSyncContactsChange sync:" + i, new Object[0]);
        W(this.j, strS, i, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m(String str, boolean z) {
        int i;
        int i2;
        a aVar;
        String strE = this.k.e();
        q44.d("ContactSyncManager", "checkAndSyncFull macAddress:" + kpl.a(str, 0, 2) + "; lastMacAddress" + kpl.a(strE, 0, 2), new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = true;
        if (!TextUtils.isEmpty(strE) && !Objects.equals(str, strE)) {
            i2 = 5;
        } else {
            if (!this.k.h(str)) {
                z2 = false;
                i = 0;
                if (z2) {
                    aVar = this;
                } else {
                    w14 w14VarR = r();
                    int i3 = w14VarR.U0() ? 2 : 0;
                    if (w14VarR.R5()) {
                        i3 |= 8;
                    }
                    aVar = this;
                    if (aVar.V(this.j, str, i, i3, z) != null) {
                        aVar.k.j(str, jCurrentTimeMillis);
                    }
                }
                aVar.k.i(aVar.l);
            }
            i2 = 7;
        }
        i = i2;
        if (z2) {
        }
        aVar.k.i(aVar.l);
    }

    public final boolean n() {
        boolean zV = v();
        if (zV) {
            this.k.l(this.k.g() + ";" + this.l);
            K();
        }
        q44.d("ContactSyncManager", "checkClear-->syncMode:" + this.k.f(this.l), new Object[0]);
        u();
        return zV;
    }

    public void o(int i) {
        if (r().R5()) {
            W(this.j, s(), i, 8);
        } else {
            q44.d("ContactSyncManager", "checkSyncBlockNumChange return ,not support block num sync", new Object[0]);
            P(i, "com.op.smartwear.native.blacklist.RECEIVER");
        }
    }

    public void p(String str, boolean z, int i) {
        q44.d("ContactSyncManager", "clearDeviceData macAddress:" + kpl.a(str, 0, 2) + "    clearSp:" + z, new Object[0]);
        if (z) {
            this.k.a(str);
            this.k.c(str);
            this.k.b(str);
            this.k.l(this.k.g().replace(str, ""));
        }
        U(ContactSyncService.c(this.j, str, "com.heytap.health.watch.contactsync.action.ACTION_CLEAR_DEVICE_DATA", 0, i));
    }

    public final w14 r() {
        return y14.a(lo4.managerApi.getCurrentConnectId());
    }

    @Nullable
    public String s() {
        return this.l;
    }

    public final void u() {
        MessageEvent messageEvent = new MessageEvent(15, 11, null);
        if (!Objects.equals(lo4.managerApi.getCurrentConnectId(), this.l)) {
            q44.d("ContactSyncManager", "getWatchSyncModel(), FAIL: node id not equal!", new Object[0]);
        } else {
            q44.d("ContactSyncManager", "getWatchSyncModel()-->", new Object[0]);
            lo4.devicePrimary.messageApi.b(messageEvent);
        }
    }

    public boolean v() {
        String strG = this.k.g();
        q44.a("ContactSyncManager", "isFirstPair()-->syncMac:" + strG + "    mConnectedMacAddress:" + this.l, new Object[0]);
        return TextUtils.isEmpty(strG) || !strG.contains(this.l);
    }

    public final /* synthetic */ void z(String str) {
        q44.d("ContactSyncManager", "registerContactsSyncDone: ", new Object[0]);
        a24 a24VarI = ContactSyncDatabase.j(this.j).i();
        LiveData<Boolean> liveData = this.t;
        if (liveData != null) {
            liveData.removeObserver(this.u);
        }
        this.t = a24VarI.d(str);
        b bVar = new b();
        this.u = bVar;
        this.m = str;
        this.t.observeForever(bVar);
    }
}
